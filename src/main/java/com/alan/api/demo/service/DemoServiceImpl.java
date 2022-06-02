package com.alan.api.demo.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.alan.api.common.RestResultVo;
import com.alan.api.display.vo.ApiThemeVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.theme.dao.ThemeDao;
import com.alan.cms.theme.vo.ThemeVo;
import com.alan.spring.aop.annotations.CheckRestRequestHeader;

@Service
public class DemoServiceImpl implements DemoService {

	@Autowired
	ThemeDao themeDao;


	@Override
	@CheckRestRequestHeader(requireAccessToken = false ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getDemoThemeList(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();

		ArrayList<ThemeVo> themeList = themeDao.selectThemeNameIdList((ThemeVo)new ThemeVo().setUseYn("Y"));

		if(StringUtils.isEmpty(themeList)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("등록된 테마가 없습니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		ArrayList<ApiThemeVo> apiThemeVoList = new ArrayList<ApiThemeVo>();
		ModelMapper modelMapper = new ModelMapper();
		for(ThemeVo v : themeList) {
			apiThemeVoList.add(modelMapper.map(v, ApiThemeVo.class));
		}
		data.put("themeList", apiThemeVoList);
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		restResultVo.setData(data);
		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

	@Override
	@CheckRestRequestHeader(requireAccessToken = false ,requireMultiLanguage = true)
	public ResponseEntity<RestResultVo> getDemoTheme(HttpServletRequest req, Locale locale, int themeId)
			throws Exception {
		// TODO Auto-generated method stub
		RestResultVo restResultVo = new RestResultVo();
		HashMap<String,Object> data = new HashMap<String,Object>();
		ThemeVo themeVo = themeDao.selectTheme(new ThemeVo().setThemeId(themeId));

		if(StringUtils.isEmpty(themeVo)) {
			restResultVo.setResult(Constant.XHR_REQUEST_FAIL);
			restResultVo.setMsg("테마 정보가 존재하지 않습니다.");
			return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
		}

		ModelMapper modelMapper = new ModelMapper();
		data.put("theme", modelMapper.map(themeVo, ApiThemeVo.class));
		restResultVo.setResult(Constant.XHR_REQUEST_SUCCESS);
		restResultVo.setData(data);

		return new ResponseEntity<RestResultVo>(restResultVo,HttpStatus.OK);
	}

}
