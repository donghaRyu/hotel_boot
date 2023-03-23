package com.alan.api.maid.controller;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alan.api.common.RestResultVo;
import com.alan.api.display.vo.ApiRoomDetailVo;
import com.alan.api.maid.service.MaidServiceImpl;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="모바일앱 Maid api", description="Maid 전용 모바일 앱 api")
@RestController
public class MaidController {


	@Autowired
	MaidServiceImpl maidService;



	/**
    * @author 정지원
    * @param req
    * @return
    * @throws Exception
    * @desc 방 정보 List를 리턴한다.
    */
   @GetMapping(path = "/api/manage/room/list", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
   public ResponseEntity<RestResultVo> getRoomList(HttpServletRequest req,Locale locale, ApiRoomDetailVo apiRoomDetailVo) throws Exception{
      return maidService.getRoomList(req,locale,apiRoomDetailVo);
   }

   /**
    * @author 정지원
    * @param req
    * @return
    * @throws Exception
    * @desc 방 정보 List를 리턴한다.
    */
   @GetMapping(path = "/api/manage/room/type", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
   public ResponseEntity<RestResultVo> getTypeList(HttpServletRequest req,Locale locale) throws Exception{
      return maidService.getTypeList(req, locale);
   }

}
