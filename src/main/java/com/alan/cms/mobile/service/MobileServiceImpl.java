package com.alan.cms.mobile.service;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.mobile.dao.MobileDao;
import com.alan.cms.mobile.vo.MobileResourceVo;
import com.alan.cms.mobile.vo.MobileVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.util.QuerystringPageing;
import com.alan.util.StringTool;

import net.coobird.thumbnailator.Thumbnails;

@Service
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"})
public class MobileServiceImpl implements MobileService{

	@Autowired
	CompanyDao companyDao;

	@Autowired
	MobileDao mobileDao;

	@Autowired
	MessageSource messageSource;

	@Autowired
	private Environment env;

	private final String THUMBNAIL_PREFIX = "THUMB_";

	private final String CODE = "mobile/";


	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	public HashMap<String, Object> getMobileMenuListTms(HttpServletRequest req, MobileVo mobileVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";
		int companyId = 0;

		if(mobileVo.getCurrPage() != 0) {
			currPage = mobileVo.getCurrPage();
		}
		if(mobileVo.getPageRow() != 0) {
			pageRow = mobileVo.getPageRow();
		}
		if(!StringUtils.isEmpty(mobileVo.getStartDate())) {
			startDate = mobileVo.getStartDate();
		}
		if(!StringUtils.isEmpty(mobileVo.getEndDate())) {
			endDate = mobileVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			mobileVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(mobileVo.getUseYn())) {
			useYn = mobileVo.getUseYn();
		}
		if(!StringUtils.isEmpty(mobileVo.getSearchText())) {
			searchText = mobileVo.getSearchText();
		}
		if(mobileVo.getCompanyId() != 0) {
			companyId = mobileVo.getCompanyId();
		}

		int total = mobileDao.selectMobileMenuListCount(mobileVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		mobileVo.setStart((int)paging.getLimit().get("start"));
		mobileVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("useYn",useYn);
		resultMap.put("searchText", searchText);
		resultMap.put("companyId", companyId);

		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));

		if(total == 0) {
			resultMap.put("mobileMenuList", null);
		}else {
			resultMap.put("mobileMenuList", mobileDao.selectMobileMenuList(mobileVo));
		}
		return resultMap;
	}

	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	public HashMap<String, Object> getMobileMenuListCms(HttpServletRequest req, MobileVo mobileVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		if(mobileVo.getCurrPage() != 0) {
			currPage = mobileVo.getCurrPage();
		}
		if(mobileVo.getPageRow() != 0) {
			pageRow = mobileVo.getPageRow();
		}
		if(!StringUtils.isEmpty(mobileVo.getStartDate())) {
			startDate = mobileVo.getStartDate();
		}
		if(!StringUtils.isEmpty(mobileVo.getEndDate())) {
			endDate = mobileVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			mobileVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(mobileVo.getUseYn())) {
			useYn = mobileVo.getUseYn();
		}
		if(!StringUtils.isEmpty(mobileVo.getSearchText())) {
			searchText = mobileVo.getSearchText();
		}

		mobileVo.setCompanyId(accountVo.getCompanyId());

		int total = mobileDao.selectMobileMenuListCount(mobileVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		mobileVo.setStart((int)paging.getLimit().get("start"));
		mobileVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("useYn",useYn);
		resultMap.put("searchText", searchText);

		if(total == 0) {
			resultMap.put("mobileMenuList", null);
		}else {
			resultMap.put("mobileMenuList", mobileDao.selectMobileMenuList(mobileVo));
		}

		return resultMap;
	}

	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeMobileMenuTms(HttpServletRequest req, MobileVo mobileVo, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ArrayList<MobileResourceVo> beforeList = mobileDao.selectMobileMenuResourceList(mobileVo);

		if(beforeList.size() > 0) {
			int removeMobileResourceResult = mobileDao.deleteMobileMenuResourceListByMobileMenuId(mobileVo.getMobileMenuId());
			if(removeMobileResourceResult == 0) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
				return resultMap;
			}
		}
		int removeMobileMenuResult = mobileDao.deleteMobileMenu(mobileVo);

		if(removeMobileMenuResult > 0) {
			//삭제할 파일이 있는 경우
			if(beforeList.size() > 0) {
				try {

					String uploadRealPath = env.getProperty("file.upload.realPath");
					for(MobileResourceVo m : beforeList) {
						File f1 = new File(uploadRealPath + CODE + m.getMobileResourceName());
						File f2 = new File(uploadRealPath + CODE + THUMBNAIL_PREFIX +  m.getMobileResourceName());
						if(!f1.exists() || !f2.exists()) {
							new FileNotFoundException();
						}
						f1.delete();
						f2.delete();
					}
					resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
					resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
					return resultMap;

				}catch (Exception e) {
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
					return resultMap;
					// TODO: handle exception
				}
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
				return resultMap;
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeMobileMenuCms(HttpServletRequest req, MobileVo mobileVo, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		AccountVo accountVo = (AccountVo) req.getAttribute("user");
		mobileVo.setCompanyId(accountVo.getCompanyId());
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ArrayList<MobileResourceVo> beforeList = mobileDao.selectMobileMenuResourceList(mobileVo);
		if(beforeList.size() > 0) {
			int removeMobileResourceResult = mobileDao.deleteMobileMenuResourceListByMobileMenuId(mobileVo.getMobileMenuId());
			if(removeMobileResourceResult == 0) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
				return resultMap;
			}
		}
		int removeMobileMenuResult = mobileDao.deleteMobileMenu(mobileVo);

		if(removeMobileMenuResult > 0) {
			//삭제할 파일이 있는 경우
			if(beforeList.size() > 0) {
				try {

					String uploadRealPath = env.getProperty("file.upload.realPath");
					for(MobileResourceVo m : beforeList) {
						File f1 = new File(uploadRealPath + CODE + m.getMobileResourceName());
						File f2 = new File(uploadRealPath + CODE + THUMBNAIL_PREFIX +  m.getMobileResourceName());
						if(!f1.exists() || !f2.exists()) {
							new FileNotFoundException();
						}
						f1.delete();
						f2.delete();
					}
					resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
					resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
					return resultMap;

				}catch (Exception e) {
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
					return resultMap;
					// TODO: handle exception
				}
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
				return resultMap;
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 모바일 메뉴 및 컨텐스 등록 수정 시스템 관리자
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateMobileMenuProcTms(HttpServletRequest req, MobileVo mobileVo, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ArrayList<MobileResourceVo> mobileResourceVoList = mobileVo.getMobileResourceVoList();

		try {
			//로컬 파일 저장 경로
			String uploadRealPath = env.getProperty("file.upload.realPath");
			//웹리소스 경로
			//String resourcePath = env.getProperty("resource.url.path");
			String resourcePath = env.getProperty("file.dir.path");
			File baseDir = new File(uploadRealPath);
			//경로가 없다면 경로 생성( 권한 필요 )
			if(!baseDir.exists()) {
				baseDir.mkdirs();
			}

			//메뉴 신규 등록
			if(mobileVo.getMobileMenuId() == 0) {
				//데이터 인서트 후 mobileMenuId 획득
				int menuInsertResult = mobileDao.insertMobileMenu(mobileVo);
				if(menuInsertResult == 0) {
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					return resultMap;
				}
				//컨텐츠가 없는경우
				if(StringUtils.isEmpty(mobileVo.getMobileResourceVoList()) || mobileVo.getMobileResourceVoList().size() == 0) {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					return resultMap;
				//컨텐츠가 있는경우
				}else {
					//추가된 메뉴 컨텐츠 데이터 셋팅및 섬네일 파일명 생성
					for(MobileResourceVo vo : mobileResourceVoList) {

						MultipartFile file = vo.getFile();
						if (file.isEmpty()) {
							continue;
						}

						File folderDir = new File(uploadRealPath + CODE);
						//경로가 없다면 경로 생성( 권한 필요 )
						if(!folderDir.exists()) {
							folderDir.mkdirs();
						}

						String mobileResourceName = UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
						String thumbPath = uploadRealPath + CODE + THUMBNAIL_PREFIX + mobileResourceName;

						vo.setMobileMenuId(mobileVo.getMobileMenuId());
						vo.setMobileResourceName(mobileResourceName);
						vo.setMobileResourceFileSize(file.getSize()/1024+" Kb");
						vo.setMobileResourceFileType(file.getContentType());
						vo.setMobileResourceUrl(resourcePath + CODE + mobileResourceName);
						vo.setMobileResourceNameOrigin(file.getOriginalFilename());
						vo.setMobileResourceThumbUrl(resourcePath + CODE + THUMBNAIL_PREFIX + mobileResourceName);
						vo.setCompanyId(mobileVo.getCompanyId());

						byte[] bytes = file.getBytes();
						Path path = Paths.get(uploadRealPath+ CODE + mobileResourceName);
						Files.write(path, bytes);

						//썸네일 생성
						Thumbnails.of(path.toString()).scale(0.5).toFile(thumbPath);
					}

					int menuContentUpdateResult = mobileDao.insertMobileMenuResourceList(mobileVo.getMobileResourceVoList());

					if(menuContentUpdateResult == 0) {
						//데이터 삭제
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
						return resultMap;
					}else {
						resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
						resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
						return resultMap;
					}
				}
			//메뉴 내용 변경
			}else {

				int menuUpdateResult = mobileDao.updateMobileMenu(mobileVo);
				if(menuUpdateResult == 0) {
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					return resultMap;
				}
				//컨텐츠가 없는경우
				if(StringUtils.isEmpty(mobileVo.getMobileResourceVoList()) || mobileVo.getMobileResourceVoList().size() == 0) {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					return resultMap;
				//컨텐츠가 있는경우
				}else {

					MobileVo beforeParam = new MobileVo();
					//가맹점이 변경됨
					if(mobileVo.getCompanyId() != mobileVo.getBeforeCompanyId()) {
						beforeParam.setCompanyId(mobileVo.getBeforeCompanyId());
						beforeParam.setMobileMenuId(mobileVo.getMobileMenuId());
					}else {
						beforeParam.setCompanyId(mobileVo.getCompanyId());
						beforeParam.setMobileMenuId(mobileVo.getMobileMenuId());
					}

					ArrayList<MobileResourceVo> beforeList = mobileDao.selectMobileMenuResourceList(beforeParam);
					HashMap<String,MobileResourceVo> beforeMap = new HashMap<String,MobileResourceVo>();

					//삭제 리스트
					ArrayList<MobileResourceVo> deleteList = new ArrayList<MobileResourceVo>();

					for(MobileResourceVo m1 : beforeList) {
						beforeMap.put(String.valueOf(m1.getMobileResourceId()), m1);
						boolean isDeleteRow = true;
						endpoint: for(MobileResourceVo m2 : mobileResourceVoList) {
							if(m1.getMobileResourceId() == m2.getMobileResourceId()) {
								isDeleteRow = false;
								break endpoint;
							}
						}
						if(isDeleteRow) {
							deleteList.add(m1);
						}
					}

					if(deleteList.size() > 0) {
						//삭제 리스트 삭제
						int deleteBeforeListResult = mobileDao.deleteMobileMenuResourceList(deleteList);
						if(deleteBeforeListResult == 0) {
							TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
							resultMap.put("result", Constant.XHR_REQUEST_FAIL);
							resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
							return resultMap;
						}
					}
					//추가 리스트
					ArrayList<MobileResourceVo> addedList = new ArrayList<MobileResourceVo>();
					//변경 리스트
					ArrayList<MobileResourceVo> updatedList = new ArrayList<MobileResourceVo>();
					//변경된 이미지 리스트
					ArrayList<MobileResourceVo> updateImageRemoveList = new ArrayList<MobileResourceVo>();

					//추가된 메뉴 컨텐츠 데이터 셋팅및 섬네일 파일명 생성
					for(MobileResourceVo vo : mobileResourceVoList) {
						//콘텐츠 리스트 이전 파일 변경
						if(vo.getMobileResourceId() != 0) {
							MultipartFile file = vo.getFile();
							//이미지 변경 함
							if(!file.isEmpty()) {
								//파일 생성 시작
								File folderDir = new File(uploadRealPath + CODE);
								//경로가 없다면 경로 생성( 권한 필요 )
								if(!folderDir.exists()) {
									folderDir.mkdirs();
								}
								String mobileResourceName = UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
								String thumbPath = uploadRealPath + CODE + THUMBNAIL_PREFIX + mobileResourceName;
								vo.setMobileMenuId(mobileVo.getMobileMenuId());
								vo.setMobileResourceName(mobileResourceName);
								vo.setMobileResourceFileSize(file.getSize()/1024+" Kb");
								vo.setMobileResourceFileType(file.getContentType());
								vo.setMobileResourceUrl(resourcePath + CODE + mobileResourceName);
								vo.setMobileResourceNameOrigin(file.getOriginalFilename());
								vo.setMobileResourceThumbUrl(resourcePath + CODE + THUMBNAIL_PREFIX + mobileResourceName);
								vo.setCompanyId(mobileVo.getCompanyId());
								byte[] bytes = file.getBytes();
								Path path = Paths.get(uploadRealPath+ CODE + mobileResourceName);
								Files.write(path, bytes);
								//썸네일 생성
								Thumbnails.of(path.toString()).scale(0.5).toFile(thumbPath);
								//파일 생성 끝

								updatedList.add(vo);
								MobileResourceVo before = beforeMap.get(String.valueOf(vo.getMobileResourceId()));
								updateImageRemoveList.add(before);

							//변경된 이미지 없음
							}else {
								MobileResourceVo before = beforeMap.get(String.valueOf(vo.getMobileResourceId()));
								vo.setMobileMenuId(mobileVo.getMobileMenuId());
								vo.setMobileResourceId(before.getMobileResourceId());
								vo.setMobileResourceName(before.getMobileResourceName());
								vo.setMobileResourceFileSize(before.getMobileResourceFileSize());
								vo.setMobileResourceFileType(before.getMobileResourceFileType());
								vo.setMobileResourceUrl(before.getMobileResourceUrl());
								vo.setMobileResourceNameOrigin(before.getMobileResourceNameOrigin());
								vo.setMobileResourceThumbUrl(before.getMobileResourceThumbUrl());
								vo.setCompanyId(mobileVo.getCompanyId());
								updatedList.add(vo);
							}

						//콘텐츠 리스트 새로 추가됨
						}else {
							MultipartFile file = vo.getFile();
							//이미지 변경 함
							if(!file.isEmpty()) {
								//파일 생성 시작
								File folderDir = new File(uploadRealPath + CODE);
								//경로가 없다면 경로 생성( 권한 필요 )
								if(!folderDir.exists()) {
									folderDir.mkdirs();
								}
								String mobileResourceName = UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
								String thumbPath = uploadRealPath + CODE + THUMBNAIL_PREFIX + mobileResourceName;
								vo.setMobileMenuId(mobileVo.getMobileMenuId());
								vo.setMobileResourceName(mobileResourceName);
								vo.setMobileResourceFileSize(file.getSize()/1024+" Kb");
								vo.setMobileResourceFileType(file.getContentType());
								vo.setMobileResourceUrl(resourcePath + CODE + mobileResourceName);
								vo.setMobileResourceNameOrigin(file.getOriginalFilename());
								vo.setMobileResourceThumbUrl(resourcePath + CODE + THUMBNAIL_PREFIX + mobileResourceName);
								vo.setCompanyId(mobileVo.getCompanyId());
								byte[] bytes = file.getBytes();
								Path path = Paths.get(uploadRealPath+ CODE + mobileResourceName);
								Files.write(path, bytes);
								//썸네일 생성
								Thumbnails.of(path.toString()).scale(0.5).toFile(thumbPath);
								//파일 생성 끝
								addedList.add(vo);

							//등록된 이미지 없음 (이미지 필수 오류)
							}else {
								TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
								resultMap.put("result", Constant.XHR_REQUEST_FAIL);
								resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
								return resultMap;
							}
						}
					}

					//추가 리스트 인서트
					if(addedList.size() > 0) {
						int addResult = mobileDao.insertMobileMenuResourceList(addedList);
						if(addResult == 0) {
							TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
							resultMap.put("result", Constant.XHR_REQUEST_FAIL);
							resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
							return resultMap;
						}
					}

					//변경 리스트 업데이트
					if(updatedList.size() > 0) {
						int updateResult = mobileDao.updateMobileMenuResourceList(updatedList);
						if(updateResult == 0) {
							TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
							resultMap.put("result", Constant.XHR_REQUEST_FAIL);
							resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
							return resultMap;
						}
					}

					//삭제 파일 삭제
					if(deleteList.size() > 0) {
						for(MobileResourceVo m : deleteList) {

							File f1 = new File(uploadRealPath + CODE + m.getMobileResourceName());
							File f2 = new File(uploadRealPath + CODE + THUMBNAIL_PREFIX +  m.getMobileResourceName());
							if(f1.exists()) {
								f1.delete();
							}
							if(f2.exists()) {
								f2.delete();
							}
						}

					}

					//변경 전 파일 삭제
					if(updateImageRemoveList.size() > 0) {
						for(MobileResourceVo m : updateImageRemoveList) {
							File f1 = new File(uploadRealPath + CODE + m.getMobileResourceName());
							File f2 = new File(uploadRealPath + CODE + THUMBNAIL_PREFIX +  m.getMobileResourceName());
							if(f1.exists()) {
								f1.delete();
							}
							if(f2.exists()) {
								f2.delete();
							}
						}

					}

					resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
					resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
					return resultMap;
				}
			}
		}catch (Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			e.printStackTrace();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 모바일 메뉴 및 컨텐스 등록 수정 가맹점 관리자
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateMobileMenuProcCms(HttpServletRequest req, MobileVo mobileVo, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		mobileVo.setCompanyId(accountVo.getCompanyId());
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ArrayList<MobileResourceVo> mobileResourceVoList = mobileVo.getMobileResourceVoList();

		try {
			//로컬 파일 저장 경로
			String uploadRealPath = env.getProperty("file.upload.realPath");
			//웹리소스 경로
			//String resourcePath = env.getProperty("resource.url.path");
			String resourcePath = env.getProperty("file.dir.path");
			File baseDir = new File(uploadRealPath);
			//경로가 없다면 경로 생성( 권한 필요 )
			if(!baseDir.exists()) {
				baseDir.mkdirs();
			}

			//신규 등록
			if(mobileVo.getMobileMenuId() == 0) {
				//데이터 인서트 후 mobileMenuId 획득
				int menuInsertResult = mobileDao.insertMobileMenu(mobileVo);
				if(menuInsertResult == 0) {
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					return resultMap;
				}
				//컨텐츠가 없는경우
				if(StringUtils.isEmpty(mobileVo.getMobileResourceVoList()) || mobileVo.getMobileResourceVoList().size() == 0) {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					return resultMap;
				//컨텐츠가 있는경우
				}else {
					//추가된 메뉴 컨텐츠 데이터 셋팅및 섬네일 파일명 생성
					for(MobileResourceVo vo : mobileResourceVoList) {

						MultipartFile file = vo.getFile();
						if (file.isEmpty()) {
							continue;
						}

						File folderDir = new File(uploadRealPath + CODE);
						//경로가 없다면 경로 생성( 권한 필요 )
						if(!folderDir.exists()) {
							folderDir.mkdirs();
						}

						String mobileResourceName = UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
						String thumbPath = uploadRealPath + CODE + THUMBNAIL_PREFIX + mobileResourceName;

						vo.setMobileMenuId(mobileVo.getMobileMenuId());
						vo.setMobileResourceName(mobileResourceName);
						vo.setMobileResourceFileSize(file.getSize()/1024+" Kb");
						vo.setMobileResourceFileType(file.getContentType());
						vo.setMobileResourceUrl(resourcePath + CODE + mobileResourceName);
						vo.setMobileResourceNameOrigin(file.getOriginalFilename());
						vo.setMobileResourceThumbUrl(resourcePath + CODE + THUMBNAIL_PREFIX + mobileResourceName);
						vo.setCompanyId(accountVo.getCompanyId());

						byte[] bytes = file.getBytes();
						Path path = Paths.get(uploadRealPath+ CODE + mobileResourceName);
						Files.write(path, bytes);

						//썸네일 생성
						Thumbnails.of(path.toString()).scale(0.5).toFile(thumbPath);
					}

					int menuContentUpdateResult = mobileDao.insertMobileMenuResourceList(mobileVo.getMobileResourceVoList());

					if(menuContentUpdateResult == 0) {
						//데이터 삭제
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
						return resultMap;
					}else {
						resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
						resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
						return resultMap;
					}
				}
			//수정
			}else {

				int menuUpdateResult = mobileDao.updateMobileMenu(mobileVo);
				if(menuUpdateResult == 0) {
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					return resultMap;
				}
				//컨텐츠가 없는경우
				if(StringUtils.isEmpty(mobileVo.getMobileResourceVoList()) || mobileVo.getMobileResourceVoList().size() == 0) {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					return resultMap;
				//컨텐츠가 있는경우
				}else {

					ArrayList<MobileResourceVo> beforeList = mobileDao.selectMobileMenuResourceList(mobileVo);
					HashMap<String,MobileResourceVo> beforeMap = new HashMap<String,MobileResourceVo>();

					//삭제 리스트
					ArrayList<MobileResourceVo> deleteList = new ArrayList<MobileResourceVo>();

					for(MobileResourceVo m1 : beforeList) {
						beforeMap.put(String.valueOf(m1.getMobileResourceId()), m1);
						boolean isDeleteRow = true;
						endpoint: for(MobileResourceVo m2 : mobileResourceVoList) {
							if(m1.getMobileResourceId() == m2.getMobileResourceId()) {
								isDeleteRow = false;
								break endpoint;
							}
						}
						if(isDeleteRow) {
							deleteList.add(m1);
						}
					}

					if(deleteList.size() > 0) {
						//삭제 리스트 삭제
						int deleteBeforeListResult = mobileDao.deleteMobileMenuResourceList(deleteList);
						if(deleteBeforeListResult == 0) {
							TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
							resultMap.put("result", Constant.XHR_REQUEST_FAIL);
							resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
							return resultMap;
						}
					}
					//추가 리스트
					ArrayList<MobileResourceVo> addedList = new ArrayList<MobileResourceVo>();
					//변경 리스트
					ArrayList<MobileResourceVo> updatedList = new ArrayList<MobileResourceVo>();
					//변경된 이미지 리스트
					ArrayList<MobileResourceVo> updateImageRemoveList = new ArrayList<MobileResourceVo>();

					//추가된 메뉴 컨텐츠 데이터 셋팅및 섬네일 파일명 생성
					for(MobileResourceVo vo : mobileResourceVoList) {
						//이전 파일 변경
						if(vo.getMobileResourceId() != 0) {
							MultipartFile file = vo.getFile();
							//이미지 변경 함
							if(!file.isEmpty()) {
								//파일 생성 시작
								File folderDir = new File(uploadRealPath + CODE);
								//경로가 없다면 경로 생성( 권한 필요 )
								if(!folderDir.exists()) {
									folderDir.mkdirs();
								}
								String mobileResourceName = UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
								String thumbPath = uploadRealPath + CODE + THUMBNAIL_PREFIX + mobileResourceName;
								vo.setMobileMenuId(mobileVo.getMobileMenuId());
								vo.setMobileResourceName(mobileResourceName);
								vo.setMobileResourceFileSize(file.getSize()/1024+" Kb");
								vo.setMobileResourceFileType(file.getContentType());
								vo.setMobileResourceUrl(resourcePath + CODE + mobileResourceName);
								vo.setMobileResourceNameOrigin(file.getOriginalFilename());
								vo.setMobileResourceThumbUrl(resourcePath + CODE + THUMBNAIL_PREFIX + mobileResourceName);
								vo.setCompanyId(accountVo.getCompanyId());
								byte[] bytes = file.getBytes();
								Path path = Paths.get(uploadRealPath+ CODE + mobileResourceName);
								Files.write(path, bytes);
								//썸네일 생성
								Thumbnails.of(path.toString()).scale(0.5).toFile(thumbPath);
								//파일 생성 끝

								updatedList.add(vo);
								MobileResourceVo before = beforeMap.get(String.valueOf(vo.getMobileResourceId()));
								updateImageRemoveList.add(before);

							//변경된 이미지 없음
							}else {
								MobileResourceVo before = beforeMap.get(String.valueOf(vo.getMobileResourceId()));
								vo.setMobileMenuId(mobileVo.getMobileMenuId());
								vo.setMobileResourceId(before.getMobileResourceId());
								vo.setMobileResourceName(before.getMobileResourceName());
								vo.setMobileResourceFileSize(before.getMobileResourceFileSize());
								vo.setMobileResourceFileType(before.getMobileResourceFileType());
								vo.setMobileResourceUrl(before.getMobileResourceUrl());
								vo.setMobileResourceNameOrigin(before.getMobileResourceNameOrigin());
								vo.setMobileResourceThumbUrl(before.getMobileResourceThumbUrl());
								vo.setCompanyId(accountVo.getCompanyId());
								updatedList.add(vo);
							}

						//신규 등록
						}else {
							MultipartFile file = vo.getFile();
							//이미지 변경 함
							if(!file.isEmpty()) {
								//파일 생성 시작
								File folderDir = new File(uploadRealPath + CODE);
								//경로가 없다면 경로 생성( 권한 필요 )
								if(!folderDir.exists()) {
									folderDir.mkdirs();
								}
								String mobileResourceName = UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
								String thumbPath = uploadRealPath + CODE + THUMBNAIL_PREFIX + mobileResourceName;
								vo.setMobileMenuId(mobileVo.getMobileMenuId());
								vo.setMobileResourceName(mobileResourceName);
								vo.setMobileResourceFileSize(file.getSize()/1024+" Kb");
								vo.setMobileResourceFileType(file.getContentType());
								vo.setMobileResourceUrl(resourcePath + CODE + mobileResourceName);
								vo.setMobileResourceNameOrigin(file.getOriginalFilename());
								vo.setMobileResourceThumbUrl(resourcePath + CODE + THUMBNAIL_PREFIX + mobileResourceName);
								vo.setCompanyId(accountVo.getCompanyId());
								byte[] bytes = file.getBytes();
								Path path = Paths.get(uploadRealPath+ CODE + mobileResourceName);
								Files.write(path, bytes);
								//썸네일 생성
								Thumbnails.of(path.toString()).scale(0.5).toFile(thumbPath);
								//파일 생성 끝
								addedList.add(vo);
							//변경된 이미지 없음 (이미지 필수 오류)
							}else {
								TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
								resultMap.put("result", Constant.XHR_REQUEST_FAIL);
								resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
								return resultMap;
							}
						}
					}

					//추가 리스트 인서트
					if(addedList.size() > 0) {
						int addResult = mobileDao.insertMobileMenuResourceList(addedList);
						if(addResult == 0) {
							TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
							resultMap.put("result", Constant.XHR_REQUEST_FAIL);
							resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
							return resultMap;
						}
					}

					//변경 리스트 업데이트
					if(updatedList.size() > 0) {
						int updateResult = mobileDao.updateMobileMenuResourceList(updatedList);
						if(updateResult == 0) {
							TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
							resultMap.put("result", Constant.XHR_REQUEST_FAIL);
							resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
							return resultMap;
						}
					}

					//삭제 파일 삭제
					if(deleteList.size() > 0) {
						for(MobileResourceVo m : deleteList) {

							File f1 = new File(uploadRealPath + CODE + m.getMobileResourceName());
							File f2 = new File(uploadRealPath + CODE + THUMBNAIL_PREFIX +  m.getMobileResourceName());
							if(f1.exists()) {
								f1.delete();
							}
							if(f2.exists()) {
								f2.delete();
							}
						}

					}

					//변경 전 파일 삭제
					if(updateImageRemoveList.size() > 0) {
						for(MobileResourceVo m : updateImageRemoveList) {
							File f1 = new File(uploadRealPath + CODE + m.getMobileResourceName());
							File f2 = new File(uploadRealPath + CODE + THUMBNAIL_PREFIX +  m.getMobileResourceName());
							if(f1.exists()) {
								f1.delete();
							}
							if(f2.exists()) {
								f2.delete();
							}
						}

					}

					resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
					resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
					return resultMap;
				}
			}
		}catch (Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			e.printStackTrace();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 메뉴 데이터 가져오기 시스템 관리자
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	public HashMap<String, Object> getMobileMenuTms(HttpServletRequest req, int mobileMenuId, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		MobileVo mobileVo = mobileDao.selectMobileMenu(new MobileVo().setMobileMenuId(mobileMenuId).setCompanyId(session.getCompanyId()));
		resultMap.put("mobileVo", mobileVo);
		resultMap.put("mobileResourceVoList", mobileDao.selectMobileMenuResourceList(mobileVo));
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 메뉴 데이터 가져오기 가맹점 관리자
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	public HashMap<String, Object> getMobileMenuCms(HttpServletRequest req, int mobileMenuId, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		MobileVo mobileVo = mobileDao.selectMobileMenu(new MobileVo().setMobileMenuId(mobileMenuId).setCompanyId(session.getCompanyId()));
		resultMap.put("mobileVo", mobileVo);
		resultMap.put("mobileResourceVoList", mobileDao.selectMobileMenuResourceList(mobileVo));
		return resultMap;
	}
}
