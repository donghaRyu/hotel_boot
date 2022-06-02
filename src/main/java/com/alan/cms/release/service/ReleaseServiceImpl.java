package com.alan.cms.release.service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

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

import com.alan.cms.code.dao.CodeDao;
import com.alan.cms.code.vo.AppTypeVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.release.dao.ReleaseDao;
import com.alan.cms.release.vo.ReleaseVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.util.QuerystringPageing;
import com.alan.util.StringTool;

@Service
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"})
public class ReleaseServiceImpl implements ReleaseService{

	@Autowired
	ReleaseDao releaseDao;

	@Autowired
	CompanyDao companyDao;

	@Autowired
	private Environment env;

	@Autowired
	CodeDao codeDao;

	@Autowired
	MessageSource messageSource;
	/**
	 * @author 김태경
	 * @desc 배포 리스트 가져오기
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getReleaseList(HttpServletRequest req, ReleaseVo releaseVo, Locale locale) throws Exception {

		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";
		int companyId = 0;
		String appReleaseFileType = "";
		String appReleaseForceFlag = "";
		int appTypeId = 0;


		if(releaseVo.getCurrPage() != 0) {
			currPage = releaseVo.getCurrPage();
		}
		if(releaseVo.getPageRow() != 0) {
			pageRow = releaseVo.getPageRow();
		}

		if(!StringUtils.isEmpty(releaseVo.getStartDate())) {
			startDate = releaseVo.getStartDate();
		}
		if(!StringUtils.isEmpty(releaseVo.getEndDate())) {
			endDate = releaseVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			releaseVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		if(!StringUtils.isEmpty(releaseVo.getUseYn())) {
			useYn = releaseVo.getUseYn();
		}

		if(!StringUtils.isEmpty(releaseVo.getSearchText())) {
			searchText = releaseVo.getSearchText();
		}

		if(!StringUtils.isEmpty(releaseVo.getCompanyId() != 0)) {
			companyId = releaseVo.getCompanyId();
		}

		if(!StringUtils.isEmpty(releaseVo.getAppReleaseFileType())){
			appReleaseFileType = releaseVo.getAppReleaseFileType();
		}

		if(!StringUtils.isEmpty(releaseVo.getAppReleaseForceFlag())) {
			appReleaseForceFlag = releaseVo.getAppReleaseForceFlag();
		}

		if(!StringUtils.isEmpty(releaseVo.getAppTypeId() != 0)) {
			appTypeId = releaseVo.getAppTypeId();
		}

		int total = releaseDao.selectAppReleaseListCount(releaseVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		releaseVo.setStart((int)paging.getLimit().get("start"));
		releaseVo.setEnd((int) paging.getLimit().get("end"));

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
		resultMap.put("appReleaseFileType", appReleaseFileType);
		resultMap.put("appReleaseForceFlag", appReleaseForceFlag);
		resultMap.put("appTypeId", appTypeId);

		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("appTypeList",codeDao.selectAppTypeList((AppTypeVo)new AppTypeVo().setLang(locale.toString()).setUseYn("Y")));


		if(total == 0) {
			resultMap.put("releaseList", null);
		}else {
			resultMap.put("releaseList", releaseDao.selectAppReleaseList(releaseVo));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 배포 등록 수정 페이지 정보를 가져온다.
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getReleaseInfo(HttpServletRequest req, ReleaseVo releaseVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("appTypeList",codeDao.selectAppTypeList((AppTypeVo)new AppTypeVo().setLang(locale.toString()).setUseYn("Y")));
		//수정일 경우
		if(releaseVo.getAppReleaseId() != 0) {
			resultMap.put("release", releaseDao.selectAppReleaseById(releaseVo));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 배포파일을 업로드 한다.
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addRelease(HttpServletRequest req, ReleaseVo releaseVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//로컬 파일 저장 경로
		/*파라미터 체크*/
		if(releaseVo.getCompanyId() == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseFile())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseFileName())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseFileSize())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(releaseVo.getAppTypeId() == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseFileType())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseForceFlag())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getUseYn())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseVersion())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}
		/*파라미터 체크 끝*/

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("file.release.realPath") + releaseVo.getCompanyId() + "/" + releaseVo.getAppTypeId() + "/" + releaseVo.getAppReleaseVersion() + "/";
		releaseVo.setAppReleaseFileRealPath(uploadRealPath + releaseVo.getAppReleaseFileName());
		//중복 체크
		int existsCount = releaseDao.checkExistsAppRelease(releaseVo);

		if(existsCount > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.exists.info", null, locale));
			return resultMap;
		}

		int updateResult = releaseDao.insertAppRelease(releaseVo);

		//디비에 데이터 추가 성공후
		if(updateResult > 0){
			try {
				File baseDir = new File(uploadRealPath);
				//경로가 없다면 경로 생성( 권한 필요 )
				if(!baseDir.exists()) {
					baseDir.mkdirs();
				}

				File dir = new File(uploadRealPath);
				//경로가 없다면 경로 생성( 권한 필요 )
				if(!dir.exists()) {
					dir.mkdirs();
				}
				byte[] bytes = releaseVo.getAppReleaseFile().getBytes();
				Path path = Paths.get(releaseVo.getAppReleaseFileRealPath());
				Files.write(path, bytes);
				//가비지 컬렉션을 돌려서 혹시 파일에 물고 있는 시스템 변수 메모리 해제
				System.gc();
				System.runFinalization();
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.success", null, locale));
				return resultMap;
			}catch (Exception e) {
				//파일 쓰기 오류시 디비 롤백
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				e.printStackTrace();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg",  messageSource.getMessage("releaseWrite.upload.fail", null, locale));
				return resultMap;
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",  messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 배포 파일 정보 또는 배포파일을 수정한다.
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> modifyRelease(HttpServletRequest req, ReleaseVo releaseVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		/*파라미터 체크*/
		if(releaseVo.getAppReleaseId() == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(releaseVo.getCompanyId() == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseFileName())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseFileSize())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(releaseVo.getAppTypeId() == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseForceFlag())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseFileType())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getUseYn())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(releaseVo.getAppReleaseVersion())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.upload.fail", null, locale));
			return resultMap;
		}
		/*파라미터 체크 끝*/

		//변경전 정보
		ReleaseVo before = releaseDao.selectAppReleaseById(releaseVo);

		int existsCount = releaseDao.checkExistsAppRelease(releaseVo);

		if(existsCount > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("releaseWrite.exists.info", null, locale));
			return resultMap;
		}

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("file.release.realPath") + releaseVo.getCompanyId() + "/" + releaseVo.getAppTypeId() + "/" + releaseVo.getAppReleaseVersion() + "/";
		releaseVo.setAppReleaseFileRealPath(uploadRealPath + releaseVo.getAppReleaseFileName());

		//데이터 변경
		int updateResult = releaseDao.updateAppRelease(releaseVo);
		if(updateResult < 1) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}

		//이전 파일 경로
		try {
			//파일이 변경됨 : 기존 파일 삭제 새로운 파일 등록
			//releaseVo.getAppReleaseFile().isEmpty() 전부 true 로 떨어짐.
			if(!StringUtils.isEmpty(releaseVo.getAppReleaseFile().getOriginalFilename())) {
				//가맹점 또는 앱 타입이 변경됨 - 기존 파일 삭제 새로운 파일 생성
				File beforeFile = new File(before.getAppReleaseFileRealPath());
				if(!beforeFile.exists()) {
					// TODO: handle exception
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					return resultMap;
				}

				//파일 삭제
				beforeFile.delete();

				//파일 생성
				File baseDir = new File(uploadRealPath);
				//경로가 없다면 경로 생성( 권한 필요 )
				if(!baseDir.exists()) {
					baseDir.mkdirs();
				}

				File dir = new File(uploadRealPath);
				//경로가 없다면 경로 생성( 권한 필요 )
				if(!dir.exists()) {
					dir.mkdirs();
				}
				byte[] bytes = releaseVo.getAppReleaseFile().getBytes();
				Path path = Paths.get(uploadRealPath + releaseVo.getAppReleaseFileName());
				Files.write(path, bytes);
				//가비지 컬렉션을 돌려서 혹시 파일에 물고 있는 시스템 변수 메모리 해제
				System.gc();
				System.runFinalization();
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
				return resultMap;

			//파일이 변경 되지 않음
			}else {
				//가맹점, 또는 앱타입 또는 버전정보가 다를경우
				if((before.getCompanyId() != releaseVo.getCompanyId())
						|| (before.getAppTypeId()  != releaseVo.getAppTypeId())
						|| !(before.getAppReleaseVersion().equals(releaseVo.getAppReleaseVersion()))) {
					Path source = Paths.get(before.getAppReleaseFileRealPath());
			        Path target = Paths.get(releaseVo.getAppReleaseFileRealPath());

			        // 복사할 대상 폴더가 있는지 체크해서 없으면 생성
			        if (!Files.exists(target.getParent())) {
			            Files.createDirectories(target.getParent());
			        }

			        Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);

			        //파일 삭제
			        File beforeFile = new File(before.getAppReleaseFileRealPath());
			        beforeFile.delete();

			        resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
					resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
					return resultMap;
				//가맹점 또는 앱 타입이 변경되지 않음 : 데이터만 업데이트
				}else {
					resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
					resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
					return resultMap;
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			e.printStackTrace();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeRelease(HttpServletRequest req, ReleaseVo releaseVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		ReleaseVo target = releaseDao.selectAppReleaseById(releaseVo);
		int result = releaseDao.deleteAppRelease(releaseVo);
		//삭제 성공후
		if(result > 0) {
			try {
				File f = new File(target.getAppReleaseFileRealPath());
				boolean deleteResult = false;
				if(f.exists()) {
					deleteResult = f.delete();
				}
				if(!deleteResult) new Exception();
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
				return resultMap;

			} catch (Exception e) {
				// TODO: handle exception
				//파일 쓰기 오류시 디비 롤백
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				e.printStackTrace();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
				return resultMap;
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}
}
