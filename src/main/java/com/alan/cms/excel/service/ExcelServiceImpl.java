package com.alan.cms.excel.service;

import java.io.File;
import java.io.PrintWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationConstraint;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddressList;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.code.dao.CodeDao;
import com.alan.cms.code.vo.DisplayTypeVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.display.dao.DisplayDao;
import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.excel.dao.ExcelDao;
import com.alan.cms.iot.dao.IotDao;
import com.alan.cms.iot.vo.IotControllerVo;
import com.alan.cms.iot.vo.IotGroupVo;
import com.alan.cms.iot.vo.IotReceiverVo;
import com.alan.cms.position.dao.PositionDao;
import com.alan.cms.position.vo.RoomBuildingTypeVo;
import com.alan.cms.position.vo.RoomFloorTypeVo;
import com.alan.cms.position.vo.RoomTypeVo;
import com.alan.cms.room.dao.RoomDao;
import com.alan.cms.room.vo.RoomVo;
import com.alan.cms.shopping.dao.ShoppingDao;
import com.alan.cms.shopping.vo.ProductVo;
import com.alan.cms.theme.dao.ThemeDao;
import com.alan.cms.theme.vo.ThemeVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.spring.exception.MyBusinessException;
import com.alan.util.ExcelReadOption;
import com.alan.util.ExcelUtil;
import com.alan.util.SHA512SecureUtil;
import com.alan.util.StringTool;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

@Service
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"})
public class ExcelServiceImpl implements ExcelService{

	private static final Logger logger = LoggerFactory.getLogger(ExcelServiceImpl.class);
	
	@Autowired
	ExcelDao excelDao;

	@Autowired
	RoomDao roomDao;

	@Autowired
	PositionDao positionDao;

	@Autowired
	CompanyDao companyDao;

	@Autowired
	ThemeDao themeDao;

	@Autowired
	CodeDao codeDao;

	@Autowired
	DisplayDao displayDao;

	@Autowired
	IotDao iotDao;

	@Autowired
	private Environment env;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	@Autowired
	MessageSource messageSource;
	
	

	/**
	 * @author 김태경
	 * @desc 엑셀 데이터를 다운로드 한다. (공통사용) orderName = 수행 쿼리, jsp 메타 설정을 필요
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public void downloadExcelFileDataTms(HttpServletRequest req, HttpServletResponse res,
			Locale locale) throws Exception {
		// TODO Auto-generated method stub
		String orderName,searchInfoObject,headerInfoObjectList,saveFileName = null;
		if(StringUtils.isEmpty(req.getParameter("orderName")) || StringUtils.isEmpty(req.getParameter("searchInfoObject")) || StringUtils.isEmpty(req.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(req.getParameter("saveFileName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		//dao 쿼리 실행 메소드
		orderName = req.getParameter("orderName");
		//검색폼 데이터
		searchInfoObject = req.getParameter("searchInfoObject");
		//엑셀 정보 리스트
		headerInfoObjectList = req.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = req.getParameter("saveFileName");

		HashMap<String,Object> paramMap = new HashMap<String,Object>();
		Gson gson = new Gson();

		HashMap<String,Object> searchInfoObjectMap = gson.fromJson(searchInfoObject, new TypeToken<HashMap<String,Object>>(){}.getType());

		for ( String key : searchInfoObjectMap.keySet() ) {
			paramMap.put(key, searchInfoObjectMap.get(key));
		}

		int start = (Integer.parseInt((String)paramMap.get("currPage")) - 1) * Integer.parseInt((String)paramMap.get("pageRow"));
		int end = Integer.parseInt((String)paramMap.get("pageRow"));

		paramMap.put("start", start);
		paramMap.put("end", end);

		if(!StringUtils.isEmpty(paramMap.get("endDate"))) {
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			paramMap.put("endDate",StringTool.getDateCalculate((String)paramMap.get("endDate"),"d",1));
		}

		ArrayList<HashMap<String,Object>> excelDataList = null;
		Method[] methodList = excelDao.getClass().getMethods();

		endPoint : for(Method m : methodList) {
			if(m.getName().equals(orderName)) {
				excelDataList = (ArrayList<HashMap<String, Object>>) m.invoke(excelDao, paramMap);
				break endPoint;
			}
		}
		
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

    	// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {

			HashMap<String,String> keyCompareMap = new HashMap<String,String>();
			//셀넓이 자동 조절용 인데 현재 개발 안됨.
			//HashMap<String,Integer> sizeCompareMap = new HashMap<String,Integer>();
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
		    SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			int rowNo = 0;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			// 헤더 생성
			row = sheet.createRow(rowNo++);
			for(HashMap<String, String> headerMap :  headerInfoHashMapList) {
				cell = row.createCell(Integer.parseInt(headerMap.get("index")));
				cell.setCellStyle(headStyle);
				cell.setCellValue(headerMap.get("valueParam"));
				keyCompareMap.put(headerMap.get("keyParam"), headerMap.get("index"));
			}

			// 기본 셀 넓이 지정
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
	            sheet.setColumnWidth(x, 20*256);
	            //셀넓이 자동 조절용 인데 현재 개발 안됨.
	            //sizeCompareMap.put(String.valueOf(x), 20*256);
	        }

			// 데이터용 경계 스타일 테두리만 지정
			CellStyle bodyStyle = wb.createCellStyle();
			bodyStyle.setBorderTop(BorderStyle.THIN);
			bodyStyle.setBorderBottom(BorderStyle.THIN);
			bodyStyle.setBorderLeft(BorderStyle.THIN);
			bodyStyle.setBorderRight(BorderStyle.THIN);
			bodyStyle.setAlignment(HorizontalAlignment.CENTER);
			//화면에 뿌려질 데이터

			if(!StringUtils.isEmpty(excelDataList)) {
				for(int i = 0; i < excelDataList.size(); i++) {
					row = sheet.createRow(rowNo++);

					HashMap<String,Object> dataMap = excelDataList.get(i);
					Set<String> set = dataMap.keySet();
					Iterator<String> iterator = set.iterator();
					while(iterator.hasNext()){
						String key = iterator.next();
						if(!StringUtils.isEmpty(keyCompareMap.get(key))) {
							cell = row.createCell(Integer.parseInt(keyCompareMap.get(key)));
							cell.setCellStyle(bodyStyle);
							cell.setCellValue(dataMap.get(key) == null? "" : dataMap.get(key).toString());
							//셀넓이 자동 조절용 인데 현재 개발 안됨.
							//int valueLength = dataMap.get(key).toString().length();
						}
					}
				}
			}

			// 컨텐츠 타입과 파일명 지정
			res.setHeader("Set-Cookie", "fileDownload=true; path=/");
			res.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(res.getOutputStream());
			wb.dispose();
		}
	}

	/**
	 * @author 김태경
	 * @desc 엑셀 데이터를 다운로드 한다. (공통사용) orderName = 수행 쿼리 jsp 메타 설정을 필요
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public void downloadExcelFileDataCms(HttpServletRequest req, HttpServletResponse res,
			Locale locale) throws Exception {
		// TODO Auto-generated method stub
		AccountVo account = (AccountVo)req.getAttribute("user");

		String orderName,searchInfoObject,headerInfoObjectList,saveFileName = null;
		if(StringUtils.isEmpty(req.getParameter("orderName")) || StringUtils.isEmpty(req.getParameter("searchInfoObject")) || StringUtils.isEmpty(req.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(req.getParameter("saveFileName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		//dao 쿼리 실행 메소드
		orderName = req.getParameter("orderName");
		//검색폼 데이터
		searchInfoObject = req.getParameter("searchInfoObject");
		//엑셀 정보 리스트
		headerInfoObjectList = req.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = req.getParameter("saveFileName");


		HashMap<String,Object> paramMap = new HashMap<String,Object>();
		Gson gson = new Gson();

		HashMap<String,Object> searchInfoObjectMap = gson.fromJson(searchInfoObject, new TypeToken<HashMap<String,Object>>(){}.getType());

		for ( String key : searchInfoObjectMap.keySet() ) {
			paramMap.put(key, searchInfoObjectMap.get(key));
		}

		int start = (Integer.parseInt((String)paramMap.get("currPage")) - 1) * Integer.parseInt((String)paramMap.get("pageRow"));
		int end = Integer.parseInt((String)paramMap.get("pageRow"));

		paramMap.put("start", start);
		paramMap.put("end", end);



		if(!StringUtils.isEmpty(paramMap.get("endDate"))) {
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			paramMap.put("endDate",StringTool.getDateCalculate((String)paramMap.get("endDate"),"d",1));
		}

		paramMap.put("companyId", account.getCompanyId());

		ArrayList<HashMap<String,Object>> excelDataList = null;
		Method[] methodList = excelDao.getClass().getMethods();

		endPoint : for(Method m : methodList) {
			if(m.getName().equals(orderName)) {
				excelDataList = (ArrayList<HashMap<String, Object>>) m.invoke(excelDao, paramMap);
				break endPoint;
			}
		}

		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

    	// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {

			HashMap<String,String> keyCompareMap = new HashMap<String,String>();
			//셀넓이 자동 조절용 인데 현재 개발 안됨.
			//HashMap<String,Integer> sizeCompareMap = new HashMap<String,Integer>();
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
		    SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			int rowNo = 0;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.THIN);
			headStyle.setBorderBottom(BorderStyle.THIN);
			headStyle.setBorderLeft(BorderStyle.THIN);
			headStyle.setBorderRight(BorderStyle.THIN);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);

			// 헤더 생성
			row = sheet.createRow(rowNo++);
			for(HashMap<String, String> headerMap :  headerInfoHashMapList) {

				cell = row.createCell(Integer.parseInt(headerMap.get("index")));
				cell.setCellStyle(headStyle);
				cell.setCellValue(headerMap.get("valueParam"));
				keyCompareMap.put(headerMap.get("keyParam"), headerMap.get("index"));
			}

			// 기본 셀 넓이 지정
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
	            sheet.setColumnWidth(x, 20*256);
	            //셀넓이 자동 조절용 인데 현재 개발 안됨.
	            //sizeCompareMap.put(String.valueOf(x), 20*256);
	        }

			// 데이터용 경계 스타일 테두리만 지정
			CellStyle bodyStyle = wb.createCellStyle();
			bodyStyle.setBorderTop(BorderStyle.THIN);
			bodyStyle.setBorderBottom(BorderStyle.THIN);
			bodyStyle.setBorderLeft(BorderStyle.THIN);
			bodyStyle.setBorderRight(BorderStyle.THIN);
			bodyStyle.setAlignment(HorizontalAlignment.CENTER);

			if(!StringUtils.isEmpty(excelDataList)) {
				//화면에 뿌려질 데이터
				for(int i = 0; i < excelDataList.size(); i++) {
					row = sheet.createRow(rowNo++);

					HashMap<String,Object> dataMap = excelDataList.get(i);
					Set<String> set = dataMap.keySet();
					Iterator<String> iterator = set.iterator();
					while(iterator.hasNext()){
						String key = iterator.next();
						if(!StringUtils.isEmpty(keyCompareMap.get(key))) {
							cell = row.createCell(Integer.parseInt(keyCompareMap.get(key)));
							cell.setCellStyle(bodyStyle);
							cell.setCellValue(dataMap.get(key) == null? "" : dataMap.get(key).toString());
							//셀넓이 자동 조절용 인데 현재 개발 안됨.
							//int valueLength = dataMap.get(key).toString().length();
						}
					}
				}

			}
			// 컨텐츠 타입과 파일명 지정
			res.setHeader("Set-Cookie", "fileDownload=true; path=/");
			res.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(res.getOutputStream());
			wb.dispose();

		}

	}
	
	/**
	 * @author 최승환
	 * @desc 엑셀 데이터를 다운로드 한다. (쇼핑 사용) orderName = 수행 쿼리 jsp 메타 설정을 필요
	 */
	@SuppressWarnings("unchecked")
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public void downloadExcelFileData(HttpServletRequest req, HttpServletResponse res,
			Locale locale) throws Exception {
		// TODO Auto-generated method stub
		AccountVo account = (AccountVo)req.getAttribute("user");

		String orderName,searchInfoObject,headerInfoObjectList,saveFileName = null;
		if(StringUtils.isEmpty(req.getParameter("orderName")) || StringUtils.isEmpty(req.getParameter("searchInfoObject")) || StringUtils.isEmpty(req.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(req.getParameter("saveFileName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		//dao 쿼리 실행 메소드
		orderName = req.getParameter("orderName");
		//검색폼 데이터
		searchInfoObject = req.getParameter("searchInfoObject");
		//엑셀 정보 리스트
		headerInfoObjectList = req.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = req.getParameter("saveFileName");


		HashMap<String,Object> paramMap = new HashMap<String,Object>();
		Gson gson = new Gson();

		HashMap<String,Object> searchInfoObjectMap = gson.fromJson(searchInfoObject, new TypeToken<HashMap<String,Object>>(){}.getType());

		//하단 가맹점 검색에 따른 companyId 값 put과 겹침 추후 통합
		for ( String key : searchInfoObjectMap.keySet() ) {
			paramMap.put(key, searchInfoObjectMap.get(key));
		}

		int start = (Integer.parseInt((String)paramMap.get("currPage")) - 1) * Integer.parseInt((String)paramMap.get("pageRow"));
		int end = Integer.parseInt((String)paramMap.get("pageRow"));

		paramMap.put("start", start);
		paramMap.put("end", end);
		
		//검색 창에 가맹점 검색 시 해당 가맹점으로 리스트 조회 else (통합 : 전체검색, 가맹점 : 가맹점 검색)
		if(Integer.parseInt(searchInfoObjectMap.get("companyId").toString()) != 0) {
			paramMap.put("companyId", Integer.parseInt(searchInfoObjectMap.get("companyId").toString()));
		}else {
			paramMap.put("companyId", account.getCompanyId());
		}
		
		if(!StringUtils.isEmpty(paramMap.get("endDate"))) {
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			paramMap.put("endDate",StringTool.getDateCalculate((String)paramMap.get("endDate"),"d",1));
		}
		paramMap.put("lang",locale.getLanguage());
		logger.info("언어 : {}",locale.getLanguage());
		
		ArrayList<HashMap<String,Object>> excelDataList = null;
		Method[] methodList = excelDao.getClass().getMethods();
		endPoint : for(Method m : methodList) {
			if(m.getName().equals(orderName)) {
				excelDataList = (ArrayList<HashMap<String, Object>>) m.invoke(excelDao, paramMap);
				break endPoint;
			}
		}

		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

    	// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {

			HashMap<String,String> keyCompareMap = new HashMap<String,String>();
			//셀넓이 자동 조절용 인데 현재 개발 안됨.
			//HashMap<String,Integer> sizeCompareMap = new HashMap<String,Integer>();
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
		    SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			int rowNo = 0;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.THIN);
			headStyle.setBorderBottom(BorderStyle.THIN);
			headStyle.setBorderLeft(BorderStyle.THIN);
			headStyle.setBorderRight(BorderStyle.THIN);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);

			// 헤더 생성
			row = sheet.createRow(rowNo++);
			for(HashMap<String, String> headerMap :  headerInfoHashMapList) {

				cell = row.createCell(Integer.parseInt(headerMap.get("index")));
				cell.setCellStyle(headStyle);
				cell.setCellValue(headerMap.get("valueParam"));
				keyCompareMap.put(headerMap.get("keyParam"), headerMap.get("index"));
			}

			// 기본 셀 넓이 지정
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
	            sheet.setColumnWidth(x, 20*256);
	            //셀넓이 자동 조절용 인데 현재 개발 안됨.
	            //sizeCompareMap.put(String.valueOf(x), 20*256);
	        }

			// 데이터용 경계 스타일 테두리만 지정
			CellStyle bodyStyle = wb.createCellStyle();
			bodyStyle.setBorderTop(BorderStyle.THIN);
			bodyStyle.setBorderBottom(BorderStyle.THIN);
			bodyStyle.setBorderLeft(BorderStyle.THIN);
			bodyStyle.setBorderRight(BorderStyle.THIN);
			bodyStyle.setAlignment(HorizontalAlignment.CENTER);

			if(!StringUtils.isEmpty(excelDataList)) {
				//화면에 뿌려질 데이터
				for(int i = 0; i < excelDataList.size(); i++) {
					row = sheet.createRow(rowNo++);
					HashMap<String,Object> dataMap = excelDataList.get(i);
					Set<String> set = dataMap.keySet();
					Iterator<String> iterator = set.iterator();
					while(iterator.hasNext()){
						String key = iterator.next();
						if(!StringUtils.isEmpty(keyCompareMap.get(key))) {
							cell = row.createCell(Integer.parseInt(keyCompareMap.get(key)));
							cell.setCellStyle(bodyStyle);
							cell.setCellValue(dataMap.get(key) == null? "" : dataMap.get(key).toString());
							//셀넓이 자동 조절용 인데 현재 개발 안됨.
							//int valueLength = dataMap.get(key).toString().length();
						}
					}
				}

			}
			// 컨텐츠 타입과 파일명 지정
			res.setHeader("Set-Cookie", "fileDownload=true; path=/");
			res.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(res.getOutputStream());
			wb.dispose();

		}

	}	

	/**
	 * @author 김태경
	 * @desc 객실 정보를 업로드 한다.
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadRoomExcelFileDataTms(HttpServletRequest req, Locale locale) throws Exception {

		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.select.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileTms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){

        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E","F");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);

        int companyId = Integer.parseInt(excelContent.get(0).get("A").split(":")[0]);

		ArrayList<RoomBuildingTypeVo> roomBuildingTypeVoList = positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo) new RoomBuildingTypeVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<RoomFloorTypeVo> roomFloorTypeVoList = positionDao.selectRoomFloorTypeList((RoomFloorTypeVo) new RoomFloorTypeVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<RoomTypeVo> roomTypeVoList = positionDao.selectRoomTypeList((RoomTypeVo) new RoomTypeVo().setCompanyId(companyId).setUseYn("Y"));

		HashMap<String,Integer> roomBuildingTypeIdMap = new HashMap<String,Integer>();
		HashMap<String,Integer> roomFloorTypeIdMap = new HashMap<String,Integer>();
		HashMap<String,Integer> roomTypeIdMap = new HashMap<String,Integer>();

		for(RoomBuildingTypeVo v : roomBuildingTypeVoList) {
			roomBuildingTypeIdMap.put(v.getRoomBuildingTypeCode(), v.getRoomBuildingTypeId());
		}

		for(RoomFloorTypeVo v : roomFloorTypeVoList) {
			roomFloorTypeIdMap.put(v.getRoomFloorTypeCode(), v.getRoomFloorTypeId());
		}

		for(RoomTypeVo v : roomTypeVoList) {
			roomTypeIdMap.put(v.getRoomTypeCode(), v.getRoomTypeId());
		}

    	ArrayList<RoomVo> roomVoList = new ArrayList<RoomVo>();

    	int result = 0;
        try {

        	for(Map<String, String> content : excelContent) {

            	RoomVo roomVo = new RoomVo();
            	roomVo.setCompanyId(Integer.parseInt(content.get("A").split(":")[0]));
            	roomVo.setRoomBuildingTypeId(roomBuildingTypeIdMap.get(content.get("B").split(":")[0]));
            	roomVo.setRoomFloorTypeId(roomFloorTypeIdMap.get(content.get("C").split(":")[0]));
            	roomVo.setRoomTypeId(roomTypeIdMap.get(content.get("D").split(":")[0]));
            	if(content.get("E").contains(" ")) {
            	 	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("roomModify.space.room", null, locale));
        			return resultMap;
            	}
            	if(StringUtils.isEmpty(content.get("E"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("roomModify.noroom", null, locale));
        			return resultMap;
            	}
            	roomVo.setRoomName(content.get("E"));
            	roomVo.setUseYn(content.get("F"));
            	roomVoList.add(roomVo);
            }

	        if(roomVoList.size() == 0) {
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("room.excel.upload.nodata", null, locale));
				return resultMap;
	        }

	        try {
	        	result = excelDao.insertRoomList(roomVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}

        if(result > 0) {

        	ArrayList<RoomVo> roomCachelist = roomDao.selectRoomListByCompanyId(new RoomVo().setCompanyId(companyId));

        	try {
        		for(RoomVo vo : roomCachelist) {
        			//기기 정보 캐싱 key macAddress
        			hashOpsDataBase2.put(Constant.REDIS_ROOM_CACHE, String.valueOf(vo.getRoomId()), vo);
        			//클라이언트 DB 아이디를 키로 맥어드레스만 담긴 roomVo 를 캐싱 한다.
        		}
        	}catch (Exception e) {
        		TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        		e.printStackTrace();
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
    			return resultMap;
			}
        	resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
    		destFile.delete();
    		return resultMap;
        }else {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",  messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
        }
	}

	/**
	 * @author 김태경
	 * @desc 룸정보 리스트를 업로드 한다.
	 */
	@Override
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadRoomExcelFileDataCms(HttpServletRequest req, Locale locale) throws Exception {
		AccountVo session = (AccountVo)req.getAttribute("user");

		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.select.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileCms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);

        int companyId = session.getCompanyId();

		ArrayList<RoomBuildingTypeVo> roomBuildingTypeVoList = positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo) new RoomBuildingTypeVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<RoomFloorTypeVo> roomFloorTypeVoList = positionDao.selectRoomFloorTypeList((RoomFloorTypeVo) new RoomFloorTypeVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<RoomTypeVo> roomTypeVoList = positionDao.selectRoomTypeList((RoomTypeVo) new RoomTypeVo().setCompanyId(companyId).setUseYn("Y"));

		HashMap<String,Integer> roomBuildingTypeIdMap = new HashMap<String,Integer>();
		HashMap<String,Integer> roomFloorTypeIdMap = new HashMap<String,Integer>();
		HashMap<String,Integer> roomTypeIdMap = new HashMap<String,Integer>();


		for(RoomBuildingTypeVo v : roomBuildingTypeVoList) {
			roomBuildingTypeIdMap.put(v.getRoomBuildingTypeCode(), v.getRoomBuildingTypeId());
		}

		for(RoomFloorTypeVo v : roomFloorTypeVoList) {
			roomFloorTypeIdMap.put(v.getRoomFloorTypeCode(), v.getRoomFloorTypeId());
		}

		for(RoomTypeVo v : roomTypeVoList) {
			roomTypeIdMap.put(v.getRoomTypeCode(), v.getRoomTypeId());
		}

    	ArrayList<RoomVo> roomVoList = new ArrayList<RoomVo>();

    	int result = 0;
        try {

        	for(Map<String, String> content : excelContent) {
            	RoomVo roomVo = new RoomVo();
            	roomVo.setCompanyId(companyId);
            	roomVo.setRoomBuildingTypeId(roomBuildingTypeIdMap.get(content.get("A").split(":")[0]));
            	roomVo.setRoomFloorTypeId(roomFloorTypeIdMap.get(content.get("B").split(":")[0]));
            	roomVo.setRoomTypeId(roomTypeIdMap.get(content.get("C").split(":")[0]));
            	if(content.get("D").contains(" ")) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("roomModify.space.room", null, locale));
        			return resultMap;
            	}
            	if(StringUtils.isEmpty(content.get("D"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("roomModify.noroom", null, locale));
        			return resultMap;
            	}
            	roomVo.setRoomName(content.get("D"));
            	roomVo.setUseYn(content.get("E"));
            	roomVoList.add(roomVo);
            }

	        if(roomVoList.size() == 0) {
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("room.excel.upload.nodata", null, locale));
				return resultMap;
	        }

	        try {
	        	result = excelDao.insertRoomList(roomVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}

        if(result > 0) {

        	ArrayList<RoomVo> roomCachelist = roomDao.selectRoomListByCompanyId(new RoomVo().setCompanyId(companyId));

        	try {
        		for(RoomVo vo : roomCachelist) {
        			//기기 정보 캐싱 key macAddress
        			hashOpsDataBase2.put(Constant.REDIS_ROOM_CACHE, String.valueOf(vo.getRoomId()), vo);
        			//클라이언트 DB 아이디를 키로 맥어드레스만 담긴 roomVo 를 캐싱 한다.
        		}
        	}catch (Exception e) {
        		TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
    			return resultMap;
			}
        	resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
    		destFile.delete();
    		return resultMap;
        }else {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
        }
	}

	/**
	 * @author 김태경
	 * @desc 룸 정보 업로드 엑셀 양식을 다운로드 한다
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public void downloadRoomSampleExcelFileTms(HttpServletRequest request, HttpServletResponse response, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		String headerInfoObjectList,saveFileName = null;
		int companyId = 0;
		String companyName = "";
		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName")) || StringUtils.isEmpty(request.getParameter("companyId")) || StringUtils.isEmpty(request.getParameter("companyName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");
		companyId = Integer.parseInt(request.getParameter("companyId"));
		companyName = request.getParameter("companyName");



		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

    	// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
		    SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
//			headerFont.setFontName("나눔고딕");
//			headerFont.setFontHeight((short)1000);
//			headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
	        }

			// 제약 조건 설정
			ArrayList<RoomBuildingTypeVo> roomBuildingTypeVoList = positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo) new RoomBuildingTypeVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<RoomFloorTypeVo> roomFloorTypeVoList = positionDao.selectRoomFloorTypeList((RoomFloorTypeVo) new RoomFloorTypeVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<RoomTypeVo> roomTypeVoList = positionDao.selectRoomTypeList((RoomTypeVo) new RoomTypeVo().setCompanyId(companyId).setUseYn("Y"));

			//roomBuildingTypeVoList, roomFloorTypeVoList, roomTypeVoList 값중 빈 리스트가 있을경우 오류.
			if(StringUtils.isEmpty(roomBuildingTypeVoList) ||
					roomBuildingTypeVoList.size() == 0 ||
					StringUtils.isEmpty(roomFloorTypeVoList) ||
					roomFloorTypeVoList.size() == 0 ||
					StringUtils.isEmpty(roomTypeVoList) ||
					roomTypeVoList.size() == 0
					) {
				JsonObject result = new JsonObject();
				result.addProperty("result", Constant.XHR_REQUEST_FAIL);
				result.addProperty("msg", messageSource.getMessage("room.no.position", null, locale));
				PrintWriter out = response.getWriter();
		        response.setContentType("text/html");
		        response.setCharacterEncoding("UTF-8");
		        out.write(result.toString());
		        out.flush();
		        return;
			}

			ArrayList<String> roomBuildingTypeIdList = new ArrayList<String>();
			ArrayList<String> roomFloorTypeIdList = new ArrayList<String>();
			ArrayList<String> roomTypeIdList = new ArrayList<String>();

			for(RoomBuildingTypeVo v : roomBuildingTypeVoList) {
				roomBuildingTypeIdList.add(v.getRoomBuildingTypeCode() + ":" + v.getRoomBuildingTypeName());
			}

			for(RoomFloorTypeVo v : roomFloorTypeVoList) {
				roomFloorTypeIdList.add(v.getRoomFloorTypeCode() + ":" + v.getRoomFloorTypeName());
			}

			for(RoomTypeVo v : roomTypeVoList) {
				roomTypeIdList.add(v.getRoomTypeCode() + ":" + v.getRoomTypeName());
			}

			DataValidationHelper validationHelper = sheet.getDataValidationHelper()	;

			DataValidationConstraint headerConstraint = validationHelper.createExplicitListConstraint(new String[] {""});
			CellRangeAddressList headerRegions = new CellRangeAddressList(0,0,-1,-1);
			DataValidation headerValidation = validationHelper.createValidation(headerConstraint, headerRegions);
			headerValidation.setSuppressDropDownArrow(false);
			headerValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			headerValidation.setShowErrorBox(true);
			headerValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			headerValidation.setEmptyCellAllowed(false);

			DataValidationConstraint companyIdConstraint = validationHelper.createExplicitListConstraint(new String[] { String.valueOf(companyId) + ":" + companyName  });
			DataValidationConstraint roomBuildingTypeConstraint = validationHelper.createExplicitListConstraint(roomBuildingTypeIdList.toArray(new String[roomBuildingTypeIdList.size()]));
			DataValidationConstraint roomFloorTypeConstraint = validationHelper.createExplicitListConstraint(roomFloorTypeIdList.toArray(new String[roomFloorTypeIdList.size()]));
			DataValidationConstraint roomTypeConstraint = validationHelper.createExplicitListConstraint(roomTypeIdList.toArray(new String[roomTypeIdList.size()]));
			DataValidationConstraint useYnConstraint = validationHelper.createExplicitListConstraint(new String[] {"Y","N"});

			CellRangeAddressList companyIdRegions = new CellRangeAddressList(1,10000,0,0);
			DataValidation companyIdValidation = validationHelper.createValidation(companyIdConstraint, companyIdRegions);
			companyIdValidation.setSuppressDropDownArrow(true);
			companyIdValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			companyIdValidation.setShowErrorBox(true);
			companyIdValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			companyIdValidation.setEmptyCellAllowed(false);

			CellRangeAddressList roomBuildingTypeRegions = new CellRangeAddressList(1,10000,1,1);
			DataValidation roomBuildingTypeValidation = validationHelper.createValidation(roomBuildingTypeConstraint, roomBuildingTypeRegions);
			roomBuildingTypeValidation.setSuppressDropDownArrow(true);
			roomBuildingTypeValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomBuildingTypeValidation.setShowErrorBox(true);
			roomBuildingTypeValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomBuildingTypeValidation.setEmptyCellAllowed(false);

			CellRangeAddressList roomFloorTypeRegions = new CellRangeAddressList(1,10000,2,2);
			DataValidation roomFloorTypeValidation = validationHelper.createValidation(roomFloorTypeConstraint, roomFloorTypeRegions);
			roomFloorTypeValidation.setSuppressDropDownArrow(true);
			roomFloorTypeValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomFloorTypeValidation.setShowErrorBox(true);
			roomFloorTypeValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomFloorTypeValidation.setEmptyCellAllowed(false);

			CellRangeAddressList roomTypeRegions = new CellRangeAddressList(1,10000,3,3);
			DataValidation roomTypeValidation = validationHelper.createValidation(roomTypeConstraint, roomTypeRegions);
			roomTypeValidation.setSuppressDropDownArrow(true);
			roomTypeValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomTypeValidation.setShowErrorBox(true);
			roomTypeValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomTypeValidation.setEmptyCellAllowed(false);

			CellRangeAddressList useYnRegions = new CellRangeAddressList(1,10000,5,5);
			DataValidation useYnValidation = validationHelper.createValidation(useYnConstraint, useYnRegions);
			useYnValidation.setSuppressDropDownArrow(true);
			useYnValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			useYnValidation.setShowErrorBox(true);
			useYnValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			useYnValidation.setEmptyCellAllowed(false);

			sheet.addValidationData(headerValidation);
			sheet.addValidationData(companyIdValidation);
			sheet.addValidationData(roomBuildingTypeValidation);
			sheet.addValidationData(roomFloorTypeValidation);
			sheet.addValidationData(roomTypeValidation);
			sheet.addValidationData(useYnValidation);

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}

	}

	/**
	 * @author 김태경
	 * @desc 룸 정보 업로드 엑셀 양식을 다운로드 한다
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override public void downloadRoomSampleExcelFileCms(HttpServletRequest request,
			HttpServletResponse response, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		AccountVo session = (AccountVo)request.getAttribute("user");

		String headerInfoObjectList,saveFileName = null;
		int companyId = session.getCompanyId();

		String companyName = "";
		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		if(companyId == 0) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}


		CompanyVo target = companyDao.selectCompany(new CompanyVo().setLang(locale.toString()).setCompanyId(companyId));
		companyName = target.getCompanyName();

		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");



		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

		// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
			SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
			//				headerFont.setFontName("나눔고딕");
			//				headerFont.setFontHeight((short)1000);
			//				headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
			}

			// 제약 조건 설정
			ArrayList<RoomBuildingTypeVo> roomBuildingTypeVoList = positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo) new RoomBuildingTypeVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<RoomFloorTypeVo> roomFloorTypeVoList = positionDao.selectRoomFloorTypeList((RoomFloorTypeVo) new RoomFloorTypeVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<RoomTypeVo> roomTypeVoList = positionDao.selectRoomTypeList((RoomTypeVo) new RoomTypeVo().setCompanyId(companyId).setUseYn("Y"));


			//roomBuildingTypeVoList, roomFloorTypeVoList, roomTypeVoList, 값중 빈 리스트가 있을경우 오류.
			if(StringUtils.isEmpty(roomBuildingTypeVoList) ||
					roomBuildingTypeVoList.size() == 0 ||
					StringUtils.isEmpty(roomFloorTypeVoList) ||
					roomFloorTypeVoList.size() == 0 ||
					StringUtils.isEmpty(roomTypeVoList) ||
					roomTypeVoList.size() == 0
					) {
				JsonObject result = new JsonObject();
				result.addProperty("result", Constant.XHR_REQUEST_FAIL);
				result.addProperty("msg", messageSource.getMessage("room.no.position", null, locale));
				PrintWriter out = response.getWriter();
				response.setContentType("text/html");
				response.setCharacterEncoding("UTF-8");
				out.write(result.toString());
				out.flush();
				return;
			}

			ArrayList<String> roomBuildingTypeIdList = new ArrayList<String>();
			ArrayList<String> roomFloorTypeIdList = new ArrayList<String>();
			ArrayList<String> roomTypeIdList = new ArrayList<String>();

			for(RoomBuildingTypeVo v : roomBuildingTypeVoList) {
				roomBuildingTypeIdList.add(v.getRoomBuildingTypeCode() + ":" + v.getRoomBuildingTypeName());
			}

			for(RoomFloorTypeVo v : roomFloorTypeVoList) {
				roomFloorTypeIdList.add(v.getRoomFloorTypeCode() + ":" + v.getRoomFloorTypeName());
			}

			for(RoomTypeVo v : roomTypeVoList) {
				roomTypeIdList.add(v.getRoomTypeCode() + ":" + v.getRoomTypeName());
			}

			DataValidationHelper validationHelper = sheet.getDataValidationHelper()	;

			DataValidationConstraint headerConstraint = validationHelper.createExplicitListConstraint(new String[] {""});
			CellRangeAddressList headerRegions = new CellRangeAddressList(0,0,-1,-1);
			DataValidation headerValidation = validationHelper.createValidation(headerConstraint, headerRegions);
			headerValidation.setSuppressDropDownArrow(false);
			headerValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			headerValidation.setShowErrorBox(true);
			headerValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			headerValidation.setEmptyCellAllowed(false);

			DataValidationConstraint roomBuildingTypeConstraint = validationHelper.createExplicitListConstraint(roomBuildingTypeIdList.toArray(new String[roomBuildingTypeIdList.size()]));
			DataValidationConstraint roomFloorTypeConstraint = validationHelper.createExplicitListConstraint(roomFloorTypeIdList.toArray(new String[roomFloorTypeIdList.size()]));
			DataValidationConstraint roomTypeConstraint = validationHelper.createExplicitListConstraint(roomTypeIdList.toArray(new String[roomTypeIdList.size()]));
			DataValidationConstraint useYnConstraint = validationHelper.createExplicitListConstraint(new String[] {"Y","N"});

			CellRangeAddressList roomBuildingTypeRegions = new CellRangeAddressList(1,10000,0,0);
			DataValidation roomBuildingTypeValidation = validationHelper.createValidation(roomBuildingTypeConstraint, roomBuildingTypeRegions);
			roomBuildingTypeValidation.setSuppressDropDownArrow(true);
			roomBuildingTypeValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomBuildingTypeValidation.setShowErrorBox(true);
			roomBuildingTypeValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomBuildingTypeValidation.setEmptyCellAllowed(false);

			CellRangeAddressList roomFloorTypeRegions = new CellRangeAddressList(1,10000,1,1);
			DataValidation roomFloorTypeValidation = validationHelper.createValidation(roomFloorTypeConstraint, roomFloorTypeRegions);
			roomFloorTypeValidation.setSuppressDropDownArrow(true);
			roomFloorTypeValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomFloorTypeValidation.setShowErrorBox(true);
			roomFloorTypeValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomFloorTypeValidation.setEmptyCellAllowed(false);

			CellRangeAddressList roomTypeRegions = new CellRangeAddressList(1,10000,2,2);
			DataValidation roomTypeValidation = validationHelper.createValidation(roomTypeConstraint, roomTypeRegions);
			roomTypeValidation.setSuppressDropDownArrow(true);
			roomTypeValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomTypeValidation.setShowErrorBox(true);
			roomTypeValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomTypeValidation.setEmptyCellAllowed(false);

			CellRangeAddressList useYnRegions = new CellRangeAddressList(1,10000,4,4);
			DataValidation useYnValidation = validationHelper.createValidation(useYnConstraint, useYnRegions);
			useYnValidation.setSuppressDropDownArrow(true);
			useYnValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			useYnValidation.setShowErrorBox(true);
			useYnValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			useYnValidation.setEmptyCellAllowed(false);

			sheet.addValidationData(headerValidation);
			sheet.addValidationData(roomBuildingTypeValidation);
			sheet.addValidationData(roomFloorTypeValidation);
			sheet.addValidationData(roomTypeValidation);
			sheet.addValidationData(useYnValidation);

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 정보 업로드 엑셀 양식을 다운로드 한다
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public void downloadDisplaySampleExcelFileTms(HttpServletRequest request, HttpServletResponse response, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		String headerInfoObjectList,saveFileName = null;
		int companyId = 0;
		String companyName = "";
		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName")) || StringUtils.isEmpty(request.getParameter("companyId")) || StringUtils.isEmpty(request.getParameter("companyName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");
		companyId = Integer.parseInt(request.getParameter("companyId"));
		companyName = request.getParameter("companyName");


		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

    	// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
		    SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
//			headerFont.setFontName("나눔고딕");
//			headerFont.setFontHeight((short)1000);
//			headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
	        }

			// 제약 조건 설정
			ArrayList<RoomVo> roomList = roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
			for(CompanyVo vo : companyList) {
				companyIdLIst.add(vo.getCompanyId());
			}
			ArrayList<ThemeVo> themeList = themeDao.selectThemeListByCompanyId((ThemeVo)new ThemeVo().setCompanyIdList(companyIdLIst).setUseYn("Y"));
			ArrayList<DisplayTypeVo> displayTypeList = codeDao.selectDisplayTypeList((DisplayTypeVo)new DisplayTypeVo().setLang(locale.toString()).setUseYn("Y"));

			//roomList, companyList, themeList 값중 빈 리스트가 있을경우 오류.
			if(StringUtils.isEmpty(roomList) ||
					roomList.size() == 0 ||
					StringUtils.isEmpty(themeList) ||
					themeList.size() == 0 ||
					StringUtils.isEmpty(displayTypeList) ||
					displayTypeList.size() == 0
					) {
				JsonObject result = new JsonObject();
				result.addProperty("result", Constant.XHR_REQUEST_FAIL);
				result.addProperty("msg", messageSource.getMessage("display.no.data", null, locale));
				PrintWriter out = response.getWriter();
		        response.setContentType("text/html");
		        response.setCharacterEncoding("UTF-8");
		        out.write(result.toString());
		        out.flush();
		        return;
			}

			ArrayList<String> roomIdList = new ArrayList<String>();
			ArrayList<String> themeIdList = new ArrayList<String>();
			ArrayList<String> displayTypeIdList = new ArrayList<String>();

			for(RoomVo v : roomList) {
				roomIdList.add(v.getRoomId() + ":" + v.getRoomName());
			}

			for(ThemeVo v : themeList) {
				themeIdList.add(v.getThemeId() + ":" + v.getThemeName());
			}

			for(DisplayTypeVo vo : displayTypeList) {
				displayTypeIdList.add(vo.getDisplayTypeId() + ":" + vo.getDisplayTypeName());
			}

			DataValidationHelper validationHelper = sheet.getDataValidationHelper()	;

			DataValidationConstraint headerConstraint = validationHelper.createExplicitListConstraint(new String[] {""});
			CellRangeAddressList headerRegions = new CellRangeAddressList(0,0,-1,-1);
			DataValidation headerValidation = validationHelper.createValidation(headerConstraint, headerRegions);
			headerValidation.setSuppressDropDownArrow(false);
			headerValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			headerValidation.setShowErrorBox(true);
			headerValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			headerValidation.setEmptyCellAllowed(false);

			DataValidationConstraint companyIdConstraint = validationHelper.createExplicitListConstraint(new String[] { String.valueOf(companyId) + ":" + companyName  });
			DataValidationConstraint roomIdConstraint = validationHelper.createExplicitListConstraint(roomIdList.toArray(new String[roomIdList.size()]));
			DataValidationConstraint themeIdConstraint = validationHelper.createExplicitListConstraint(themeIdList.toArray(new String[themeIdList.size()]));
			DataValidationConstraint displayTypeIdConstraint = validationHelper.createExplicitListConstraint(displayTypeIdList.toArray(new String[displayTypeIdList.size()]));
			DataValidationConstraint useYnConstraint = validationHelper.createExplicitListConstraint(new String[] {"Y","N"});

			CellRangeAddressList companyIdRegions = new CellRangeAddressList(1,10000,0,0);
			DataValidation companyIdValidation = validationHelper.createValidation(companyIdConstraint, companyIdRegions);
			companyIdValidation.setSuppressDropDownArrow(true);
			companyIdValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			companyIdValidation.setShowErrorBox(true);
			companyIdValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			companyIdValidation.setEmptyCellAllowed(false);

			CellRangeAddressList roomRegions = new CellRangeAddressList(1,10000,1,1);
			DataValidation roomValidation = validationHelper.createValidation(roomIdConstraint, roomRegions);
			roomValidation.setSuppressDropDownArrow(true);
			roomValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomValidation.setShowErrorBox(true);
			roomValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomValidation.setEmptyCellAllowed(false);

			CellRangeAddressList themeRegions = new CellRangeAddressList(1,10000,2,2);
			DataValidation themeValidation = validationHelper.createValidation(themeIdConstraint, themeRegions);
			themeValidation.setSuppressDropDownArrow(true);
			themeValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			themeValidation.setShowErrorBox(true);
			themeValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			themeValidation.setEmptyCellAllowed(false);

			CellRangeAddressList displayTypeRegions = new CellRangeAddressList(1,10000,3,3);
			DataValidation displayTypeValidation = validationHelper.createValidation(displayTypeIdConstraint, displayTypeRegions);
			displayTypeValidation.setSuppressDropDownArrow(true);
			displayTypeValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			displayTypeValidation.setShowErrorBox(true);
			displayTypeValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			displayTypeValidation.setEmptyCellAllowed(false);

			CellRangeAddressList useYnRegions = new CellRangeAddressList(1,10000,7,7);
			DataValidation useYnValidation = validationHelper.createValidation(useYnConstraint, useYnRegions);
			useYnValidation.setSuppressDropDownArrow(true);
			useYnValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			useYnValidation.setShowErrorBox(true);
			useYnValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			useYnValidation.setEmptyCellAllowed(false);

			sheet.addValidationData(headerValidation);
			sheet.addValidationData(companyIdValidation);
			sheet.addValidationData(roomValidation);
			sheet.addValidationData(themeValidation);
			sheet.addValidationData(displayTypeValidation);
			sheet.addValidationData(useYnValidation);

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}

	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 정보 업로드 엑셀 양식을 다운로드 한다
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override public void downloadDisplaySampleExcelFileCms(HttpServletRequest request,
			HttpServletResponse response, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		AccountVo session = (AccountVo)request.getAttribute("user");

		String headerInfoObjectList,saveFileName = null;
		int companyId = session.getCompanyId();

		String companyName = "";
		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		if(companyId == 0) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}


		CompanyVo target = companyDao.selectCompany(new CompanyVo().setLang(locale.toString()).setCompanyId(companyId));
		companyName = target.getCompanyName();

		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");



		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

		// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
			SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
			//				headerFont.setFontName("나눔고딕");
			//				headerFont.setFontHeight((short)1000);
			//				headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
			}

			// 제약 조건 설정
			ArrayList<RoomVo> roomList = roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
			for(CompanyVo vo : companyList) {
				companyIdLIst.add(vo.getCompanyId());
			}
			ArrayList<ThemeVo> themeList = themeDao.selectThemeListByCompanyId((ThemeVo)new ThemeVo().setCompanyIdList(companyIdLIst).setUseYn("Y"));
			ArrayList<DisplayTypeVo> displayTypeList = codeDao.selectDisplayTypeList((DisplayTypeVo)new DisplayTypeVo().setLang(locale.toString()).setUseYn("Y"));

			//roomList, companyList, themeList 값중 빈 리스트가 있을경우 오류.
			if(StringUtils.isEmpty(roomList) ||
					roomList.size() == 0 ||
					StringUtils.isEmpty(themeList) ||
					themeList.size() == 0 ||
					StringUtils.isEmpty(displayTypeList) ||
					displayTypeList.size() == 0
					) {
				JsonObject result = new JsonObject();
				result.addProperty("result", Constant.XHR_REQUEST_FAIL);
				result.addProperty("msg", messageSource.getMessage("display.no.data", null, locale));
				PrintWriter out = response.getWriter();
		        response.setContentType("text/html");
		        response.setCharacterEncoding("UTF-8");
		        out.write(result.toString());
		        out.flush();
		        return;
			}

			ArrayList<String> roomIdList = new ArrayList<String>();
			ArrayList<String> themeIdList = new ArrayList<String>();
			ArrayList<String> displayTypeIdList = new ArrayList<String>();

			for(RoomVo v : roomList) {
				roomIdList.add(v.getRoomId() + ":" + v.getRoomName());
			}

			for(ThemeVo v : themeList) {
				themeIdList.add(v.getThemeId() + ":" + v.getThemeName());
			}

			for(DisplayTypeVo vo : displayTypeList) {
				displayTypeIdList.add(vo.getDisplayTypeId() + ":" + vo.getDisplayTypeName());
			}

			DataValidationHelper validationHelper = sheet.getDataValidationHelper()	;

			DataValidationConstraint headerConstraint = validationHelper.createExplicitListConstraint(new String[] {""});
			CellRangeAddressList headerRegions = new CellRangeAddressList(0,0,-1,-1);
			DataValidation headerValidation = validationHelper.createValidation(headerConstraint, headerRegions);
			headerValidation.setSuppressDropDownArrow(false);
			headerValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			headerValidation.setShowErrorBox(true);
			headerValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			headerValidation.setEmptyCellAllowed(false);

			DataValidationConstraint roomIdConstraint = validationHelper.createExplicitListConstraint(roomIdList.toArray(new String[roomIdList.size()]));
			DataValidationConstraint themeIdConstraint = validationHelper.createExplicitListConstraint(themeIdList.toArray(new String[themeIdList.size()]));
			DataValidationConstraint displayTypeIdConstraint = validationHelper.createExplicitListConstraint(displayTypeIdList.toArray(new String[displayTypeIdList.size()]));
			DataValidationConstraint useYnConstraint = validationHelper.createExplicitListConstraint(new String[] {"Y","N"});

			CellRangeAddressList roomRegions = new CellRangeAddressList(1,10000,0,0);
			DataValidation roomValidation = validationHelper.createValidation(roomIdConstraint, roomRegions);
			roomValidation.setSuppressDropDownArrow(true);
			roomValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomValidation.setShowErrorBox(true);
			roomValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomValidation.setEmptyCellAllowed(false);

			CellRangeAddressList themeRegions = new CellRangeAddressList(1,10000,1,1);
			DataValidation themeValidation = validationHelper.createValidation(themeIdConstraint, themeRegions);
			themeValidation.setSuppressDropDownArrow(true);
			themeValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			themeValidation.setShowErrorBox(true);
			themeValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			themeValidation.setEmptyCellAllowed(false);

			CellRangeAddressList displayTypeRegions = new CellRangeAddressList(1,10000,2,2);
			DataValidation displayTypeValidation = validationHelper.createValidation(displayTypeIdConstraint, displayTypeRegions);
			displayTypeValidation.setSuppressDropDownArrow(true);
			displayTypeValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			displayTypeValidation.setShowErrorBox(true);
			displayTypeValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			displayTypeValidation.setEmptyCellAllowed(false);

			CellRangeAddressList useYnRegions = new CellRangeAddressList(1,10000,6,6);
			DataValidation useYnValidation = validationHelper.createValidation(useYnConstraint, useYnRegions);
			useYnValidation.setSuppressDropDownArrow(true);
			useYnValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			useYnValidation.setShowErrorBox(true);
			useYnValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			useYnValidation.setEmptyCellAllowed(false);

			sheet.addValidationData(headerValidation);
			sheet.addValidationData(roomValidation);
			sheet.addValidationData(themeValidation);
			sheet.addValidationData(displayTypeValidation);
			sheet.addValidationData(useYnValidation);

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}
	}

	/**
	 * @author 김태경
	 * @desc 객실 등록 엑셀 양식 다운로드에 필요한 roomBuildingTypeVoList, roomFloorTypeVoList, roomTypeVoList 를 조회하여 데이터가 없을 경우 fail
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> checkRoomDefendancy(HttpServletRequest request, RoomVo roomVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)request.getAttribute("user");
		int companyId = session.getCompanyId();

		//TMS
		if(roomVo.getCompanyId() != 0) {
			companyId = roomVo.getCompanyId();
		}
		// 제약 조건 설정
		ArrayList<RoomBuildingTypeVo> roomBuildingTypeVoList = positionDao.selectRoomBuildingTypeList((RoomBuildingTypeVo) new RoomBuildingTypeVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<RoomFloorTypeVo> roomFloorTypeVoList = positionDao.selectRoomFloorTypeList((RoomFloorTypeVo) new RoomFloorTypeVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<RoomTypeVo> roomTypeVoList = positionDao.selectRoomTypeList((RoomTypeVo) new RoomTypeVo().setCompanyId(companyId).setUseYn("Y"));

		//roomBuildingTypeVoList, roomFloorTypeVoList, roomTypeVoList 값중 빈 리스트가 있을경우 오류.
		if(StringUtils.isEmpty(roomBuildingTypeVoList) ||
				roomBuildingTypeVoList.size() == 0 ||
				StringUtils.isEmpty(roomFloorTypeVoList) ||
				roomFloorTypeVoList.size() == 0 ||
				StringUtils.isEmpty(roomTypeVoList) ||
				roomTypeVoList.size() == 0
				) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", "공간 정보 등록후 다운로드 가능 합니다.");
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 등록 양식 다운로드에 필요한 roomList, themeList, displayTypeList 를 조회하여 데이터가 없을 경우 fail
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> checkDisplayDefendancy(HttpServletRequest req, DisplayVo displayVo, Locale locale)
			throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		//TMS
		if(displayVo.getCompanyId() != 0) {
			companyId = displayVo.getCompanyId();
		}

		// 제약 조건 설정
		ArrayList<RoomVo> roomList = roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
		for(CompanyVo vo : companyList) {
			companyIdLIst.add(vo.getCompanyId());
		}
		ArrayList<ThemeVo> themeList = themeDao.selectThemeListByCompanyId((ThemeVo)new ThemeVo().setCompanyIdList(companyIdLIst).setUseYn("Y"));
		ArrayList<DisplayTypeVo> displayTypeList = codeDao.selectDisplayTypeList((DisplayTypeVo)new DisplayTypeVo().setLang(locale.toString()).setUseYn("Y"));

		//roomList, companyList, themeList 값중 빈 리스트가 있을경우 오류.
		if(StringUtils.isEmpty(roomList) ||
				roomList.size() == 0 ||
				StringUtils.isEmpty(themeList) ||
				themeList.size() == 0 ||
				StringUtils.isEmpty(displayTypeList) ||
				displayTypeList.size() == 0
				) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", "객실, 테마, 디스플레이 타입이 등록 되어야 합니다.");
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		}

		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 리스트를 엑셀파일로 업로드 한다.
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadDisplayExcelFileDataTms(HttpServletRequest req, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.select.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileTms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){

        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E","F","G","H");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);

        int companyId = Integer.parseInt(excelContent.get(0).get("A").split(":")[0]);
    	ArrayList<DisplayVo> displayVoList = new ArrayList<DisplayVo>();

    	int result = 0;
        try {

        	for(Map<String, String> content : excelContent) {
            	DisplayVo displayVo = new DisplayVo();
            	displayVo.setCompanyId(Integer.parseInt(content.get("A").split(":")[0]));
            	displayVo.setRoomId(Integer.parseInt(content.get("B").split(":")[0]));
            	displayVo.setThemeId(Integer.parseInt(content.get("C").split(":")[0]));
            	displayVo.setDisplayTypeId(Integer.parseInt(content.get("D").split(":")[0]));
            	if(StringUtils.isEmpty(content.get("E"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("displayModify.no.modelName.msg", null, locale));
        			return resultMap;
            	}
            	displayVo.setModel(content.get("E"));
            	if(StringUtils.isEmpty(content.get("F"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("displayModify.no.os.msg", null, locale));
        			return resultMap;
            	}
            	displayVo.setOsVer(content.get("F"));
            	if(StringUtils.isEmpty(content.get("G"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("displayModify.no.appKey.msg", null, locale));
        			return resultMap;
            	}
            	displayVo.setAppKey(content.get("G"));
            	displayVo.setUseYn(content.get("H"));
            	displayVo.setPw(SHA512SecureUtil.incryptSha512(content.get("G"), Constant.SHA_512_SALT));

            	displayVoList.add(displayVo);
            }

	        if(displayVoList.size() == 0) {
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("room.excel.upload.nodata", null, locale));
				return resultMap;
	        }

	        try {
	        	result = excelDao.insertDisplayList(displayVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}

        if(result > 0) {
        	ArrayList<DisplayVo> cache = displayDao.selectDisplayListByCompanyId(new DisplayVo().setCompanyId(companyId));
        	try {
        		for(DisplayVo vo : cache) {
        			//기기 정보 캐싱 key macAddress
        			hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(vo.getDisplayId()), vo);
        			//클라이언트 DB 아이디를 키로 맥어드레스만 담긴 roomVo 를 캐싱 한다.
        		}
        	}catch (Exception e) {
        		TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        		e.printStackTrace();
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
    			return resultMap;
			}
        	resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
    		destFile.delete();
    		return resultMap;
        }else {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",  messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
        }
	}

	/**
	 * @author 김태경
	 * @desc 디스플레이 리스트를 엑셀파일로 업로드 한다.
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadDisplayExcelFileDataCms(HttpServletRequest req, Locale locale)
			throws Exception {
		AccountVo session = (AccountVo)req.getAttribute("user");
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.select.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileTms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){

        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E","F","G","H");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);

        int companyId = session.getCompanyId();
    	ArrayList<DisplayVo> displayVoList = new ArrayList<DisplayVo>();

    	int result = 0;
        try {

        	for(Map<String, String> content : excelContent) {
            	DisplayVo displayVo = new DisplayVo();
            	displayVo.setCompanyId(companyId);
            	displayVo.setRoomId(Integer.parseInt(content.get("A").split(":")[0]));
            	if(!StringUtils.isEmpty(content.get("B"))) {
            		displayVo.setThemeId(Integer.parseInt(content.get("B").split(":")[0]));
            	}
            	displayVo.setDisplayTypeId(Integer.parseInt(content.get("C").split(":")[0]));
            	if(StringUtils.isEmpty(content.get("D"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("displayModify.no.modelName.msg", null, locale));
        			return resultMap;
            	}
            	displayVo.setModel(content.get("D"));
            	if(StringUtils.isEmpty(content.get("E"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("displayModify.no.os.msg", null, locale));
        			return resultMap;
            	}
            	displayVo.setOsVer(content.get("E"));
            	if(StringUtils.isEmpty(content.get("F"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("displayModify.no.appKey.msg", null, locale));
        			return resultMap;
            	}
            	displayVo.setAppKey(content.get("F"));
            	displayVo.setUseYn(content.get("G"));
            	displayVo.setPw(SHA512SecureUtil.incryptSha512(content.get("F"), Constant.SHA_512_SALT));
            	displayVoList.add(displayVo);
            }

	        if(displayVoList.size() == 0) {
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("room.excel.upload.nodata", null, locale));
				return resultMap;
	        }

	        try {
	        	result = excelDao.insertDisplayList(displayVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}

        if(result > 0) {
        	ArrayList<DisplayVo> cache = displayDao.selectDisplayListByCompanyId(new DisplayVo().setCompanyId(companyId));
        	try {
        		for(DisplayVo vo : cache) {
        			//디스플레이 캐싱 ( 가맹점 의 전체 디스플레이 목록을 재갱신한다.) 변경해야 할듯
        			hashOpsDataBase2.put(Constant.REDIS_DISPLAY_CACHE, String.valueOf(vo.getDisplayId()), vo);
        			//클라이언트 DB 아이디를 키로 맥어드레스만 담긴 roomVo 를 캐싱 한다.
        		}
        	}catch (Exception e) {
        		TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        		e.printStackTrace();
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
    			return resultMap;
			}
        	resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
    		destFile.delete();
    		return resultMap;
        }else {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",  messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
        }
	}

	@Override
	public HashMap<String, Object> checkIotGroupDefendency(HttpServletRequest req, IotGroupVo iotGroupVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		//TMS
		if(iotGroupVo.getCompanyId() != 0) {
			companyId = iotGroupVo.getCompanyId();
		}
		// 제약 조건 설정
		ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));

		//companyList 값중 빈 리스트가 있을경우 오류.
		if(StringUtils.isEmpty(companyList) ||	companyList.size() == 0 ) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",  messageSource.getMessage("iot.company.insert", null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		}
		return resultMap;
	}

	@Override
	public void downloadIotGroupSampleExcelFileTms(HttpServletRequest request, HttpServletResponse response,
			Locale locale) throws Exception {

		String headerInfoObjectList,saveFileName = null;
		int companyId = 0;
		String companyName = "";
		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName")) || StringUtils.isEmpty(request.getParameter("companyId")) || StringUtils.isEmpty(request.getParameter("companyName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");
		companyId = Integer.parseInt(request.getParameter("companyId"));
		companyName = request.getParameter("companyName");


		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

    	// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
		    SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
//			headerFont.setFontName("나눔고딕");
//			headerFont.setFontHeight((short)1000);
//			headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
	        }

			// 제약 조건 설정
			ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<Integer> companyIdList = new ArrayList<Integer>();
			for(CompanyVo vo : companyList) {
				companyIdList.add(vo.getCompanyId());
			}

			//companyList or roomList중 빈 리스트가 있을경우 오류.
			if(StringUtils.isEmpty(companyIdList) || companyIdList.size() == 0) {
				JsonObject result = new JsonObject();
				result.addProperty("result", Constant.XHR_REQUEST_FAIL);
				result.addProperty("msg", messageSource.getMessage("iot.no.info", null, locale));
				PrintWriter out = response.getWriter();
		        response.setContentType("text/html");
		        response.setCharacterEncoding("UTF-8");
		        out.write(result.toString());
		        out.flush();
		        return;
			}

			DataValidationHelper validationHelper = sheet.getDataValidationHelper()	;

			DataValidationConstraint headerConstraint = validationHelper.createExplicitListConstraint(new String[] {""});
			CellRangeAddressList headerRegions = new CellRangeAddressList(0,0,-1,-1);
			DataValidation headerValidation = validationHelper.createValidation(headerConstraint, headerRegions);
			headerValidation.setSuppressDropDownArrow(false);
			headerValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			headerValidation.setShowErrorBox(true);
			headerValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			headerValidation.setEmptyCellAllowed(false);

			DataValidationConstraint companyIdConstraint = validationHelper.createExplicitListConstraint(new String[] { String.valueOf(companyId) + ":" + companyName  });
			DataValidationConstraint useYnConstraint = validationHelper.createExplicitListConstraint(new String[] {"Y","N"});

			CellRangeAddressList companyIdRegions = new CellRangeAddressList(1,10000,0,0);
			DataValidation companyIdValidation = validationHelper.createValidation(companyIdConstraint, companyIdRegions);
			companyIdValidation.setSuppressDropDownArrow(true);
			companyIdValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			companyIdValidation.setShowErrorBox(true);
			companyIdValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			companyIdValidation.setEmptyCellAllowed(false);


			CellRangeAddressList useYnRegions = new CellRangeAddressList(1,10000,8,8);
			DataValidation useYnValidation = validationHelper.createValidation(useYnConstraint, useYnRegions);
			useYnValidation.setSuppressDropDownArrow(true);
			useYnValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			useYnValidation.setShowErrorBox(true);
			useYnValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			useYnValidation.setEmptyCellAllowed(false);

			sheet.addValidationData(headerValidation);
			sheet.addValidationData(companyIdValidation);
			sheet.addValidationData(useYnValidation);

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}

	}

	@Override
	public void downloadIotGroupSampleExcelFileCms(HttpServletRequest request, HttpServletResponse response,
			Locale locale) throws Exception {
		AccountVo session = (AccountVo)request.getAttribute("user");

		String headerInfoObjectList,saveFileName = null;
		int companyId = session.getCompanyId();

		String companyName = "";
		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		if(companyId == 0) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}


		CompanyVo target = companyDao.selectCompany(new CompanyVo().setLang(locale.toString()).setCompanyId(companyId));
		companyName = target.getCompanyName();

		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");



		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

		// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
			SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
			//				headerFont.setFontName("나눔고딕");
			//				headerFont.setFontHeight((short)1000);
			//				headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
			}


			DataValidationHelper validationHelper = sheet.getDataValidationHelper()	;

			DataValidationConstraint headerConstraint = validationHelper.createExplicitListConstraint(new String[] {""});
			CellRangeAddressList headerRegions = new CellRangeAddressList(0,0,-1,-1);
			DataValidation headerValidation = validationHelper.createValidation(headerConstraint, headerRegions);
			headerValidation.setSuppressDropDownArrow(false);
			headerValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			headerValidation.setShowErrorBox(true);
			headerValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			headerValidation.setEmptyCellAllowed(false);

			DataValidationConstraint useYnConstraint = validationHelper.createExplicitListConstraint(new String[] {"Y","N"});


			CellRangeAddressList useYnRegions = new CellRangeAddressList(1,10000,7,7);
			DataValidation useYnValidation = validationHelper.createValidation(useYnConstraint, useYnRegions);
			useYnValidation.setSuppressDropDownArrow(true);
			useYnValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			useYnValidation.setShowErrorBox(true);
			useYnValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			useYnValidation.setEmptyCellAllowed(false);

			sheet.addValidationData(headerValidation);
			sheet.addValidationData(useYnValidation);

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}
	}

	@Override
	public HashMap<String, Object> checkIotReceiverDefendency(HttpServletRequest req, IotReceiverVo iotReceiverVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		//TMS
		if(iotReceiverVo.getCompanyId() != 0) {
			companyId = iotReceiverVo.getCompanyId();
		}
		// 제약 조건 설정
		ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<RoomVo> roomList = roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(companyId).setUseYn("Y"));

		//companyList or roomList 중 빈 리스트가 있을경우 오류.
		if(StringUtils.isEmpty(companyList) || companyList.size() == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",  messageSource.getMessage("iot.company.insert", null, locale));
		}else if(StringUtils.isEmpty(roomList) || roomList.size() == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("iot.room.insert", null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		}

		return resultMap;
	}

	@Override
	public void downloadIotReceiverSampleExcelFileTms(HttpServletRequest request, HttpServletResponse response,
			Locale locale) throws Exception {
		String headerInfoObjectList,saveFileName = null;
		int companyId = 0;
		String companyName = "";
		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName")) || StringUtils.isEmpty(request.getParameter("companyId")) || StringUtils.isEmpty(request.getParameter("companyName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");
		companyId = Integer.parseInt(request.getParameter("companyId"));
		companyName = request.getParameter("companyName");


		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

    	// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
		    SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
//			headerFont.setFontName("나눔고딕");
//			headerFont.setFontHeight((short)1000);
//			headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
	        }

			// 제약 조건 설정
			ArrayList<RoomVo> roomList = roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
			for(CompanyVo vo : companyList) {
				companyIdLIst.add(vo.getCompanyId());
			}

			//companyList or roomList 중 빈 리스트가 있을경우 오류.
			if(StringUtils.isEmpty(roomList) ||	roomList.size() == 0) {
				JsonObject result = new JsonObject();
				result.addProperty("result", Constant.XHR_REQUEST_FAIL);
				result.addProperty("msg",  messageSource.getMessage("iot.no.info", null, locale));
				PrintWriter out = response.getWriter();
		        response.setContentType("text/html");
		        response.setCharacterEncoding("UTF-8");
		        out.write(result.toString());
		        out.flush();
		        return;
			}

			ArrayList<String> roomIdList = new ArrayList<String>();

			for(RoomVo v : roomList) {
				roomIdList.add(v.getRoomId() + ":" + v.getRoomName());
			}

			DataValidationHelper validationHelper = sheet.getDataValidationHelper()	;

			DataValidationConstraint headerConstraint = validationHelper.createExplicitListConstraint(new String[] {""});
			CellRangeAddressList headerRegions = new CellRangeAddressList(0,0,-1,-1);
			DataValidation headerValidation = validationHelper.createValidation(headerConstraint, headerRegions);
			headerValidation.setSuppressDropDownArrow(false);
			headerValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			headerValidation.setShowErrorBox(true);
			headerValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			headerValidation.setEmptyCellAllowed(false);

			DataValidationConstraint companyIdConstraint = validationHelper.createExplicitListConstraint(new String[] { String.valueOf(companyId) + ":" + companyName  });
			DataValidationConstraint roomIdConstraint = validationHelper.createExplicitListConstraint(roomIdList.toArray(new String[roomIdList.size()]));
			DataValidationConstraint useYnConstraint = validationHelper.createExplicitListConstraint(new String[] {"Y","N"});

			CellRangeAddressList companyIdRegions = new CellRangeAddressList(1,10000,0,0);
			DataValidation companyIdValidation = validationHelper.createValidation(companyIdConstraint, companyIdRegions);
			companyIdValidation.setSuppressDropDownArrow(true);
			companyIdValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			companyIdValidation.setShowErrorBox(true);
			companyIdValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			companyIdValidation.setEmptyCellAllowed(false);

			CellRangeAddressList roomRegions = new CellRangeAddressList(1,10000,1,1);
			DataValidation roomValidation = validationHelper.createValidation(roomIdConstraint, roomRegions);
			roomValidation.setSuppressDropDownArrow(true);
			roomValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomValidation.setShowErrorBox(true);
			roomValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomValidation.setEmptyCellAllowed(false);

			CellRangeAddressList useYnRegions = new CellRangeAddressList(1,10000,5,5);
			DataValidation useYnValidation = validationHelper.createValidation(useYnConstraint, useYnRegions);
			useYnValidation.setSuppressDropDownArrow(true);
			useYnValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			useYnValidation.setShowErrorBox(true);
			useYnValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			useYnValidation.setEmptyCellAllowed(false);

			sheet.addValidationData(headerValidation);
			sheet.addValidationData(companyIdValidation);
			sheet.addValidationData(roomValidation);
			sheet.addValidationData(useYnValidation);

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}

	}

	@Override
	public void downloadIotReceiverSampleExcelFileCms(HttpServletRequest request, HttpServletResponse response,
			Locale locale) throws Exception {
		AccountVo session = (AccountVo)request.getAttribute("user");

		String headerInfoObjectList,saveFileName = null;
		int companyId = session.getCompanyId();

		String companyName = "";
		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		if(companyId == 0) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}


		CompanyVo target = companyDao.selectCompany(new CompanyVo().setLang(locale.toString()).setCompanyId(companyId));
		companyName = target.getCompanyName();

		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");



		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

		// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
			SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
			//				headerFont.setFontName("나눔고딕");
			//				headerFont.setFontHeight((short)1000);
			//				headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
			}

			// 제약 조건 설정
			ArrayList<RoomVo> roomList = roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
			for(CompanyVo vo : companyList) {
				companyIdLIst.add(vo.getCompanyId());
			}

			//roomList, companyList 값중 빈 리스트가 있을경우 오류.
			if(StringUtils.isEmpty(companyList) || companyList.size() == 0 ||
			   StringUtils.isEmpty(roomList) ||	roomList.size() == 0) {
				JsonObject result = new JsonObject();
				result.addProperty("result", Constant.XHR_REQUEST_FAIL);
				result.addProperty("msg",  messageSource.getMessage("iot.no.info", null, locale));
				PrintWriter out = response.getWriter();
		        response.setContentType("text/html");
		        response.setCharacterEncoding("UTF-8");
		        out.write(result.toString());
		        out.flush();
		        return;
			}

			ArrayList<String> roomIdList = new ArrayList<String>();

			for(RoomVo v : roomList) {
				roomIdList.add(v.getRoomId() + ":" + v.getRoomName());
			}

			DataValidationHelper validationHelper = sheet.getDataValidationHelper()	;

			DataValidationConstraint headerConstraint = validationHelper.createExplicitListConstraint(new String[] {""});
			CellRangeAddressList headerRegions = new CellRangeAddressList(0,0,-1,-1);
			DataValidation headerValidation = validationHelper.createValidation(headerConstraint, headerRegions);
			headerValidation.setSuppressDropDownArrow(false);
			headerValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			headerValidation.setShowErrorBox(true);
			headerValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			headerValidation.setEmptyCellAllowed(false);

			DataValidationConstraint roomIdConstraint = validationHelper.createExplicitListConstraint(roomIdList.toArray(new String[roomIdList.size()]));
			DataValidationConstraint useYnConstraint = validationHelper.createExplicitListConstraint(new String[] {"Y","N"});

			CellRangeAddressList roomRegions = new CellRangeAddressList(1,10000,0,0);
			DataValidation roomValidation = validationHelper.createValidation(roomIdConstraint, roomRegions);
			roomValidation.setSuppressDropDownArrow(true);
			roomValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomValidation.setShowErrorBox(true);
			roomValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomValidation.setEmptyCellAllowed(false);

			CellRangeAddressList useYnRegions = new CellRangeAddressList(1,10000,4,4);
			DataValidation useYnValidation = validationHelper.createValidation(useYnConstraint, useYnRegions);
			useYnValidation.setSuppressDropDownArrow(true);
			useYnValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			useYnValidation.setShowErrorBox(true);
			useYnValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			useYnValidation.setEmptyCellAllowed(false);

			sheet.addValidationData(headerValidation);
			sheet.addValidationData(roomValidation);
			sheet.addValidationData(useYnValidation);

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}

	}

	@Override
	public void downloadIotControllerSampleExcelFileTms(HttpServletRequest request, HttpServletResponse response,
			Locale locale) throws Exception {
		String headerInfoObjectList,saveFileName = null;
		int companyId = 0;
		String companyName = "";
		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName")) || StringUtils.isEmpty(request.getParameter("companyId")) || StringUtils.isEmpty(request.getParameter("companyName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");
		companyId = Integer.parseInt(request.getParameter("companyId"));
		companyName = request.getParameter("companyName");


		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

    	// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
		    SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
//			headerFont.setFontName("나눔고딕");
//			headerFont.setFontHeight((short)1000);
//			headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
	        }

			// 제약 조건 설정
			ArrayList<RoomVo> roomList = roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
			for(CompanyVo vo : companyList) {
				companyIdLIst.add(vo.getCompanyId());
			}

			//roomList, companyList 값중 빈 리스트가 있을경우 오류.
			if(StringUtils.isEmpty(roomList) ||	roomList.size() == 0) {
				JsonObject result = new JsonObject();
				result.addProperty("result", Constant.XHR_REQUEST_FAIL);
				result.addProperty("msg",  messageSource.getMessage("iot.no.info", null, locale));
				PrintWriter out = response.getWriter();
		        response.setContentType("text/html");
		        response.setCharacterEncoding("UTF-8");
		        out.write(result.toString());
		        out.flush();
		        return;
			}

			ArrayList<String> roomIdList = new ArrayList<String>();

			for(RoomVo v : roomList) {
				roomIdList.add(v.getRoomId() + ":" + v.getRoomName());
			}

			DataValidationHelper validationHelper = sheet.getDataValidationHelper()	;

			DataValidationConstraint headerConstraint = validationHelper.createExplicitListConstraint(new String[] {""});
			CellRangeAddressList headerRegions = new CellRangeAddressList(0,0,-1,-1);
			DataValidation headerValidation = validationHelper.createValidation(headerConstraint, headerRegions);
			headerValidation.setSuppressDropDownArrow(false);
			headerValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			headerValidation.setShowErrorBox(true);
			headerValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			headerValidation.setEmptyCellAllowed(false);

			DataValidationConstraint companyIdConstraint = validationHelper.createExplicitListConstraint(new String[] { String.valueOf(companyId) + ":" + companyName  });
			DataValidationConstraint roomIdConstraint = validationHelper.createExplicitListConstraint(roomIdList.toArray(new String[roomIdList.size()]));
			DataValidationConstraint useYnConstraint = validationHelper.createExplicitListConstraint(new String[] {"Y","N"});

			CellRangeAddressList companyIdRegions = new CellRangeAddressList(1,10000,0,0);
			DataValidation companyIdValidation = validationHelper.createValidation(companyIdConstraint, companyIdRegions);
			companyIdValidation.setSuppressDropDownArrow(true);
			companyIdValidation.createErrorBox("tip",messageSource.getMessage("iot.insert.incorrect", null, locale));
			companyIdValidation.setShowErrorBox(true);
			companyIdValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			companyIdValidation.setEmptyCellAllowed(false);

			CellRangeAddressList roomRegions = new CellRangeAddressList(1,10000,1,1);
			DataValidation roomValidation = validationHelper.createValidation(roomIdConstraint, roomRegions);
			roomValidation.setSuppressDropDownArrow(true);
			roomValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomValidation.setShowErrorBox(true);
			roomValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomValidation.setEmptyCellAllowed(false);

			CellRangeAddressList useYnRegions = new CellRangeAddressList(1,10000,5,5);
			DataValidation useYnValidation = validationHelper.createValidation(useYnConstraint, useYnRegions);
			useYnValidation.setSuppressDropDownArrow(true);
			useYnValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			useYnValidation.setShowErrorBox(true);
			useYnValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			useYnValidation.setEmptyCellAllowed(false);

			sheet.addValidationData(headerValidation);
			sheet.addValidationData(companyIdValidation);
			sheet.addValidationData(roomValidation);
			sheet.addValidationData(useYnValidation);

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}

	}

	@Override
	public void downloadIotControllerSampleExcelFileCms(HttpServletRequest request, HttpServletResponse response,
			Locale locale) throws Exception {
		AccountVo session = (AccountVo)request.getAttribute("user");

		String headerInfoObjectList,saveFileName = null;
		int companyId = session.getCompanyId();

		String companyName = "";
		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}
		if(companyId == 0) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}


		CompanyVo target = companyDao.selectCompany(new CompanyVo().setLang(locale.toString()).setCompanyId(companyId));
		companyName = target.getCompanyName();

		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");



		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

		// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
			SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
			//				headerFont.setFontName("나눔고딕");
			//				headerFont.setFontHeight((short)1000);
			//				headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
			}

			// 제약 조건 설정
			ArrayList<RoomVo> roomList = roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
			ArrayList<Integer> companyIdLIst = new ArrayList<Integer>();
			for(CompanyVo vo : companyList) {
				companyIdLIst.add(vo.getCompanyId());
			}

			//roomList, companyList 값중 빈 리스트가 있을경우 오류.
			if(StringUtils.isEmpty(companyList) || companyList.size() == 0 ||
			   StringUtils.isEmpty(roomList) ||	roomList.size() == 0) {
				JsonObject result = new JsonObject();
				result.addProperty("result", Constant.XHR_REQUEST_FAIL);
				result.addProperty("msg",  messageSource.getMessage("iot.no.info", null, locale));
				PrintWriter out = response.getWriter();
		        response.setContentType("text/html");
		        response.setCharacterEncoding("UTF-8");
		        out.write(result.toString());
		        out.flush();
		        return;
			}

			ArrayList<String> roomIdList = new ArrayList<String>();

			for(RoomVo v : roomList) {
				roomIdList.add(v.getRoomId() + ":" + v.getRoomName());
			}

			DataValidationHelper validationHelper = sheet.getDataValidationHelper()	;

			DataValidationConstraint headerConstraint = validationHelper.createExplicitListConstraint(new String[] {""});
			CellRangeAddressList headerRegions = new CellRangeAddressList(0,0,-1,-1);
			DataValidation headerValidation = validationHelper.createValidation(headerConstraint, headerRegions);
			headerValidation.setSuppressDropDownArrow(false);
			headerValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			headerValidation.setShowErrorBox(true);
			headerValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			headerValidation.setEmptyCellAllowed(false);

			DataValidationConstraint roomIdConstraint = validationHelper.createExplicitListConstraint(roomIdList.toArray(new String[roomIdList.size()]));
			DataValidationConstraint useYnConstraint = validationHelper.createExplicitListConstraint(new String[] {"Y","N"});

			CellRangeAddressList roomRegions = new CellRangeAddressList(1,10000,0,0);
			DataValidation roomValidation = validationHelper.createValidation(roomIdConstraint, roomRegions);
			roomValidation.setSuppressDropDownArrow(true);
			roomValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			roomValidation.setShowErrorBox(true);
			roomValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			roomValidation.setEmptyCellAllowed(false);

			CellRangeAddressList useYnRegions = new CellRangeAddressList(1,10000,4,4);
			DataValidation useYnValidation = validationHelper.createValidation(useYnConstraint, useYnRegions);
			useYnValidation.setSuppressDropDownArrow(true);
			useYnValidation.createErrorBox("tip",messageSource.getMessage("iot.change.not", null, locale));
			useYnValidation.setShowErrorBox(true);
			useYnValidation.setErrorStyle(DataValidation.ErrorStyle.STOP);
			useYnValidation.setEmptyCellAllowed(false);

			sheet.addValidationData(headerValidation);
			sheet.addValidationData(roomValidation);
			sheet.addValidationData(useYnValidation);

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}
	}

	@Override
	public HashMap<String, Object> checkIotControllerDefendency(HttpServletRequest req, IotControllerVo iotControllerVo,
			Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int companyId = session.getCompanyId();

		//TMS
		if(iotControllerVo.getCompanyId() != 0) {
			companyId = iotControllerVo.getCompanyId();
		}
		// 제약 조건 설정
		ArrayList<CompanyVo> companyList = companyDao.selectChildCompanyList(new CompanyVo().setCompanyId(companyId).setUseYn("Y"));
		ArrayList<RoomVo> roomList = roomDao.selectRoomListByCompanyId((RoomVo)new RoomVo().setCompanyId(companyId).setUseYn("Y"));

		//companyList or roomList 중 빈 리스트가 있을경우 오류.
		if(StringUtils.isEmpty(companyList) || companyList.size() == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",  messageSource.getMessage("iot.company.insert", null, locale));
		}else if(StringUtils.isEmpty(roomList) || roomList.size() == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",  messageSource.getMessage("iot.room.insert", null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		}

		return resultMap;
	}

	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadIotGroupExcelFileDataTms(HttpServletRequest req, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.select.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileTms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){

        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E","F","G","H","I");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);

        if(excelContent.size()==0) {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
    		return resultMap;
        }

        int companyId = Integer.parseInt(excelContent.get(0).get("A").split(":")[0]);

        ArrayList<IotGroupVo> iotGroupVoList = new ArrayList<IotGroupVo>();

    	int result = 0;
        try {

        	for(Map<String, String> content : excelContent) {

            	IotGroupVo iotGroupVo = new IotGroupVo();
            	iotGroupVo.setCompanyId(companyId);
            	if(StringUtils.isEmpty(content.get("B"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.code", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupCode(content.get("B"));
            	if(StringUtils.isEmpty(content.get("C"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.count", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupCount(Integer.parseInt(content.get("C")));
            	if(StringUtils.isEmpty(content.get("D"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.name.default", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupNameDefault(content.get("D"));
            	if(StringUtils.isEmpty(content.get("E"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.name.ko", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupNameKo(content.get("E"));
            	if(StringUtils.isEmpty(content.get("F"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.name.us", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupNameUs(content.get("F"));
            	if(StringUtils.isEmpty(content.get("G"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.name.cn", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupNameCn(content.get("G"));
            	if(StringUtils.isEmpty(content.get("H"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.name.jp", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupNameJp(content.get("H"));
            	iotGroupVo.setUseYn(content.get("I"));
            	iotGroupVoList.add(iotGroupVo);
            }

        	if(iotGroupVoList.size() == 0) {
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
        		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
        		return resultMap;
        	}

        	//Code 중복검사
        	ArrayList<IotGroupVo> useGroupList = iotDao.selectIotGroupByCodeList(iotGroupVoList);
    		if(useGroupList.size()>0) {
    			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    			resultMap.put("msg",messageSource.getMessage("iot.using.groupCode", null, locale));
    			return resultMap;
    		}


	        try {
	        	result = excelDao.insertIotGroupList(iotGroupVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}
	    resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
		destFile.delete();
		return resultMap;

	}


	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadIotGroupExcelFileDataCms(HttpServletRequest req, Locale locale)
			throws Exception {
		AccountVo session = (AccountVo)req.getAttribute("user");

		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.select.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileCms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E","F","G","H");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);

        if(excelContent.size()==0) {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
    		return resultMap;
        }
        int companyId = session.getCompanyId();

        ArrayList<IotGroupVo> iotGroupVoList = new ArrayList<IotGroupVo>();

    	int result = 0;
        try {

        	for(Map<String, String> content : excelContent) {

            	IotGroupVo iotGroupVo = new IotGroupVo();
            	iotGroupVo.setCompanyId(companyId);
            	if(StringUtils.isEmpty(content.get("A"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.code", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupCode(content.get("A"));
            	if(StringUtils.isEmpty(content.get("B"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.count", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupCount(Integer.parseInt(content.get("B")));
            	if(StringUtils.isEmpty(content.get("C"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.name.default", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupNameDefault(content.get("C"));
            	if(StringUtils.isEmpty(content.get("D"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.name.ko", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupNameKo(content.get("D"));
            	if(StringUtils.isEmpty(content.get("E"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.name.us", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupNameUs(content.get("E"));
            	if(StringUtils.isEmpty(content.get("F"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.name.cn", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupNameCn(content.get("F"));
            	if(StringUtils.isEmpty(content.get("G"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iotGroup.insert.name.jp", null, locale));
        			return resultMap;
            	}
            	iotGroupVo.setIotGroupNameJp(content.get("G"));
            	iotGroupVo.setUseYn(content.get("H"));
            	iotGroupVoList.add(iotGroupVo);
            }

        	if(iotGroupVoList.size() == 0) {
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
        		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
        		return resultMap;
        	}

        	//Code 중복검사
        	ArrayList<IotGroupVo> useGroupList = iotDao.selectIotGroupByCodeList(iotGroupVoList);
    		if(useGroupList.size()>0) {
    			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    			resultMap.put("msg",messageSource.getMessage("iot.using.groupCode", null, locale));
    			return resultMap;
    		}


	        try {
	        	result = excelDao.insertIotGroupList(iotGroupVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}
        resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
		destFile.delete();
		return resultMap;
	}

	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadIotControllerExcelFileDataTms(HttpServletRequest req, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("iot.no.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileTms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){

        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E","F");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);

        if(excelContent.size()==0) {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
    		return resultMap;
        }

        int companyId = Integer.parseInt(excelContent.get(0).get("A").split(":")[0]);

        ArrayList<IotControllerVo> iotControllerVoList = new ArrayList<IotControllerVo>();

    	int result = 0;
        try {

        	for(Map<String, String> content : excelContent) {

        		IotControllerVo iotControllerVo = new IotControllerVo();
            	iotControllerVo.setCompanyId(companyId);
            	iotControllerVo.setRoomId(Integer.parseInt(content.get("B").split(":")[0]));
            	if(StringUtils.isEmpty(content.get("C"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.mac", null, locale));
        			return resultMap;
            	}
            	iotControllerVo.setControllerMacAddress(content.get("C"));
            	if(StringUtils.isEmpty(content.get("D"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.position", null, locale));
        			return resultMap;
            	}
            	iotControllerVo.setControllerPosition(content.get("D"));
            	if(StringUtils.isEmpty(content.get("E"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.alias", null, locale));
        			return resultMap;
            	}
            	iotControllerVo.setControllerAlias(content.get("E"));
            	iotControllerVo.setUseYn(content.get("F"));
            	iotControllerVoList.add(iotControllerVo);
            }

        	if(iotControllerVoList.size() == 0) {
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
        		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
        		return resultMap;
        	}

        	for(IotControllerVo iotControllerVo : iotControllerVoList) {
	        	//MacAddress랑 position이랑 같이 해서 중복 체크
	    		ArrayList<IotControllerVo> checkVoList = iotDao.selectIotControllerByMacAndPosition(iotControllerVo);
	    		//해당 MacAddress와 Position을 사용하는 기기가 있다면
	    		if(checkVoList.size()>0) {
	    			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
	    			resultMap.put("msg",messageSource.getMessage("iot.used.device", null, locale));
	    			return resultMap;
	    		}
	    		//해당 MacAddress를 사용하는 기기가 있으면서, roomId가 다르다면
	    		ArrayList<IotControllerVo> useMacVoList = iotDao.selectIotControllerByMacAddress(iotControllerVo);
	    		if(useMacVoList.size()>0) {
	    			for (int i = 0; i < useMacVoList.size(); i++) {
	    				if(iotControllerVo.getRoomId() != useMacVoList.get(i).getRoomId()) {
	    					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
	    					resultMap.put("msg",messageSource.getMessage("iot.already.use.room", null, locale));
	    					return resultMap;
	    				}
	    			}
	    		}
        	}


	        try {
	        	result = excelDao.insertIotControllerList(iotControllerVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}
	    resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
		destFile.delete();
		return resultMap;
	}

	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadIotControllerExcelFileDataCms(HttpServletRequest req, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("iot.no.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileTms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){

        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);

        if(excelContent.size()==0) {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
    		return resultMap;
        }

        int companyId = session.getCompanyId();

        ArrayList<IotControllerVo> iotControllerVoList = new ArrayList<IotControllerVo>();

    	int result = 0;
        try {

        	for(Map<String, String> content : excelContent) {

        		IotControllerVo iotControllerVo = new IotControllerVo();
            	iotControllerVo.setCompanyId(companyId);
            	iotControllerVo.setRoomId(Integer.parseInt(content.get("A").split(":")[0]));
            	if(StringUtils.isEmpty(content.get("B"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.mac", null, locale));
        			return resultMap;
            	}
            	iotControllerVo.setControllerMacAddress(content.get("B"));
            	if(StringUtils.isEmpty(content.get("C"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.position", null, locale));
        			return resultMap;
            	}
            	iotControllerVo.setControllerPosition(content.get("C"));
            	if(StringUtils.isEmpty(content.get("D"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.alias", null, locale));
        			return resultMap;
            	}
            	iotControllerVo.setControllerAlias(content.get("D"));
            	iotControllerVo.setUseYn(content.get("E"));
            	iotControllerVoList.add(iotControllerVo);
            }

        	if(iotControllerVoList.size() == 0) {
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
        		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
        		return resultMap;
        	}

        	for(IotControllerVo iotControllerVo : iotControllerVoList) {
	        	//MacAddress랑 position이랑 같이 해서 중복 체크
	    		ArrayList<IotControllerVo> checkVoList = iotDao.selectIotControllerByMacAndPosition(iotControllerVo);
	    		//해당 MacAddress와 Position을 사용하는 기기가 있다면
	    		if(checkVoList.size()>0) {
	    			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
	    			resultMap.put("msg",messageSource.getMessage("iot.used.device", null, locale));
	    			return resultMap;
	    		}
	    		//해당 MacAddress를 사용하는 기기가 있으면서, roomId가 다르다면
	    		ArrayList<IotControllerVo> useMacVoList = iotDao.selectIotControllerByMacAddress(iotControllerVo);
	    		if(useMacVoList.size()>0) {
	    			for (int i = 0; i < useMacVoList.size(); i++) {
	    				if(iotControllerVo.getRoomId() != useMacVoList.get(i).getRoomId()) {
	    					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
	    					resultMap.put("msg",messageSource.getMessage("iot.already.use.room", null, locale));
	    					return resultMap;
	    				}
	    			}
	    		}
        	}


	        try {
	        	result = excelDao.insertIotControllerList(iotControllerVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}
	    resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
		destFile.delete();
		return resultMap;
	}

	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadIotReceiverExcelFileDataTms(HttpServletRequest req, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("iot.no.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileTms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){

        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E","F");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);

        if(excelContent.size()==0) {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
    		return resultMap;
        }

        int companyId = Integer.parseInt(excelContent.get(0).get("A").split(":")[0]);

        ArrayList<IotReceiverVo> iotReceiverVoList = new ArrayList<IotReceiverVo>();

    	int result = 0;
        try {

        	for(Map<String, String> content : excelContent) {

        		IotReceiverVo iotReceiverVo = new IotReceiverVo();
            	iotReceiverVo.setCompanyId(companyId);
            	iotReceiverVo.setRoomId(Integer.parseInt(content.get("B").split(":")[0]));
            	if(StringUtils.isEmpty(content.get("C"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.mac", null, locale));
        			return resultMap;
            	}
            	iotReceiverVo.setReceiverMacAddress(content.get("C"));
            	if(StringUtils.isEmpty(content.get("D"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.position", null, locale));
        			return resultMap;
            	}
            	iotReceiverVo.setReceiverPosition(content.get("D"));
            	if(StringUtils.isEmpty(content.get("E"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.alias", null, locale));
        			return resultMap;
            	}
            	iotReceiverVo.setReceiverAlias(content.get("E"));
            	iotReceiverVo.setUseYn(content.get("F"));
            	iotReceiverVoList.add(iotReceiverVo);
            }

        	if(iotReceiverVoList.size() == 0) {
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
        		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
        		return resultMap;
        	}

        	for(IotReceiverVo iotReceiverVo : iotReceiverVoList) {
	        	//MacAddress랑 position이랑 같이 해서 중복 체크
	    		ArrayList<IotReceiverVo> checkVoList = iotDao.selectIotReceiverByMacAndPosition(iotReceiverVo);
	    		//해당 MacAddress와 Position을 사용하는 기기가 있다면
	    		if(checkVoList.size()>0) {
	    			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
	    			resultMap.put("msg",messageSource.getMessage("iot.used.device", null, locale));
	    			return resultMap;
	    		}
	    		//해당 MacAddress를 사용하는 기기가 있으면서, roomId가 다르다면
	    		ArrayList<IotReceiverVo> useMacVoList = iotDao.selectIotReceiverByMacAddress(iotReceiverVo);
	    		if(useMacVoList.size()>0) {
	    			for (int i = 0; i < useMacVoList.size(); i++) {
	    				if(iotReceiverVo.getRoomId() != useMacVoList.get(i).getRoomId()) {
	    					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
	    					resultMap.put("msg",messageSource.getMessage("iot.already.use.room", null, locale));
	    					return resultMap;
	    				}
	    			}
	    		}
        	}


	        try {
	        	result = excelDao.insertIotReceiverList(iotReceiverVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}
	    resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
		destFile.delete();
		return resultMap;
	}

	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadIotReceiverExcelFileDataCms(HttpServletRequest req, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo session = (AccountVo) req.getAttribute("user");

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("iot.no.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileTms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){

        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E","F");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);
        if(excelContent.size()==0) {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
    		return resultMap;
        }

        int companyId = session.getCompanyId();

        ArrayList<IotReceiverVo> iotReceiverVoList = new ArrayList<IotReceiverVo>();

    	int result = 0;
        try {

        	for(Map<String, String> content : excelContent) {

        		IotReceiverVo iotReceiverVo = new IotReceiverVo();
            	iotReceiverVo.setCompanyId(companyId);
            	iotReceiverVo.setRoomId(Integer.parseInt(content.get("A").split(":")[0]));
            	if(StringUtils.isEmpty(content.get("B"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", "맥 주소가 입력되지 않았습니다.");//messageSource.getMessage("common.wrong.request.dataform", null, locale));
        			return resultMap;
            	}
            	iotReceiverVo.setReceiverMacAddress(content.get("B"));
            	if(StringUtils.isEmpty(content.get("C"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", "리시버 위치가 입력되지 않았습니다.");//messageSource.getMessage("common.wrong.request.dataform", null, locale));
        			return resultMap;
            	}
            	iotReceiverVo.setReceiverPosition(content.get("C"));
            	if(StringUtils.isEmpty(content.get("D"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", "리시버 별칭이 입력되지 않았습니다.");//messageSource.getMessage("common.wrong.request.dataform", null, locale));
        			return resultMap;
            	}
            	iotReceiverVo.setReceiverAlias(content.get("D"));
            	iotReceiverVo.setUseYn(content.get("E"));
            	iotReceiverVoList.add(iotReceiverVo);
            }

        	if(iotReceiverVoList.size() == 0) {
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
        		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
        		return resultMap;
        	}

        	for(IotReceiverVo iotReceiverVo : iotReceiverVoList) {
	        	//MacAddress랑 position이랑 같이 해서 중복 체크
	    		ArrayList<IotReceiverVo> checkVoList = iotDao.selectIotReceiverByMacAndPosition(iotReceiverVo);
	    		//해당 MacAddress와 Position을 사용하는 기기가 있다면
	    		if(checkVoList.size()>0) {
	    			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
	    			resultMap.put("msg",messageSource.getMessage("iot.used.device", null, locale));
	    			return resultMap;
	    		}
	    		//해당 MacAddress를 사용하는 기기가 있으면서, roomId가 다르다면
	    		ArrayList<IotReceiverVo> useMacVoList = iotDao.selectIotReceiverByMacAddress(iotReceiverVo);
	    		if(useMacVoList.size()>0) {
	    			for (int i = 0; i < useMacVoList.size(); i++) {
	    				if(iotReceiverVo.getRoomId() != useMacVoList.get(i).getRoomId()) {
	    					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
	    					resultMap.put("msg",messageSource.getMessage("iot.already.use.room", null, locale));
	    					return resultMap;
	    				}
	    			}
	    		}
        	}

	        try {
	        	result = excelDao.insertIotReceiverList(iotReceiverVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}
	    resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
		destFile.delete();
		return resultMap;
	}
	
	
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> uploadProductExcelFileData(HttpServletRequest req, AccountVo accountVo, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();

		MultipartHttpServletRequest multipart = (MultipartHttpServletRequest) req;
		MultipartFile excelFile = multipart.getFile("excelFile");

		if(excelFile==null || excelFile.isEmpty()){
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("iot.no.excel", null, locale));
			return resultMap;
        }

		//로컬 파일 저장 경로
		String uploadRealPath = env.getProperty("excelFileTms.upload.realPath");
		//엑셀파일을 읽기 위해서 서버에 저장
		File destFile = new File(uploadRealPath + File.separator + "excel" + File.separator + excelFile.getOriginalFilename());

        try{
        	if(!destFile.exists()) {
        		destFile.mkdirs();
        	}
            excelFile.transferTo(destFile);
        }catch(Exception e){
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("room.excel.upload.fail", null, locale));
			return resultMap;
        }


        ExcelReadOption excelReadOption = new ExcelReadOption();
        excelReadOption.setFilePath(destFile.getAbsolutePath());
        excelReadOption.setOutputColumns("A","B","C","D","E","F","G","H","I","J","K","L","M","N");
        excelReadOption.setStartRow(2);

        List<Map<String, String>> excelContent = ExcelUtil.excelRead(excelReadOption);

        if(excelContent.size()==0) {
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
    		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
    		return resultMap;
        }
        
        int companyId = 0;

        if(accountVo.getCompanyId() == 0) {
        	companyId = Integer.parseInt(excelContent.get(0).get("N").split(":")[0]);
        }else {
        	companyId = accountVo.getCompanyId();
        }
        

        ArrayList<ProductVo> productVoList = new ArrayList<ProductVo>();

    	int result = 0;
    	
        try {

        	for(Map<String, String> content : excelContent) {

        		ProductVo productVo = new ProductVo();
        		
        		productVo.setCompanyId(companyId);
        		
        		if(StringUtils.isEmpty(content.get("A"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.mac", null, locale));
        			return resultMap;
            	}
        		productVo.setCategoryCode(content.get("A"));
        		
        		if(StringUtils.isEmpty(content.get("B"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.mac", null, locale));
        			return resultMap;
            	}
        		productVo.setProductCode(content.get("B"));
        		
        		if(StringUtils.isEmpty(content.get("C"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.mac", null, locale));
        			return resultMap;
            	}
        		productVo.setProductNameDefault(content.get("C"));
        		
        		if(StringUtils.isEmpty(content.get("D"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.position", null, locale));
        			return resultMap;
            	}
        		productVo.setProductNameKo(content.get("D"));
        		
        		if(StringUtils.isEmpty(content.get("E"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.alias", null, locale));
        			return resultMap;
            	}
        		productVo.setProductNameUs(content.get("E"));
        		
        		if(StringUtils.isEmpty(content.get("F"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.mac", null, locale));
        			return resultMap;
            	}
        		productVo.setProductNameCn(content.get("F"));
        		
        		if(StringUtils.isEmpty(content.get("G"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.mac", null, locale));
        			return resultMap;
            	}
        		productVo.setProductNameJp(content.get("G"));
        		
        		productVo.setProductDetailDefault(content.get("H"));
        		productVo.setProductDetailKo(content.get("I"));
        		productVo.setProductDetailUs(content.get("J"));
        		productVo.setProductDetailCn(content.get("K"));
        		productVo.setProductDetailJp(content.get("L"));
        		
        		if(StringUtils.isEmpty(content.get("M"))) {
                	resultMap.put("result", Constant.XHR_REQUEST_FAIL);

        			resultMap.put("msg", messageSource.getMessage("iot.insert.mac", null, locale));
        			return resultMap;
            	}
        		productVo.setProductPrice(Integer.parseInt(content.get("M").split(":")[0]));

            	productVoList.add(productVo);
            }

        	if(productVoList.size() == 0) {
        		resultMap.put("result", Constant.XHR_REQUEST_FAIL);
        		resultMap.put("msg", messageSource.getMessage("iot.no.info", null, locale));
        		return resultMap;
        	}

	        try {
	        	result = excelDao.insertProductList(productVoList);
	        }catch (Exception e) {
	        	e.printStackTrace();
	        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
	        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.wrong.request.data", null, locale));
				return resultMap;
			}

        }catch (Exception e) {
        	e.printStackTrace();
        	TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        	resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.wrong.request.dataform", null, locale));
			return resultMap;
		}
	    resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
		destFile.delete();
		return resultMap;
	}
	
	/**
	 * @author 김태경
	 * @desc 룸 정보 업로드 엑셀 양식을 다운로드 한다
	 */
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER, Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override public void downloadProductSampleExcelFile(HttpServletRequest request,
			HttpServletResponse response, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		AccountVo session = (AccountVo)request.getAttribute("user");

		String headerInfoObjectList,saveFileName = null;

		if(StringUtils.isEmpty(request.getParameter("headerInfoObjectList")) || StringUtils.isEmpty(request.getParameter("saveFileName"))) {
			throw new MyBusinessException("",Constant.ERROR_500);
		}

		//엑셀 정보 리스트
		headerInfoObjectList = request.getParameter("headerInfoObjectList");
		//저장할 파일명
		saveFileName = request.getParameter("saveFileName");



		Gson gson = new Gson();
		//쿼리 실행 결과
		ArrayList<HashMap<String,String>> headerInfoHashMapList = gson.fromJson(headerInfoObjectList, new TypeToken<ArrayList<HashMap<String,String>>>(){}.getType());

		// 워크북 생성
		if(!StringUtils.isEmpty(headerInfoHashMapList)) {
			@SuppressWarnings("resource")
			SXSSFWorkbook wb = new SXSSFWorkbook();
			SXSSFSheet sheet = wb.createSheet(saveFileName);

			Row row = null;
			Cell cell = null;
			// 테이블 헤더용 스타일
			CellStyle headStyle = wb.createCellStyle();
			// 가는 경계선을 가집니다.
			headStyle.setBorderTop(BorderStyle.MEDIUM);
			headStyle.setBorderBottom(BorderStyle.MEDIUM);
			headStyle.setBorderLeft(BorderStyle.MEDIUM);
			headStyle.setBorderRight(BorderStyle.MEDIUM);
			// 데이터는 가운데 정렬합니다.
			headStyle.setAlignment(HorizontalAlignment.CENTER);
			headStyle.setLocked(true);
			//폰트 설정
			Font headerFont = wb.createFont();
			//				headerFont.setFontName("나눔고딕");
			//				headerFont.setFontHeight((short)1000);
			//				headerFont.setColor(IndexedColors.GREEN.getIndex());
			headerFont.setBold(true);
			headStyle.setFont(headerFont);
			// 헤더 생성
			row = sheet.createRow(0);
			//화면에 뿌려질 데이터
			for(int i = 0; i < headerInfoHashMapList.size(); i++) {
				HashMap<String,String> dataMap = headerInfoHashMapList.get(i);
				cell = row.createCell(i);
				cell.setCellStyle(headStyle);
				cell.setCellValue(dataMap.get("keyParam"));
			}

			// 기본 셀 넓이 지정 (글자수 비례
			for (int x = 0; x < sheet.getRow(0).getPhysicalNumberOfCells(); x++) {
				sheet.setColumnWidth(x, ((256 * sheet.getRow(0).getCell(x).getStringCellValue().length()) + 1500));
			}

			// 컨텐츠 타입과 파일명 지정
			response.setHeader("Set-Cookie", "fileDownload=true; path=/");
			response.setHeader("Content-Disposition", String.format("attachment; filename=\""+new String((saveFileName).getBytes("KSC5601"),"8859_1")+".xlsx\""));
			wb.write(response.getOutputStream());
			wb.dispose();
		}
	}

}
