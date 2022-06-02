package com.alan.api.maid.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alan.api.common.RestResultVo;
import com.alan.api.display.vo.ApiRoomDetailVo;
import com.alan.api.maid.vo.ApiRoomBuildingTypeVo;
import com.alan.api.maid.vo.ApiRoomFloorTypeVo;
import com.alan.api.maid.vo.ApiRoomTypeVo;
import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.position.dao.PositionDao;
import com.alan.cms.position.vo.RoomBuildingTypeVo;
import com.alan.cms.position.vo.RoomFloorTypeVo;
import com.alan.cms.position.vo.RoomTypeVo;
import com.alan.cms.room.dao.RoomDao;
import com.alan.cms.room.vo.RoomVo;
import com.alan.spring.aop.annotations.CheckRestRequestHeader;

@Service
public class MaidServiceImpl implements MaidService {


	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	@Resource(name="redisTemplateDataBase0")
	private ValueOperations<String, Object> valueOpsDataBase0;


	@Autowired
	PositionDao positionDao;

	@Autowired
	RoomDao roomDao;

	@Override
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getRoomList(HttpServletRequest req, Locale locale,
			ApiRoomDetailVo apiRoomDetailVo) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getCompanyId() != 0) {
			RoomVo roomVo = new RoomVo();
			roomVo.setCompanyId(accountVo.getCompanyId());
			roomVo.setRoomBuildingTypeId(apiRoomDetailVo.getRoomBuildingTypeId());
			roomVo.setRoomFloorTypeId(apiRoomDetailVo.getRoomFloorTypeId());
			roomVo.setRoomTypeId(apiRoomDetailVo.getRoomTypeId());
			ArrayList<RoomVo> roomList = roomDao.selectRoomListByType(roomVo);
			ArrayList<ApiRoomDetailVo>  apiRoomList = new ArrayList<ApiRoomDetailVo>();
			ModelMapper modelMapper = new ModelMapper();
			for(RoomVo v : roomList) {
				apiRoomList.add(modelMapper.map(v , ApiRoomDetailVo.class));
			}
			data.put("roomList", apiRoomList);

			restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);

		}else {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
		}
		restResultVo.setData(data);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	@Override
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getTypeList(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stubRestResultVo restResultVo = new RestResultVo();
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)req.getAttribute("user");

		if(accountVo.getCompanyId() != 0) {

			ArrayList<RoomBuildingTypeVo> roomBuildingTypeVoList = positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo)new RoomBuildingTypeVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y"));
			ArrayList<RoomFloorTypeVo> roomFloorTypeVoList = positionDao.selectRoomFloorTypeList((RoomFloorTypeVo)new RoomFloorTypeVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y"));
			ArrayList<RoomTypeVo> roomTypeVoList = positionDao.selectRoomTypeList((RoomTypeVo)new RoomTypeVo().setCompanyId(accountVo.getCompanyId()).setUseYn("Y"));

			ArrayList<ApiRoomBuildingTypeVo> apiRoomBuildingTypeVoList = new ArrayList<ApiRoomBuildingTypeVo>();
			ArrayList<ApiRoomFloorTypeVo> apiRoomFloorTypeVoList = new ArrayList<ApiRoomFloorTypeVo>();
			ArrayList<ApiRoomTypeVo> apiRoomTypeVoList = new ArrayList<ApiRoomTypeVo>();

			ModelMapper modelMapper = new ModelMapper();

			for(RoomBuildingTypeVo v : roomBuildingTypeVoList) {
				apiRoomBuildingTypeVoList.add(modelMapper.map(v,ApiRoomBuildingTypeVo.class));
			}


			for(RoomFloorTypeVo v : roomFloorTypeVoList) {
				apiRoomFloorTypeVoList.add(modelMapper.map(v,ApiRoomFloorTypeVo.class));
			}

			for(RoomTypeVo v : roomTypeVoList) {
				apiRoomTypeVoList.add(modelMapper.map(v,ApiRoomTypeVo.class));
			}

			data.put("roomBuildingTypeList", apiRoomBuildingTypeVoList);
			data.put("roomFloorTypeList", apiRoomFloorTypeVoList);
			data.put("roomTypeList",apiRoomTypeVoList);

			restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
			restResultVo.setData(data);
		}else {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
		}

		restResultVo.setData(data);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

}
