package com.alan.api.display.service;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.FilenameUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

import com.alan.api.common.RestResultVo;
import com.alan.api.display.vo.ApiCompanyVo;
import com.alan.api.display.vo.ApiDisplayTypeVo;
import com.alan.api.display.vo.ApiIotGroupVo;
import com.alan.api.display.vo.ApiIotVo;
import com.alan.api.display.vo.ApiReleaseVo;
import com.alan.api.display.vo.ApiRoomDetailVo;
import com.alan.api.display.vo.ApiRoomVo;
import com.alan.api.display.vo.ApiThemeVo;
import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.code.dao.CodeDao;
import com.alan.cms.code.vo.DisplayTypeVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.display.dao.DisplayDao;
import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.iot.dao.IotDao;
import com.alan.cms.iot.vo.IotGroupVo;
import com.alan.cms.iot.vo.IotVo;
import com.alan.cms.release.dao.ReleaseDao;
import com.alan.cms.release.vo.ReleaseVo;
import com.alan.cms.room.dao.RoomDao;
import com.alan.cms.room.vo.RoomVo;
import com.alan.cms.theme.dao.ThemeDao;
import com.alan.cms.theme.vo.ThemeVo;
import com.alan.spring.aop.annotations.CheckRestRequestHeader;
import com.alan.util.SHA512SecureUtil;

@Service
public class ApiDisplayServiceImpl implements ApiDisplayService {

	@Autowired
	CompanyDao companyDao;

	@Autowired
	CodeDao codeDao;

	@Autowired
	RoomDao roomDao;

	@Autowired
	ThemeDao themeDao;

	@Autowired
	DisplayDao displayDao;

	@Autowired
	IotDao iotDao;

	@Autowired
	MessageSource messageSource;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	@Resource(name="redisTemplateDataBase0")
	private ValueOperations<String, Object> valueOpsDataBase0;

	@Autowired
	ReleaseDao releaseDao;

	@Autowired
	private Environment env;



	/**
	 * @author 김태경
	 * @desc 디스플레이 등록시 가맹점 리스트 가져오기
	 */
	@CheckRestRequestHeader(requireAccessToken = false ,requireMultiLanguage = true)
	@Override
	public ResponseEntity<RestResultVo> getCompanyList(HttpServletRequest req, HttpServletResponse res, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		ArrayList<CompanyVo> companyList = companyDao.selectCompanyIdList(new CompanyVo().setUseYn("Y"));
		ArrayList<DisplayTypeVo> displayTypeList = codeDao.selectDisplayTypeList((DisplayTypeVo)new DisplayTypeVo().setLang(locale.toString()).setUseYn("Y"));

		if(StringUtils.isEmpty(companyList)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("가맹점이 등록되지 않았습니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		if(StringUtils.isEmpty(displayTypeList)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("디스플레이 타입이 등록되지 않았습니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		ArrayList<ApiCompanyVo> apiCompanyVoList = new ArrayList<ApiCompanyVo>();
		ArrayList<ApiDisplayTypeVo> apiDisplayTypeList = new ArrayList<ApiDisplayTypeVo>();

		ModelMapper modelMapper = new ModelMapper();
		//필요한 데이터만 컴버팅
		for(CompanyVo vo : companyList) {
			apiCompanyVoList.add(modelMapper.map(vo,ApiCompanyVo.class));
		}

		for(DisplayTypeVo vo : displayTypeList) {
			apiDisplayTypeList.add(modelMapper.map(vo,ApiDisplayTypeVo.class));
		}



		data.put("companyList", apiCompanyVoList);
		data.put("displayTypeList", apiDisplayTypeList);
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		restResultVo.setData(data);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 등록시 가맹점 선택하면 해당 가맹점의 룸 리스트와  테마 리스트 : 테마리스트 는 하위 가맹점의 테마도 포함된 리스트
	 */
	@CheckRestRequestHeader(requireAccessToken = false ,requireMultiLanguage = true)
	@Override
	public ResponseEntity<RestResultVo> getCompanyInfoByCompanyId(HttpServletRequest req, int companyId, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		ArrayList<ApiRoomVo> apiRoomList = new ArrayList<ApiRoomVo>();
		ArrayList<ApiThemeVo> apiThemeList = new ArrayList<ApiThemeVo>();

		ArrayList<RoomVo> roomList = roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(companyId).setUseYn("Y"));

		if(StringUtils.isEmpty(roomList)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("선택된 가맹점에 객실정보가 등록되지 않았습니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}


		//하위 가맹점 리스트
		ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
		for(CompanyVo vo : companyList) {
			companyIdLIst.add(vo.getCompanyId());
		}

		ArrayList<ThemeVo> themeList = themeDao.selectThemeListByCompanyId((ThemeVo)new ThemeVo().setCompanyIdList(companyIdLIst).setUseYn("Y"));
		if(StringUtils.isEmpty(themeList)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("선택된 가맹점에 테마정보가 등록되지 않았습니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		ModelMapper modelMapper = new ModelMapper();
		for(RoomVo vo : roomList) {
			apiRoomList.add(modelMapper.map(vo,ApiRoomVo.class));
		}

		for(ThemeVo vo : themeList) {
			apiThemeList.add(modelMapper.map(vo,ApiThemeVo.class));
		}

		data.put("roomList", apiRoomList);
		data.put("themeList", apiThemeList);
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		restResultVo.setData(data);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 등록하기
	 */
	@CheckRestRequestHeader(requireAccessToken = false ,requireMultiLanguage = true)
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public ResponseEntity<RestResultVo> addDisplay(HttpServletRequest req, DisplayVo displayVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();

		displayVo.setPw(SHA512SecureUtil.incryptSha512(displayVo.getAppKey(), Constant.SHA_512_SALT));


		DisplayVo appkeyExists = displayDao.selectDisplayByAppKey(displayVo);

		if(!StringUtils.isEmpty(appkeyExists)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.add.fail", null, locale));
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		int result = displayDao.insertDisplay(displayVo);

		if(result > 0) {
			try {
				//캐싱하기 위해 인서트 결과 다시 셀렉트
				DisplayVo displayCache = displayDao.selectDisplayById(displayVo);
				//레디스 캐싱
				hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayCache.getDisplayId()), displayCache);
				restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
				restResultVo.setMsg(messageSource.getMessage("common.add.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
				restResultVo.setMsg(messageSource.getMessage("common.add.fail", null, locale));
			}

		}else {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg(messageSource.getMessage("common.add.fail", null, locale));
		}

		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 디스플레이 타입별 최근 배포버전 확인.
	 */
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	@Override
	public ResponseEntity<RestResultVo> getReleaseUpdateInfo(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();

		int companyId = 0;
		String appTypeCode = "";

		//STBm ,TAB 디스플레이
		if(req.getAttribute("user") instanceof DisplayVo ) {
			DisplayVo displayVo = (DisplayVo)req.getAttribute("user");
			companyId = displayVo.getCompanyId();
			if(displayVo.getDisplayTypeId() == 1) {
				appTypeCode = "AT001";
			}else if(displayVo.getDisplayTypeId() == 2) {
				appTypeCode = "AT002";
			}
		//MADE 관리자
		}else if(req.getAttribute("user") instanceof AccountVo ){
			AccountVo accountVo = (AccountVo)req.getAttribute("user");
			companyId = accountVo.getCompanyId();
			if(accountVo.getAccountTypeId() == 2) {
				appTypeCode = "AT003";
			}
		}

		if(companyId == 0 || appTypeCode.equals("")) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("업데이트가 가능한 기기가 아닙니다.");
			restResultVo.setData(null);
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		ReleaseVo releaseVo = releaseDao.selectLastAppReleaseByCompany((ReleaseVo)new ReleaseVo().setCompanyId(companyId).setAppTypeCode(appTypeCode).setUseYn("Y"));

		if(StringUtils.isEmpty(releaseVo)) {
			restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
			restResultVo.setMsg("업데이트 내역이 존재 하지 않습니다.");
			restResultVo.setData(null);
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		ApiReleaseVo appReleaseVo = new ApiReleaseVo();

		appReleaseVo.setAppReleaseFileName(releaseVo.getAppReleaseFileName())
		.setAppReleaseForceFlag(releaseVo
		.getAppReleaseForceFlag())
		.setAppReleaseId(releaseVo.getAppReleaseId())
		.setAppReleaseVersion(releaseVo.getAppReleaseVersion())
		.setAppTypeId(releaseVo.getAppTypeId())
		.setAppTypeCode(releaseVo.getAppTypeCode());

		data.put("release", appReleaseVo);
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		restResultVo.setData(data);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}



	/**
	 * @author 김태경
	 * @desc APK 파일 다운로드
	 */
	@Override
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	public ResponseEntity<InputStreamResource> getReleaseFile(HttpServletRequest req,Locale locale, int appReleaseId)
			throws Exception {
		ReleaseVo releaseVo = releaseDao.selectAppReleaseById(new ReleaseVo().setAppReleaseId(appReleaseId));
 	    try {
 	    	File file = new File(releaseVo.getAppReleaseFileRealPath());
 	    	if (file.exists()) {
 	    		InputStreamResource isResource = new InputStreamResource(new FileInputStream(file));
 	    		FileSystemResource fileSystemResource = new FileSystemResource(file);
 	    		String fileName = FilenameUtils.getName(file.getAbsolutePath());
 	    		fileName=new String(fileName.getBytes("UTF-8"),"iso-8859-1");
 	    		HttpHeaders headers = new HttpHeaders();
 	    		headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
 	    		headers.add("Cache-Control", "no-cache, no-store, must-revalidate");
 	    		headers.add("Pragma", "no-cache");
 	    		headers.add("Expires", "0");
 	    		headers.setContentLength(fileSystemResource.contentLength());
 	    		headers.setContentDispositionFormData("attachment", fileName);

 	    		return new ResponseEntity<InputStreamResource>(isResource, headers, HttpStatus.OK);
 	    	}else {
 	    		TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
 	    		return new ResponseEntity<InputStreamResource>(null, null, HttpStatus.NOT_FOUND);
 	    	}
 	    }catch (Exception e) {
 	    	e.printStackTrace();
 	    	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
 	    	return new ResponseEntity<InputStreamResource>(null, null, HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@Override
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getTheme(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		DisplayVo displayVo = (DisplayVo)req.getAttribute("user");

		if(displayVo.getThemeId() == 0) {
			restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
			restResultVo.setMsg("테마가 등록되지 않은 디스 플레이 입니다.");
		}else {

			ThemeVo themeVo = themeDao.selectTheme(new ThemeVo().setThemeId(displayVo.getThemeId()));
			ModelMapper modelMapper = new ModelMapper();
			data.put("theme", modelMapper.map(themeVo, ApiThemeVo.class));
			restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
			restResultVo.setData(data);
		}
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	@Override
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getFileServerHost(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();

		String fileServerHost = env.getProperty("file.server.host");

		if(StringUtils.isEmpty(fileServerHost)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("정보가 존재하지 않습니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		data.put("fileServerHost", env.getProperty("file.server.host"));
		restResultVo.setData(data);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	@Override
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getRoomInfo(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		DisplayVo displayVo = (DisplayVo)req.getAttribute("user");
		RoomVo roomVo = (RoomVo)hashOpsDataBase2.get(Constant.REDIS_ROOM_CACHE, String.valueOf(displayVo.getRoomId()));

		if(StringUtils.isEmpty(roomVo)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("객실 정보가 확인되지 않습니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		ModelMapper modelMapper = new ModelMapper();

		data.put("room", modelMapper.map(roomVo,ApiRoomDetailVo.class));
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		restResultVo.setData(data);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	@Override
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getIotInfo(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		DisplayVo displayVo = (DisplayVo)req.getAttribute("user");

		ArrayList<IotVo> iotVoList = iotDao.selectIotListByRoomId((IotVo)new IotVo().setCompanyId(displayVo.getCompanyId()).setRoomId(displayVo.getRoomId()).setLang(locale.toString()).setUseYn("Y"));
		ArrayList<IotGroupVo> iotGrouplist = iotDao.selectIotGroupListByCompanyId((IotGroupVo)new IotGroupVo().setCompanyId(displayVo.getCompanyId()).setLang(locale.toString()).setUseYn("Y"));

		ArrayList<ApiIotGroupVo> apiIotGroupVoList = new ArrayList<ApiIotGroupVo>();
		ArrayList<ApiIotVo> apiIotVoList = new ArrayList<ApiIotVo>();


		ModelMapper modelMapper = new ModelMapper();

		for(IotGroupVo vo : iotGrouplist) {
			ApiIotGroupVo apiIotGroupVo = modelMapper.map(vo, ApiIotGroupVo.class);
			apiIotGroupVoList.add(apiIotGroupVo);
		}

		for(IotVo vo : iotVoList) {
			ApiIotVo apiIotVo = modelMapper.map(vo, ApiIotVo.class);
			apiIotVoList.add(apiIotVo);
		}

		for(ApiIotGroupVo v1 : apiIotGroupVoList) {
			v1.setIotList(new ArrayList<ApiIotVo>());
			for(ApiIotVo v2 : apiIotVoList) {
				if(v1.getIotGroupCode().equals(v2.getIotGroupCode())) {
					v1.getIotList().add(v2);
				}
			}
		}


		data.put("iotGroupList", apiIotGroupVoList);
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		restResultVo.setData(data);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);

	}
}
