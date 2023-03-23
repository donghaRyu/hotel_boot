package com.alan.api.display.controller;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.alan.api.common.RestResultVo;
import com.alan.api.display.service.ApiDisplayServiceImpl;
import com.alan.cms.display.vo.DisplayVo;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="모바일앱 디스플레이 api", description="디스플레이 관련 모바일 앱 api")
@RestController
public class ApiDisplayController {

	@Autowired
	ApiDisplayServiceImpl apiDisplayService;


	/**
	 * @author 김태경
	 * @param req
	 * @param res
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 등록시 가맹점 리스트 가져오기
	 */
	@Operation(summary = "가맹점 리스트 조회", 
			description = "디스플레이 등록시 가맹점 리스트 가져오기")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@GetMapping(path = "/api/display/companys", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> test(HttpServletRequest req, HttpServletResponse res,Locale locale) throws Exception{
		return apiDisplayService.getCompanyList(req,res,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param companyId
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 등록시 선택된 가맹점의 테마 리스트 , 객실 리스트 가져오기
	 */
	@Operation(summary = "테마 리스트, 객실 리스트 조회", 
			description = "디스플레이 등록시 선택된 가맹점의 테마 리스트, 객실 리스트 가져오기")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@GetMapping(path = "/api/display/company/{companyId}",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getThemesCompany(HttpServletRequest req,@PathVariable int companyId,Locale locale) throws Exception{
		return apiDisplayService.getCompanyInfoByCompanyId(req,companyId,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param displayVo
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 객실 등록하기
	 */
	@Operation(summary = "객실 등록", 
			description = "객실 등록")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@PostMapping(path = "/api/display", consumes=MediaType.APPLICATION_JSON_UTF8_VALUE,  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> addClientProc(HttpServletRequest req, @RequestBody DisplayVo displayVo,Locale locale) throws Exception{
		return apiDisplayService.addDisplay(req,displayVo,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param apiReleaseVo
	 * @return
	 * @throws Exception
	 * @desc 안드로이드 앱 별 배포 정보 확인하기
	 */
	@Operation(summary = "안드로이드 앱 별 배포 정보 확인", 
			description = "안드로이드 앱 별 배포 정보 확인")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@GetMapping(path = "/api/display/release", produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getReleaseProc(HttpServletRequest req,Locale locale) throws Exception{
		return apiDisplayService.getReleaseUpdateInfo(req,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param appReleaseId
	 * @return
	 * @throws Exception
	 * @desc 안드로이드 앱 별 배포 파일 다운 받기
	 */
	@Operation(summary = "안드로이드 앱 별 배포 파일 다운", 
			description = "안드로이드 앱 별 배포 파일 다운")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@GetMapping(value = "/api/display/release/{appReleaseId}", produces="application/apk")
	public ResponseEntity<InputStreamResource> downloadReleaseProc(HttpServletRequest req,Locale locale, @PathVariable int appReleaseId) throws Exception{
		return apiDisplayService.getReleaseFile(req,locale, appReleaseId);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 디스플레이의 테마 정보 가져오기
	 */
	@Operation(summary = "디스플레이의 테마 정보 조회", 
			description = "디스플레이의 테마 정보 조회")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@GetMapping(path = "/api/display/theme",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getTheme(HttpServletRequest req,Locale locale) throws Exception{
		return apiDisplayService.getTheme(req,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 파일 서버 호스트 정보 가져오기
	 */
	@Operation(summary = "파일 서버 호스트 정보 조회", 
			description = "파일 서버 호스트 정보 조회")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@GetMapping(path = "/api/display/fileServerHost",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getFileServerHost(HttpServletRequest req,Locale locale) throws Exception{
		return apiDisplayService.getFileServerHost(req,locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 객실 정보 가져오기
	 */
	@Operation(summary = "디스플레이 객실 정보 조회", 
			description = "디스플레이 객실 정보 조회")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@GetMapping(path = "/api/display/roomInfo",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getRoomInfo(HttpServletRequest req,Locale locale) throws Exception{
		return apiDisplayService.getRoomInfo(req, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 iot 정보 가져오기
	 */
	@Operation(summary = "디스플레이 iot 정보 조회", 
			description = "디스플레이 iot 정보 조회")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@GetMapping(path = "/api/display/iotInfo",  produces=MediaType.APPLICATION_JSON_UTF8_VALUE)
	public ResponseEntity<RestResultVo> getIotInfo(HttpServletRequest req,Locale locale) throws Exception{
		return apiDisplayService.getIotInfo(req, locale);
	}




}
