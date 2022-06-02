package com.alan.cms.resource.service;

import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.io.FilenameUtils;
import org.imgscalr.Scalr;
import org.jcodec.api.FrameGrab;
import org.jcodec.common.DemuxerTrack;
import org.jcodec.common.NIOUtils;
import org.jcodec.common.SeekableByteChannel;
import org.jcodec.common.model.Picture;
import org.jcodec.containers.mp4.demuxer.MP4Demuxer;
import org.jcodec.scale.AWTUtil;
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
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.code.dao.CodeDao;
import com.alan.cms.code.vo.ResourceTypeVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.resource.dao.ResourceDao;
import com.alan.cms.resource.vo.ResourceVo;
import com.alan.cms.theme.dao.ThemeDao;
import com.alan.cms.theme.vo.ThemeVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.spring.exception.MyBusinessException;
import com.alan.util.QuerystringPageing;
import com.alan.util.StringTool;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import net.coobird.thumbnailator.Thumbnails;

@Service
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"})
public class ResourceServiceImpl implements ResourceService {

	@Autowired
	ResourceDao resourceDao;

	@Autowired
	CodeDao codeDao;

	@Autowired
	CompanyDao companyDao;

	@Autowired
	private Environment env;

	@Autowired
	MessageSource messageSource;

	@Autowired
	ThemeDao themeDao;

	//섬네일 파일 생성시 접두어
	private final String THUMBNAIL_PREFIX = "THUMB_";


	/**
	 * @author 김태경
	 * @desc 리소스 리스트 페이징
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> getResourceListTms(HttpServletRequest req, ResourceVo resourceVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";
		int companyId = 0;
		int resourceTypeId = 0;
		String resourceLangType = "";

		if(resourceVo.getCurrPage() != 0) {
			currPage = resourceVo.getCurrPage();
		}
		if(resourceVo.getPageRow() != 0) {
			pageRow = resourceVo.getPageRow();
		}

		if(!StringUtils.isEmpty(resourceVo.getStartDate())) {
			startDate = resourceVo.getStartDate();
		}
		if(!StringUtils.isEmpty(resourceVo.getEndDate())) {
			endDate = resourceVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			resourceVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		if(!StringUtils.isEmpty(resourceVo.getUseYn())) {
			useYn = resourceVo.getUseYn();
		}

		if(!StringUtils.isEmpty(resourceVo.getSearchText())) {
			searchText = resourceVo.getSearchText();
		}

		if(!StringUtils.isEmpty(resourceVo.getCompanyId() != 0)) {
			companyId = resourceVo.getCompanyId();
		}

		if(!StringUtils.isEmpty(resourceVo.getResourceLangType())) {
			resourceLangType = resourceVo.getResourceLangType();
		}

		if(!StringUtils.isEmpty(resourceVo.getResourceTypeId())) {
			resourceTypeId = resourceVo.getResourceTypeId();
		}

		int total = resourceDao.selectResourceListCount(resourceVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		resourceVo.setStart((int)paging.getLimit().get("start"));
		resourceVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		//검색폼
		resultMap.put("startDate", startDate);
		resultMap.put("endDate",endDate);
		resultMap.put("useYn",useYn);
		resultMap.put("searchText", searchText);

		resultMap.put("companyId", companyId);
		resultMap.put("resourceTypeId", resourceTypeId);
		resultMap.put("resourceLangType", resourceLangType);
		//리소스 타입 리스트와 가맹점 리스트는 사용중인 것만
		resultMap.put("resourceTypeIdList", codeDao.selectResourceTypeList((ResourceTypeVo)new ResourceTypeVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));

		if(total == 0) {
			resultMap.put("resourceList", null);
		}else {
			resultMap.put("resourceList", resourceDao.selectResourceList((ResourceVo)resourceVo.setLang(locale.toString())));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 리소스 리스트 페이징
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> getResourceListCms(HttpServletRequest req, ResourceVo resourceVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub

		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");

		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";
		int resourceTypeId = 0;
		String resourceLangType = "";


		if(resourceVo.getCurrPage() != 0) {
			currPage = resourceVo.getCurrPage();
		}
		if(resourceVo.getPageRow() != 0) {
			pageRow = resourceVo.getPageRow();
		}

		if(!StringUtils.isEmpty(resourceVo.getStartDate())) {
			startDate = resourceVo.getStartDate();
		}
		if(!StringUtils.isEmpty(resourceVo.getEndDate())) {
			endDate = resourceVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			resourceVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		if(!StringUtils.isEmpty(resourceVo.getUseYn())) {
			useYn = resourceVo.getUseYn();
		}

		if(!StringUtils.isEmpty(resourceVo.getSearchText())) {
			searchText = resourceVo.getSearchText();
		}

		if(!StringUtils.isEmpty(resourceVo.getResourceLangType())) {
			resourceLangType = resourceVo.getResourceLangType();
		}

		if(!StringUtils.isEmpty(resourceVo.getResourceTypeId())) {
			resourceTypeId = resourceVo.getResourceTypeId();
		}

		//CMS 회원 의 해당사 회사 아이디로 고정
		resourceVo.setCompanyId(accountVo.getCompanyId());

		int total = resourceDao.selectResourceListCount(resourceVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		resourceVo.setStart((int)paging.getLimit().get("start"));
		resourceVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		//검색폼
		resultMap.put("startDate", startDate);
		resultMap.put("endDate",endDate);
		resultMap.put("useYn",useYn);
		resultMap.put("searchText", searchText);
		resultMap.put("resourceTypeId", resourceTypeId);
		resultMap.put("resourceLangType", resourceLangType);

		resultMap.put("resourceTypeIdList", codeDao.selectResourceTypeList((ResourceTypeVo)new ResourceTypeVo().setLang(locale.toString()).setUseYn("Y")));
		if(total == 0) {
			resultMap.put("resourceList", null);
		}else {
			resultMap.put("resourceList", resourceDao.selectResourceList((ResourceVo)resourceVo.setLang(locale.toString())));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 1건의 리소스 정보와 리소스 타입 리스트를 hashMap 으로 가져온다
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> getResourceTms(HttpServletRequest req,ResourceVo resourceVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ResourceVo target = resourceDao.selectResource((ResourceVo)resourceVo.setLang(locale.toString()));
		if(StringUtils.isEmpty(target)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("resource", resourceDao.selectResource((ResourceVo)resourceVo.setLang(locale.toString())));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> getResourceCms(HttpServletRequest req,ResourceVo resourceVo, Locale locale) throws Exception {
		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ResourceVo target = resourceDao.selectResource((ResourceVo)resourceVo.setLang(locale.toString()));
		if(StringUtils.isEmpty(target) || target.getCompanyId() != session.getCompanyId()) {
			throw new MyBusinessException("",Constant.ERROR_404);
		}
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("resource", resourceDao.selectResource((ResourceVo)resourceVo.setLang(locale.toString())));
		return resultMap;
	}


	/**
	 * @author 김태경
	 * @desc 관리자 권한에 따라 리소스 수정 페이지로 이동
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> getModifyResourceInfoTms(HttpServletRequest req, ResourceVo resourceVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("resource", resourceDao.selectResource((ResourceVo)resourceVo.setLang(locale.toString())));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 관리자 권한에 따라 리소스 수정 페이지로 이동
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> getModifyResourceInfoCms(HttpServletRequest req, ResourceVo resourceVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		ResourceVo target = resourceDao.selectResource((ResourceVo)resourceVo.setLang(locale.toString()));
		if(StringUtils.isEmpty(target) || (session.getCompanyId() != target.getCompanyId())) {
			throw new MyBusinessException("",Constant.ERROR_404);
		}
		resultMap.put("result",Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("resource", target);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 멀티파일을 저장하고 썸네일을 생성하고 파일
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addResourceTms(MultipartHttpServletRequest mRequest, HttpServletRequest request,
			MultipartFile[] files, Locale locale) throws Exception{

		HashMap<String,Object> resultMap = new HashMap<String,Object>();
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

			ArrayList<ResourceVo> resourceVoList = new ArrayList<ResourceVo>();
			String formJsonData = mRequest.getParameter("formData");
			Gson gson = new Gson();
			//여기서 오류
			HashMap<String,ResourceVo> resourceVoMap = gson.fromJson(formJsonData, new TypeToken<HashMap<String,ResourceVo>>(){}.getType());
			Calendar cal = Calendar.getInstance();
			File dir = new File(uploadRealPath);
			//경로가 없다면 경로 생성( 권한 필요 )
			if(!dir.exists()) {
				dir.mkdirs();
			}

			for (MultipartFile file : files) {
				if (file.isEmpty()) {
					continue;
				}
				ResourceVo resourceVo = resourceVoMap.get(file.getOriginalFilename());
				resourceVo.setResourceFileSize(file.getSize()/1024+" Kb");
				resourceVo.setResourceFileType(file.getContentType());
				resourceVo.setUseYn("Y");

				String code = resourceVo.getTypeCode() + "/";

				File folderDir = new File(uploadRealPath + code);
				//경로가 없다면 경로 생성( 권한 필요 )
				if(!folderDir.exists()) {
					folderDir.mkdirs();
				}
				//랜덤 파일명 생성 타입코드_랜덤이이름.확장자
				String resourceName = resourceVo.getTypeCode() + "_" +  UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
				resourceVo.setResourceName(resourceName);
				byte[] bytes = file.getBytes();
				Path path = Paths.get(uploadRealPath+ code + resourceName);
				Files.write(path, bytes);
				resourceVo.setResourceUrl(resourcePath + code + resourceName);
				int width = Integer.parseInt(env.getProperty("thumb.file.width"));
				int height = Integer.parseInt(env.getProperty("thumb.file.height"));
				String resourceThumbUrl = "";
				if(file.getContentType().startsWith("image")) {
					try {
						resourceThumbUrl = resourcePath + code  + this.makeThumbnailByImage(width, height, path.toString(), resourceName, FilenameUtils.getExtension(file.getOriginalFilename()), uploadRealPath + code);
					}catch (Exception e) {

						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
						return resultMap;
					}
				}else if(file.getContentType().startsWith("video")) {

					try {
						resourceThumbUrl = resourcePath + code  + this.makeThumbnailByVideo(width, height, path.toString(), resourceName, env.getProperty("thumb.file.extension"), uploadRealPath + code);
					}catch (Exception e) {
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
						return resultMap;
					}
				}else {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
					return resultMap;
				}
				resourceVo.setResourceThumbUrl(resourceThumbUrl);
				resourceVoList.add(resourceVo);
			}
			int result = resourceDao.insertResourceList(resourceVoList);
			if(result > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
				return resultMap;
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
				return resultMap;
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
	 * @desc 멀티파일을 저장하고 썸네일을 생성하고 파일
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addResourceCms(MultipartHttpServletRequest mRequest, HttpServletRequest request,
			MultipartFile[] files, Locale locale) throws Exception{

		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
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

			ArrayList<ResourceVo> resourceVoList = new ArrayList<ResourceVo>();
			String formJsonData = mRequest.getParameter("formData");
			Gson gson = new Gson();
			HashMap<String,ResourceVo> resourceVoMap = gson.fromJson(formJsonData, new TypeToken<HashMap<String,ResourceVo>>(){}.getType());
			Calendar cal = Calendar.getInstance();
			File dir = new File(uploadRealPath);
			//경로가 없다면 경로 생성( 권한 필요 )
			if(!dir.exists()) {
				dir.mkdirs();
			}

			for (MultipartFile file : files) {
				if (file.isEmpty()) {
					continue;
				}
				ResourceVo resourceVo = resourceVoMap.get(file.getOriginalFilename());
				resourceVo.setResourceFileSize(file.getSize()/1024+" Kb");
				resourceVo.setResourceFileType(file.getContentType());
				resourceVo.setUseYn("Y");

				//가맹점 회원일경우
				resourceVo.setCompanyId(accountVo.getCompanyId());

				String code = resourceVo.getTypeCode() + "/";

				File folderDir = new File(uploadRealPath + code);
				//경로가 없다면 경로 생성( 권한 필요 )
				if(!folderDir.exists()) {
					folderDir.mkdirs();
				}
				//랜덤 파일명 생성 타입코드_랜덤이이름.확장자
				String resourceName = resourceVo.getTypeCode() + "_" +  UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
				resourceVo.setResourceName(resourceName);
				byte[] bytes = file.getBytes();
				Path path = Paths.get(uploadRealPath+ code + resourceName);
				Files.write(path, bytes);
				resourceVo.setResourceUrl(resourcePath + code + resourceName);
				int width = Integer.parseInt(env.getProperty("thumb.file.width"));
				int height = Integer.parseInt(env.getProperty("thumb.file.height"));
				String resourceThumbUrl = "";

				if(file.getContentType().startsWith("image")) {
					try {
						resourceThumbUrl = resourcePath + code  + this.makeThumbnailByImage(width, height, path.toString(), resourceName, FilenameUtils.getExtension(file.getOriginalFilename()), uploadRealPath + code);
					} catch (Exception e) {
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
						return resultMap;
					}
				}else if(file.getContentType().startsWith("video")) {
					try {
						resourceThumbUrl = resourcePath + code  + this.makeThumbnailByVideo(width, height, path.toString(), resourceName, env.getProperty("thumb.file.extension"), uploadRealPath + code);
					} catch (Exception e) {
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
						return resultMap;
					}
				}else {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
					return resultMap;
				}
				resourceVo.setResourceThumbUrl(resourceThumbUrl);
				resourceVoList.add(resourceVo);
			}
			int result = resourceDao.insertResourceList(resourceVoList);
			if(result > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
				return resultMap;
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
				return resultMap;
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
	 * @param width 저장할 썸네일 이미지 넓이
	 * @param height 저장할 썸네일 높이
	 * @param filePath 원본 파일 경로
	 * @param fileName 원본 파일명(확장자 붙어있음)
	 * @param fileExt 원본 파일 확장자
	 * @param uploadPath 썸네일 파일을 저장할 경로
	 * @return
	 * @throws Exception
	 * @desc 이미지 파일을 읽어서 썸네일 이미지를 생성 저장하고 생성된 썸네일 이미지 경로를 리턴한다.
	 */
//	private String makeThumbnailByImage(int width, int height, String filePath, String fileName, String fileExt, String uploadPath) throws Exception {
//		BufferedImage srcImg = ImageIO.read(new File(filePath));
//		//원본 사이즈
//		int originWidth = srcImg.getWidth();
//		int originHeight = srcImg.getHeight();
//		//새로 생성될 사이즈
//		int newWidth = originWidth;
//		int newHeight = (originWidth * height) / width;
//		if(newHeight > originHeight){
//			newWidth = (originHeight * width) / height;
//			newHeight = originHeight;
//		}
//
//		// 늘어날 길이를 계산하여 패딩합니다.
//	    int padding = 0;
//	    if(originWidth > originHeight) {
//	    	padding = (int)(Math.abs((height * originWidth / (double)width) - originWidth) / 2d);
//	    } else {
//	    	padding = (int)(Math.abs((width * originHeight / (double)height) - originWidth) / 2d);
//	    }
//
//	    srcImg = Scalr.pad(srcImg, padding, Color.WHITE, Scalr.OP_ANTIALIAS);
//
//	    originWidth = srcImg.getWidth();
//	    originHeight = srcImg.getHeight();
//
//		BufferedImage cropImg = Scalr.crop(srcImg, (originWidth-newWidth)/2, (originHeight-newHeight)/2, newWidth, newHeight);
//		BufferedImage destImg = Scalr.resize(cropImg, width, height);
//
//		String thumbName = uploadPath + THUMBNAIL_PREFIX + fileName;
//		File thumbFile = new File(thumbName);
//		//이미 파일이 존재할경우에는 저장하지 않는다.
//		if (!thumbFile.exists()) {
//			thumbFile.createNewFile();
//		}
//		ImageIO.write(destImg, fileExt.toUpperCase(), thumbFile);
//
//		srcImg.flush();
//		cropImg.flush();
//		destImg.flush();
//		//저장 파일 경로 리턴
//		return THUMBNAIL_PREFIX + fileName;
//	}

//	private String makeThumbnailByImage(int width, int height, String filePath, String fileName, String fileExt, String uploadPath) throws Exception {
//	    // 원본 이미지 입니다.
//	    BufferedImage srcImg = ImageIO.read(new File(filePath));
//
//	    // 썸네일 크기 입니다.
//	    int dw = width, dh = height;
//
//	    // 원본이미지 크기 입니다.
//	    int ow = srcImg.getWidth();
//	    int oh = srcImg.getHeight();
//
//	    // 늘어날 길이를 계산하여 패딩합니다.
//	    int pd = 0;
//	    if(ow > oh) {
//	 	pd = (int)(Math.abs((dh * ow / (double)dw) - oh) / 2d);
//	    } else {
//		pd = (int)(Math.abs((dw * oh / (double)dh) - ow) / 2d);
//	    }
//	    srcImg = Scalr.pad(srcImg, pd, Color.WHITE, Scalr.OP_ANTIALIAS);
//
//	    // 이미지 크기가 변경되었으므로 다시 구합니다.
//	    ow = srcImg.getWidth();
//	    oh = srcImg.getHeight();
//
//	    // 썸네일 비율로 크롭할 크기를 구합니다.
//	    int nw = ow;
//	    int nh = (ow * dh) / dw;
//	    if(nh > oh) {
//		nw = (oh * dw) / dh;
//		nh = oh;
//	    }
//
//	    // 늘려진 이미지의 중앙을 썸네일 비율로 크롭 합니다.
//	    BufferedImage cropImg = Scalr.crop(srcImg, (ow-nw)/2, (oh-nh)/2, nw, nh);
//
//	    // 리사이즈(썸네일 생성)
//	    BufferedImage destImg = Scalr.resize(cropImg, dw, dh);
//
//
//		String thumbName = uploadPath + THUMBNAIL_PREFIX + fileName;
//		File thumbFile = new File(thumbName);
//		//이미 파일이 존재할경우에는 저장하지 않는다.
//		if (!thumbFile.exists()) {
//			thumbFile.createNewFile();
//		}
//		ImageIO.write(destImg, fileExt.toUpperCase(), thumbFile);
//
//		srcImg.flush();
//		cropImg.flush();
//		destImg.flush();
//		//저장 파일 경로 리턴
//		return THUMBNAIL_PREFIX + fileName;
//	}
//
	private String makeThumbnailByImage(int width, int height, String filePath, String fileName, String fileExt, String uploadPath) throws Exception {
		Thumbnails.of(filePath).scale(0.5).toFile(uploadPath + THUMBNAIL_PREFIX + fileName);
		return THUMBNAIL_PREFIX + fileName;
	}
	/**
	 * @author 김태경
	 * @param width 저장할 썸네일 이미지 넓이
	 * @param height 저장할 썸네일 높이
	 * @param filePath 원본 파일 경로
	 * @param fileName 원본 파일명(확장자 제거된 파일명)
	 * @param fileExt 생성할 썸네일 확장자
	 * @param uploadPath 썸네일 파일을 저장할 경로
	 * @return
	 * @throws Exception
	 * @desc 동영상 파일로부터 썸네일 이미지를 생성 저장하고 생성된 썸네일 이미지 경로를 리턴한다.
	 */
	private String makeThumbnailByVideo(int width, int height, String filePath, String fileName, String fileExt, String uploadPath ) throws Exception{
		File video = new File(filePath);
		double frameNumber = 0d;
		SeekableByteChannel bc = NIOUtils.readableFileChannel(video);
		MP4Demuxer dm = new MP4Demuxer(bc);
		DemuxerTrack vt = dm.getVideoTrack();
		frameNumber = vt.getMeta().getTotalDuration() / 5.0;
		Picture frame = FrameGrab.getNativeFrame(video, 0d);
		BufferedImage img = AWTUtil.toBufferedImage(frame);
		BufferedImage destImg = Scalr.resize(img, width, height);

		int pos = fileName .lastIndexOf(".");
		String _fileName = fileName.substring(0, pos);

		String thumbName = uploadPath + THUMBNAIL_PREFIX + _fileName;
		thumbName = thumbName + "." + fileExt;
		File thumbFile = new File(thumbName);
		//이미 파일이 존재할경우에는 저장하지 않는다.
		if (!thumbFile.exists()) {
			thumbFile.createNewFile();
		}
		ImageIO.write(destImg, fileExt.toUpperCase(), thumbFile);
		//저장 파일 경로 리턴
		img.flush();
		destImg.flush();
		return THUMBNAIL_PREFIX + _fileName + "." + fileExt;
	}

	/**
	 * @author 김태경
	 * @desc 리소스 타입 리스트를 가져온다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> getResourceInfoTms(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("resourceTypeList", codeDao.selectResourceTypeList((ResourceTypeVo)new ResourceTypeVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 리소스 타입 리스트를 가져온다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> getResourceInfoCms(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("resourceTypeList", codeDao.selectResourceTypeList((ResourceTypeVo)new ResourceTypeVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 리소스를 변경 한다. 파일을 저장 하고 섬네일을 생성해서 저장하고 이전 에 저장했던 파일을 삭제후 새로 저장한 파일정보를 디비에 업데이트 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateResourceTms(MultipartHttpServletRequest mRequest, HttpServletRequest request, MultipartFile[] files, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		//로컬 파일 저장 경로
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

			ResourceVo resourceVo = new ResourceVo();

			//텍스트 데이터만 변경시
			resourceVo.setCompanyId(Integer.parseInt(mRequest.getParameter("companyId")));
			resourceVo.setResourceId(Integer.parseInt(mRequest.getParameter("resourceId")));
			resourceVo.setResourceAlias(mRequest.getParameter("resourceAlias"));
			//resourceVo.setResourceTypeId(Integer.parseInt(mRequest.getParameter("resourceTypeId")));
			resourceVo.setUseYn(mRequest.getParameter("useYn"));
			resourceVo.setResourceLangType(mRequest.getParameter("resourceLangType"));

			MultipartFile file = files[0];

			int updateResult;
			//이전 리소스 정보
			ResourceVo before = resourceDao.selectResource((ResourceVo)resourceVo.setLang(locale.toString()));

			//현재 삭제 대상인 리소스를 사용중인 테마가 있을때는 삭제 불가 처리
			ArrayList<ThemeVo> useResourceList = themeDao.selectThemeResourceListByCompanyId((ThemeVo) new ThemeVo().setCompanyId(before.getCompanyId()).setUseYn("Y"));

			boolean isUsed = false;

			endResourceList : for(ThemeVo vo : useResourceList) {
				if(vo.getThemeResourceList().indexOf(before.getResourceUrl()) > 0) {
					isUsed = true;
					break endResourceList;
				}
			}

			if(isUsed) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("resource.use.file", null, locale));
				return resultMap;
			}

			resourceVo.setTypeCode(before.getTypeCode());
			//파일 변경 X
			if(file.isEmpty()) {
				updateResult = resourceDao.updateResource(resourceVo);
			//파일 변경
			}else {

				String code = resourceVo.getTypeCode() + "/";
				File folderDir = new File(uploadRealPath + code);
				//경로가 없다면 경로 생성( 권한 필요 )
				if(!folderDir.exists()) {
					folderDir.mkdirs();
				}
				String resourceName = resourceVo.getTypeCode() + "_" +  UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(file.getOriginalFilename());

				byte[] bytes = file.getBytes();
				Path path = Paths.get(uploadRealPath+ code + resourceName);
				Files.write(path, bytes);

				int width = Integer.parseInt(env.getProperty("thumb.file.width"));
				int height = Integer.parseInt(env.getProperty("thumb.file.height"));
				String resourceThumbUrl = "";

				if(file.getContentType().startsWith("image")) {
					try {
						resourceThumbUrl = resourcePath + code  + this.makeThumbnailByImage(width, height, path.toString(), resourceName, FilenameUtils.getExtension(file.getOriginalFilename()), uploadRealPath + code);
					} catch (Exception e) {
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
						return resultMap;
					}
				}else if(file.getContentType().startsWith("video")) {
					try {
						resourceThumbUrl = resourcePath + code  + this.makeThumbnailByVideo(width, height, path.toString(), resourceName, env.getProperty("thumb.file.extension"), uploadRealPath + code);
					}catch (Exception e) {
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
						return resultMap;
					}

				}else {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
					return resultMap;
				}

				//파일 변경시 원본 파일 명 기존 파일명 리소스 저장 경로
				resourceVo.setResourceName(resourceName);
				resourceVo.setResourceNameOrigin(file.getOriginalFilename());
				resourceVo.setResourceUrl(resourcePath + code + resourceName);
				resourceVo.setResourceThumbUrl(resourceThumbUrl);
				resourceVo.setResourceFileSize(file.getSize()/1024+" Kb");
				resourceVo.setResourceFileType(file.getContentType());

				//이전 저장 파일명과 타입
				String beforeResourceName = before.getResourceName();
				String resourceFileType = before.getResourceFileType();

				String beforeResourceThumbName = "";

				//이미지 파일
				if(resourceFileType.startsWith("image")) {
					beforeResourceThumbName = beforeResourceName;
				//동영상 파일의 경우는 프로퍼티에 정의된 확장자로 저장하기때문에 프로퍼티 확장자로 삭제 해줘야함
				}else {
					int Idx = before.getResourceName().lastIndexOf(".");
					beforeResourceThumbName = before.getResourceName().substring(0, Idx) + "." + env.getProperty("thumb.file.extension");
				}

				//섬네일 지정 확장자 붙이기
				String beforeTypeCode = before.getTypeCode();
				//이전 파일
				File removeFile = new File(uploadRealPath + beforeTypeCode + "/" + beforeResourceName);
				//이전 썸네일 파일
				File removeFileThumb = new File(uploadRealPath + beforeTypeCode + "/"+THUMBNAIL_PREFIX + beforeResourceThumbName);

				boolean removeFileDeleteResult = false;
				boolean removeFileThumbDeleteResult = false;

				//가비지 컬렉션을 돌려서 혹시 파일에 물고 있는 시스템 변수 메모리 해제
				System.gc();
				System.runFinalization();

				//파일과 썸네일 파일 삭제시
				if(removeFile.exists()) {
					removeFileDeleteResult = removeFile.delete();
				}
				if(removeFileThumb.exists()) {
					removeFileThumbDeleteResult = removeFileThumb.delete();
				}

				//리소스 정보 업데이트
				if(removeFileDeleteResult && removeFileThumbDeleteResult) {
					updateResult = resourceDao.updateResource(resourceVo);
				}else {
					updateResult = -1;
				}
			}

			if(updateResult > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
				return resultMap;
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
				return resultMap;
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
	 * @desc 리소스를 변경 한다. 파일을 저장 하고 섬네일을 생성해서 저장하고 이전 에 저장했던 파일을 삭제후 새로 저장한 파일정보를 디비에 업데이트 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> updateResourceCms(MultipartHttpServletRequest mRequest, HttpServletRequest request, MultipartFile[] files, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		//로컬 파일 저장 경로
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

			ResourceVo resourceVo = new ResourceVo();

			//텍스트 데이터만 변경시
			resourceVo.setCompanyId(accountVo.getCompanyId());
			resourceVo.setResourceId(Integer.parseInt(mRequest.getParameter("resourceId")));
			resourceVo.setResourceAlias(mRequest.getParameter("resourceAlias"));
			//resourceVo.setResourceTypeId(Integer.parseInt(mRequest.getParameter("resourceTypeId")));
			resourceVo.setUseYn(mRequest.getParameter("useYn"));
			resourceVo.setResourceLangType(mRequest.getParameter("resourceLangType"));

			MultipartFile file = files[0];

			int updateResult;
			//이전 리소스 정보
			ResourceVo before = resourceDao.selectResource((ResourceVo)resourceVo.setLang(locale.toString()));
			//현재 삭제 대상인 리소스를 사용중인 테마가 있을때는 삭제 불가 처리
			ArrayList<ThemeVo> useResourceList = themeDao.selectThemeResourceListByCompanyId((ThemeVo) new ThemeVo().setCompanyId(before.getCompanyId()).setUseYn("Y"));

			boolean isUsed = false;

			endResourceList : for(ThemeVo vo : useResourceList) {
				if(vo.getThemeResourceList().indexOf(before.getResourceUrl()) > 0) {
					isUsed = true;
					break endResourceList;
				}
			}

			if(isUsed) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("resource.use.file", null, locale));
				return resultMap;
			}

			resourceVo.setTypeCode(before.getTypeCode());
			//파일 변경 X
			if(file.isEmpty()) {
				updateResult = resourceDao.updateResource(resourceVo);
			//파일 변경
			}else {

				String code = resourceVo.getTypeCode() + "/";
				File folderDir = new File(uploadRealPath + code);
				//경로가 없다면 경로 생성( 권한 필요 )
				if(!folderDir.exists()) {
					folderDir.mkdirs();
				}
				String resourceName = resourceVo.getTypeCode() + "_" +  UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(file.getOriginalFilename());

				byte[] bytes = file.getBytes();
				Path path = Paths.get(uploadRealPath+ code + resourceName);
				Files.write(path, bytes);

				int width = Integer.parseInt(env.getProperty("thumb.file.width"));
				int height = Integer.parseInt(env.getProperty("thumb.file.height"));
				String resourceThumbUrl = "";

				if(file.getContentType().startsWith("image")) {
					try {
						resourceThumbUrl = resourcePath + code  + this.makeThumbnailByImage(width, height, path.toString(), resourceName, FilenameUtils.getExtension(file.getOriginalFilename()), uploadRealPath + code);
					} catch (Exception e) {
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
						return resultMap;
					}
				}else if(file.getContentType().startsWith("video")) {
					try {
						resourceThumbUrl = resourcePath + code  + this.makeThumbnailByVideo(width, height, path.toString(), resourceName, env.getProperty("thumb.file.extension"), uploadRealPath + code);
					}catch (Exception e) {
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
						return resultMap;
					}
				}else {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
					return resultMap;
				}

				//파일 변경시 원본 파일 명 기존 파일명 리소스 저장 경로
				resourceVo.setResourceName(resourceName);
				resourceVo.setResourceNameOrigin(file.getOriginalFilename());
				resourceVo.setResourceUrl(resourcePath + code + resourceName);
				resourceVo.setResourceThumbUrl(resourceThumbUrl);
				resourceVo.setResourceFileSize(file.getSize()/1024+" Kb");
				resourceVo.setResourceFileType(file.getContentType());

				//이전 저장 파일명과 타입
				String beforeResourceName = before.getResourceName();
				String resourceFileType = before.getResourceFileType();

				String beforeResourceThumbName = "";

				//이미지 파일
				if(resourceFileType.startsWith("image")) {
					beforeResourceThumbName = beforeResourceName;
				//동영상 파일의 경우는 프로퍼티에 정의된 확장자로 저장하기때문에 프로퍼티 확장자로 삭제 해줘야함
				}else {
					int Idx = before.getResourceName().lastIndexOf(".");
					beforeResourceThumbName = before.getResourceName().substring(0, Idx) + "." + env.getProperty("thumb.file.extension");
				}

				//섬네일 지정 확장자 붙이기
				String beforeTypeCode = before.getTypeCode();
				//이전 파일
				File removeFile = new File(uploadRealPath + beforeTypeCode + "/" + beforeResourceName);
				//이전 썸네일 파일
				File removeFileThumb = new File(uploadRealPath + beforeTypeCode + "/"+THUMBNAIL_PREFIX + beforeResourceThumbName);

				boolean removeFileDeleteResult = false;
				boolean removeFileThumbDeleteResult = false;

				//가비지 컬렉션을 돌려서 혹시 파일에 물고 있는 시스템 변수 메모리 해제
				System.gc();
				System.runFinalization();

				//파일과 썸네일 파일 삭제시
				if(removeFile.exists()) {
					removeFileDeleteResult = removeFile.delete();
				}
				if(removeFileThumb.exists()) {
					removeFileThumbDeleteResult = removeFileThumb.delete();
				}

				//리소스 정보 업데이트
				if(removeFileDeleteResult && removeFileThumbDeleteResult) {
					updateResult = resourceDao.updateResource(resourceVo);
				}else {
					updateResult = -1;
				}
			}

			if(updateResult > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
				return resultMap;
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
				return resultMap;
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
	 * @desc 리소스 타입을 받아서 해당되는 리소스 리스트를 반환한다. (TMS)
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getResourceByTypeCodeTms(HttpServletRequest req, ResourceVo resourceVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
//		HashMap<String,Object> resultMap = new HashMap<String,Object>();
//
//		ResourceVo resourceType = resourceDao.selectResourceTypeByTypeCode((ResourceVo)resourceVo.setLang(locale.toString()).setUseYn("Y"));
//		if(StringUtils.isEmpty(resourceType)) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", messageSource.getMessage("resource.no.supported", null, locale));
//			return resultMap;
//		}
//
//		ArrayList<ResourceVo> resourceList = resourceDao.selectResourceByTypeCodeId(resourceVo.setResourceTypeId(resourceType.getResourceTypeId()));
//		if(resourceList.isEmpty()) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", messageSource.getMessage("resource.no.file", null, locale));
//			return resultMap;
//		}
//		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
//		resultMap.put("data", resourceList);
//		return resultMap;

		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ArrayList<ResourceVo> resourceList = resourceDao.selectResourceByTypeCode(resourceVo);
		if(resourceList.isEmpty()) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("resource.no.file", null, locale));
			return resultMap;
		}
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("data", resourceList);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 리소스 타입을 받아서 해당되는 리소스 리스트를 반환한다. (CMS)
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getResourceByTypeCodeCms(HttpServletRequest req, ResourceVo resourceVo, Locale locale) throws Exception {
//		// TODO Auto-generated method stub
//		AccountVo session = (AccountVo)req.getAttribute("user");
//		HashMap<String,Object> resultMap = new HashMap<String,Object>();
//
//		ResourceVo resourceType = resourceDao.selectResourceTypeByTypeCode((ResourceVo)resourceVo.setLang(locale.toString()).setUseYn("Y"));
//		if(StringUtils.isEmpty(resourceType)) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", messageSource.getMessage("resource.no.supported", null, locale));
//			return resultMap;
//		}
//
//		ArrayList<ResourceVo> resourceList = resourceDao.selectResourceByTypeCodeId(resourceVo.setResourceTypeId(resourceType.getResourceTypeId()).setCompanyId(session.getCompanyId()));
//		if(resourceList.isEmpty()) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", messageSource.getMessage("resource.no.file", null, locale));
//			return resultMap;
//		}
//		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
//		resultMap.put("data", resourceList);
//		return resultMap;
		// TODO Auto-generated method stub
		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		ArrayList<ResourceVo> resourceList = resourceDao.selectResourceByTypeCode(resourceVo.setCompanyId(session.getCompanyId()));
		if(resourceList.isEmpty()) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("resource.no.file", null, locale));
			return resultMap;
		}
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("data", resourceList);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 테마 정보를 검색하여 현재 삭제하고자 하는 파일을 사용하는 테마가 없을경우 파일을 삭제
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> removeResourceTms(HttpServletRequest request, ResourceVo resourceVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//변경 전 리소스 정보
		ResourceVo before = resourceDao.selectResource((ResourceVo)resourceVo.setLang(locale.toString()));

		//현재 삭제 대상인 리소스를 사용중인 테마가 있을때는 삭제 불가 처리
		ArrayList<ThemeVo> useResourceList = themeDao.selectThemeResourceListByCompanyId((ThemeVo) new ThemeVo().setCompanyId(resourceVo.getCompanyId()).setUseYn("Y"));

		boolean isUsed = false;

		endResourceList : for(ThemeVo vo : useResourceList) {
			if(vo.getThemeResourceList().indexOf(resourceVo.getResourceUrl()) > 0) {
				isUsed = true;
				break endResourceList;
			}
		}

		if(isUsed) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("resource.use.file", null, locale));
			return resultMap;
		}

		String uploadRealPath = env.getProperty("file.upload.realPath");
		//이전 저장 파일명과 타입
		String beforeResourceName = before.getResourceName();
		String resourceFileType = before.getResourceFileType();

		String beforeResourceThumbName = "";

		//이미지 파일
		if(resourceFileType.startsWith("image")) {
			beforeResourceThumbName = beforeResourceName;
		//동영상 파일의 경우는 프로퍼티에 정의된 확장자로 저장하기때문에 프로퍼티 확장자로 삭제 해줘야함
		}else {
			int Idx = before.getResourceName().lastIndexOf(".");
			beforeResourceThumbName = before.getResourceName().substring(0, Idx) + "." + env.getProperty("thumb.file.extension");
		}

		//섬네일 지정 확장자 붙이기
		String beforeTypeCode = before.getTypeCode();
		//이전 파일
		File removeFile = new File(uploadRealPath + beforeTypeCode + "/" + beforeResourceName);
		//이전 썸네일 파일
		File removeFileThumb = new File(uploadRealPath + beforeTypeCode + "/"+THUMBNAIL_PREFIX + beforeResourceThumbName);

		boolean removeFileDeleteResult = false;
		boolean removeFileThumbDeleteResult = false;

		//가비지 컬렉션을 돌려서 혹시 파일에 물고 있는 시스템 변수 메모리 해제
		System.gc();
		System.runFinalization();

		//파일 삭제
		if(removeFile.exists()) {
			removeFileDeleteResult = removeFile.delete();
		}

		//섬네일 삭제
		if(removeFileThumb.exists()) {
			removeFileThumbDeleteResult = removeFileThumb.delete();
		}
		if(removeFileDeleteResult && removeFileThumbDeleteResult) {
			int result = resourceDao.deleteResource(resourceVo);
			if(result > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("resource.delete.complete", null, locale));
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
		}
		// TODO Auto-generated method stub
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> removeResourceCms(HttpServletRequest request, ResourceVo resourceVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		//변경 전 리소스 정보
		ResourceVo before = resourceDao.selectResource((ResourceVo)resourceVo.setLang(locale.toString()));
		if(accountVo.getCompanyId() != before.getCompanyId()) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}

		//현재 삭제 대상인 리소스를 사용중인 테마가 있을때는 삭제 불가 처리
		ArrayList<ThemeVo> useResourceList = themeDao.selectThemeResourceListByCompanyId((ThemeVo) new ThemeVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y"));

		boolean isUsed = false;

		endResourceList : for(ThemeVo vo : useResourceList) {
			if(vo.getThemeResourceList().indexOf(resourceVo.getResourceUrl()) > 0) {
				isUsed = true;
				break endResourceList;
			}
		}

		if(isUsed) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("resource.use.file", null, locale));
			return resultMap;
		}


		resourceVo.setCompanyId(accountVo.getCompanyId());

		String uploadRealPath = env.getProperty("file.upload.realPath");
		//이전 저장 파일명과 타입
		String beforeResourceName = before.getResourceName();
		String resourceFileType = before.getResourceFileType();

		String beforeResourceThumbName = "";

		//이미지 파일
		if(resourceFileType.startsWith("image")) {
			beforeResourceThumbName = beforeResourceName;
		//동영상 파일의 경우는 프로퍼티에 정의된 확장자로 저장하기때문에 프로퍼티 확장자로 삭제 해줘야함
		}else {
			int Idx = before.getResourceName().lastIndexOf(".");
			beforeResourceThumbName = before.getResourceName().substring(0, Idx) + "." + env.getProperty("thumb.file.extension");
		}

		//섬네일 지정 확장자 붙이기
		String beforeTypeCode = before.getTypeCode();
		//이전 파일
		File removeFile = new File(uploadRealPath + beforeTypeCode + "/" + beforeResourceName);
		//이전 썸네일 파일
		File removeFileThumb = new File(uploadRealPath + beforeTypeCode + "/"+THUMBNAIL_PREFIX + beforeResourceThumbName);

		boolean removeFileDeleteResult = false;
		boolean removeFileThumbDeleteResult = false;

		//가비지 컬렉션을 돌려서 혹시 파일에 물고 있는 시스템 변수 메모리 해제
		System.gc();
		System.runFinalization();

		//파일 삭제
		if(removeFile.exists()) {
			removeFileDeleteResult = removeFile.delete();
		}

		//섬네일 삭제
		if(removeFileThumb.exists()) {
			removeFileThumbDeleteResult = removeFileThumb.delete();
		}
		if(removeFileDeleteResult && removeFileThumbDeleteResult) {
			int result = resourceDao.deleteResource(resourceVo);
			if(result > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
		}
		// TODO Auto-generated method stub
		return resultMap;
	}

//  섬네일 복구용
//	public void makeThumb() throws Exception {
//		//리소스 파일 썸네일 생성 스크립트//로컬 파일 저장 경로
//		String uploadRealPath = env.getProperty("file.upload.realPath");
//
//		//String[] forders = ["V001","V002","V003","V004","V005","V006","V007","V008","V009","V010"];
//		ArrayList<String> forders = new ArrayList<String>();
//		forders.add("V001");
//		forders.add("V002");
//		forders.add("V003");
//		forders.add("V004");
//		forders.add("V005");
//		forders.add("V006");
//		forders.add("V007");
//		forders.add("V008");
//		forders.add("V009");
//		forders.add("V010");
//
//		for(String folder : forders) {
//			String path = uploadRealPath + folder ;
//
//			System.out.println("path >> " + path);
//
//			File dirFile=new File(path);
//
//			if(dirFile.exists()) {
//				File []fileList=dirFile.listFiles();
//				for(File tempFile : fileList) {
//					if(tempFile.isFile()) {
//						String tempPath=tempFile.getParent();
//						String tempFileName=tempFile.getName();
//						System.out.println("Path="+tempPath);
//						System.out.println("FileName="+tempFileName);
//
//						int width = Integer.parseInt(env.getProperty("thumb.file.width"));
//						int height = Integer.parseInt(env.getProperty("thumb.file.height"));
//						this.makeThumbnailByImage(width, height, path + "/" + tempFileName , tempFileName, FilenameUtils.getExtension(tempFileName), path + "/");
//
//
//						/*** Do something withd tempPath and temp FileName ^^; ***/
//					}
//				}
//			}
//		}
//	}

}

