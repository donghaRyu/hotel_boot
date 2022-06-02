package com.alan.cms.iot.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.iot.dao.IotDao;
import com.alan.cms.iot.vo.IotControllerVo;
import com.alan.cms.iot.vo.IotGroupVo;
import com.alan.cms.iot.vo.IotReceiverVo;
import com.alan.cms.iot.vo.IotTypeAttrVo;
import com.alan.cms.iot.vo.IotTypeVo;
import com.alan.cms.iot.vo.IotVo;
import com.alan.cms.log.dao.LogDao;
import com.alan.cms.log.vo.IotLogVo;
import com.alan.cms.room.dao.RoomDao;
import com.alan.cms.room.vo.RoomVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.util.QuerystringPageing;
import com.alan.util.StringTool;

@Service
public class IotServiceImpl implements IotService{

	@Autowired
	MessageSource messageSource;

	@Autowired
	LogDao logDao;

	@Autowired
	IotDao iotDao;

	@Autowired
	CompanyDao companyDao;

	@Autowired
	RoomDao roomDao;

/*IOT-Receiver -START*/

	/**
	 * @author 정지원
	 * @desc Controller List 조회 - TMS
	 **/
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotControllerListTms(HttpServletRequest req, IotControllerVo iotControllerVo,
			Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		int companyId = 0;

		if(iotControllerVo.getCurrPage() != 0) {
			currPage = iotControllerVo.getCurrPage();
		}
		if(iotControllerVo.getPageRow() != 0) {
			pageRow = iotControllerVo.getPageRow();
		}
		if(!StringUtils.isEmpty(iotControllerVo.getStartDate())) {
			startDate = iotControllerVo.getStartDate();
		}
		if(!StringUtils.isEmpty(iotControllerVo.getEndDate())) {
			endDate = iotControllerVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			iotControllerVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(iotControllerVo.getSearchText())) {
			searchText = iotControllerVo.getSearchText();
		}
		if(!StringUtils.isEmpty(iotControllerVo.getUseYn())) {
			useYn = iotControllerVo.getUseYn();
		}
		if(iotControllerVo.getCompanyId() != 0) {
			companyId = iotControllerVo.getCompanyId();
		}

		int total = iotDao.selectIotControllerListCount(iotControllerVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		iotControllerVo.setStart((int)paging.getLimit().get("start"));
		iotControllerVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("searchText", searchText);
		resultMap.put("useYn",useYn);

		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("iotControllerList",iotDao.selectIotControllerList(iotControllerVo));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Controller List 조회 - CMS
	 **/
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotControllerListCms(HttpServletRequest req, IotControllerVo iotControllerVo,
			Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		iotControllerVo.setCompanyId(session.getCompanyId());

		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		if(iotControllerVo.getCurrPage() != 0) {
			currPage = iotControllerVo.getCurrPage();
		}
		if(iotControllerVo.getPageRow() != 0) {
			pageRow = iotControllerVo.getPageRow();
		}
		if(!StringUtils.isEmpty(iotControllerVo.getStartDate())) {
			startDate = iotControllerVo.getStartDate();
		}
		if(!StringUtils.isEmpty(iotControllerVo.getEndDate())) {
			endDate = iotControllerVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			iotControllerVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(iotControllerVo.getSearchText())) {
			searchText = iotControllerVo.getSearchText();
		}
		if(!StringUtils.isEmpty(iotControllerVo.getUseYn())) {
			useYn = iotControllerVo.getUseYn();
		}

		int total = iotDao.selectIotControllerListCount(iotControllerVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		iotControllerVo.setStart((int)paging.getLimit().get("start"));
		iotControllerVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("searchText", searchText);
		resultMap.put("useYn",useYn);

		resultMap.put("iotControllerList",iotDao.selectIotControllerList(iotControllerVo));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc 등록페이지 정보를 가져온다. - TMS
	 **/
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotControllerWriteTms(HttpServletRequest req,
			Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc 등록페이지 정보를 가져온다. - CMS
	 **/
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotControllerWriteCms(HttpServletRequest req,
			Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo accountVo = (AccountVo) req.getAttribute("user");
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc 수정페이지 정보를 가져온다. - TMS
	 **/
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotControllerWriteTms(HttpServletRequest req, int iotControllerId, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		IotControllerVo iotControllerVo = iotDao.selectIotControllerById(new IotControllerVo().setIotControllerId(iotControllerId));
		resultMap.put("iotController",iotControllerVo);
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(iotControllerVo.getCompanyId()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc 수정페이지 정보를 가져온다. - CMS
	 **/
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotControllerWriteCms(HttpServletRequest req, int iotControllerId, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo accountVo = (AccountVo) req.getAttribute("user");
		resultMap.put("iotController",iotDao.selectIotControllerById(new IotControllerVo().setIotControllerId(iotControllerId)));
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc 가맹점 선택시 객실 정보를 가져온다. Tms
	 */
	@Override
	public HashMap<String, Object> getRoomByCompanyId(HttpServletRequest req, Locale locale, int companyId)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(companyId).setUseYn("Y")));
		resultMap.put("companyId",companyId);
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc 가맹점 선택시 Group / Controller / Receiver 정보를 가져온다. TMS
	 **/
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotInfoByRoomIdTms(HttpServletRequest req, Locale locale, int companyId, int roomId)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("typeList",iotDao.selectIotTypeList((IotTypeVo) new IotTypeVo().setUseYn("Y")));
		resultMap.put("groupList",iotDao.selectIotGroupListByCompanyId((IotGroupVo) new IotGroupVo().setCompanyId(companyId)
																									.setLang(locale.toString())
																									.setUseYn("Y")));
		resultMap.put("controllerList",iotDao.selectIotControllerByCompanyIdAndRoomId((IotControllerVo) new IotControllerVo().setCompanyId(companyId)
																															 .setRoomId(roomId)
																															 .setUseYn("Y")));
		resultMap.put("receiverList",iotDao.selectIotReceiverByCompanyIdAndRoomId((IotReceiverVo) new IotReceiverVo().setCompanyId(companyId)
																													 .setRoomId(roomId)
																													 .setUseYn("Y")));
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc 객실별 group/controller/receiver 조회 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotInfoByRoomIdCms(HttpServletRequest req, Locale locale, int companyId, int roomId)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo) req.getAttribute("user");
		companyId = accountVo.getCompanyId();

		resultMap.put("typeList",iotDao.selectIotTypeList((IotTypeVo) new IotTypeVo().setUseYn("Y")));
		resultMap.put("groupList",iotDao.selectIotGroupListByCompanyId((IotGroupVo) new IotGroupVo().setCompanyId(companyId)
																									.setLang(locale.toString())
																									.setUseYn("Y")));
		resultMap.put("controllerList",iotDao.selectIotControllerByCompanyIdAndRoomId((IotControllerVo) new IotControllerVo().setCompanyId(companyId)
																															 .setRoomId(roomId)
																															 .setUseYn("Y")));
		resultMap.put("receiverList",iotDao.selectIotReceiverByCompanyIdAndRoomId((IotReceiverVo) new IotReceiverVo().setCompanyId(companyId)
																													 .setRoomId(roomId)
																													 .setUseYn("Y")));
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		return resultMap;
	}


	/**
	 * @author 정지원
	 * @desc Iot Controller 등록 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addIotControllerTms(HttpServletRequest req, IotControllerVo iotControllerVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(StringUtils.isEmpty(iotControllerVo)) {
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//해당 MacAddress를 사용하는 기기가 있으면서, roomId가 다르다면
		ArrayList<IotControllerVo> useMacVoList = iotDao.selectIotControllerByMacAddress(iotControllerVo);
		if(useMacVoList.size()>0) {
			for (int i = 0; i < useMacVoList.size(); i++) {
				if(iotControllerVo.getRoomId() != useMacVoList.get(i).getRoomId()) {
					makeResultMsg("iot.already.use.room",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
				//해당 MacAddress와 Position을 사용하는 기기가 있다면
				if(iotControllerVo.getControllerPosition().equals(useMacVoList.get(i).getControllerPosition())) {
					makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		try {
			iotDao.insertIotController(iotControllerVo);
			makeResultMsg("common.add.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Controller 등록 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addIotControllerCms(HttpServletRequest req, IotControllerVo iotControllerVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		if(StringUtils.isEmpty(iotControllerVo)) {
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		iotControllerVo.setCompanyId(companyId);

		//해당 MacAddress를 사용하는 기기가 있으면서, roomId가 다르다면
		ArrayList<IotControllerVo> useMacVoList = iotDao.selectIotControllerByMacAddress(iotControllerVo);
		if(useMacVoList.size()>0) {
			for (int i = 0; i < useMacVoList.size(); i++) {
				if(iotControllerVo.getRoomId() != useMacVoList.get(i).getRoomId()) {
					makeResultMsg("iot.already.use.room",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
				//해당 MacAddress와 Position을 사용하는 기기가 있다면
				if(iotControllerVo.getControllerPosition().equals(useMacVoList.get(i).getControllerPosition())) {
					makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		try {
			iotDao.insertIotController(iotControllerVo);
			makeResultMsg("common.add.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Controller 수정 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateIotControllerTms(HttpServletRequest req, IotControllerVo iotControllerVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(StringUtils.isEmpty(iotControllerVo)) {
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		int iotControllerId = iotControllerVo.getIotControllerId();
		int afterCompanyId = iotControllerVo.getCompanyId();
		int afterRoomId = iotControllerVo.getRoomId();
		String afterControllerMacAddress = iotControllerVo.getControllerMacAddress();

		//중복 체크
		ArrayList<IotControllerVo> checkVoList = iotDao.selectIotControllerByMacAndPosition(iotControllerVo);
		if(checkVoList.size()>0) {
			for (int i = 0; i < checkVoList.size(); i++) {
				if(checkVoList.get(i).getIotControllerId() != iotControllerId) {
					makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		//기존 정보
		IotControllerVo before = iotDao.selectIotControllerById(iotControllerVo);
		String beforeControllerMacAddress = before.getControllerMacAddress();
		int beforeRoomId = before.getRoomId();

		ArrayList<IotVo> useIotList = iotDao.selectIotByControllerId(new IotVo().setIotControllerId(iotControllerId));
		//해당 컨트롤러를 쓰는 IOT가 있을때
		if(useIotList.size()>0) {
			for (int i = 0; i < useIotList.size(); i++) {
				//방이 변경될때
				if(useIotList.get(i).getRoomId() != afterRoomId) {
					makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
			//사용여부가 변경될때
			if(!before.getUseYn().equals(iotControllerVo.getUseYn())) {
				makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		//맥주소가 변경될때
		if(!beforeControllerMacAddress.equals(afterControllerMacAddress)) {
			//변경후 맥주소를 현재객실 + 변경할 객실이 아닌 다른 객실에서 사용할때 ->오류 =>방이 변경 되던 안돼던 체크
			ArrayList<IotControllerVo> useControllerList = iotDao.selectIotControllerByMacAddress(new IotControllerVo().setControllerMacAddress(afterControllerMacAddress));
			if(useControllerList.size()>0) {
				for (int i = 0; i < useControllerList.size(); i++) {
					int useRoomId = useControllerList.get(i).getRoomId();
					//해당 객실+이전객실이 아닌 다른 객실에 컨트롤러(맥주소를가진)가 사용되고있다면 안됌.
					if(useRoomId != beforeRoomId && useRoomId != afterRoomId) {
						makeResultMsg("iot.controller.mac.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
						return resultMap;
					}
				}
			}
		}

		//방이 변경될때 + 맥주소가 변경되지 않을때
		if(beforeRoomId != afterRoomId && beforeControllerMacAddress.equals(afterControllerMacAddress)) {
			//이전 방에 현재 맥주소를쓰는 다른 컨트롤러가 있을때
			ArrayList<IotControllerVo> useControllerOtherList = iotDao.selectIotControllerByMacAddress(new IotControllerVo().setControllerMacAddress(beforeControllerMacAddress));
			if(useControllerOtherList.size()>0) {

				//이전 맥주소를 쓰는 다른 컨트롤러들이 IOT에서 사용중일때->오류
				ArrayList<IotVo> useControllerMacList = new ArrayList<IotVo>();
				for (int i = 0; i < useControllerOtherList.size(); i++) {
					useControllerMacList.add(new IotVo().setIotControllerId(useControllerOtherList.get(i).getIotControllerId()));
					useControllerOtherList.get(i).setCompanyId(afterCompanyId).setRoomId(afterRoomId);
				}

				ArrayList<IotVo> useIotListByController = iotDao.selectIotByControllerIdList(useControllerMacList);
				//사용중인게 있다면
				if(useIotListByController.size()>0) {
					makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}

				//사용중이 아닐때->다같이 이동
				int updateResult = iotDao.updateIotControllerList(useControllerOtherList);
				if(updateResult<=0) {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		try {
			iotDao.updateIotController(iotControllerVo);
			makeResultMsg("common.update.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Controller 수정 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateIotControllerCms(HttpServletRequest req, IotControllerVo iotControllerVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		if(StringUtils.isEmpty(iotControllerVo)) {
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		iotControllerVo.setCompanyId(companyId);
		int iotControllerId = iotControllerVo.getIotControllerId();
		int afterRoomId = iotControllerVo.getRoomId();
		String afterControllerMacAddress = iotControllerVo.getControllerMacAddress();

		//중복 체크
		ArrayList<IotControllerVo> checkVoList = iotDao.selectIotControllerByMacAndPosition(iotControllerVo);
		if(checkVoList.size()>0) {
			for (int i = 0; i < checkVoList.size(); i++) {
				if(checkVoList.get(i).getIotControllerId() != iotControllerId) {
					makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		//기존 정보
		IotControllerVo before = iotDao.selectIotControllerById(iotControllerVo);
		String beforeControllerMacAddress = before.getControllerMacAddress();
		int beforeRoomId = before.getRoomId();

		ArrayList<IotVo> useIotList = iotDao.selectIotByControllerId(new IotVo().setIotControllerId(iotControllerId));
		//해당 컨트롤러를 쓰는 IOT가 있을때
		if(useIotList.size()>0) {
			for (int i = 0; i < useIotList.size(); i++) {
				//방이 변경될때
				if(useIotList.get(i).getRoomId() != afterRoomId) {
					makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
			//사용여부가 변경될때
			if(!before.getUseYn().equals(iotControllerVo.getUseYn())) {
				makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}


		//맥주소가 변경될때
		if(!beforeControllerMacAddress.equals(afterControllerMacAddress)) {
			//변경후 맥주소를 현재객실 + 변경할 객실이 아닌 다른 객실에서 사용할때 ->오류 => 방이 변경 되던 안돼던 체크
			ArrayList<IotControllerVo> useControllerList = iotDao.selectIotControllerByMacAddress(new IotControllerVo().setControllerMacAddress(afterControllerMacAddress));
			if(useControllerList.size()>0) {
				for (int i = 0; i < useControllerList.size(); i++) {
					int useRoomId = useControllerList.get(i).getRoomId();
					//해당 객실+이전객실이 아닌 다른 객실에 컨트롤러(맥주소를가진)가 사용되고있다면 안됌.
					if(useRoomId != beforeRoomId && useRoomId != afterRoomId) {
						makeResultMsg("iot.controller.mac.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
						return resultMap;
					}
				}
			}
		}

		//방이 변경될때 + 맥주소가 변경되지 않을때
		if(beforeRoomId != afterRoomId && beforeControllerMacAddress.equals(afterControllerMacAddress)) {
			//이전 방에 현재 맥주소를쓰는 다른 컨트롤러가 있을때
			ArrayList<IotControllerVo> useControllerOtherList = iotDao.selectIotControllerByMacAddress(new IotControllerVo().setControllerMacAddress(beforeControllerMacAddress));
			if(useControllerOtherList.size()>0) {

				//이전 맥주소를 쓰는 다른 컨트롤러들이 IOT에서 사용중일때->오류
				ArrayList<IotVo> useControllerMacList = new ArrayList<IotVo>();
				for (int i = 0; i < useControllerOtherList.size(); i++) {
					useControllerMacList.add(new IotVo().setIotControllerId(useControllerOtherList.get(i).getIotControllerId()));
					useControllerOtherList.get(i).setRoomId(afterRoomId);
				}

				ArrayList<IotVo> useIotListByController = iotDao.selectIotByControllerIdList(useControllerMacList);
				//사용중인게 있다면
				if(useIotListByController.size()>0) {
					makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}

				//사용중이 아닐때->다같이 이동
				int updateResult = iotDao.updateIotControllerList(useControllerOtherList);
				if(updateResult<=0) {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		try {
			iotDao.updateIotController(iotControllerVo);
			makeResultMsg("common.update.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Controller 단건삭제 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotControllerTms(HttpServletRequest req, IotControllerVo iotControllerVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(StringUtils.isEmpty(iotControllerVo)) {
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		ArrayList<IotVo> useIotList = iotDao.selectIotByControllerId(new IotVo().setIotControllerId(iotControllerVo.getIotControllerId()));
		if(useIotList.size()>0) {
			makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.deleteIotController(iotControllerVo);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Controller 단건삭제 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotControllerCms(HttpServletRequest req, IotControllerVo iotControllerVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		if(StringUtils.isEmpty(iotControllerVo)) {
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		iotControllerVo.setCompanyId(companyId);

		ArrayList<IotVo> useIotList = iotDao.selectIotByControllerId(new IotVo().setIotControllerId(iotControllerVo.getIotControllerId()));
		if(useIotList.size()>0) {
			makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.deleteIotController(iotControllerVo);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Controller 다건삭제 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotControllerListTms(HttpServletRequest req,
			ArrayList<IotControllerVo> iotControllerVoList, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(iotControllerVoList.size()==0) {
			makeResultMsg("iot.no.delete",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		ArrayList<IotControllerVo> deleteList = iotDao.selectIotControllerIdListById(iotControllerVoList);
		ArrayList<IotVo> tmpList = new ArrayList<IotVo>();
		if(deleteList.size()>0) {
			for (int i = 0; i < deleteList.size(); i++) {
				tmpList.add(new IotVo().setIotControllerId(deleteList.get(i).getIotControllerId()));
			}

			ArrayList<IotVo> useIotList = iotDao.selectIotByControllerIdList(tmpList);
			if(useIotList.size()>0) {
				makeResultMsg("iot.delete.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		try {
			iotDao.deleteIotControllerList(iotControllerVoList);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Controller 다건삭제 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotControllerListCms(HttpServletRequest req,
			ArrayList<IotControllerVo> iotControllerVoList, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		if(iotControllerVoList.size()==0) {
			makeResultMsg("iot.no.delete",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		for (int i = 0; i < iotControllerVoList.size(); i++) {
			iotControllerVoList.get(i).setCompanyId(companyId);
		}

		ArrayList<IotControllerVo> deleteList = iotDao.selectIotControllerIdListById(iotControllerVoList);
		ArrayList<IotVo> tmpList = new ArrayList<IotVo>();
		if(deleteList.size()>0) {
			for (int i = 0; i < deleteList.size(); i++) {
				tmpList.add(new IotVo().setIotControllerId(deleteList.get(i).getIotControllerId()));
			}

			ArrayList<IotVo> useIotList = iotDao.selectIotByControllerIdList(tmpList);
			if(useIotList.size()>0) {
				makeResultMsg("iot.delete.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		try {
			iotDao.deleteIotControllerList(iotControllerVoList);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}
/*IOT-Controller -END*/

/*IOT-Receiver -START*/

	/**
	 * @author 정지원
	 * @desc Iot Receiver List 조회 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotReceiverListTms(HttpServletRequest req, IotReceiverVo iotReceiverVo,
			Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		int companyId = 0;

		if(iotReceiverVo.getCurrPage() != 0) {
			currPage = iotReceiverVo.getCurrPage();
		}
		if(iotReceiverVo.getPageRow() != 0) {
			pageRow = iotReceiverVo.getPageRow();
		}
		if(!StringUtils.isEmpty(iotReceiverVo.getStartDate())) {
			startDate = iotReceiverVo.getStartDate();
		}
		if(!StringUtils.isEmpty(iotReceiverVo.getEndDate())) {
			endDate = iotReceiverVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			iotReceiverVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(iotReceiverVo.getSearchText())) {
			searchText = iotReceiverVo.getSearchText();
		}
		if(!StringUtils.isEmpty(iotReceiverVo.getUseYn())) {
			useYn = iotReceiverVo.getUseYn();
		}
		if(iotReceiverVo.getCompanyId() != 0) {
			companyId = iotReceiverVo.getCompanyId();
		}

		int total = iotDao.selectIotReceiverListCount(iotReceiverVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		iotReceiverVo.setStart((int)paging.getLimit().get("start"));
		iotReceiverVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("searchText", searchText);
		resultMap.put("useYn",useYn);

		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("iotReceiverList",iotDao.selectIotReceiverList(iotReceiverVo));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver List 조회 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotReceiverListCms(HttpServletRequest req, IotReceiverVo iotReceiverVo,
			Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		iotReceiverVo.setCompanyId(session.getCompanyId());

		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		if(iotReceiverVo.getCurrPage() != 0) {
			currPage = iotReceiverVo.getCurrPage();
		}
		if(iotReceiverVo.getPageRow() != 0) {
			pageRow = iotReceiverVo.getPageRow();
		}
		if(!StringUtils.isEmpty(iotReceiverVo.getStartDate())) {
			startDate = iotReceiverVo.getStartDate();
		}
		if(!StringUtils.isEmpty(iotReceiverVo.getEndDate())) {
			endDate = iotReceiverVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			iotReceiverVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(iotReceiverVo.getSearchText())) {
			searchText = iotReceiverVo.getSearchText();
		}
		if(!StringUtils.isEmpty(iotReceiverVo.getUseYn())) {
			useYn = iotReceiverVo.getUseYn();
		}

		int total = iotDao.selectIotReceiverListCount(iotReceiverVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		iotReceiverVo.setStart((int)paging.getLimit().get("start"));
		iotReceiverVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("searchText", searchText);
		resultMap.put("useYn",useYn);

		resultMap.put("iotReceiverList",iotDao.selectIotReceiverList(iotReceiverVo));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 등록페이지 정보조회Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotReceiverWriteTms(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 수정페이지 정보조회 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotReceiverWriteTms(HttpServletRequest req, int iotReceiverId, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		IotReceiverVo iotReceiverVo = iotDao.selectIotReceiverById(new IotReceiverVo().setIotReceiverId(iotReceiverId));
		resultMap.put("iotReceiver",iotReceiverVo);
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(iotReceiverVo.getCompanyId()).setUseYn("Y")));
		return resultMap;
	}


	/**
	 * @author 정지원
	 * @desc Iot Receiver 등록페이지 정보조회 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotReceiverWriteCms(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo accountVo = (AccountVo) req.getAttribute("user");
		int companyId = accountVo.getCompanyId();
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(companyId).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 수정페이지 정보조회 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotReceiverWriteCms(HttpServletRequest req, int iotReceiverId, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo accountVo = (AccountVo) req.getAttribute("user");
		int companyId = accountVo.getCompanyId();
		resultMap.put("iotReceiver",iotDao.selectIotReceiverById(new IotReceiverVo().setIotReceiverId(iotReceiverId)));
		resultMap.put("roomList", roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(companyId).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 등록 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addIotReceiverTms(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(StringUtils.isEmpty(iotReceiverVo)) {
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//해당 MacAddress를 사용하는 기기가 있으면서, roomId가 다르다면
		ArrayList<IotReceiverVo> useMacVoList = iotDao.selectIotReceiverByMacAddress(iotReceiverVo);
		if(useMacVoList.size()>0) {
			for (int i = 0; i < useMacVoList.size(); i++) {
				if(iotReceiverVo.getRoomId() != useMacVoList.get(i).getRoomId()) {
					makeResultMsg("iot.already.use.room",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
				//해당 MacAddress와 Position을 사용하는 기기가 있다면
				if(iotReceiverVo.getReceiverPosition().equals(useMacVoList.get(i).getReceiverPosition())) {
					makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		try {
			iotDao.insertIotReceiver(iotReceiverVo);
			makeResultMsg("common.add.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 등록 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addIotReceiverCms(HttpServletRequest req, IotReceiverVo iotReceiverVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		if(StringUtils.isEmpty(iotReceiverVo)) {
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		iotReceiverVo.setCompanyId(companyId);

		//해당 MacAddress를 사용하는 기기가 있으면서, roomId가 다르다면
		ArrayList<IotReceiverVo> useMacVoList = iotDao.selectIotReceiverByMacAddress(iotReceiverVo);
		if(useMacVoList.size()>0) {
			for (int i = 0; i < useMacVoList.size(); i++) {
				if(iotReceiverVo.getRoomId() != useMacVoList.get(i).getRoomId()) {
					makeResultMsg("iot.already.use.room",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
				//해당 MacAddress와 Position을 사용하는 기기가 있다면
				if(iotReceiverVo.getReceiverPosition().equals(useMacVoList.get(i).getReceiverPosition())) {
					makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		try {
			iotDao.insertIotReceiver(iotReceiverVo);
			makeResultMsg("common.add.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 수정 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateIotReceiverTms(HttpServletRequest req, IotReceiverVo iotReceiverVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(StringUtils.isEmpty(iotReceiverVo)) {
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		int iotReceiverId = iotReceiverVo.getIotReceiverId();
		int afterCompanyId = iotReceiverVo.getCompanyId();
		int afterRoomId = iotReceiverVo.getRoomId();
		String afterReceiverMacAddress = iotReceiverVo.getReceiverMacAddress();

		//중복 체크
		ArrayList<IotReceiverVo> checkVoList = iotDao.selectIotReceiverByMacAndPosition(iotReceiverVo);
		if(checkVoList.size()>0) {
			for (int i = 0; i < checkVoList.size(); i++) {
				if(checkVoList.get(i).getIotReceiverId() != iotReceiverId) {
					makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		//기존 정보
		IotReceiverVo before = iotDao.selectIotReceiverById(iotReceiverVo);
		String beforeReceiverMacAddress = before.getReceiverMacAddress();
		int beforeRoomId = before.getRoomId();

		ArrayList<IotVo> useIotList = iotDao.selectIotByReceiverId(new IotVo().setIotReceiverId(iotReceiverId));
		//해당 리시버를 쓰는 IOT가 있을때
		if(useIotList.size()>0) {
			for (int i = 0; i < useIotList.size(); i++) {
				//방이 변경될때
				if(useIotList.get(i).getRoomId() != afterRoomId) {
					makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
			//사용여부가 변경될때
			if(!before.getUseYn().equals(iotReceiverVo.getUseYn())) {
				makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		//맥주소가 변경될때
		if(!beforeReceiverMacAddress.equals(afterReceiverMacAddress)) {
			//변경후 맥주소를 현재객실 + 변경할 객실이 아닌 다른 객실에서 사용할때 ->오류 =>방이 변경 되던 안돼던 체크
			ArrayList<IotReceiverVo> useReceiverList = iotDao.selectIotReceiverByMacAddress(new IotReceiverVo().setReceiverMacAddress(afterReceiverMacAddress));
			if(useReceiverList.size()>0) {
				for (int i = 0; i < useReceiverList.size(); i++) {
					int useRoomId = useReceiverList.get(i).getRoomId();
					//해당 객실+이전객실이 아닌 다른 객실에 리시버(맥주소를가진)가 사용되고있다면 안됌.
					if(useRoomId != beforeRoomId && useRoomId != afterRoomId) {
						makeResultMsg("iot.receiver.mac.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
						return resultMap;
					}
				}
			}
		}

		//방이 변경될때 + 맥주소가 변경되지 않을때
		if(beforeRoomId != afterRoomId && beforeReceiverMacAddress.equals(afterReceiverMacAddress)) {
			//이전 방에 현재 맥주소를쓰는 다른 리시버가 있을때
			ArrayList<IotReceiverVo> useReceiverOtherList = iotDao.selectIotReceiverByMacAddress(new IotReceiverVo().setReceiverMacAddress(beforeReceiverMacAddress));
			if(useReceiverOtherList.size()>0) {

				//이전 맥주소를 쓰는 다른 컨트롤러들이 IOT에서 사용중일때->오류
				ArrayList<IotVo> useReceiverMacList = new ArrayList<IotVo>();
				for (int i = 0; i < useReceiverOtherList.size(); i++) {
					useReceiverMacList.add(new IotVo().setIotReceiverId(useReceiverOtherList.get(i).getIotReceiverId()));
					useReceiverOtherList.get(i).setCompanyId(afterCompanyId).setRoomId(afterRoomId);
				}

				ArrayList<IotVo> useIotListByReceiver = iotDao.selectIotByReceiverIdList(useReceiverMacList);
				//사용중인게 있다면
				if(useIotListByReceiver.size()>0) {
					makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}

				//사용중이 아닐때->다같이 이동
				try {
					iotDao.updateIotReceiverList(useReceiverOtherList);
				}catch(Exception e) {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		try {
			iotDao.updateIotReceiver(iotReceiverVo);
			makeResultMsg("common.update.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 수정 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateIotReceiverCms(HttpServletRequest req, IotReceiverVo iotReceiverVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		if(StringUtils.isEmpty(iotReceiverVo)) {
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		iotReceiverVo.setCompanyId(companyId);
		int iotReceiverId = iotReceiverVo.getIotReceiverId();
		int afterRoomId = iotReceiverVo.getRoomId();
		String afterReceiverMacAddress = iotReceiverVo.getReceiverMacAddress();

		//중복 체크
		ArrayList<IotReceiverVo> checkVoList = iotDao.selectIotReceiverByMacAndPosition(iotReceiverVo);
		if(checkVoList.size()>0) {
			for (int i = 0; i < checkVoList.size(); i++) {
				if(checkVoList.get(i).getIotReceiverId() != iotReceiverId) {
					makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		//기존 정보
		IotReceiverVo before = iotDao.selectIotReceiverById(iotReceiverVo);
		String beforeReceiverMacAddress = before.getReceiverMacAddress();
		int beforeRoomId = before.getRoomId();

		ArrayList<IotVo> useIotList = iotDao.selectIotByReceiverId(new IotVo().setIotReceiverId(iotReceiverId));
		//해당 리시버를 쓰는 IOT가 있을때
		if(useIotList.size()>0) {
			for (int i = 0; i < useIotList.size(); i++) {
				//방이 변경될때
				if(useIotList.get(i).getRoomId() != afterRoomId) {
					makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
			//사용여부가 변경될때
			if(!before.getUseYn().equals(iotReceiverVo.getUseYn())) {
				makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		//맥주소가 변경될때
		if(!beforeReceiverMacAddress.equals(afterReceiverMacAddress)) {
			//변경후 맥주소를 현재객실 + 변경할 객실이 아닌 다른 객실에서 사용할때 ->오류 => 방이 변경 되던 안돼던 체크
			ArrayList<IotReceiverVo> useReceiverList = iotDao.selectIotReceiverByMacAddress(new IotReceiverVo().setReceiverMacAddress(afterReceiverMacAddress));
			if(useReceiverList.size()>0) {
				for (int i = 0; i < useReceiverList.size(); i++) {
					int useRoomId = useReceiverList.get(i).getRoomId();
					//해당 객실+이전객실이 아닌 다른 객실에 리시버(맥주소를가진)가 사용되고있다면 안됌.
					if(useRoomId != beforeRoomId && useRoomId != afterRoomId) {
						makeResultMsg("iot.receiver.mac.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
						return resultMap;
					}
				}
			}
		}

		//방이 변경될때 + 맥주소가 변경되지 않을때
		if(beforeRoomId != afterRoomId && beforeReceiverMacAddress.equals(afterReceiverMacAddress)) {
			//이전 방에 현재 맥주소를쓰는 다른 리시버가 있을때
			ArrayList<IotReceiverVo> useReceiverOtherList = iotDao.selectIotReceiverByMacAddress(new IotReceiverVo().setReceiverMacAddress(beforeReceiverMacAddress));
			if(useReceiverOtherList.size()>0) {

				//이전 맥주소를 쓰는 다른 컨트롤러들이 IOT에서 사용중일때->오류
				ArrayList<IotVo> useReceiverMacList = new ArrayList<IotVo>();
				for (int i = 0; i < useReceiverOtherList.size(); i++) {
					useReceiverMacList.add(new IotVo().setIotReceiverId(useReceiverOtherList.get(i).getIotReceiverId()));
					useReceiverOtherList.get(i).setRoomId(afterRoomId);
				}

				ArrayList<IotVo> useIotListByReceiver = iotDao.selectIotByReceiverIdList(useReceiverMacList);
				//사용중인게 있다면
				if(useIotListByReceiver.size()>0) {
					makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
				try {
					//사용중이 아닐때->다같이 이동
					iotDao.updateIotReceiverList(useReceiverOtherList);
				}catch(Exception e) {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}
		try {
			iotDao.updateIotReceiver(iotReceiverVo);
			makeResultMsg("common.update.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 단건삭제 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotReceiverTms(HttpServletRequest req, IotReceiverVo iotReceiverVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(StringUtils.isEmpty(iotReceiverVo)) {
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		ArrayList<IotVo> useIotList = iotDao.selectIotByReceiverId(new IotVo().setIotReceiverId(iotReceiverVo.getIotReceiverId()));
		if(useIotList.size()>0) {
			makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.deleteIotReceiver(iotReceiverVo);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;

	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 단건삭제 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotReceiverCms(HttpServletRequest req, IotReceiverVo iotReceiverVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		if(StringUtils.isEmpty(iotReceiverVo)) {
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		iotReceiverVo.setCompanyId(companyId);

		ArrayList<IotVo> useIotList = iotDao.selectIotByReceiverId(new IotVo().setIotReceiverId(iotReceiverVo.getIotReceiverId()));

		if(useIotList.size()>0) {
			makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.deleteIotReceiver(iotReceiverVo);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;

	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 다건삭제 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotReceiverListTms(HttpServletRequest req,
			ArrayList<IotReceiverVo> iotReceiverVoList, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(iotReceiverVoList.size()==0) {
			makeResultMsg("iot.no.delete",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		ArrayList<IotReceiverVo> deleteList = iotDao.selectIotReceiverIdListById(iotReceiverVoList);
		ArrayList<IotVo> tmpList = new ArrayList<IotVo>();
		if(deleteList.size()>0) {
			for (int i = 0; i < deleteList.size(); i++) {
				tmpList.add(new IotVo().setIotReceiverId(deleteList.get(i).getIotReceiverId()));
			}

			ArrayList<IotVo> useIotList = iotDao.selectIotByReceiverIdList(tmpList);
			if(useIotList.size()>0) {
				makeResultMsg("iot.delete.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		try {
			iotDao.deleteIotReceiverList(iotReceiverVoList);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Receiver 다건삭제 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotReceiverListCms(HttpServletRequest req,
			ArrayList<IotReceiverVo> iotReceiverVoList, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");

		if(iotReceiverVoList.size()==0) {
			makeResultMsg("iot.no.delete",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		for (int i = 0; i < iotReceiverVoList.size(); i++) {
			iotReceiverVoList.get(i).setCompanyId(session.getCompanyId());
		}

		ArrayList<IotReceiverVo> deleteList = iotDao.selectIotReceiverIdListById(iotReceiverVoList);
		ArrayList<IotVo> tmpList = new ArrayList<IotVo>();
		if(deleteList.size()>0) {
			for (int i = 0; i < deleteList.size(); i++) {
				tmpList.add(new IotVo().setIotReceiverId(deleteList.get(i).getIotReceiverId()));
			}

			ArrayList<IotVo> useIotList = iotDao.selectIotByReceiverIdList(tmpList);
			if(useIotList.size()>0) {
				makeResultMsg("iot.delete.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}
		try {
			iotDao.deleteIotReceiverList(iotReceiverVoList);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}
	/*IOT-Receiver -END*/

	/*IOT-Group -START*/

	/**
	 * @author 정지원
	 * @desc Iot Group List 조회 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotGroupListTms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		int companyId = 0;

		if(iotGroupVo.getCurrPage() != 0) {
			currPage = iotGroupVo.getCurrPage();
		}
		if(iotGroupVo.getPageRow() != 0) {
			pageRow = iotGroupVo.getPageRow();
		}
		if(!StringUtils.isEmpty(iotGroupVo.getStartDate())) {
			startDate = iotGroupVo.getStartDate();
		}
		if(!StringUtils.isEmpty(iotGroupVo.getEndDate())) {
			endDate = iotGroupVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			iotGroupVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(iotGroupVo.getSearchText())) {
			searchText = iotGroupVo.getSearchText();
		}
		if(!StringUtils.isEmpty(iotGroupVo.getUseYn())) {
			useYn = iotGroupVo.getUseYn();
		}
		if(iotGroupVo.getCompanyId() != 0) {
			companyId = iotGroupVo.getCompanyId();
		}

		int total = iotDao.selectIotGroupListCount(iotGroupVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		iotGroupVo.setStart((int)paging.getLimit().get("start"));
		iotGroupVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("searchText", searchText);
		resultMap.put("useYn",useYn);

		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("iotGroupList",iotDao.selectIotGroupList(iotGroupVo));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group List 조회 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotGroupListCms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		iotGroupVo.setCompanyId(session.getCompanyId());

		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		if(iotGroupVo.getCurrPage() != 0) {
			currPage = iotGroupVo.getCurrPage();
		}
		if(iotGroupVo.getPageRow() != 0) {
			pageRow = iotGroupVo.getPageRow();
		}
		if(!StringUtils.isEmpty(iotGroupVo.getStartDate())) {
			startDate = iotGroupVo.getStartDate();
		}
		if(!StringUtils.isEmpty(iotGroupVo.getEndDate())) {
			endDate = iotGroupVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			iotGroupVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(iotGroupVo.getSearchText())) {
			searchText = iotGroupVo.getSearchText();
		}
		if(!StringUtils.isEmpty(iotGroupVo.getUseYn())) {
			useYn = iotGroupVo.getUseYn();
		}

		int total = iotDao.selectIotGroupListCount(iotGroupVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		iotGroupVo.setStart((int)paging.getLimit().get("start"));
		iotGroupVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("searchText", searchText);
		resultMap.put("useYn",useYn);

		resultMap.put("iotGroupList",iotDao.selectIotGroupList(iotGroupVo));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 등록페이지정보 조회 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotGroupWriteTms(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 등록페이지정보 조회  Tms
	 */
	@Override
	public HashMap<String, Object> getIotGroupWriteTms(HttpServletRequest req, int iotGroupId, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		IotGroupVo iotGroupVo = iotDao.selectIotGroupById(new IotGroupVo().setIotGroupId(iotGroupId));
		resultMap.put("iotGroup",iotGroupVo);
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 수정페이지정보 조회  Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotGroupWriteCms(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		CompanyVo companyVo = companyDao.selectCompany(new CompanyVo().setCompanyId(session.getCompanyId()));
		resultMap.put("companyVo",companyVo);
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 수정조회  Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotGroupWriteCms(HttpServletRequest req, int iotGroupId, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		IotGroupVo iotGroupVo = iotDao.selectIotGroupById(new IotGroupVo().setIotGroupId(iotGroupId));
		resultMap.put("iotGroup",iotGroupVo);
		CompanyVo companyVo = companyDao.selectCompany(new CompanyVo().setCompanyId(session.getCompanyId()));
		resultMap.put("companyVo",companyVo);
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 등록 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addIotGroupTms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotGroupVo)){
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//그룹코드 사용중인지 확인
		ArrayList<IotGroupVo> useGroupList = iotDao.selectIotGroupByCode(iotGroupVo);
		if(useGroupList.size()>0) {
			makeResultMsg("iot.groupCode.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.insertIotGroup(iotGroupVo);
			makeResultMsg("common.add.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 등록  Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addIotGroupCms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		iotGroupVo.setCompanyId(session.getCompanyId());

		if(StringUtils.isEmpty(iotGroupVo)){
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//그룹코드 사용중인지 확인
		ArrayList<IotGroupVo> useGroupList = iotDao.selectIotGroupByCode(iotGroupVo);
		if(useGroupList.size()>0) {
			makeResultMsg("iot.groupCode.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.insertIotGroup(iotGroupVo);
			makeResultMsg("common.add.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 수정  Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateIotGroupTms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotGroupVo)) {
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//기존 코드
		IotGroupVo beforeVo = iotDao.selectIotGroupById(iotGroupVo);

		//그룹코드 사용중인지 확인
		if(!iotGroupVo.getIotGroupCode().equals(beforeVo.getIotGroupCode())) {
			ArrayList<IotGroupVo> useGroupList = iotDao.selectIotGroupByCode(iotGroupVo);
			if(useGroupList.size()>0) {
				makeResultMsg("iot.groupCode.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		//가맹점 및 사용여부, 그룹코드가 변경될시
		if(!beforeVo.getIotGroupCode().equals(iotGroupVo.getIotGroupCode()) || beforeVo.getCompanyId() != iotGroupVo.getCompanyId() || !beforeVo.getUseYn().equals(iotGroupVo.getUseYn())) {
			//사용중인 IOT 가 있는지 체크
			ArrayList<IotVo> useIotList = iotDao.selectIotByGroupId(new IotVo().setIotGroupId(iotGroupVo.getIotGroupId()));
			if(useIotList.size()>0) {
				makeResultMsg("iot.group.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		//연결기기 갯수 변경될시
		if(beforeVo.getIotGroupCount()!= iotGroupVo.getIotGroupCount()) {
			ArrayList<IotVo> useIotList = iotDao.selectIotByGroupId(new IotVo().setIotGroupId(iotGroupVo.getIotGroupId()));
			if(iotGroupVo.getIotGroupCount() < useIotList.size()){
				makeResultMsg("iot.over.groupCount",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		try {
			iotDao.updateIotGroup(iotGroupVo);
			makeResultMsg("common.update.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 수정  Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateIotGroupCms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		if(StringUtils.isEmpty(iotGroupVo)) {
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		iotGroupVo.setCompanyId(session.getCompanyId());

		//기존 코드
		IotGroupVo beforeVo = iotDao.selectIotGroupById(iotGroupVo);

		//그룹코드 사용중인지 확인
		if(!iotGroupVo.getIotGroupCode().equals(beforeVo.getIotGroupCode())) {
			ArrayList<IotGroupVo> useGroupList = iotDao.selectIotGroupByCode(iotGroupVo);
			if(useGroupList.size()>0) {
				makeResultMsg("iot.groupCode.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		//가맹점 및 사용여부, 그룹코드가 변경될시
		if(!beforeVo.getIotGroupCode().equals(iotGroupVo.getIotGroupCode()) || beforeVo.getCompanyId() != iotGroupVo.getCompanyId() || !beforeVo.getUseYn().equals(iotGroupVo.getUseYn())) {
			//사용중인 IOT 가 있는지 체크
			ArrayList<IotVo> useIotList = iotDao.selectIotByGroupId(new IotVo().setIotGroupId(iotGroupVo.getIotGroupId()));
			if(useIotList.size()>0) {
				makeResultMsg("iot.group.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		//연결기기 갯수 변경될시
		if(beforeVo.getIotGroupCount()!= iotGroupVo.getIotGroupCount()) {
			ArrayList<IotVo> useIotList = iotDao.selectIotByGroupId(new IotVo().setIotGroupId(iotGroupVo.getIotGroupId()));
			if(iotGroupVo.getIotGroupCount() < useIotList.size()){
				makeResultMsg("iot.over.groupCount",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		try {
			iotDao.updateIotGroup(iotGroupVo);
			makeResultMsg("common.update.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 단건 삭제 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotGroupTms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(StringUtils.isEmpty(iotGroupVo)) {
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//사용중인 IOT 가 있는지 체크
		ArrayList<IotVo> useIotList = iotDao.selectIotByGroupId(new IotVo().setIotGroupId(iotGroupVo.getIotGroupId()));
		if(useIotList.size()>0) {
			makeResultMsg("iot.group.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.deleteIotGroup(iotGroupVo);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 단건 삭제 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotGroupCms(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		if(StringUtils.isEmpty(iotGroupVo)) {
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		iotGroupVo.setCompanyId(session.getCompanyId());

		//사용중인 IOT 가 있는지 체크
		ArrayList<IotVo> useIotList = iotDao.selectIotByGroupId(new IotVo().setIotGroupId(iotGroupVo.getIotGroupId()));
		if(useIotList.size()>0) {
			makeResultMsg("iot.group.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.deleteIotGroup(iotGroupVo);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;

	}

	/**
	 * @author 정지원
	 * @desc Iot Group 다건 삭제 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotGroupListTms(HttpServletRequest req, ArrayList<IotGroupVo> iotGroupVoList,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		if(iotGroupVoList.size()==0) {
			makeResultMsg("iot.no.delete",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		ArrayList<IotGroupVo> deleteList = iotDao.selectIotGroupIdListById(iotGroupVoList);
		ArrayList<IotVo> tmpList = new ArrayList<IotVo>();
		if(deleteList.size()>0) {
			for (int i = 0; i < deleteList.size(); i++) {
				tmpList.add(new IotVo().setIotGroupId(deleteList.get(i).getIotGroupId()));
			}

			ArrayList<IotVo> useIotList = iotDao.selectIotByGroupIdList(tmpList);
			if(useIotList.size()>0) {
				makeResultMsg("iot.delete.group.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}


		try {
			iotDao.deleteIotGroupList(iotGroupVoList);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 다건 삭제 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotGroupListCms(HttpServletRequest req, ArrayList<IotGroupVo> iotGroupVoList,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");

		if(iotGroupVoList.size()==0) {
			makeResultMsg("iot.no.delete",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		for (int i = 0; i < iotGroupVoList.size(); i++) {
			iotGroupVoList.get(i).setCompanyId(session.getCompanyId());
		}

		ArrayList<IotGroupVo> deleteList = iotDao.selectIotGroupIdListById(iotGroupVoList);
		ArrayList<IotVo> tmpList = new ArrayList<IotVo>();
		if(deleteList.size()>0) {
			for (int i = 0; i < deleteList.size(); i++) {
				tmpList.add(new IotVo().setIotGroupId(deleteList.get(i).getIotGroupId()));
			}

			ArrayList<IotVo> useIotList = iotDao.selectIotByGroupIdList(tmpList);
			if(useIotList.size()>0) {
				makeResultMsg("iot.delete.group.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		try {
			iotDao.deleteIotGroupList(iotGroupVoList);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Group 조회
	 */
	@Override
	public HashMap<String, Object> getIotGroupById(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		IotGroupVo iotGroup = iotDao.selectIotGroupById(iotGroupVo);
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("iotGroup",iotGroup);
		return resultMap;
	}

	/*IOT-Group -END*/


	/*IOT-TypeAttr -START*/

	/**
	 * @author 정지원
	 * @desc Iot Type & TypeAttr 조회
	 */
	@Override
	public HashMap<String, Object> getIotTypeAttrList(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		ArrayList<IotTypeAttrVo> iotTypeAttrList = iotDao.selectIotTypeAttrList((IotTypeAttrVo) new IotTypeAttrVo());
		ArrayList<IotTypeVo> iotTypeList = iotDao.selectIotTypeList(new IotTypeVo());
		resultMap.put("iotTypeAttrList",iotTypeAttrList);
		resultMap.put("iotTypeList",iotTypeList);
		return resultMap;
	}


	/**
	 * @author 정지원
	 * @desc Iot TypeAttr 등록
	 */
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addIotTypeAttr(HttpServletRequest req, IotTypeAttrVo iotTypeAttrVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotTypeAttrVo)) {
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//타입코드 중복 체크
		IotTypeAttrVo useTypeAttrVo = iotDao.selectIotTypeAttrByIdAndCode(new IotTypeAttrVo().setIotTypeAttrCode(iotTypeAttrVo.getIotTypeAttrCode()));
		if(!StringUtils.isEmpty(useTypeAttrVo) && useTypeAttrVo.getIotTypeAttrCode().equals(iotTypeAttrVo.getIotTypeAttrCode())) {
			makeResultMsg("iot.typeCode.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.insertIotTypeAttr(iotTypeAttrVo);
			makeResultMsg("common.add.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot TypeAttr 수정
	 */
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateIotTypeAttr(HttpServletRequest req, IotTypeAttrVo iotTypeAttrVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotTypeAttrVo)) {
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//기존 정보
		ArrayList<IotTypeVo> useTypeList = iotDao.selectIotTypeByAttrId(new IotTypeVo().setIotTypeAttrId(iotTypeAttrVo.getIotTypeAttrId()));
		IotTypeAttrVo before = iotDao.selectIotTypeAttrByIdAndCode(iotTypeAttrVo);
		//사용여부 변경시 체크
		if(useTypeList.size()>0 && !before.getUseYn().equals(iotTypeAttrVo.getUseYn())) {
			makeResultMsg("iot.typeCode.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.updateIotTypeAttr(iotTypeAttrVo);
			makeResultMsg("common.update.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot TypeAttr 삭제
	 */
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotTypeAttr(HttpServletRequest req, IotTypeAttrVo iotTypeAttrVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotTypeAttrVo)){
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}

		ArrayList<IotTypeVo> useTypeVoList = iotDao.selectIotTypeByAttrId((IotTypeVo) new IotTypeVo().setIotTypeAttrId(iotTypeAttrVo.getIotTypeAttrId()));

		//해당 ATTR을 사용하고있는 Type이 없으면
		if(useTypeVoList.size()>0) {
			makeResultMsg("iot.typeCode.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.deleteIotTypeAttr(iotTypeAttrVo);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}
	/*IOT-TypeAttr -END*/


	/*IOT-Type -START*/

	/**
	 * @author 정지원
	 * @desc Iot Type 조회
	 */
	@Override
	public HashMap<String, Object> getIotTypeAttrListById(HttpServletRequest req, IotTypeVo iotTypeVo,Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		IotTypeVo attrInfo = iotDao.selectIotTypeByIdAndCode(iotTypeVo);
		resultMap.put("result",Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("attrInfo",attrInfo);
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Type 등록
	 */
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addIotType(HttpServletRequest req, IotTypeVo iotTypeVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotTypeVo)) {
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}

		//타입코드 중복 체크
		IotTypeVo useTypeVo = iotDao.selectIotTypeByIdAndCode(new IotTypeVo().setIotTypeCode(iotTypeVo.getIotTypeCode()));
		if(!StringUtils.isEmpty(useTypeVo) && useTypeVo.getIotTypeCode().equals(iotTypeVo.getIotTypeCode())) {
			makeResultMsg("iot.typeCode.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.insertIotType(iotTypeVo);
			makeResultMsg("common.add.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Type 수정
	 */
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateIotType(HttpServletRequest req, IotTypeVo iotTypeVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotTypeVo)) {
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}

		//현재 타입을 사용하고있는 IOT 가 있다면?
		ArrayList<IotVo> useIotList = iotDao.selectIotByTypeId(new IotVo().setIotTypeId(iotTypeVo.getIotTypeId()));
		IotTypeVo before = iotDao.selectIotTypeByIdAndCode(iotTypeVo);

		if(useIotList.size()>0 && !before.getUseYn().equals(iotTypeVo.getUseYn())) {
			makeResultMsg("iot.code.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.updateIotType(iotTypeVo);
			makeResultMsg("common.update.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Type 삭제
	 */
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotType(HttpServletRequest req, IotTypeVo iotTypeVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotTypeVo)){
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}

		ArrayList<IotVo> useIotList = iotDao.selectIotByTypeId(new IotVo().setIotTypeId(iotTypeVo.getIotTypeId()));

		if(useIotList.size()>0) {
			makeResultMsg("iot.code.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.deleteIotType(iotTypeVo);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}
	/*IOT-Type -END*/


	/*IOT -START*/

	/**
	 * @author 정지원
	 * @desc Iot List조회 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotListTms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		int companyId = 0;

		if(iotVo.getCurrPage() != 0) {
			currPage = iotVo.getCurrPage();
		}
		if(iotVo.getPageRow() != 0) {
			pageRow = iotVo.getPageRow();
		}
		if(!StringUtils.isEmpty(iotVo.getStartDate())) {
			startDate = iotVo.getStartDate();
		}
		if(!StringUtils.isEmpty(iotVo.getEndDate())) {
			endDate = iotVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			iotVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(iotVo.getSearchText())) {
			searchText = iotVo.getSearchText();
		}
		if(!StringUtils.isEmpty(iotVo.getUseYn())) {
			useYn = iotVo.getUseYn();
		}
		if(iotVo.getCompanyId() != 0) {
			companyId = iotVo.getCompanyId();
		}

		int total = iotDao.selectIotListCount(iotVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		iotVo.setStart((int)paging.getLimit().get("start"));
		iotVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("searchText", searchText);
		resultMap.put("useYn",useYn);

		resultMap.put("locale",locale);
		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("iotList",iotDao.selectIotList(iotVo));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot List조회 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotListCms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo accountVo = (AccountVo) req.getAttribute("user");
		iotVo.setCompanyId(accountVo.getCompanyId());

		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		if(iotVo.getCurrPage() != 0) {
			currPage = iotVo.getCurrPage();
		}
		if(iotVo.getPageRow() != 0) {
			pageRow = iotVo.getPageRow();
		}
		if(!StringUtils.isEmpty(iotVo.getStartDate())) {
			startDate = iotVo.getStartDate();
		}
		if(!StringUtils.isEmpty(iotVo.getEndDate())) {
			endDate = iotVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			iotVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(iotVo.getSearchText())) {
			searchText = iotVo.getSearchText();
		}
		if(!StringUtils.isEmpty(iotVo.getUseYn())) {
			useYn = iotVo.getUseYn();
		}

		int total = iotDao.selectIotListCount(iotVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		iotVo.setStart((int)paging.getLimit().get("start"));
		iotVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("searchText", searchText);
		resultMap.put("useYn",useYn);

		resultMap.put("locale",locale);
		resultMap.put("iotList",iotDao.selectIotList(iotVo));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot 수정페이지 이동정보 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotWriteTms(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("typeList",iotDao.selectIotTypeList((IotTypeVo) new IotTypeVo().setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot 수정페이지 정보 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotWriteTms(HttpServletRequest req, int iotId, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		IotVo iotVo = iotDao.selectIotById(new IotVo().setIotId(iotId));
		int companyId = iotVo.getCompanyId();
		int roomId = iotVo.getRoomId();

		resultMap.put("iot",iotVo);
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("roomList",roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(companyId).setUseYn("Y")));
		resultMap.put("typeList",iotDao.selectIotTypeList((IotTypeVo) new IotTypeVo().setUseYn("Y")));
		resultMap.put("groupList",iotDao.selectIotGroupListByCompanyId((IotGroupVo) new IotGroupVo().setCompanyId(companyId).setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("controllerList",iotDao.selectIotControllerByCompanyIdAndRoomId((IotControllerVo) new IotControllerVo().setCompanyId(companyId).setRoomId(roomId).setUseYn("Y")));
		resultMap.put("receiverList",iotDao.selectIotReceiverByCompanyIdAndRoomId((IotReceiverVo) new IotReceiverVo().setCompanyId(companyId).setRoomId(roomId).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot 수정페이지 이동정보 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotWriteCms(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		resultMap.put("roomList",roomDao.selectRoomListByCompanyId(new RoomVo().setCompanyId(session.getCompanyId())));
		resultMap.put("typeList",iotDao.selectIotTypeList((IotTypeVo) new IotTypeVo().setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot 수정페이지 정보 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotWriteCms(HttpServletRequest req, int iotId, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");
		int companyId = session.getCompanyId();

		IotVo iotVo = iotDao.selectIotById(new IotVo().setIotId(iotId));
		int roomId = iotVo.getRoomId();

		resultMap.put("iot",iotVo);
		resultMap.put("companyList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		resultMap.put("roomList",roomDao.selectRoomListByCompanyId((RoomVo) new RoomVo().setCompanyId(companyId).setUseYn("Y")));
		resultMap.put("typeList",iotDao.selectIotTypeList((IotTypeVo) new IotTypeVo().setUseYn("Y")));
		resultMap.put("groupList",iotDao.selectIotGroupListByCompanyId((IotGroupVo) new IotGroupVo().setCompanyId(companyId).setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("controllerList",iotDao.selectIotControllerByCompanyIdAndRoomId((IotControllerVo) new IotControllerVo().setCompanyId(companyId).setRoomId(roomId).setUseYn("Y")));
		resultMap.put("receiverList",iotDao.selectIotReceiverByCompanyIdAndRoomId((IotReceiverVo) new IotReceiverVo().setCompanyId(companyId).setRoomId(roomId).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot 등록 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addIotTms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotVo)) {
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		IotVo useIot = iotDao.selectIotByControllerAndReceiver(iotVo);
		//중복검사
		//컨트롤러+리시버 조합 중복검사
		if(!StringUtils.isEmpty(useIot) && iotVo.getIotId() != useIot.getIotId()) {
			makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}
		//사용중인 컨트롤러 / 사용중인 리시버 체크
		int controllerId = iotVo.getIotControllerId();
		int receiverId = iotVo.getIotReceiverId();
		ArrayList<IotVo> useController = iotDao.selectIotByControllerId(new IotVo().setIotControllerId(controllerId));
		ArrayList<IotVo> useReceiver = iotDao.selectIotByReceiverId(new IotVo().setIotReceiverId(receiverId));

		if(useController.size()>0) {
			makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}
		if(useReceiver.size()>0) {
			makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//그룹아이디에 물린 가능한 갯수이상 IOT가 등록됬는지. groupId를 쓰고있는 IOT 갯수와 해당 그룹아이디의 COUNT 를 비교
		ArrayList<IotVo> useIotList = iotDao.selectIotByGroupId(new IotVo().setIotGroupId(iotVo.getIotGroupId()).setRoomId(iotVo.getRoomId()));
		if(useIotList.size()==iotVo.getIotGroupCount()) {
			makeResultMsg("iot.over.groupCount",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.insertIot(iotVo);
			makeResultMsg("common.add.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot 등록 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addIotCms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		if(StringUtils.isEmpty(iotVo)) {
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}
		iotVo.setCompanyId(session.getCompanyId());


		//그룹아이디에 물린 가능한 갯수이상 IOT가 등록됬는지. groupId를 쓰고있는 IOT 갯수와 해당 그룹아이디의 COUNT 를 비교
		ArrayList<IotVo> useIotList = iotDao.selectIotByGroupId(new IotVo().setIotGroupId(iotVo.getIotGroupId()).setRoomId(iotVo.getRoomId()));
		if(useIotList.size()==iotVo.getIotGroupCount()) {
			makeResultMsg("iot.over.groupCount",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		IotVo useIot = iotDao.selectIotByControllerAndReceiver(iotVo);
		//중복검사
		//컨트롤러+리시버 조합 중복검사
		if(!StringUtils.isEmpty(useIot) && iotVo.getIotId() != useIot.getIotId()) {
			makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//사용중인 컨트롤러 / 사용중인 리시버 체크
		int controllerId = iotVo.getIotControllerId();
		int receiverId = iotVo.getIotReceiverId();
		ArrayList<IotVo> useController = iotDao.selectIotByControllerId(new IotVo().setIotControllerId(controllerId));
		ArrayList<IotVo> useReceiver = iotDao.selectIotByReceiverId(new IotVo().setIotReceiverId(receiverId));

		if(useController.size()>0) {
			makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}
		if(useReceiver.size()>0) {
			makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.insertIot(iotVo);
			makeResultMsg("common.add.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.add.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}
	/*IOT -END*/

	/**
	 * @author 정지원
	 * @desc Iot 수정 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateIotTms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotVo)) {
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		IotVo useIot = iotDao.selectIotByControllerAndReceiver(iotVo);

		//중복검사
		//컨트롤러+리시버 조합 중복검사
		if(!StringUtils.isEmpty(useIot) && iotVo.getIotId() != useIot.getIotId()) {
			makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//사용중인 컨트롤러 / 사용중인 리시버 체크
		int controllerId = iotVo.getIotControllerId();
		int receiverId = iotVo.getIotReceiverId();

		if(controllerId == 0) {
			makeResultMsg("iot.controller.choice.msg",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}
		if(receiverId == 0) {
			makeResultMsg("iot.receiver.choice.msg",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		ArrayList<IotVo> useController = iotDao.selectIotByControllerId(new IotVo().setIotControllerId(controllerId));
		ArrayList<IotVo> useReceiver = iotDao.selectIotByReceiverId(new IotVo().setIotReceiverId(receiverId));

		//컨트롤러 중복체크
		if(useController.size()>0) {
			for (int i = 0; i < useController.size(); i++) {
				if(useController.get(i).getIotId()!= iotVo.getIotId()) {
					makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}
		//리시버 중복체크
		if(useReceiver.size()>0) {
			for (int i = 0; i < useReceiver.size(); i++) {
				if(useReceiver.get(i).getIotId()!= iotVo.getIotId()) {
					makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		//그룹아이디에 물린 가능한 갯수이상 IOT가 등록됬는지. groupId를 쓰고있는 IOT 갯수와 해당 그룹아이디의 COUNT 를 비교
		ArrayList<IotVo> useGroupList = iotDao.selectIotByGroupId(iotVo);
		//변경이 안됐을때는?뭐가? 객실 및 그룹?
		IotVo useIotById = iotDao.selectIotById(iotVo);

		if(useIotById.getRoomId()!=iotVo.getRoomId() || useIotById.getIotGroupId() != iotVo.getIotGroupId()) {
			if(useGroupList.size()==iotVo.getIotGroupCount()) {
				makeResultMsg("iot.over.groupCount",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		try {
			iotDao.updateIot(iotVo);
			makeResultMsg("common.update.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;

	}

	/**
	 * @author 정지원
	 * @desc Iot 수정 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateIotCms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		if(StringUtils.isEmpty(iotVo)) {
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		iotVo.setCompanyId(session.getCompanyId());

		IotVo useIot = iotDao.selectIotByControllerAndReceiver(iotVo);

		//중복검사
		//컨트롤러+리시버 조합 중복검사
		if(!StringUtils.isEmpty(useIot) && iotVo.getIotId() != useIot.getIotId()) {
			makeResultMsg("iot.already.use",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		//사용중인 컨트롤러 / 사용중인 리시버 체크
		int controllerId = iotVo.getIotControllerId();
		int receiverId = iotVo.getIotReceiverId();

		if(controllerId == 0) {
			makeResultMsg("iot.controller.choice.msg",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}
		if(receiverId == 0) {
			makeResultMsg("iot.receiver.choice.msg",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		ArrayList<IotVo> useController = iotDao.selectIotByControllerId(new IotVo().setIotControllerId(controllerId));
		ArrayList<IotVo> useReceiver = iotDao.selectIotByReceiverId(new IotVo().setIotReceiverId(receiverId));

		//컨트롤러 중복체크
		if(useController.size()>0) {
			for (int i = 0; i < useController.size(); i++) {
				if(useController.get(i).getIotId()!= iotVo.getIotId()) {
					makeResultMsg("iot.controller.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}
		//리시버 중복체크
		if(useReceiver.size()>0) {
			for (int i = 0; i < useReceiver.size(); i++) {
				if(useReceiver.get(i).getIotId()!= iotVo.getIotId()) {
					makeResultMsg("iot.receiver.used",Constant.XHR_REQUEST_FAIL,resultMap,locale);
					return resultMap;
				}
			}
		}

		//그룹아이디에 물린 가능한 갯수이상 IOT가 등록됬는지. groupId를 쓰고있는 IOT 갯수와 해당 그룹아이디의 COUNT 를 비교
		ArrayList<IotVo> useGroupList = iotDao.selectIotByGroupId(iotVo);
		//변경이 안됐을때는?뭐가? 객실 및 그룹?
		IotVo useIotById = iotDao.selectIotById(iotVo);

		if(useIotById.getRoomId()!=iotVo.getRoomId() || useIotById.getIotGroupId() != iotVo.getIotGroupId()) {
			if(useGroupList.size()==iotVo.getIotGroupCount()) {
				makeResultMsg("iot.over.groupCount",Constant.XHR_REQUEST_FAIL,resultMap,locale);
				return resultMap;
			}
		}

		try {
			iotDao.updateIot(iotVo);
			makeResultMsg("common.update.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.update.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot 1건 삭제 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotTms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(StringUtils.isEmpty(iotVo)) {
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.deleteIot(iotVo);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot 1건 삭제 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotCms(HttpServletRequest req, IotVo iotVo, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		if(StringUtils.isEmpty(iotVo)) {
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}
		iotVo.setCompanyId(session.getCompanyId());

		try {
			iotDao.deleteIot(iotVo);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot 다중삭제 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotListTms(HttpServletRequest req, ArrayList<IotVo> iotVoList, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		if(iotVoList.size()==0) {
			makeResultMsg("iot.no.delete",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		try {
			iotDao.deleteIotList(iotVoList);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot 다중삭제 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeIotListCms(HttpServletRequest req, ArrayList<IotVo> iotVoList, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo accountVo = (AccountVo) req.getAttribute("user");

		if(iotVoList.size()==0) {
			makeResultMsg("iot.no.delete",Constant.XHR_REQUEST_FAIL,resultMap,locale);
			return resultMap;
		}

		for (int i = 0; i < iotVoList.size(); i++) {
			iotVoList.get(i).setCompanyId(accountVo.getCompanyId());
		}

		try {
			iotDao.deleteIotList(iotVoList);
			makeResultMsg("common.remove.success",Constant.XHR_REQUEST_SUCCESS,resultMap,locale);
		}catch(Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			makeResultMsg("common.remove.fail",Constant.XHR_REQUEST_FAIL,resultMap,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Log 리스트 페이지 이동 Tms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getIotLogListTms(HttpServletRequest req, IotLogVo iotLogVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();

		int currPage = 1;
		int pageRow = 25;
		String startDate = StringTool.getDateCalculate(StringTool.getNowDate("yyyy-MM-dd"), "m", -1);
		String endDate = StringTool.getNowDate("yyyy-MM-dd");
		int companyId = 0;

		if(iotLogVo.getCurrPage() != 0) {
			currPage = iotLogVo.getCurrPage();
		}
		if(iotLogVo.getPageRow() != 0) {
			pageRow = iotLogVo.getPageRow();
		}

		if(!StringUtils.isEmpty(iotLogVo.getStartDate())) {
			startDate = iotLogVo.getStartDate();
		}else {
			iotLogVo.setStartDate(startDate);
		}

		if(!StringUtils.isEmpty(iotLogVo.getEndDate())) {
			endDate = iotLogVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			iotLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}else {
			iotLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		if(!StringUtils.isEmpty(iotLogVo.getCompanyId())) {
			companyId = iotLogVo.getCompanyId();
		}

		int total = logDao.selectIotLogListCount(iotLogVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		iotLogVo.setStart((int)paging.getLimit().get("start"));
		iotLogVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("companyId", companyId);
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));

		if(total == 0) {
			resultMap.put("iotLogList", null);
		}else {
			resultMap.put("iotLogList", logDao.selectIotLogList(iotLogVo));
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @desc Iot Log 리스트 페이지 이동 Cms
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getIotLogListCms(HttpServletRequest req, IotLogVo iotLogVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");

		int currPage = 1;
		int pageRow = 25;
		String startDate = StringTool.getDateCalculate(StringTool.getNowDate("yyyy-MM-dd"), "m", -1);
		String endDate = StringTool.getNowDate("yyyy-MM-dd");
		int companyId = session.getCompanyId();
		iotLogVo.setCompanyId(companyId);

		if(iotLogVo.getCurrPage() != 0) {
			currPage = iotLogVo.getCurrPage();
		}
		if(iotLogVo.getPageRow() != 0) {
			pageRow = iotLogVo.getPageRow();
		}

		if(!StringUtils.isEmpty(iotLogVo.getStartDate())) {
			startDate = iotLogVo.getStartDate();
		}else {
			iotLogVo.setStartDate(startDate);
		}

		if(!StringUtils.isEmpty(iotLogVo.getEndDate())) {
			endDate = iotLogVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			iotLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}else {
			iotLogVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		int total = logDao.selectIotLogListCount(iotLogVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		iotLogVo.setStart((int)paging.getLimit().get("start"));
		iotLogVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));
		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);

		if(total == 0) {
			resultMap.put("iotLogList", null);
		}else {
			resultMap.put("iotLogList", logDao.selectIotLogList(iotLogVo));
		}

		return resultMap;
	}

	/**
	 * @param multiLangCode
	 * @param result
	 * @param resultMap
	 * @param locale
	 * @desc 다국어코드, 결과값, return할 Map, locale을 받아 메세지를  map에 담아준다.
	 */
	public void makeResultMsg(String multiLangCode, String result, HashMap<String,Object> resultMap, Locale locale) {
		if(result.equals(Constant.XHR_REQUEST_SUCCESS)) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg",messageSource.getMessage(multiLangCode, null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",messageSource.getMessage(multiLangCode, null, locale));
		}
	}
}
