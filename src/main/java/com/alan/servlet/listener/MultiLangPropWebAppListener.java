package com.alan.servlet.listener;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Properties;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.alan.cms.multiLang.dao.MultiLangDao;
import com.alan.cms.multiLang.vo.MultiLangVo;
import com.alan.util.StringTool;

@WebListener
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"})
public class MultiLangPropWebAppListener implements ServletContextListener{
	
	@Autowired
	MultiLangDao multiLangDao;

	@Autowired
	private Environment env;

    /**
     * @author 김태경
     * @desc 서버 시작시 컨텍스트 초기화 메서드
     */
    public void contextInitialized (ServletContextEvent event) {
    	//의존객체 주입을 위한 앱컨텍스트의 의존성을 설정 해야한다.
    	AutowireCapableBeanFactory autowireCapableBeanFactory = WebApplicationContextUtils.getRequiredWebApplicationContext(event.getServletContext()).getAutowireCapableBeanFactory();
    	autowireCapableBeanFactory.autowireBean(this);
    	try{
    		this.initMessageProperties(event.getServletContext());
    	}catch (Exception e) {
			// TODO: handle exception
    		e.printStackTrace();
    		System.out.println ("== MultiLangPropWebAppListener.contextInitialized has been fail. ==");
		}
        System.out.println ("== MultiLangPropWebAppListener.contextInitialized has been called. ==");
    }


	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		// TODO Auto-generated method stub

	}

	private void initMessageProperties(ServletContext ctx) throws Exception{

    	ArrayList<MultiLangVo> multiLangVoList = multiLangDao.selectAllMultiLangList();

		//기본 메세지 프로 퍼티 로딩
		URL resourceUrlDefault = ctx.getResource(env.getProperty("messages.default.properties.path"));
		File resourceFileDefault = new File(resourceUrlDefault.toURI());
		InputStream inputDefault = new FileInputStream(resourceFileDefault);
		Properties propDefault =new Properties();
		propDefault.load(new InputStreamReader(inputDefault, Charset.forName("UTF-8")));
		inputDefault.close();

		//ko 메세지 프로퍼티 로딩
		URL resourceUrlKo = ctx.getResource(env.getProperty("messages.ko.properties.path"));
		File resourceFileKo = new File(resourceUrlKo.toURI());
		InputStream inputKo = new FileInputStream(resourceFileKo);
		Properties propKo =new Properties();
		propKo.load(new InputStreamReader(inputKo, Charset.forName("UTF-8")));
		inputKo.close();

		//us 메세지 프로퍼티 로딩
		URL resourceUrlUs = ctx.getResource(env.getProperty("messages.us.properties.path"));
		File resourceFileUs = new File(resourceUrlUs.toURI());
		InputStream inputUs = new FileInputStream(resourceFileUs);
		Properties propUs =new Properties();
		propUs.load(new InputStreamReader(inputUs, Charset.forName("UTF-8")));
		inputUs.close();


		//cn 메세지 프로퍼티 로딩
		URL resourceUrlCn = ctx.getResource(env.getProperty("messages.cn.properties.path"));
		File resourceFileCn = new File(resourceUrlCn.toURI());
		InputStream inputCn = new FileInputStream(resourceFileCn);
		Properties propCn =new Properties();
		propCn.load(new InputStreamReader(inputCn, Charset.forName("UTF-8")));
		inputCn.close();

		//jp 메세지 프로퍼티 로딩
		URL resourceUrlJp = ctx.getResource(env.getProperty("messages.jp.properties.path"));
		File resourceFileJp = new File(resourceUrlJp.toURI());
		InputStream inputJp = new FileInputStream(resourceFileJp);
		Properties propJp =new Properties();
		propJp.load(new InputStreamReader(inputJp, Charset.forName("UTF-8")));
		inputJp.close();

		for(MultiLangVo multiLangVo : multiLangVoList) {
			propDefault.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangDefault());
			propKo.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangKo());
			propUs.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangUs());
			propCn.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangCn());
			propJp.setProperty(multiLangVo.getMultiLangCode(),multiLangVo.getMultiLangJp());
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
