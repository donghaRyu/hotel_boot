package com.alan.cms.room.service;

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
import org.springframework.data.redis.core.ListOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.log.dao.LogDao;
import com.alan.cms.position.dao.PositionDao;
import com.alan.cms.position.vo.RoomBuildingTypeVo;
import com.alan.cms.position.vo.RoomFloorTypeVo;
import com.alan.cms.position.vo.RoomTypeVo;
import com.alan.cms.room.dao.RoomDao;
import com.alan.cms.room.vo.RoomVo;
import com.alan.cms.theme.dao.ThemeDao;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.util.QuerystringPageing;
import com.alan.util.StringTool;

@Service
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.websocket.properties"})
public class RoomServiceImpl implements RoomService {

	@Autowired
	RoomDao roomDao;

	@Autowired
	ThemeDao themeDao;

	@Autowired
	private Environment env;

	@Autowired
	MessageSource messageSource;

	@Autowired
	PositionDao positionDao;

	@Autowired
	CompanyDao companyDao;

	@Autowired
	LogDao logDao;

	@Resource(name="redisTemplateDataBase0")
	private HashOperations<String, String, Object> hashOpsDataBase0;

	@Resource(name="redisTemplateDataBase1")
	private ListOperations<String, Object> listOpsDataBase1;

	@Resource(name="redisTemplateDataBase1")
	private HashOperations<String, String, Object> hashOpsDataBase1;

	@Resource(name="redisTemplateDataBase2")
	private ListOperations<String, Object> listOpsDataBase2;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	/**
	 * @author 김태경
	 * @desc 객실 리스트를 불러온다. TMS (회사 리스트는 사용중인 USE_YN flag 값이 Y 인 것만 불러온다)
	 */
	@Override
	public HashMap<String,Object> getRoomListTms(HttpServletRequest req, RoomVo roomVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		int roomBuildingTypeId = 0;
		int roomFloorTypeId = 0;
		int roomTypeId = 0;
		int companyId = 0;

		if(roomVo.getCurrPage() != 0) {
			currPage = roomVo.getCurrPage();
		}
		if(roomVo.getPageRow() != 0) {
			pageRow = roomVo.getPageRow();
		}
		if(!StringUtils.isEmpty(roomVo.getStartDate())) {
			startDate = roomVo.getStartDate();
		}
		if(!StringUtils.isEmpty(roomVo.getEndDate())) {
			endDate = roomVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			roomVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(roomVo.getSearchText())) {
			searchText = roomVo.getSearchText();
		}
		if(!StringUtils.isEmpty(roomVo.getUseYn())) {
			useYn = roomVo.getUseYn();
		}
		if(roomVo.getCompanyId() != 0) {
			companyId = roomVo.getCompanyId();
		}
		if(roomVo.getRoomBuildingTypeId() != 0) {
			roomBuildingTypeId = roomVo.getRoomBuildingTypeId();
		}
		if(roomVo.getRoomFloorTypeId() != 0) {
			roomFloorTypeId = roomVo.getRoomFloorTypeId();
		}
		if(roomVo.getRoomTypeId() != 0) {
			roomTypeId = roomVo.getRoomTypeId();
		}

		int total = roomDao.selectRoomListCount(roomVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		roomVo.setStart((int)paging.getLimit().get("start"));
		roomVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("searchText", searchText);
		resultMap.put("useYn",useYn);

		resultMap.put("roomBuildingTypeId",roomBuildingTypeId);
		resultMap.put("roomFloorTypeId",roomFloorTypeId);
		resultMap.put("roomTypeId",roomTypeId);
		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));

		//회사가 선택 되었을때
		if(companyId != 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo)new RoomBuildingTypeVo().setCompanyId(companyId).setUseYn("Y")));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList((RoomFloorTypeVo)new RoomFloorTypeVo().setCompanyId(companyId).setUseYn("Y")));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList((RoomTypeVo)new RoomTypeVo().setCompanyId(companyId).setUseYn("Y")));
		}
		resultMap.put("websocketUri", env.getProperty("websocket.uri"));
		if(total == 0) {
			resultMap.put("roomList", null);
		}else {
			resultMap.put("roomList", roomDao.selectRoomList(roomVo));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 객실 리스트를 불러온다. CMS
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	public HashMap<String,Object> getRoomListCms(HttpServletRequest req, RoomVo roomVo,Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		int roomBuildingTypeId = 0;
		int roomFloorTypeId = 0;
		int roomTypeId = 0;
		int companyId = 0;

		if(roomVo.getCurrPage() != 0) {
			currPage = roomVo.getCurrPage();
		}
		if(roomVo.getPageRow() != 0) {
			pageRow = roomVo.getPageRow();
		}

		if(!StringUtils.isEmpty(roomVo.getStartDate())) {
			startDate = roomVo.getStartDate();
		}

		if(!StringUtils.isEmpty(roomVo.getEndDate())) {
			endDate = roomVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			roomVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		if(!StringUtils.isEmpty(roomVo.getSearchText())) {
			searchText = roomVo.getSearchText();
		}
		if(!StringUtils.isEmpty(roomVo.getUseYn())) {
			useYn = roomVo.getUseYn();
		}

		if(roomVo.getRoomBuildingTypeId() != 0) {
			roomBuildingTypeId = roomVo.getRoomBuildingTypeId();
		}
		if(roomVo.getRoomFloorTypeId() != 0) {
			roomFloorTypeId = roomVo.getRoomFloorTypeId();
		}
		if(roomVo.getRoomTypeId() != 0) {
			roomTypeId = roomVo.getRoomTypeId();
		}

		//접속계정의 companyId 셋팅
		companyId = session.getCompanyId();
		roomVo.setCompanyId(companyId);

		int total = roomDao.selectRoomListCount(roomVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		roomVo.setStart((int)paging.getLimit().get("start"));
		roomVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("searchText", searchText);
		resultMap.put("useYn",useYn);

		resultMap.put("roomBuildingTypeId",roomBuildingTypeId);
		resultMap.put("roomFloorTypeId",roomFloorTypeId);
		resultMap.put("roomTypeId",roomTypeId);

		resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo)new RoomBuildingTypeVo().setCompanyId(companyId).setUseYn("Y")));
		resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList((RoomFloorTypeVo)new RoomFloorTypeVo().setCompanyId(companyId).setUseYn("Y")));
		resultMap.put("roomTypeList", positionDao.selectRoomTypeList((RoomTypeVo)new RoomTypeVo().setCompanyId(companyId).setUseYn("Y")));

		resultMap.put("websocketUri", env.getProperty("websocket.uri"));
		resultMap.put("roomList", roomDao.selectRoomList(roomVo));

		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc companyId 에 따른 공간 정보를 가져온다.(통합 관리자회원 전용)
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getRoomPostionInfoByCompanyIdTms(HttpServletRequest req, Locale locale,
			RoomVo roomVo) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo)new RoomBuildingTypeVo().setCompanyId(roomVo.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList((RoomFloorTypeVo)new RoomFloorTypeVo().setCompanyId(roomVo.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomTypeList", positionDao.selectRoomTypeList((RoomTypeVo)new RoomTypeVo().setCompanyId(roomVo.getCompanyId()).setUseYn("Y")));
		// TODO Auto-generated method stub
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc companyId 에 따른 공간 정보를 가져온다.(통합 관리자회원 전용)
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getRoomPostionInfoByCompanyIdCms(HttpServletRequest req, Locale locale) throws Exception {
		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo)new RoomBuildingTypeVo().setCompanyId(session.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList((RoomFloorTypeVo)new RoomFloorTypeVo().setCompanyId(session.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomTypeList", positionDao.selectRoomTypeList((RoomTypeVo)new RoomTypeVo().setCompanyId(session.getCompanyId()).setUseYn("Y")));
		// TODO Auto-generated method stub
		return resultMap;
	}


	/**
	 * @author 김태경
	 * @desc 객실 등록 페이지 데이터를 가져온다. TMS
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> getRoomTms(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 객실 수정 페이지 데이터를 가져온다  TMS
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> getRoomTms(HttpServletRequest req, Locale locale, RoomVo roomVo) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		RoomVo result = roomDao.selectRoom(roomVo);
		if(StringUtils.isEmpty(result)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("room", result);
		resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo) new RoomBuildingTypeVo().setCompanyId(result.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList((RoomFloorTypeVo)new RoomFloorTypeVo().setCompanyId(result.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomTypeList", positionDao.selectRoomTypeList((RoomTypeVo)new RoomTypeVo().setCompanyId(result.getCompanyId()).setUseYn("Y")));
		return resultMap;
	}


	/**
	 * @author 김태경
	 * @desc 객실 등록 페이지 데이터를 가져온다. CMS
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> getRoomCms(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo)new RoomBuildingTypeVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList((RoomFloorTypeVo)new RoomFloorTypeVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomTypeList", positionDao.selectRoomTypeList((RoomTypeVo)new RoomTypeVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 객실 수정 페이지 데이터를 가져온다. CMS
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> getRoomCms(HttpServletRequest req, RoomVo roomVo, Locale locale) throws Exception {
		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		//조건 검색에 세션의 가맹점 아이디를 넣어서 보안처리
		RoomVo room = roomDao.selectRoom(roomVo.setCompanyId(session.getCompanyId()));

		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("room", room);

		resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo) new RoomBuildingTypeVo().setCompanyId(room.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList((RoomFloorTypeVo)new RoomFloorTypeVo().setCompanyId(room.getCompanyId()).setUseYn("Y")));
		resultMap.put("roomTypeList", positionDao.selectRoomTypeList((RoomTypeVo)new RoomTypeVo().setCompanyId(room.getCompanyId()).setUseYn("Y")));
		return resultMap;
	}



	/**
	 * @author 김태경
	 * @desc 객실를 추가하고 레디스 데이터를 갱신한다. TMS
	 */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addRoomTms(HttpServletRequest req, Locale locale, RoomVo roomVo)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//알람 값 기본 셋팅
		roomVo.setRoomNotiCleaning("N")
				.setRoomNotiEtc("N")
				.setRoomNotiInterruption("N")
				.setRoomNotiTowel("N")
				.setRoomNotiWater("N");

		int result = roomDao.insertRoom(roomVo);

		if(result > 0) {
			try {
				//객실 정보 캐싱
				RoomVo roomCache = roomDao.selectRoomByRoomId(roomVo);
				hashOpsDataBase2.put(Constant.REDIS_ROOM_CACHE, String.valueOf(roomCache.getRoomId()), roomCache);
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
	 * @desc 객실를 추가하고 레디스 데이터를 갱신한다. CMS
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addRoomCms(HttpServletRequest req, Locale locale, RoomVo roomVo)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		//가맹점회원일 경우
		roomVo.setCompanyId(session.getCompanyId());

		//알람 값 기본 셋팅
		roomVo.setRoomNotiCleaning("N")
				.setRoomNotiEtc("N")
				.setRoomNotiInterruption("N")
				.setRoomNotiTowel("N")
				.setRoomNotiWater("N");

		int result = roomDao.insertRoom(roomVo);
		if(result > 0) {
			try {
				RoomVo roomCache = roomDao.selectRoomByRoomId(roomVo);
				//객실 정보 캐싱
				hashOpsDataBase2.put(Constant.REDIS_ROOM_CACHE , String.valueOf(roomCache.getRoomId()), roomCache);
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
	 * @desc 단건의 객실 정보를 업데이트하고 레디스 캐시를 갱신한다. ( 객실 속성을 변경하기때문에 cash redis 도 같이 변경 한다.)
	 */
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateRoomTms(HttpServletRequest req, Locale locale, RoomVo roomVo)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//가맹점 정보가 바뀔경우를 위해 이전 객실정보를 가져온다.
		RoomVo before = roomDao.selectRoomByRoomId(new RoomVo().setRoomId(roomVo.getRoomId()));
		int result = roomDao.updateRoom(roomVo);
		if(result > 0) {
			//이전 레디스 데이터 삭제
			try {
				hashOpsDataBase2.delete(Constant.REDIS_ROOM_CACHE, String.valueOf(before.getRoomId()));
				//레디스 데이터갱신을 위해 다시 조회
				RoomVo roomCache = roomDao.selectRoomByRoomId(roomVo);
				hashOpsDataBase2.put(Constant.REDIS_ROOM_CACHE, String.valueOf(roomCache.getRoomId()), roomCache);
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
				return resultMap;
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
		}

		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 단건의 객실 정보를 업데이트하고 레디스 캐시를 갱신한다. ( 객실 속성을 변경하기때문에 cash redis 도 같이 변경 한다.)
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateRoomCms(HttpServletRequest req, RoomVo roomVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		roomVo.setCompanyId(session.getCompanyId());
		int result = roomDao.updateRoom(roomVo);
		if(result > 0) {
			//레디스 데이터갱신을 위해 다시 조회
			try {
				RoomVo roomCache = roomDao.selectRoomByRoomId(roomVo);
				hashOpsDataBase2.put(Constant.REDIS_ROOM_CACHE, String.valueOf(roomCache.getRoomId()), roomCache);
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
				return resultMap;
			}

		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
		}

		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 객실정보를 삭제한다.
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeRoomTms(HttpServletRequest req, Locale locale, RoomVo roomVo)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = roomDao.deleteRoom(roomVo);
		if(result > 0) {
			//캐쉬 정보 삭제
			try {
				hashOpsDataBase2.delete(Constant.REDIS_ROOM_CACHE , String.valueOf(roomVo.getRoomId()));
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
				return resultMap;
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 객실정보를 삭제한다.
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeRoomCms(HttpServletRequest req, RoomVo roomVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		roomVo.setCompanyId(session.getCompanyId());
		int result = roomDao.deleteRoom(roomVo);
		if(result > 0) {
			try {
				//캐쉬 정보 삭제
				hashOpsDataBase2.delete(Constant.REDIS_ROOM_CACHE , String.valueOf(roomVo.getRoomId()));
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
				return resultMap;
			}
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 객실정보 여러건 삭제한다.
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeRoomListTms(HttpServletRequest req, Locale locale, ArrayList<RoomVo> roomVoList)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//로그먼저 삭제
		int result = roomDao.deleteRoomList(roomVoList);
		if(result > 0) {

			try {
				//캐쉬정보 전부 삭제
				for(RoomVo roomVo : roomVoList) {
					hashOpsDataBase2.delete(Constant.REDIS_ROOM_CACHE , String.valueOf(roomVo.getRoomId()));
				}
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
				return resultMap;
			}

		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 객실정보 여러건 삭제한다.
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeRoomListCms(HttpServletRequest req, Locale locale, ArrayList<RoomVo> roomVoList)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");

		for(RoomVo v : roomVoList) {
			v.setCompanyId(session.getCompanyId());
		}
		int result = roomDao.deleteRoomList(roomVoList);
		if(result > 0) {
			//캐쉬정보 전부 삭제
			try {
				for(RoomVo roomVo : roomVoList) {
					hashOpsDataBase2.delete(Constant.REDIS_ROOM_CACHE , String.valueOf(roomVo.getRoomId()));
				}
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			} catch (Exception e) {
				// TODO: handle exception
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
				return resultMap;
			}

		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 디비에 모든 객실 정보 선택(서버 시작시만 사용)
	 */
	@Override
	public ArrayList<RoomVo> getRoomListAll() throws Exception {
		// TODO Auto-generated method stub
		return roomDao.selectRoomListAll();
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 아이디에 따른 룸 리스트를 가져온다.
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	public HashMap<String, Object> getRoomListByCompanyId(HttpServletRequest req, Locale locale, int companyId)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(companyId).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 접속한 가맹점 관리자의 가맹점 아이디로 룸 리스트를 가져온다.
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	public HashMap<String, Object> getRoomListByCompanyId(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @throws Exception
	 * @desc 객실 정보 캐시 업데이트
	 */
	public void roomCacheUpdate() throws Exception {
		ArrayList<RoomVo> roomCacheList = this.getRoomListAll();
		if(!StringUtils.isEmpty(roomCacheList) && roomCacheList.size() > 0) {
        	for(RoomVo vo : roomCacheList) {
    			hashOpsDataBase2.put(Constant.REDIS_ROOM_CACHE, String.valueOf(vo.getRoomId()), vo);
    		}
        }
	}
}
