package com.alan.cms.display.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ListOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.code.dao.CodeDao;
import com.alan.cms.code.vo.DisplayTypeVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.display.dao.DisplayDao;
import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.log.dao.LogDao;
import com.alan.cms.log.vo.DisplayLoginLogVo;
import com.alan.cms.room.dao.RoomDao;
import com.alan.cms.room.vo.RoomVo;
import com.alan.cms.theme.dao.ThemeDao;
import com.alan.cms.theme.vo.ThemeVo;
import com.alan.socket.SocketVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.util.QuerystringPageing;
import com.alan.util.SHA512SecureUtil;
import com.alan.util.StringTool;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

@Service
public class DisplayServiceImpl implements DisplayService{

	@Autowired
	CodeDao codeDao;

	@Autowired
	DisplayDao displayDao;

	@Autowired
	CompanyDao companyDao;

	@Autowired
	RoomDao roomDao;

	@Autowired
	ThemeDao themeDao;

	@Autowired
	LogDao logDao;

	@Autowired
	MessageSource messageSource;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	@Resource(name="redisTemplateDataBase1")
	private ListOperations<String, Object> listOpsDataBase1;

	/**
	 * @author 김태경
	 * @desc 디스플레이 리스트 조회 ( TMS )
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	public HashMap<String, Object> getDisplayListTms(HttpServletRequest req, DisplayVo displayVo, Locale locale)
			throws Exception {

		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";
		int companyId = 0;
		int roomId = 0;
		int displayTypeId = 0;

		if(displayVo.getCurrPage() != 0) {
			currPage = displayVo.getCurrPage();
		}
		if(displayVo.getPageRow() != 0) {
			pageRow = displayVo.getPageRow();
		}
		if(!StringUtils.isEmpty(displayVo.getStartDate())) {
			startDate = displayVo.getStartDate();
		}
		if(!StringUtils.isEmpty(displayVo.getEndDate())) {
			endDate = displayVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			displayVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(displayVo.getUseYn())) {
			useYn = displayVo.getUseYn();
		}
		if(!StringUtils.isEmpty(displayVo.getSearchText())) {
			searchText = displayVo.getSearchText();
		}
		if(displayVo.getCompanyId() != 0) {
			companyId = displayVo.getCompanyId();
		}
		if(displayVo.getRoomId() != 0) {
			roomId = displayVo.getRoomId();
		}
		if(displayVo.getDisplayTypeId() != 0) {
			displayTypeId = displayVo.getDisplayTypeId();
		}
		int total = displayDao.selectDisplayListCount(displayVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		displayVo.setStart((int)paging.getLimit().get("start"));
		displayVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("useYn",useYn);
		resultMap.put("searchText", searchText);
		resultMap.put("companyId", companyId);
		resultMap.put("roomId", roomId);
		resultMap.put("displayTypeId", displayTypeId);

		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));

		if(companyId != 0) {
			resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(displayVo.getCompanyId()).setUseYn("Y")));
		}

		//다국어 셋팅
		displayVo.setLang(locale.toString());
		resultMap.put("displayTypeList", codeDao.selectDisplayTypeList((DisplayTypeVo)new DisplayTypeVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("displayList", displayDao.selectDisplayList(displayVo));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 리스트 조회 ( CMS )
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	public HashMap<String, Object> getDisplayListCms(HttpServletRequest req, DisplayVo displayVo, Locale locale)
			throws Exception {
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		displayVo.setCompanyId(accountVo.getCompanyId());
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int currPage = 1;
		int pageRow = 25;
		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";
		int roomId = 0;
		int displayTypeId = 0;

		if(displayVo.getCurrPage() != 0) {
			currPage = displayVo.getCurrPage();
		}
		if(displayVo.getPageRow() != 0) {
			pageRow = displayVo.getPageRow();
		}
		if(!StringUtils.isEmpty(displayVo.getStartDate())) {
			startDate = displayVo.getStartDate();
		}
		if(!StringUtils.isEmpty(displayVo.getEndDate())) {
			endDate = displayVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			displayVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(displayVo.getUseYn())) {
			useYn = displayVo.getUseYn();
		}
		if(!StringUtils.isEmpty(displayVo.getSearchText())) {
			searchText = displayVo.getSearchText();
		}

		if(displayVo.getRoomId() != 0) {
			roomId = displayVo.getRoomId();
		}
		if(displayVo.getDisplayTypeId() != 0) {
			displayTypeId = displayVo.getDisplayTypeId();
		}

		int total = displayDao.selectDisplayListCount(displayVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		displayVo.setStart((int)paging.getLimit().get("start"));
		displayVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("useYn",useYn);
		resultMap.put("searchText", searchText);
		resultMap.put("roomId", roomId);
		resultMap.put("displayTypeId", displayTypeId);

		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(displayVo.getCompanyId()).setUseYn("Y")));

		//다국어 셋팅
		displayVo.setLang(locale.toString());
		resultMap.put("displayTypeList", codeDao.selectDisplayTypeList((DisplayTypeVo)new DisplayTypeVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("displayList", displayDao.selectDisplayList(displayVo));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 1건의 디스플레이 목록을 데이터 베이스와 레디스에서 삭제한다. TMS
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeDisplayTms(HttpServletRequest req, Locale locale, DisplayVo displayVo)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = displayDao.deleteDisplay(displayVo);
		if(result > 0) {
			hashOpsDataBase2.delete(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayVo.getDisplayId()));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 1건의 디스플레이 목록을 데이터 베이스와 레디스에서 삭제한다. CMS
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeDisplayCms(HttpServletRequest req, Locale locale, DisplayVo displayVo)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		displayVo.setCompanyId(session.getCompanyId());
		int result = displayDao.deleteDisplay(displayVo);
		if(result > 0) {
			hashOpsDataBase2.delete(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayVo.getDisplayId()));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 여러건의 디스플레이 목록을 데이터 베이스와 레디스에서 삭제한다. TMS
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeDisplayListTms(HttpServletRequest req, Locale locale,
			ArrayList<DisplayVo> displayVoList) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = displayDao.deleteDisplayList(displayVoList);
		if(result > 0) {
			for(DisplayVo displayVo : displayVoList) {
				hashOpsDataBase2.delete(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayVo.getDisplayId()));
			}
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 여러건의 디스플레이 목록을 데이터 베이스와 레디스에서 삭제한다. CMS
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeDisplayListCms(HttpServletRequest req, Locale locale,
			ArrayList<DisplayVo> displayVoList) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		for(DisplayVo v : displayVoList) {
			v.setCompanyId(session.getCompanyId());
		}
		int result = displayDao.deleteDisplayList(displayVoList);
		if(result > 0) {
			//캐쉬정보 전부 삭제
			for(DisplayVo displayVo : displayVoList) {
				hashOpsDataBase2.delete(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayVo.getDisplayId()));
			}
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 디비에 모든 디스플레이 정보 선택(현재 서버 시작시만 사용)
	 */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public ArrayList<DisplayVo> getDisplayListAll() throws Exception {
		// TODO Auto-generated method stub
		return displayDao.selectDisplayListAll();
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 등록 페이지 데이터를 가져온다 TMS
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getDisplayTms(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("displayTypeList", codeDao.selectDisplayTypeList((DisplayTypeVo)new DisplayTypeVo().setUseYn("Y")));
		return resultMap;
	}
	/**
	 * @author 김태경
	 * @desc 디스플레이 수정 페이지 데이터를 가져온다 TMS
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getDisplayTms(HttpServletRequest req, Locale locale, int displayId)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		DisplayVo display = displayDao.selectDisplayById(new DisplayVo().setDisplayId(displayId));
		resultMap.put("display", display);
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(display.getCompanyId()).setUseYn("Y")));
		resultMap.put("displayTypeList", codeDao.selectDisplayTypeList((DisplayTypeVo)new DisplayTypeVo().setUseYn("Y")));
		ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(display.getCompanyId()).setUseYn("Y"));
		ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
		for(CompanyVo vo : companyList) {
			companyIdLIst.add(vo.getCompanyId());
		}
		ArrayList<ThemeVo> themeList = themeDao.selectThemeListByCompanyId((ThemeVo)new ThemeVo().setCompanyIdList(companyIdLIst).setUseYn("Y"));
		resultMap.put("themeList", themeList);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 등록 페이지 데이터를 가져온다 CMS
	 */
	@Override
	public HashMap<String, Object> getDisplayCms(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(session.getCompanyId()).setUseYn("Y")));
		resultMap.put("displayTypeList", codeDao.selectDisplayTypeList((DisplayTypeVo)new DisplayTypeVo().setUseYn("Y")));
		ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(session.getCompanyId()).setUseYn("Y"));
		ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
		for(CompanyVo vo : companyList) {
			companyIdLIst.add(vo.getCompanyId());
		}
		ArrayList<ThemeVo> themeList = themeDao.selectThemeListByCompanyId((ThemeVo)new ThemeVo().setCompanyIdList(companyIdLIst).setUseYn("Y"));
		resultMap.put("themeList", themeList);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 수정 페이지 데이터를 가져온다 CMS
	 */
	@Override
	public HashMap<String, Object> getDisplayCms(HttpServletRequest req, Locale locale, int displayId)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		resultMap.put("display", displayDao.selectDisplayById(new DisplayVo().setCompanyId(session.getCompanyId()).setDisplayId(displayId)));
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(session.getCompanyId()).setUseYn("Y")));
		resultMap.put("displayTypeList", codeDao.selectDisplayTypeList((DisplayTypeVo)new DisplayTypeVo().setUseYn("Y")));
		ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(session.getCompanyId()).setUseYn("Y"));
		ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
		for(CompanyVo vo : companyList) {
			companyIdLIst.add(vo.getCompanyId());
		}
		ArrayList<ThemeVo> themeList = themeDao.selectThemeListByCompanyId((ThemeVo)new ThemeVo().setCompanyIdList(companyIdLIst).setUseYn("Y"));
		resultMap.put("themeList", themeList);
		return resultMap;
	}


	/**
	 * @author 김태경
	 * @desc display 정보를 인서트 한후 레디스 캐쉬를 갱신한다. TMS
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addDisplayTms(HttpServletRequest req, Locale locale, DisplayVo displayVo)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		DisplayVo appkeyExists = displayDao.selectDisplayByAppKey(displayVo);
		if(!StringUtils.isEmpty(appkeyExists)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("display.exists.appkey", null, locale));
			return resultMap;
		}

		displayVo.setPw(SHA512SecureUtil.incryptSha512(displayVo.getAppKey(), Constant.SHA_512_SALT));
		int result = displayDao.insertDisplay(displayVo);
		if(result > 0) {
			try {
				//캐싱하기 위해 인서트 결과 다시 셀렉트
				DisplayVo displayCache = displayDao.selectDisplayById(displayVo);
				//레디스 캐싱
				hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayCache.getDisplayId()), displayCache);
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
				return resultMap;
			}

		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc display 정보를 인서트 한후 레디스 캐쉬를 갱신한다. CMS
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addDisplayCms(HttpServletRequest req, Locale locale, DisplayVo displayVo)
			throws Exception {
		// TODO Auto-generated method stub
		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		DisplayVo appkeyExists = displayDao.selectDisplayByAppKey(displayVo);
		if(!StringUtils.isEmpty(appkeyExists)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("display.exists.appkey", null, locale));
			return resultMap;
		}

		displayVo.setCompanyId(session.getCompanyId());
		displayVo.setPw(SHA512SecureUtil.incryptSha512(displayVo.getAppKey(), Constant.SHA_512_SALT));

		int result = displayDao.insertDisplay(displayVo);
		if(result > 0) {
			try {
				//캐싱하기 위해 인서트 결과 다시 셀렉트
				DisplayVo displayCache = displayDao.selectDisplayById(displayVo);
				//레디스 캐싱
				hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayCache.getDisplayId()), displayCache);
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
				return resultMap;
			}

		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 1건의 디스플레이 정보를 업데이트 한다.TMS
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateDisplayTms(HttpServletRequest req, Locale locale, DisplayVo displayVo)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		DisplayVo appkeyExists = displayDao.selectDisplayByAppKey(displayVo);
		if(!StringUtils.isEmpty(appkeyExists)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("display.exists.appkey", null, locale));
			return resultMap;
		}

		DisplayVo before = displayDao.selectDisplayById(new DisplayVo().setDisplayId(displayVo.getDisplayId()));
		displayVo.setPw(SHA512SecureUtil.incryptSha512(displayVo.getAppKey(), Constant.SHA_512_SALT));
		int result = displayDao.updateDisplay(displayVo);
		if(result > 0) {
			try {
				DisplayVo cache = displayDao.selectDisplayById(displayVo);
				//이전 캐쉬 정보 삭제
				hashOpsDataBase2.delete(Constant.REDIS_DISPLAY_CACHE, String.valueOf(before.getDisplayId()));
				//변경된 캐쉬 등재
				hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(cache.getDisplayId()), cache);

				if(before.getThemeId() != displayVo.getThemeId()) {
					AccountVo session = (AccountVo)req.getAttribute("user");
					JsonObject messageObj = new JsonObject();
					JsonObject headerObj = new JsonObject();
					JsonObject bodyObj =  new JsonObject();
					JsonArray displayList = new JsonArray();
					JsonObject tmp = new JsonObject();

					headerObj.addProperty(Constant.TOPIC, Constant.TOPIC_THEME);
					headerObj.addProperty("lang", locale.toString());
					headerObj.addProperty("accessToken", session.getAccessToken());
					messageObj.add("header", headerObj);

					bodyObj.addProperty("companyId", session.getCompanyId());
					tmp.addProperty("displayId", displayVo.getDisplayId());
					displayList.add(tmp);
					bodyObj.add("displayList",displayList);

					SocketVo socketVo = new SocketVo();
					//가맹점 관리자
		        	if(session.getCompanyId() != 0 ) {
		        		socketVo.setAuthType(Constant.SOCKET_COMPANY_MANAGER);
		        	//통합 관리자
		        	}else {
		        		socketVo.setAuthType(Constant.SOCKET_ROOT_MANAGER);
		        	}

		        	socketVo.setCompanyId(session.getCompanyId());
		        	socketVo.setId(session.getAccountId());
		        	Gson gson = new Gson();
		        	String jsonString = gson.toJson(socketVo);
		        	JsonObject publisher = new JsonParser().parse(jsonString).getAsJsonObject();
		    		bodyObj.add("publisher", publisher);
					messageObj.add("body",bodyObj);
					try {
						listOpsDataBase1.leftPush(Constant.REDIS_CLIENT_PUSH, messageObj.toString());
					}catch (Exception e) {
						// TODO: handle exception
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					}
				}
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
		}

		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 1건의 디스플레이 정보를 업데이트 한다.CMS
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateDisplayCms(HttpServletRequest req, Locale locale, DisplayVo displayVo)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		DisplayVo appkeyExists = displayDao.selectDisplayByAppKey(displayVo);
		if(!StringUtils.isEmpty(appkeyExists)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("display.exists.appkey", null, locale));
			return resultMap;
		}

		AccountVo session = (AccountVo)req.getAttribute("user");
		DisplayVo before = displayDao.selectDisplayById(new DisplayVo().setDisplayId(displayVo.getDisplayId()).setCompanyId(session.getCompanyId()));
		displayVo.setPw(SHA512SecureUtil.incryptSha512(displayVo.getAppKey(), Constant.SHA_512_SALT));
		int result = displayDao.updateDisplay(displayVo);
		if(result > 0) {
			try {
				DisplayVo cache = displayDao.selectDisplayById(displayVo);
				//이전 캐쉬 정보 삭제
				hashOpsDataBase2.delete(Constant.REDIS_DISPLAY_CACHE, String.valueOf(before.getDisplayId()));
				//변경된 캐쉬 등재
				hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(cache.getDisplayId()), cache);

				if(before.getThemeId() != displayVo.getThemeId()) {
					JsonObject messageObj = new JsonObject();
					JsonObject headerObj = new JsonObject();
					JsonObject bodyObj =  new JsonObject();
					JsonArray displayList = new JsonArray();
					JsonObject tmp = new JsonObject();

					headerObj.addProperty(Constant.TOPIC, Constant.TOPIC_THEME);
					headerObj.addProperty("lang", locale.toString());
					headerObj.addProperty("accessToken", session.getAccessToken());
					messageObj.add("header", headerObj);

					bodyObj.addProperty("companyId", session.getCompanyId());
					tmp.addProperty("displayId", displayVo.getDisplayId());
					displayList.add(tmp);
					bodyObj.add("displayList",displayList);

					SocketVo socketVo = new SocketVo();
					//가맹점 관리자
		        	if(session.getCompanyId() != 0 ) {
		        		socketVo.setAuthType(Constant.SOCKET_COMPANY_MANAGER);
		        	//통합 관리자
		        	}else {
		        		socketVo.setAuthType(Constant.SOCKET_ROOT_MANAGER);
		        	}

		        	socketVo.setCompanyId(session.getCompanyId());
		        	socketVo.setId(session.getAccountId());
		        	Gson gson = new Gson();
		        	String jsonString = gson.toJson(socketVo);
		        	JsonObject publisher = new JsonParser().parse(jsonString).getAsJsonObject();
		    		bodyObj.add("publisher", publisher);
					messageObj.add("body",bodyObj);
					try {
						listOpsDataBase1.leftPush(Constant.REDIS_CLIENT_PUSH, messageObj.toString());
					}catch (Exception e) {
						// TODO: handle exception
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
					}
				}

				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
		}

		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 선택시 가맹점에서 사용할수 있는 룸리스트 정보와 선택된 가맹점의 하위 가맹점에서 사용가능한 테마 리스트를 가져온다.
	 */
	@Override
	public HashMap<String, Object> getRoomAndThemeByCompanyId(HttpServletRequest req, Locale locale, int companyId)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(companyId).setUseYn("Y")));
		ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
		for(CompanyVo vo : companyList) {
			companyIdLIst.add(vo.getCompanyId());
		}
		ArrayList<ThemeVo> themeList = themeDao.selectThemeListByCompanyId((ThemeVo)new ThemeVo().setCompanyIdList(companyIdLIst).setUseYn("Y"));
		resultMap.put("themeList", themeList);
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @throws Exception
	 * @desc 객실 정보 캐시 업데이트
	 */
	public void displayCacheUpdate() throws Exception {
		 ArrayList<DisplayVo> displayCacheList = this.getDisplayListAll();
		 if(!StringUtils.isEmpty(displayCacheList) && displayCacheList.size() > 0) {
			 for(DisplayVo vo : displayCacheList) {
				 hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(vo.getDisplayId()), vo);
			 }
		 }
	}

	@Override
	public HashMap<String, Object> getDisplayLogListTms(HttpServletRequest req, DisplayLoginLogVo displayLoginLogVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();

		int currPage = 1;
		int pageRow = 25;
		String startDate = StringTool.getDateCalculate(StringTool.getNowDate("yyyy-MM-dd"), "m", -1);
		String endDate = StringTool.getNowDate("yyyy-MM-dd");
		int companyId = 0;

		if(displayLoginLogVo.getCurrPage() != 0) {
			currPage = displayLoginLogVo.getCurrPage();
		}
		if(displayLoginLogVo.getPageRow() != 0) {
			pageRow = displayLoginLogVo.getPageRow();
		}

		if(!StringUtils.isEmpty(displayLoginLogVo.getStartDate())) {
			startDate = displayLoginLogVo.getStartDate();
		}else {
			displayLoginLogVo.setStartDate(startDate);
		}

		if(!StringUtils.isEmpty(displayLoginLogVo.getEndDate())) {
			endDate = displayLoginLogVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			displayLoginLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}else {
			displayLoginLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		if(!StringUtils.isEmpty(displayLoginLogVo.getCompanyId())) {
			companyId = displayLoginLogVo.getCompanyId();
		}

		int total = logDao.selectDisplayLoginLogListCount(displayLoginLogVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		displayLoginLogVo.setStart((int)paging.getLimit().get("start"));
		displayLoginLogVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		if(total == 0) {
			resultMap.put("displayLogList", null);
		}else {
			resultMap.put("displayLogList", logDao.selectDisplayLoginLogList(displayLoginLogVo));
		}
		return resultMap;
	}

	@Override
	public HashMap<String, Object> getDisplayLogListCms(HttpServletRequest req, DisplayLoginLogVo displayLoginLogVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		int currPage = 1;
		int pageRow = 25;
		String startDate = StringTool.getDateCalculate(StringTool.getNowDate("yyyy-MM-dd"), "m", -1);
		String endDate = StringTool.getNowDate("yyyy-MM-dd");

		displayLoginLogVo.setCompanyId(session.getCompanyId());

		if(displayLoginLogVo.getCurrPage() != 0) {
			currPage = displayLoginLogVo.getCurrPage();
		}
		if(displayLoginLogVo.getPageRow() != 0) {
			pageRow = displayLoginLogVo.getPageRow();
		}

		if(!StringUtils.isEmpty(displayLoginLogVo.getStartDate())) {
			startDate = displayLoginLogVo.getStartDate();
		}else {
			displayLoginLogVo.setStartDate(startDate);
		}

		if(!StringUtils.isEmpty(displayLoginLogVo.getEndDate())) {
			endDate = displayLoginLogVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			displayLoginLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}else {
			displayLoginLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		int total = logDao.selectDisplayLoginLogListCount(displayLoginLogVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		displayLoginLogVo.setStart((int)paging.getLimit().get("start"));
		displayLoginLogVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		if(total == 0) {
			resultMap.put("displayLogList", null);
		}else {
			resultMap.put("displayLogList", logDao.selectDisplayLoginLogList(displayLoginLogVo));
		}
		return resultMap;
	}

	@Override
	public HashMap<String, Object> sendResetMessage(HttpServletRequest req, HashMap<String,Object> message, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");
		Gson gson = new Gson();
		JsonObject json = gson.toJsonTree(message).getAsJsonObject();
		SocketVo socketVo = new SocketVo();
		socketVo.setCompanyId(session.getCompanyId());
		socketVo.setId(session.getAccountId());

		if(session.getCompanyId() != 0 ) {
    		socketVo.setAuthType(Constant.SOCKET_COMPANY_MANAGER);
    	//통합 관리자
    	}else {
    		socketVo.setAuthType(Constant.SOCKET_ROOT_MANAGER);
    	}

		JsonObject bodyObj = json.get("body").getAsJsonObject();
		bodyObj.add("publisher",gson.toJsonTree(socketVo));

		try {
			listOpsDataBase1.leftPush(Constant.REDIS_CLIENT_PUSH, json.toString());
			resultMap.put("msg",messageSource.getMessage("display.reset.success", null, locale));
			resultMap.put("result",Constant.XHR_REQUEST_SUCCESS);
		}catch (Exception e) {
			resultMap.put("msg",messageSource.getMessage("display.reset.fail", null, locale));
			resultMap.put("result",Constant.XHR_REQUEST_FAIL);
		}
		return resultMap;
	}
}
