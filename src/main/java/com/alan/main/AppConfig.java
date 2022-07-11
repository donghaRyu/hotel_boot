package com.alan.main;

import javax.sql.DataSource;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"
				,"classpath:config/${spring.profiles.active}.redis.properties"
				,"classpath:config/${spring.profiles.active}.resource.properties"
				,"classpath:config/${spring.profiles.active}.websocket.properties"})
public class AppConfig implements WebMvcConfigurer {
	
	private static final Logger logger = LoggerFactory.getLogger(AppConfig.class);
	
	@Autowired
	ApplicationContext applicationContext;
	
	@Autowired
	Environment env;
	
	private static final String profiles = System.getProperty("spring.profiles.active");
    
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
    	//로컬일때에만 (테스트용)
    	if(profiles.equals("local")) {
	    	registry.addResourceHandler("/productImage/**")
	                .addResourceLocations("file:///C:/product_images/");
    	}
    }
}
