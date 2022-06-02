package com.alan.cms.position.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.RequestBody;

import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.position.vo.RoomBuildingTypeVo;
import com.alan.cms.position.vo.RoomFloorTypeVo;
import com.alan.cms.position.vo.RoomTypeVo;

public interface PositionService {
	public abstract HashMap<String,Object> getPositionPageInfoByAccountType(HttpServletRequest req, Locale locale) throws Exception;







	public abstract HashMap<String,Object> getPositionInfoByCompanyId (HttpServletRequest req, @RequestBody CompanyVo companyVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> updateCodeTms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateCodeTms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateCodeTms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeCodeTms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeCodeTms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeCodeTms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addCodeTms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addCodeTms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addCodeTms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getCompanyPositionInfo(HttpServletRequest req, Locale locale) throws Exception;

	public abstract HashMap<String,Object> updateCodeCms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateCodeCms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateCodeCms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeCodeCms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeCodeCms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeCodeCms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addCodeCms(HttpServletRequest req, RoomBuildingTypeVo roomBuildingTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addCodeCms(HttpServletRequest req, RoomFloorTypeVo roomFloorTypeVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addCodeCms(HttpServletRequest req, RoomTypeVo roomTypeVo, Locale locale) throws Exception;
}
