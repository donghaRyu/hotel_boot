package com.alan.cms.excel.controller;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.excel.service.ExcelServiceImpl;
import com.alan.cms.iot.vo.IotControllerVo;
import com.alan.cms.iot.vo.IotGroupVo;
import com.alan.cms.iot.vo.IotReceiverVo;
import com.alan.cms.room.service.RoomServiceImpl;
import com.alan.cms.room.vo.RoomVo;
import com.alan.spring.aop.annotations.CheckUser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="엑셀", description="엑셀 관련 api")
@Controller
public class ExcelController {

	private static final Logger logger = LoggerFactory.getLogger(ExcelController.class);
	
	@Autowired
	RoomServiceImpl clientService;

	@Autowired
	ExcelServiceImpl excelService;
	/**
	 * @author 김태경
	 * @param req
	 * @param response
	 * @param locale
	 * @throws Exception
	 * @desc 엑셀 데이터 다운 로드(공통)
	 */
	@Operation(summary = "엑셀 데이터 다운로드", description = "엑셀 데이터 다운로드 로직")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/excel/excelDownload")
	public void excelDownProc(HttpServletRequest req, HttpServletResponse response,Locale locale) throws Exception {
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			excelService.downloadExcelFileDataTms(req,response,locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			excelService.downloadExcelFileDataCms(req,response,locale);
		}
	}
	
	/**
	 * @author 김태경
	 * @param req
	 * @param response
	 * @param locale
	 * @throws Exception
	 * @desc 엑셀 데이터 다운 로드(쇼핑) Ver2
	 */
	@Operation(summary = "엑셀 데이터 다운로드(쇼핑기능부분)", description = "기존 공통 엑셀 데이터 다운로드기능에서 쇼핑 부분만 별도 구현")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/excel/excelDownloadVer2")
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	public void excelDownProcVer2(HttpServletRequest req, HttpServletResponse response,Locale locale) throws Exception {
		excelService.downloadExcelFileData(req,response,locale);
	}


	/**
	 * @author 김태경
	 * @param req
	 * @param response
	 * @param locale
	 * @throws Exception
	 * @desc 엑셀 양식 다운로드(셋탑 등록 전용)
	 */
	@Operation(summary = "엑셀 양식 다운로드(셋탑 등록 전용)", description = "셋탑 등록 전용 엑셀 양식을 다운로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/excel/roomSampleDownload")
	public void roomSampleDownProc(HttpServletRequest req, HttpServletResponse response,Locale locale) throws Exception {
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			excelService.downloadRoomSampleExcelFileTms(req, response, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			excelService.downloadRoomSampleExcelFileCms(req, response, locale);
		}
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param response
	 * @param locale
	 * @throws Exception
	 * @desc 엑셀 양식 다운로드(디스플레이 등록 전용)
	 */
	@Operation(summary = "엑셀 양식 다운로드(디스플레이 등록 전용)", description = "디스플레이 등록 전용 엑셀 양식을 다운로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/excel/displaySampleDownload")
	public void displaySampleDownProc(HttpServletRequest req, HttpServletResponse response,Locale locale) throws Exception {
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			excelService.downloadDisplaySampleExcelFileTms(req, response, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			excelService.downloadDisplaySampleExcelFileCms(req, response, locale);
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param response
	 * @param locale
	 * @throws Exception
	 * @desc 엑셀 양식 다운로드(IoT Group 등록 전용)
	 */
	@Operation(summary = "엑셀 양식 다운로드(IoT Group 등록 전용)", description = "IoT Group 등록 전용 엑셀 양식을 다운로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/excel/iotGroupSampleDownload")
	public void iotGroupSampleDownProc(HttpServletRequest req, HttpServletResponse response,Locale locale) throws Exception {
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			excelService.downloadIotGroupSampleExcelFileTms(req, response, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			excelService.downloadIotGroupSampleExcelFileCms(req, response, locale);
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param response
	 * @param locale
	 * @throws Exception
	 * @desc 엑셀 양식 다운로드(IoT Receiver 등록 전용)
	 */
	@Operation(summary = "엑셀 양식 다운로드(IoT Receiver 등록 전용)", description = "IoT Receiver 등록 전용 엑셀 양식을 다운로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/excel/iotReceiverSampleDownload")
	public void iotReceiverSampleDownProc(HttpServletRequest req, HttpServletResponse response,Locale locale) throws Exception {
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			excelService.downloadIotReceiverSampleExcelFileTms(req, response, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			excelService.downloadIotReceiverSampleExcelFileCms(req, response, locale);
		}
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param response
	 * @param locale
	 * @throws Exception
	 * @desc 엑셀 양식 다운로드(IoT Controller 등록 전용)
	 */
	@Operation(summary = "엑셀 양식 다운로드(IoT Controller 등록 전용)", description = "IoT Controller 등록 전용 엑셀 양식을 다운로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/excel/iotControllerSampleDownload")
	public void iotControllerSampleDownProc(HttpServletRequest req, HttpServletResponse response,Locale locale) throws Exception {
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			excelService.downloadIotControllerSampleExcelFileTms(req, response, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER){
			excelService.downloadIotControllerSampleExcelFileCms(req, response, locale);
		}
	}
	
	/**
	 * @author 김태경
	 * @param req
	 * @param response
	 * @param locale
	 * @throws Exception
	 * @desc 상품 등록 엑셀 양식 다운로드
	 */
	@Operation(summary = "엑셀 양식 다운로드(상품 등록 전용)", description = "상품 등록 전용 엑셀 양식을 다운로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/excel/productSampleDownload")
	public void productSampleDownProc(HttpServletRequest req, HttpServletResponse response,Locale locale) throws Exception {
		excelService.downloadProductSampleExcelFile(req, response, locale);
	}

	/**
	 * @author 김태경
	 * @param request
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 객실 엑셀 업로드(객실 등록 전용)
	 */
	@Operation(summary = "엑셀 업로드(객실 등록 전용)", description = "객실 등록 전용 엑셀을 업로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/roomListExcelUpload", method = RequestMethod.POST)
	public HashMap<String,Object> roomListExcelProc(MultipartHttpServletRequest request, Locale locale) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			resultMap = excelService.uploadRoomExcelFileDataTms(request,locale);
		}else{
			resultMap = excelService.uploadRoomExcelFileDataCms(request,locale);
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @param request
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 엑셀 업로드 (디스플레이 등록 전용)
	 */
	@Operation(summary = "엑셀 업로드(디스플레이 등록 전용)", description = "디스플레이 등록 전용 엑셀을 업로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/displayListExcelUpload", method = RequestMethod.POST)
	public HashMap<String,Object> displayListExcelProc(MultipartHttpServletRequest request, Locale locale) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			resultMap = excelService.uploadDisplayExcelFileDataTms(request,locale);
		}else{
			resultMap = excelService.uploadDisplayExcelFileDataCms(request,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @param request
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc IoT Group 엑셀 업로드 (IoT Group 등록 전용)
	 */
	@Operation(summary = "엑셀 업로드(IoT Group 등록 전용)", description = "IoT Group 등록 전용 엑셀을 업로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/iotGroupListExcelUpload", method = RequestMethod.POST)
	public HashMap<String,Object> iotGroupListExcelProc(MultipartHttpServletRequest request, Locale locale) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			resultMap = excelService.uploadIotGroupExcelFileDataTms(request,locale);
		}else{
			resultMap = excelService.uploadIotGroupExcelFileDataCms(request,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @param request
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc IoT Controller 엑셀 업로드 (IoT Controller 등록 전용)
	 */
	@Operation(summary = "엑셀 업로드(IoT Controller 등록 전용)", description = "IoT Controller 등록 전용 엑셀을 업로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/iotControllerListExcelUpload", method = RequestMethod.POST)
	public HashMap<String,Object> iotControllerListExcelProc(MultipartHttpServletRequest request, Locale locale) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			resultMap = excelService.uploadIotControllerExcelFileDataTms(request,locale);
		}else{
			resultMap = excelService.uploadIotControllerExcelFileDataCms(request,locale);
		}
		return resultMap;
	}

	/**
	 * @author 정지원
	 * @param request
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc IoT Receiver 엑셀 업로드 (IoT Receiver 등록 전용)
	 */
	@Operation(summary = "엑셀 업로드(IoT Receiver 등록 전용)", description = "IoT Receiver 등록 전용 엑셀을 업로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/iotReceiverListExcelUpload", method = RequestMethod.POST)
	public HashMap<String,Object> iotReceiverListExcelProc(MultipartHttpServletRequest request, Locale locale) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			resultMap = excelService.uploadIotReceiverExcelFileDataTms(request,locale);
		}else{
			resultMap = excelService.uploadIotReceiverExcelFileDataCms(request,locale);
		}
		return resultMap;
	}
	
	@Operation(summary = "엑셀 업로드(상품 등록 전용)", description = "상품 등록 전용 엑셀을 업로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/productListExcelUpload", method = RequestMethod.POST)
	public HashMap<String,Object> productListExcelProc(MultipartHttpServletRequest request, Locale locale) throws Exception{
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		resultMap = excelService.uploadProductExcelFileData(request, accountVo, locale);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param roomVo
	 * @return
	 * @throws Exception
	 * @desc 객실등록양식 다운로드 전 해당 가맹점의 의존 데이터 체크
	 */
	@Operation(summary = "객실등록양식 다운로드 전 해당 가맹점의 의존 데이터 체크", 
			description = "객실등록양식 다운로드 전 roomBuildingTypeVoList, roomFloorTypeVoList, roomTypeVoList 등 해당 가맹점의 의존 데이터를 체크한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/checkRoomDefendancy", method = RequestMethod.POST)
	public HashMap<String,Object> checkRoomDefendancy(HttpServletRequest req, Locale locale, @RequestBody RoomVo roomVo) throws Exception{
		return excelService.checkRoomDefendancy(req, roomVo, locale);
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @param displayVo
	 * @return
	 * @throws Exception
	 * @desc 디스플레이 등록 양식 다운로드 전 해당 가맹점의 의존 데이터 체크
	 */
	@Operation(summary = "디스플레이 등록 양식 다운로드 전 해당 가맹점의 의존 데이터 체크", 
			description = "디스플레이 등록 양식 다운로드 전 roomList, themeList, displayTypeList 등 해당 가맹점의 의존 데이터를 체크한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/checkDisplayDefendancy", method = RequestMethod.POST)
	public HashMap<String,Object> checkDisplayDefendancy(HttpServletRequest req, Locale locale, @RequestBody DisplayVo displayVo) throws Exception{
		return excelService.checkDisplayDefendancy(req, displayVo, locale);
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotGroupVo
	 * @return
	 * @throws Exception
	 * @desc IoT Group 등록 양식 다운로드 전 해당 가맹점의 의존 데이터 체크
	 */
	@Operation(summary = "IoT Group 등록 양식 다운로드 전 해당 가맹점의 의존 데이터 체크", 
			description = "IoT Group 등록 양식 다운로드 전 해당 가맹점의 의존 데이터를 체크한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/checkIotGroupDefendency", method = RequestMethod.POST)
	public HashMap<String,Object> checkIotGroupDefendency(HttpServletRequest req, Locale locale, @RequestBody IotGroupVo iotGroupVo) throws Exception{
		return excelService.checkIotGroupDefendency(req, iotGroupVo, locale);
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotReceiverVo
	 * @return
	 * @throws Exception
	 * @desc IoT Receiver 등록 양식 다운로드 전 해당 가맹점의 의존 데이터 체크
	 */
	
	@Operation(summary = "IoT Receiver 등록 양식 다운로드 전 해당 가맹점의 의존 데이터 체크", 
			description = "IoT Receiver 등록 양식 다운로드 전 해당 가맹점의 의존 데이터를 체크한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/checkIotReceiverDefendency", method = RequestMethod.POST)
	public HashMap<String,Object> checkIotReceiverDefendency(HttpServletRequest req, Locale locale, @RequestBody IotReceiverVo iotReceiverVo) throws Exception{
		return excelService.checkIotReceiverDefendency(req, iotReceiverVo, locale);
	}

	/**
	 * @author 정지원
	 * @param req
	 * @param locale
	 * @param iotControllverVo
	 * @return
	 * @throws Exception
	 * @desc IoT Controller 등록 양식 다운로드 전 해당 가맹점의 의존 데이터 체크
	 */
	@Operation(summary = "IoT Controller 등록 양식 다운로드 전 해당 가맹점의 의존 데이터 체크", 
			description = "IoT Controller 등록 양식 다운로드 전 해당 가맹점의 의존 데이터를 체크한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@ResponseBody
	@RequestMapping(value = "/excel/checkIotControllerDefendency", method = RequestMethod.POST)
	public HashMap<String,Object> checkIotControllerDefendency(HttpServletRequest req, Locale locale, @RequestBody IotControllerVo iotControllerVo) throws Exception{
		return excelService.checkIotControllerDefendency(req, iotControllerVo, locale);
	}

}
