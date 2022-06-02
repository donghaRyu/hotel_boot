package com.alan.cms.manage.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.iot.dao.IotDao;
import com.alan.cms.iot.vo.IotVo;
import com.alan.cms.log.dao.LogDao;
import com.alan.cms.log.vo.NoticeLogVo;
import com.alan.cms.log.vo.RoomNotiLogVo;
import com.alan.cms.manage.dao.ManageDao;
import com.alan.cms.manage.vo.ManageVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.spring.exception.MyBusinessException;
import com.alan.util.AES256SecureUtil;
import com.alan.util.QuerystringPageing;
import com.alan.util.StringTool;

@Service
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.websocket.properties"})
public class ManageServiceImpl implements ManageService {

	@Autowired
	ManageDao manageDao;

	@Autowired
	private Environment env;

	@Autowired
	MessageSource messageSource;

	@Autowired
	LogDao logDao;

	@Autowired
	CompanyDao companyDao;

	@Autowired
	IotDao iotDao;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getRoomListTms(HttpServletRequest req, ManageVo manageVo) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		String sortType = "floor"; //기본 층으로 정렬
		if(StringUtils.isEmpty(manageVo.getSortType())) {
			manageVo.setSortType(sortType);
		}else {
			sortType = manageVo.getSortType();
		}
		manageVo.setUseYn("Y");
		manageVo.setSortType(sortType);
		resultMap.put("websocketUri", env.getProperty("websocket.uri"));
		resultMap.put("roomList", manageDao.selectRoomList(manageVo));
		resultMap.put("iotUseYn", companyDao.selectCompany(new CompanyVo().setCompanyId(manageVo.getCompanyId())).getIotUseYn());
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 객실관리 가맹점 선택 페이지 정보
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getManageChannelInfo(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		// TODO Auto-generated method stub
		resultMap.put("websocketUri", env.getProperty("websocket.uri"));

		//호텔타입 회사 리스트 가져오기
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getRoomListCms(HttpServletRequest req, ManageVo manageVo) throws Exception {
		AccountVo session = (AccountVo)req.getAttribute("user");

		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		String sortType = "floor"; 	// floor , room  층으로 정렬, 룸타입으로 정렬
		String viewType = "cell-small";	// cell-small : 20개 , cell-medium : 10개,  cell-large : 5개
		String rowType  = "icon";   // icon : 아이콘 형식, line : 줄형식

		if(StringUtils.isEmpty(manageVo.getSortType())) {
			manageVo.setSortType(sortType);
		}else {
			sortType = manageVo.getSortType();
		}
		if(!StringUtils.isEmpty(manageVo.getViewType())) {
			viewType = manageVo.getViewType();
		}
		if(!StringUtils.isEmpty(manageVo.getRowType())) {
			rowType = manageVo.getRowType();
		}

		manageVo.setCompanyId(session.getCompanyId());
		manageVo.setUseYn("Y");

		resultMap.put("companyId", session.getCompanyId());
		resultMap.put("websocketUri", env.getProperty("websocket.uri"));
		resultMap.put("sortType", sortType);
		resultMap.put("viewType", viewType);
		resultMap.put("rowType", rowType);
		resultMap.put("roomList", manageDao.selectRoomList(manageVo));
		resultMap.put("iotUseYn", companyDao.selectCompany(new CompanyVo().setCompanyId(session.getCompanyId())).getUseYn());
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getRoomTms(HttpServletRequest req, Locale locale , ManageVo manageVo) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		manageVo = manageDao.selectRoom(manageVo);
		if(StringUtils.isEmpty(manageVo)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}

		//기기 목록 가져오기
		ArrayList<IotVo> iotList = iotDao.selectIotListByRoomId((IotVo) new IotVo().setCompanyId(manageVo.getCompanyId()).setRoomId(manageVo.getRoomId()).setLang(locale.toString()).setUseYn("Y"));
		resultMap.put("iotList",iotList);

		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("room", manageVo);
		resultMap.put("locale",locale);
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getRoomCms(HttpServletRequest req, ManageVo manageVo, Locale locale ) throws Exception {
		// TODO Auto-generated method stub
		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(manageVo.getCompanyId() != session.getCompanyId()) {
			throw new MyBusinessException("",Constant.ERROR_404);
		}

		manageVo.setCompanyId(session.getCompanyId());
		manageVo = manageDao.selectRoom(manageVo);

		if(StringUtils.isEmpty(manageVo)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}

		//기기 목록 가져오기
		ArrayList<IotVo> iotList = iotDao.selectIotListByRoomId((IotVo) new IotVo().setCompanyId(manageVo.getCompanyId()).setRoomId(manageVo.getRoomId()).setUseYn("Y"));

		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("iotList",iotList);
		resultMap.put("room", manageVo);
		return resultMap;
	}

	/*
	 * @Override
	 *
	 * @Transactional( propagation=Propagation.REQUIRED,
	 * rollbackFor=Throwable.class) public HashMap<String, Object>
	 * updateRoomUserInfo(ManageVo manageVo) throws Exception {
	 * HashMap<String,Object> resultMap = new HashMap<String,Object>(); int result =
	 * manageDao.updateRoomUserInfo(manageVo);
	 *
	 * if(result > 0) { //레디스 동기화를 위해 다시 조회 RoomVo updatedRoomVo =
	 * restApiDao.selectRoom(new RoomVo().setRoomId(manageVo.getRoomId()));
	 * resultMap.put("result", true); resultMap.put("data",updatedRoomVo); }else {
	 * resultMap.put("result", false); } // TODO Auto-generated method stub return
	 * resultMap; }
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getNoticeInfo(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String, Object> resultMap = new HashMap<String,Object>();
		resultMap.put("websocketUri", env.getProperty("websocket.uri"));
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getRoomListByRoomBuildingTms(HttpServletRequest req, ManageVo manageVo,Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String, Object> resultMap = new HashMap<String,Object>();
		int roomBuildingTypeId = 0;
		//전달된 파라미터 없을시 기본값 셋팅
		if(manageVo.getRoomBuildingTypeId() == 0) {
			ManageVo defaultBuildingManageVo = manageDao.selectDefaultRoomBuildingType(manageVo);
			if(StringUtils.isEmpty(defaultBuildingManageVo)) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);



				resultMap.put("msg", messageSource.getMessage("notice.no.position", null, locale));
				return resultMap;
			}
			roomBuildingTypeId = defaultBuildingManageVo.getRoomBuildingTypeId();
		}else {
			roomBuildingTypeId = manageVo.getRoomBuildingTypeId();
		}

		manageVo.setRoomBuildingTypeId(roomBuildingTypeId);
		ArrayList<ManageVo> roomList = manageDao.selectRoomListByRoomBuildingTypeId(manageVo);

		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("roomBuildingTypeId", roomBuildingTypeId);
		resultMap.put("roomBuildingTypeIdList", manageDao.selectRoomBuildingTypeList((ManageVo)new ManageVo().setCompanyId(manageVo.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomList", roomList);
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getRoomListByRoomBuildingCms(HttpServletRequest req, ManageVo manageVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		HashMap<String, Object> resultMap = new HashMap<String,Object>();
		manageVo.setCompanyId(accountVo.getCompanyId());


		int roomBuildingTypeId = 0;
		//전달된 파라미터 없을시 기본값 셋팅
		if(manageVo.getRoomBuildingTypeId() == 0) {
			ManageVo defaultBuildingManageVo = manageDao.selectDefaultRoomBuildingType(manageVo);
			if(StringUtils.isEmpty(defaultBuildingManageVo)) {
				resultMap.put("roomBuildingTypeIdList", null);
				resultMap.put("msg", messageSource.getMessage("notice.no.position.short", null, locale));
				return resultMap;
			}
			roomBuildingTypeId = defaultBuildingManageVo.getRoomBuildingTypeId();
		}else {
			roomBuildingTypeId = manageVo.getRoomBuildingTypeId();
		}

		manageVo.setRoomBuildingTypeId(roomBuildingTypeId);
		ArrayList<ManageVo> roomList = manageDao.selectRoomListByRoomBuildingTypeId(manageVo);
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("websocketUri", env.getProperty("websocket.uri"));
		resultMap.put("roomBuildingTypeId", roomBuildingTypeId);
		resultMap.put("roomList", roomList);
		resultMap.put("roomBuildingTypeIdList", manageDao.selectRoomBuildingTypeList((ManageVo)new ManageVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y")));
		resultMap.put("companyId",accountVo.getCompanyId());
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getNoticeLogListCms(HttpServletRequest req, RoomNotiLogVo roomNotiLogVo, Locale locale) throws Exception {
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		int currPage = 1;
		int pageRow = 25;

		String startDate = StringTool.getDateCalculate(StringTool.getNowDate("yyyy-MM-dd"), "m", -1);
		String endDate = StringTool.getNowDate("yyyy-MM-dd");

		if(roomNotiLogVo.getCurrPage() != 0) {
			currPage = roomNotiLogVo.getCurrPage();
		}
		if(roomNotiLogVo.getPageRow() != 0) {
			pageRow = roomNotiLogVo.getPageRow();
		}

		if(!StringUtils.isEmpty(roomNotiLogVo.getStartDate())) {
			startDate = roomNotiLogVo.getStartDate();
		}else {
			roomNotiLogVo.setStartDate(startDate);
		}

		if(!StringUtils.isEmpty(roomNotiLogVo.getEndDate())) {
			endDate = roomNotiLogVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			roomNotiLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}else {
			roomNotiLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		roomNotiLogVo.setCompanyId(accountVo.getCompanyId());

		int total = logDao.selectRoomNotiLogListCount(roomNotiLogVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		roomNotiLogVo.setStart((int)paging.getLimit().get("start"));
		roomNotiLogVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		if(total == 0) {
			resultMap.put("roomNotiLogList", null);
		}else {
			resultMap.put("roomNotiLogList", logDao.selectRoomNotiLogList(roomNotiLogVo));
		}
		resultMap.put("roomNotiBeingProcessedList", manageDao.selectRoomNotiBeingProcessedList((ManageVo)new ManageVo().setCompanyId(accountVo.getCompanyId())));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getNoticeLogListTms(HttpServletRequest req, RoomNotiLogVo roomNotiLogVo, Locale locale) throws Exception {

		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		int currPage = 1;
		int pageRow = 25;
		String startDate = StringTool.getDateCalculate(StringTool.getNowDate("yyyy-MM-dd"), "m", -1);
		String endDate = StringTool.getNowDate("yyyy-MM-dd");
		int companyId = 0;

		if(roomNotiLogVo.getCurrPage() != 0) {
			currPage = roomNotiLogVo.getCurrPage();
		}
		if(roomNotiLogVo.getPageRow() != 0) {
			pageRow = roomNotiLogVo.getPageRow();
		}

		if(!StringUtils.isEmpty(roomNotiLogVo.getStartDate())) {
			startDate = roomNotiLogVo.getStartDate();
		}else {
			roomNotiLogVo.setStartDate(startDate);
		}

		if(!StringUtils.isEmpty(roomNotiLogVo.getEndDate())) {
			endDate = roomNotiLogVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			roomNotiLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}else {
			roomNotiLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		if(!StringUtils.isEmpty(roomNotiLogVo.getCompanyId())) {
			companyId = roomNotiLogVo.getCompanyId();
		}

		int total = logDao.selectRoomNotiLogListCount(roomNotiLogVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		roomNotiLogVo.setStart((int)paging.getLimit().get("start"));
		roomNotiLogVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));//호텔 타입의 가맹점만 조회

		if(total == 0) {
			resultMap.put("roomNotiLogList", null);
		}else {
			resultMap.put("roomNotiLogList", logDao.selectRoomNotiLogList(roomNotiLogVo));
		}

		resultMap.put("roomNotiBeingProcessedList", manageDao.selectRoomNotiBeingProcessedList((ManageVo)new ManageVo().setCompanyId(roomNotiLogVo.getCompanyId())));


		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getRoomNotiBeingProcessedListCountCms(HttpServletRequest req) throws Exception {
		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("roomNotiBeingProcessedListCount",  manageDao.selectRoomNotiBeingProcessedListCount((ManageVo) new ManageVo().setCompanyId(session.getCompanyId())));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getNoticeLogListTms(HttpServletRequest req, NoticeLogVo noticeLogVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();

		int currPage = 1;
		int pageRow = 25;
		String startDate = StringTool.getDateCalculate(StringTool.getNowDate("yyyy-MM-dd"), "m", -1);
		String endDate = StringTool.getNowDate("yyyy-MM-dd");
		int companyId = 0;

		if(noticeLogVo.getCurrPage() != 0) {
			currPage = noticeLogVo.getCurrPage();
		}
		if(noticeLogVo.getPageRow() != 0) {
			pageRow = noticeLogVo.getPageRow();
		}

		if(!StringUtils.isEmpty(noticeLogVo.getStartDate())) {
			startDate = noticeLogVo.getStartDate();
		}else {
			noticeLogVo.setStartDate(startDate);
		}

		if(!StringUtils.isEmpty(noticeLogVo.getEndDate())) {
			endDate = noticeLogVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			noticeLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}else {
			noticeLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		if(!StringUtils.isEmpty(noticeLogVo.getCompanyId())) {
			companyId = noticeLogVo.getCompanyId();
		}

		int total = logDao.selectNoticeLogListCount(noticeLogVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		noticeLogVo.setStart((int)paging.getLimit().get("start"));
		noticeLogVo.setEnd((int) paging.getLimit().get("end"));


		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));

		if(total == 0) {
			resultMap.put("noticeLogList", null);
		}else {
			ArrayList<NoticeLogVo> noticeLogList = logDao.selectNoticeLogList(noticeLogVo);
			AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();
			for(NoticeLogVo n : noticeLogList) {
				n.setAccountName(aes256SecureUtil.aesDecode(n.getAccountName()));
			}
			resultMap.put("noticeLogList",noticeLogList );
		}
		return resultMap;
	}

	@Override
	public HashMap<String, Object> getNoticeLogListCms(HttpServletRequest req, NoticeLogVo noticeLogVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");

		int currPage = 1;
		int pageRow = 25;
		String startDate = StringTool.getDateCalculate(StringTool.getNowDate("yyyy-MM-dd"), "m", -1);
		String endDate = StringTool.getNowDate("yyyy-MM-dd");

		noticeLogVo.setCompanyId(session.getCompanyId());

		if(noticeLogVo.getCurrPage() != 0) {
			currPage = noticeLogVo.getCurrPage();
		}
		if(noticeLogVo.getPageRow() != 0) {
			pageRow = noticeLogVo.getPageRow();
		}

		if(!StringUtils.isEmpty(noticeLogVo.getStartDate())) {
			startDate = noticeLogVo.getStartDate();
		}else {
			noticeLogVo.setStartDate(startDate);
		}

		if(!StringUtils.isEmpty(noticeLogVo.getEndDate())) {
			endDate = noticeLogVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			noticeLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}else {
			noticeLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		int total = logDao.selectNoticeLogListCount(noticeLogVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		noticeLogVo.setStart((int)paging.getLimit().get("start"));
		noticeLogVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		if(total == 0) {
			resultMap.put("noticeLogList", null);
		}else {
			ArrayList<NoticeLogVo> noticeLogList = logDao.selectNoticeLogList(noticeLogVo);
			AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();
			for(NoticeLogVo n : noticeLogList) {
				n.setAccountName(aes256SecureUtil.aesDecode(n.getAccountName()));
			}
			resultMap.put("noticeLogList",noticeLogList );
		}
		return resultMap;
	}

	@Override
	public HashMap<String, Object> getNoticeLogListBeforeTms(HttpServletRequest req, NoticeLogVo noticeLogVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(noticeLogVo)){
			resultMap.put("result",Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}

		ArrayList<NoticeLogVo> noticeLogList = manageDao.selectNoticeListGroupBy(noticeLogVo);
		resultMap.put("result",Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("noticeLogList",noticeLogList);
		return resultMap;
	}

	@Override
	public HashMap<String, Object> getNoticeLogListBeforeCms(HttpServletRequest req, NoticeLogVo noticeLogVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		if(StringUtils.isEmpty(noticeLogVo)){
			resultMap.put("result",Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}

		ArrayList<NoticeLogVo> noticeLogList = manageDao.selectNoticeListGroupBy(noticeLogVo.setCompanyId(session.getCompanyId()));
		resultMap.put("result",Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("noticeLogList",noticeLogList);
	return resultMap;
	}


}
