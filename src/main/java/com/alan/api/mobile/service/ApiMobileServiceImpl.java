package com.alan.api.mobile.service;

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
import com.alan.api.display.vo.ApiIotGroupVo;
import com.alan.api.display.vo.ApiIotVo;
import com.alan.api.display.vo.ApiRoomDetailVo;
import com.alan.api.mobile.vo.ApiMobileMenuResourceVo;
import com.alan.api.mobile.vo.ApiMobileMenuVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.iot.dao.IotDao;
import com.alan.cms.iot.vo.IotGroupVo;
import com.alan.cms.iot.vo.IotVo;
import com.alan.cms.mobile.dao.MobileDao;
import com.alan.cms.mobile.vo.MobileAuthVo;
import com.alan.cms.mobile.vo.MobileResourceVo;
import com.alan.cms.mobile.vo.MobileVo;
import com.alan.cms.room.vo.RoomVo;
import com.alan.spring.aop.annotations.CheckRestRequestHeader;

@Service
public class ApiMobileServiceImpl implements ApiMobileService{

	@Autowired
	MobileDao mobileDao;

	@Autowired
	IotDao iotDao;

	@Resource(name="redisTemplateDataBase0")
	private ValueOperations<String, Object> valueOpsDataBase0;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	@Override
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getMobileMenu(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		RoomVo roomVo = (RoomVo)req.getAttribute("user");
		ArrayList<MobileVo> mobileMenuList = mobileDao.selectMobileMenuListByMultiLang((MobileVo)new MobileVo().setCompanyId(roomVo.getCompanyId()).setLang(locale.toString()).setUseYn("Y"));
		ArrayList<ApiMobileMenuVo> menuList = new ArrayList<ApiMobileMenuVo>();

		ModelMapper modelMapper = new ModelMapper();

		for(MobileVo vo : mobileMenuList) {
			menuList.add(modelMapper.map(vo,ApiMobileMenuVo.class));
		}

		data.put("menuList", menuList);
		restResultVo.setData(data);
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	@Override
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getMobileResource(HttpServletRequest req, Locale locale, int mobileMenuId)
			throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		RoomVo roomVo = (RoomVo)req.getAttribute("user");
		ArrayList<MobileResourceVo> mobileResourceList = mobileDao.selectMobileMenuResourceListByMultiLang((MobileVo)new MobileVo().setCompanyId(roomVo.getCompanyId()).setMobileMenuId(mobileMenuId).setLang(locale.toString()).setUseYn("Y"));
		ArrayList<ApiMobileMenuResourceVo> resourceList = new ArrayList<ApiMobileMenuResourceVo>();

		ModelMapper modelMapper = new ModelMapper();

		for(MobileResourceVo vo : mobileResourceList) {
			resourceList.add(modelMapper.map(vo,ApiMobileMenuResourceVo.class));
		}

		data.put("resourceList", resourceList);
		restResultVo.setData(data);
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	@Override
	public ResponseEntity<RestResultVo> testLogin(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		MobileAuthVo mobileAuthVo =  new MobileAuthVo();
		mobileAuthVo.setRoomId(6943);
		valueOpsDataBase0.set(Constant.AUTH + "mobileAuthTestKey", mobileAuthVo);
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	@Override
	@CheckRestRequestHeader(requireAccessToken = true ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getRoomInfo(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		RoomVo roomVo = (RoomVo)req.getAttribute("user");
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
		RoomVo roomVo = (RoomVo)req.getAttribute("user");

		roomVo = (RoomVo)hashOpsDataBase2.get(Constant.REDIS_ROOM_CACHE, String.valueOf(roomVo.getRoomId()));

		ArrayList<IotVo> iotVoList = iotDao.selectIotListByRoomId((IotVo)new IotVo().setCompanyId(roomVo.getCompanyId()).setRoomId(roomVo.getRoomId()).setLang(locale.toString()).setUseYn("Y"));
		ArrayList<IotGroupVo> iotGrouplist = iotDao.selectIotGroupListByCompanyId((IotGroupVo)new IotGroupVo().setCompanyId(roomVo.getCompanyId()).setLang(locale.toString()).setUseYn("Y"));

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
