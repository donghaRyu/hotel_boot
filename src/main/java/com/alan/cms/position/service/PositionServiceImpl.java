package com.alan.cms.position.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.position.dao.PositionDao;
import com.alan.cms.position.vo.RoomBuildingTypeVo;
import com.alan.cms.position.vo.RoomFloorTypeVo;
import com.alan.cms.position.vo.RoomTypeVo;
import com.alan.spring.aop.annotations.CheckUser;

@Service
public class PositionServiceImpl implements PositionService{

	@Autowired
	CompanyDao companyDao;

	@Autowired
	PositionDao positionDao;

	@Autowired
	MessageSource messageSource;

	/**
	 * @author 김태경
	 * @desc 가맹점 리스트를 가져온다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> getPositionPageInfoByAccountType(HttpServletRequest req, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 통합관리 회원 전용 - 입력한 가맹점 정보로 등록된 공간정보를 리턴한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getPositionInfoByCompanyId(HttpServletRequest req, CompanyVo companyVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(companyVo.getCompanyId())));
		resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(companyVo.getCompanyId())));
		resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(companyVo.getCompanyId())));
		// TODO Auto-generated method stub
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 통합관리 회원 전용 - 입력한 가맹점 정보로 등록된 건물 타입 정보를 변경한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> updateCodeTms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		//공백처리
		//roomBuildingTypeVo.setRoomBuildingTypeCode(roomBuildingTypeVo.getRoomBuildingTypeCode().trim());
		roomBuildingTypeVo.setRoomBuildingTypeName(roomBuildingTypeVo.getRoomBuildingTypeName().trim());
		roomBuildingTypeVo.setUseYn(roomBuildingTypeVo.getUseYn().trim());

		//기존 등록 코드 확인
		int result = positionDao.updateRoomBuildingType(roomBuildingTypeVo);
		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 통합관리 회원 전용 - 입력한 가맹점 정보로 등록된 층 타입 정보를 변경한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> updateCodeTms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		//공백처리
		//roomFloorTypeVo.setRoomFloorTypeCode(roomFloorTypeVo.getRoomFloorTypeCode().trim());
		roomFloorTypeVo.setRoomFloorTypeName(roomFloorTypeVo.getRoomFloorTypeName().trim());
		roomFloorTypeVo.setUseYn(roomFloorTypeVo.getUseYn().trim());

		int result = positionDao.updateRoomFloorType(roomFloorTypeVo);
		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 통합관리 회원 전용 - 입력한 가맹점 정보로 등록된 객실 타입 정보를 변경한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> updateCodeTms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");

		//공백 처리
		//roomTypeVo.setRoomTypeCode(roomTypeVo.getRoomTypeCode().trim());
		roomTypeVo.setRoomTypeName(roomTypeVo.getRoomTypeName().trim());
		roomTypeVo.setUseYn(roomTypeVo.getUseYn().trim());


		int result = positionDao.updateRoomType(roomTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 통합관리 회원 전용 - 입력한 가맹점 정보로 등록된 건물 타입 정보를 삭제한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> removeCodeTms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(StringUtils.isEmpty(accountVo)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}

		//참조키 체크
//		int hasRoom = positionDao.selectRoomCountByBuildingType(roomBuildingTypeVo);
//
//		if(hasRoom > 0) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", messageSource.getMessage("positions.remove.usingDevice", null, locale));
//			return resultMap;
//		}

		int result = positionDao.deleteRoomBuildingType(roomBuildingTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 통합관리 회원 전용 - 입력한 가맹점 정보로 등록된 층 타입 정보를 삭제한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> removeCodeTms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(StringUtils.isEmpty(accountVo)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}

		//참조키 체크
//		int hasRoom = positionDao.selectRoomCountByFloorType(roomFloorTypeVo);
//
//		if(hasRoom > 0) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", messageSource.getMessage("positions.remove.usingDevice", null, locale));
//			return resultMap;
//		}

		int result = positionDao.deleteRoomFloorType(roomFloorTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 통합관리 회원 전용 - 입력한 가맹점 정보로 등록된 층 타입 정보를 삭제한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> removeCodeTms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(StringUtils.isEmpty(accountVo)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}

		//참조키 체크
//		int hasRoom = positionDao.selectRoomCountByRoomType(roomTypeVo);
//		if(hasRoom > 0) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", messageSource.getMessage("positions.remove.usingDevice", null, locale));
//			return resultMap;
//		}

		int result = positionDao.deleteRoomType(roomTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 통합관리 회원 전용 - 입력한 가맹점 정보로 건물 코드를 추가한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> addCodeTms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		if(	StringUtils.isEmpty(roomBuildingTypeVo.getRoomBuildingTypeCode())
				|| StringUtils.isEmpty(roomBuildingTypeVo.getRoomBuildingTypeName())
				|| roomBuildingTypeVo.getCompanyId() == 0
				) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		//공백 처리
		roomBuildingTypeVo.setRoomBuildingTypeCode(roomBuildingTypeVo.getRoomBuildingTypeCode().trim());
		roomBuildingTypeVo.setRoomBuildingTypeName(roomBuildingTypeVo.getRoomBuildingTypeName().trim());


		//코드 중복 체크
		int count = positionDao.selectExistsBuildingTypeCount(roomBuildingTypeVo);

		if(count > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("positions.existscode", null, locale));
			return resultMap;
		}

		int result = positionDao.insertRoomBuildingType(roomBuildingTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 통합관리 회원 전용 - 입력한 가맹점 정보로 층 코드를 추가한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> addCodeTms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(StringUtils.isEmpty(accountVo)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(roomFloorTypeVo.getRoomFloorTypeCode()) || StringUtils.isEmpty(roomFloorTypeVo.getRoomFloorTypeName())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}
		//공백 처리
		roomFloorTypeVo.setRoomFloorTypeCode(roomFloorTypeVo.getRoomFloorTypeCode().trim());
		roomFloorTypeVo.setRoomFloorTypeName(roomFloorTypeVo.getRoomFloorTypeName().trim());


		//코드 중복 체크
		int count = positionDao.selectExistsFloorTypeCount(roomFloorTypeVo);

		if(count > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("positions.existscode", null, locale));
			return resultMap;
		}

		int result = positionDao.insertRoomFloorType(roomFloorTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 통합관리 회원 전용 - 입력한 가맹점 정보로 객실 코드를 추가한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> addCodeTms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(StringUtils.isEmpty(accountVo)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}

		if(StringUtils.isEmpty(roomTypeVo.getRoomTypeCode()) || StringUtils.isEmpty(roomTypeVo.getRoomTypeName())) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}
		//공백 처리
		roomTypeVo.setRoomTypeCode(roomTypeVo.getRoomTypeCode().trim());
		roomTypeVo.setRoomTypeName(roomTypeVo.getRoomTypeName().trim());


		//코드 중복 체크
		int count = positionDao.selectExistsRoomTypeCount(roomTypeVo);

		if(count > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("positions.existscode", null, locale));
			return resultMap;
		}

		int result = positionDao.insertRoomType(roomTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}
	}
////====================================================================통합 관리자 전용 끝============================================================================

//====================================================================가맹점 관리자 전용============================================================================

	/**
	 * @author 김태경
	 * @desc 가맹점 회원 전용 - 현재 접속한 가맹점회원의 공간정보를 리턴한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getCompanyPositionInfo(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(StringUtils.isEmpty(accountVo)) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("code", Constant.ERROR_403);
			return resultMap;
		}

		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(accountVo.getCompanyId())));
		resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(accountVo.getCompanyId())));
		resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(accountVo.getCompanyId())));
		// TODO Auto-generated method stub
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 회원 전용 - 현재 접속한 가맹점회원의 건물 정보를 변경 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> updateCodeCms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");

		roomBuildingTypeVo.setCompanyId(session.getCompanyId());

		//공백처리
		//roomBuildingTypeVo.setRoomBuildingTypeCode(roomBuildingTypeVo.getRoomBuildingTypeCode().trim());
		roomBuildingTypeVo.setRoomBuildingTypeName(roomBuildingTypeVo.getRoomBuildingTypeName().trim());
		roomBuildingTypeVo.setUseYn(roomBuildingTypeVo.getUseYn().trim());
		//기존 등록 코드 확인
		int result = positionDao.updateRoomBuildingType(roomBuildingTypeVo);
		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(session.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(session.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(session.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 회원 전용 - 현재 접속한 가맹점회원의 층 정보를 변경 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> updateCodeCms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");

		//공백 처리
		//roomFloorTypeVo.setRoomFloorTypeCode(roomFloorTypeVo.getRoomFloorTypeCode().trim());
		roomFloorTypeVo.setRoomFloorTypeName(roomFloorTypeVo.getRoomFloorTypeName().trim());
		roomFloorTypeVo.setUseYn(roomFloorTypeVo.getUseYn().trim());

		roomFloorTypeVo.setCompanyId(session.getCompanyId());
		int result = positionDao.updateRoomFloorType(roomFloorTypeVo);
		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(session.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(session.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(session.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 회원 전용 - 현재 접속한 가맹점회원의 객실 정보를 변경 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> updateCodeCms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");

		//공백처리
		//roomTypeVo.setRoomTypeCode(roomTypeVo.getRoomTypeCode().trim());
		roomTypeVo.setRoomTypeName(roomTypeVo.getRoomTypeName().trim());
		roomTypeVo.setUseYn(roomTypeVo.getUseYn().trim());

		roomTypeVo.setCompanyId(session.getCompanyId());
		int result = positionDao.updateRoomType(roomTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(session.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(session.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(session.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 회원 전용 - 현재 접속한 가맹점회원의 건물 정보를 삭제 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> removeCodeCms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");

		roomBuildingTypeVo.setCompanyId(accountVo.getCompanyId());

		//참조키 체크
//		int hasRoom = positionDao.selectRoomCountByBuildingType(roomBuildingTypeVo);
//
//		if(hasRoom > 0) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", messageSource.getMessage("positions.remove.usingDevice", null, locale));
//			return resultMap;
//		}

		int result = positionDao.deleteRoomBuildingType(roomBuildingTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomBuildingTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 회원 전용 - 현재 접속한 가맹점회원의 층 정보를 삭제 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> removeCodeCms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");

		roomFloorTypeVo.setCompanyId(accountVo.getCompanyId());
		//참조키 체크
//		int hasRoom = positionDao.selectRoomCountByFloorType(roomFloorTypeVo);
//
//		if(hasRoom > 0) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", messageSource.getMessage("positions.remove.usingDevice", null, locale));
//			return resultMap;
//		}

		int result = positionDao.deleteRoomFloorType(roomFloorTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomFloorTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 회원 전용 - 현재 접속한 가맹점회원의 객실 정보를 삭제 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> removeCodeCms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");

		roomTypeVo.setCompanyId(accountVo.getCompanyId());
		//참조키 체크
//		int hasRoom = positionDao.selectRoomCountByRoomType(roomTypeVo);
//
//		if(hasRoom > 0) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", messageSource.getMessage("positions.remove.usingDevice", null, locale));
//			return resultMap;
//		}

		int result = positionDao.deleteRoomType(roomTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 회원 전용 - 현재 접속한 가맹점회원의 건물 정보를 추가 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> addCodeCms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");

		//공백 처리
		roomBuildingTypeVo.setRoomBuildingTypeCode(roomBuildingTypeVo.getRoomBuildingTypeCode().trim());
		roomBuildingTypeVo.setRoomBuildingTypeName(roomBuildingTypeVo.getRoomBuildingTypeName().trim());

		roomBuildingTypeVo.setCompanyId(accountVo.getCompanyId());

		if(	StringUtils.isEmpty(roomBuildingTypeVo.getRoomBuildingTypeCode())
				|| StringUtils.isEmpty(roomBuildingTypeVo.getRoomBuildingTypeName())
				|| roomBuildingTypeVo.getCompanyId() == 0
				) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		//코드 중복 체크
		int count = positionDao.selectExistsBuildingTypeCount(roomBuildingTypeVo);

		if(count > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("positions.existscode", null, locale));
			return resultMap;
		}

		int result = positionDao.insertRoomBuildingType(roomBuildingTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(accountVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(accountVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(accountVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 회원 전용 - 현재 접속한 가맹점회원의 층 정보를 추가 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> addCodeCms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");

		//공백 처리
		roomFloorTypeVo.setRoomFloorTypeCode(roomFloorTypeVo.getRoomFloorTypeCode().trim());
		roomFloorTypeVo.setRoomFloorTypeName(roomFloorTypeVo.getRoomFloorTypeName().trim());

		roomFloorTypeVo.setCompanyId(accountVo.getCompanyId());

		if(	StringUtils.isEmpty(roomFloorTypeVo.getRoomFloorTypeCode())
				|| StringUtils.isEmpty(roomFloorTypeVo.getRoomFloorTypeName())
				|| roomFloorTypeVo.getCompanyId() == 0
				) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}
		//코드 중복 체크
		int count = positionDao.selectExistsFloorTypeCount(roomFloorTypeVo);

		if(count > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("positions.existscode", null, locale));
			return resultMap;
		}

		int result = positionDao.insertRoomFloorType(roomFloorTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(accountVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(accountVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(accountVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 가맹점 회원 전용 - 현재 접속한 가맹점회원의 객실 정보를 추가 한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> addCodeCms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");

		//공백 처리
		roomTypeVo.setRoomTypeCode(roomTypeVo.getRoomTypeCode().trim());
		roomTypeVo.setRoomTypeName(roomTypeVo.getRoomTypeName().trim());

		roomTypeVo.setCompanyId(accountVo.getCompanyId());

		if(	StringUtils.isEmpty(roomTypeVo.getRoomTypeCode())
				|| StringUtils.isEmpty(roomTypeVo.getRoomTypeName())
				|| roomTypeVo.getCompanyId() == 0
				) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrongApproach", null, locale));
			return resultMap;
		}

		//코드 중복 체크
		int count = positionDao.selectExistsRoomTypeCount(roomTypeVo);

		if(count > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("positions.existscode", null, locale));
			return resultMap;
		}

		int result = positionDao.insertRoomType(roomTypeVo);

		if(result > 0) {
			resultMap.put("roomBuildingTypeList", positionDao.selectRoomBuildingTypeList(new RoomBuildingTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("roomFloorTypeList", positionDao.selectRoomFloorTypeList(new RoomFloorTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("roomTypeList", positionDao.selectRoomTypeList(new RoomTypeVo().setCompanyId(roomTypeVo.getCompanyId())));
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			return resultMap;
		}
	}
}
