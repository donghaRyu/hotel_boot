package com.alan.cms.multiLang.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Locale;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

import com.alan.cms.constant.Constant;
import com.alan.cms.multiLang.dao.MultiLangDao;
import com.alan.cms.multiLang.vo.MultiLangVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.spring.exception.MyBusinessException;
import com.alan.util.QuerystringPageing;
import com.alan.util.StringTool;

@Service
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"})
public class MultiLangServiceImpl implements MultiLangService{

	private final MultiLangDao multiLangDao;
	private final MessageSource messageSource;
	private final Environment env;
	
	public MultiLangServiceImpl(MultiLangDao multiLangDao, MessageSource messageSource, Environment env) {
		this.multiLangDao = multiLangDao;
		this.messageSource = messageSource;
		this.env = env;
	}
//	
//	@Autowired
//	MultiLangDao multiLangDao;
//
//	@Autowired
//	MessageSource messageSource;
//
//	@Autowired
//	private Environment env;	
	
	/**
	 * @author 김태경
	 * @desc 다국어 리스트 가져오기
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getMultiLangList(HttpServletRequest req, MultiLangVo multiLangVo, Locale locale)
			throws Exception {


		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";
		String multiLangType = "";

		if(multiLangVo.getCurrPage() != 0) {
			currPage = multiLangVo.getCurrPage();
		}
		if(multiLangVo.getPageRow() != 0) {
			pageRow = multiLangVo.getPageRow();
		}

		if(!StringUtils.isEmpty(multiLangVo.getStartDate())) {
			startDate = multiLangVo.getStartDate();
		}
		if(!StringUtils.isEmpty(multiLangVo.getEndDate())) {
			endDate = multiLangVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			multiLangVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}

		if(!StringUtils.isEmpty(multiLangVo.getUseYn())) {
			useYn = multiLangVo.getUseYn();
		}

		if(!StringUtils.isEmpty(multiLangVo.getSearchText())) {
			searchText = multiLangVo.getSearchText();
		}

		if(!StringUtils.isEmpty(multiLangVo.getMultiLangType())){
			multiLangType = multiLangVo.getMultiLangType();
		}

		int total = multiLangDao.selectMultiLangListCount(multiLangVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		multiLangVo.setStart((int)paging.getLimit().get("start"));
		multiLangVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		//검색폼
		resultMap.put("startDate", startDate);
		resultMap.put("endDate",endDate);
		resultMap.put("useYn",useYn);
		resultMap.put("searchText", searchText);
		resultMap.put("multiLangType", multiLangType);

		if(total == 0) {
			resultMap.put("multiLangList", null);
		}else {
			resultMap.put("multiLangList", multiLangDao.selectMultiLangList(multiLangVo));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 다국어 1건의 정보 가져오기 등록 수정 화면 공통
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getMultiLangInfo(HttpServletRequest req, MultiLangVo multiLangVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		if(multiLangVo.getMultiLangId() != 0) {
			resultMap.put("multiLang", multiLangDao.selectMultiLangById(multiLangVo));
		}
		// TODO Auto-generated method stub
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 1건의 다국어 정보 등록 프로세스
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addMultiLang(HttpServletRequest req, MultiLangVo multiLangVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//코드 중복 체크 필요
		int result = multiLangDao.checkExistsMultiLangCode(multiLangVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("multiLang.exists.lang", null, locale));
			return resultMap;
		}

		int addResult = multiLangDao.insertMultiLang(multiLangVo);
		if(addResult > 0) {
			try {
				adeptMessageProperties(req,Constant.EDIT_TYPE_ADD,multiLangVo);
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
			}catch (Exception e) {
				e.printStackTrace();
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			}finally {
				System.gc();
				System.runFinalization();
			}
		}else{
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 1건의 다국어 정보 수정 프로세스
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> modifyMultiLang(HttpServletRequest req, MultiLangVo multiLangVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int result = multiLangDao.checkExistsMultiLangCode(multiLangVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("multiLang.exists.lang", null, locale));
			return resultMap;
		}

		int updateReulst = multiLangDao.updateMultiLang(multiLangVo);

		if(updateReulst > 0){
			try {
				adeptMessageProperties(req,Constant.EDIT_TYPE_MODIFY,multiLangVo);
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
			}catch (Exception e) {
				e.printStackTrace();
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			}finally {
				System.gc();
				System.runFinalization();
			}
		}else{
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 1건의 다국어 정보 삭제
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeMultiLang(HttpServletRequest req, MultiLangVo multiLangVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		int deleteResult = multiLangDao.deleteMultilang(multiLangVo);
		if(deleteResult > 0) {
			try {
				adeptMessageProperties(req,Constant.EDIT_TYPE_DELETE,multiLangVo);
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			}catch (Exception e) {
				e.printStackTrace();
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			}finally {
				System.gc();
				System.runFinalization();
			}
		}else{
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}
		return resultMap;
	}


	private void adeptMessageProperties(HttpServletRequest req,String mode, MultiLangVo multiLangVo) throws Exception{

		//기본 메세지 프로 퍼티 로딩
		URL resourceUrlDefault = req.getSession().getServletContext().getResource(env.getProperty("messages.default.properties.path"));
		File resourceFileDefault = new File(resourceUrlDefault.toURI());
		InputStream inputDefault = new FileInputStream(resourceFileDefault);
		Properties propDefault =new Properties();
		propDefault.load(new InputStreamReader(inputDefault, Charset.forName("UTF-8")));
		inputDefault.close();

		//ko 메세지 프로퍼티 로딩
		URL resourceUrlKo = req.getSession().getServletContext().getResource(env.getProperty("messages.ko.properties.path"));
		File resourceFileKo = new File(resourceUrlKo.toURI());
		InputStream inputKo = new FileInputStream(resourceFileKo);
		Properties propKo =new Properties();
		propKo.load(new InputStreamReader(inputKo, Charset.forName("UTF-8")));
		inputKo.close();

		//us 메세지 프로퍼티 로딩
		URL resourceUrlUs = req.getSession().getServletContext().getResource(env.getProperty("messages.us.properties.path"));
		File resourceFileUs = new File(resourceUrlUs.toURI());
		InputStream inputUs = new FileInputStream(resourceFileUs);
		Properties propUs =new Properties();
		propUs.load(new InputStreamReader(inputUs, Charset.forName("UTF-8")));
		inputUs.close();


		//cn 메세지 프로퍼티 로딩
		URL resourceUrlCn = req.getSession().getServletContext().getResource(env.getProperty("messages.cn.properties.path"));
		File resourceFileCn = new File(resourceUrlCn.toURI());
		InputStream inputCn = new FileInputStream(resourceFileCn);
		Properties propCn =new Properties();
		propCn.load(new InputStreamReader(inputCn, Charset.forName("UTF-8")));
		inputCn.close();

		//jp 메세지 프로퍼티 로딩
		URL resourceUrlJp = req.getSession().getServletContext().getResource(env.getProperty("messages.jp.properties.path"));
		File resourceFileJp = new File(resourceUrlJp.toURI());
		InputStream inputJp = new FileInputStream(resourceFileJp);
		Properties propJp =new Properties();
		propJp.load(new InputStreamReader(inputJp, Charset.forName("UTF-8")));
		inputJp.close();

		switch (mode) {
		case Constant.EDIT_TYPE_ADD:
			propDefault.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangDefault());
			propKo.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangKo());
			propUs.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangUs());
			propCn.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangCn());
			propJp.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangJp());
			break;
		case Constant.EDIT_TYPE_MODIFY:
			propDefault.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangDefault());
			propKo.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangKo());
			propUs.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangUs());
			propCn.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangCn());
			propJp.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangJp());
			break;
		case Constant.EDIT_TYPE_DELETE:
			propDefault.remove((String)multiLangVo.getMultiLangCode());
			propKo.remove((String)multiLangVo.getMultiLangCode());
			propUs.remove((String)multiLangVo.getMultiLangCode());
			propCn.remove((String)multiLangVo.getMultiLangCode());
			propJp.remove((String)multiLangVo.getMultiLangCode());
			break;
		default:
			new MyBusinessException(500);
			break;
		}

		//프로퍼티즈 수정
		OutputStream outputDefault = new FileOutputStream(resourceFileDefault);
		propDefault.store(new OutputStreamWriter(outputDefault, Charset.forName("UTF-8")), "admin update" + StringTool.getNowDate("yyyy-MM-dd"));
		outputDefault.close();

		OutputStream outputKo = new FileOutputStream(resourceFileKo);
		propKo.store(new OutputStreamWriter(outputKo, Charset.forName("UTF-8")), "admin update" + StringTool.getNowDate("yyyy-MM-dd"));
		outputKo.close();

		OutputStream outputUs = new FileOutputStream(resourceFileUs);
		propUs.store(new OutputStreamWriter(outputUs, Charset.forName("UTF-8")), "admin update" + StringTool.getNowDate("yyyy-MM-dd"));
		outputUs.close();

		OutputStream outputCn = new FileOutputStream(resourceFileCn);
		propCn.store(new OutputStreamWriter(outputCn, Charset.forName("UTF-8")), "admin update" + StringTool.getNowDate("yyyy-MM-dd"));
		outputCn.close();

		OutputStream outputJp = new FileOutputStream(resourceFileJp);
		propJp.store(new OutputStreamWriter(outputJp, Charset.forName("UTF-8")), "admin update" + StringTool.getNowDate("yyyy-MM-dd"));
		outputJp.close();


	}


}
