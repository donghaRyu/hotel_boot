package com.alan.api.maid.service;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;

import com.alan.api.common.RestResultVo;
import com.alan.api.display.vo.ApiRoomDetailVo;

public interface MaidService {

	public abstract ResponseEntity<RestResultVo> getRoomList(HttpServletRequest req,Locale locale, ApiRoomDetailVo apiRoomDetailVo) throws Exception;
	public abstract ResponseEntity<RestResultVo> getTypeList(HttpServletRequest req, Locale locale) throws Exception;



}
