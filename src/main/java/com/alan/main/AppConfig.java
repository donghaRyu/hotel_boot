package com.alan.main;

import javax.sql.DataSource;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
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
				,"classpath:config/${spring.profiles.active}.mariaDB.properties"
				,"classpath:config/${spring.profiles.active}.redis.properties"
				,"classpath:config/${spring.profiles.active}.resource.properties"
				,"classpath:config/${spring.profiles.active}.websocket.properties"})
@MapperScan(value= {"com.alan.cms.*.dao"})
public class AppConfig implements WebMvcConfigurer {
	
	private static final Logger logger = LoggerFactory.getLogger(AppConfig.class);
	
	@Autowired
	ApplicationContext applicationContext;
	
	@Autowired
	Environment env;
	
	private static final String profiles = System.getProperty("spring.profiles.active");
	
	@Bean
	@Primary
	@ConfigurationProperties(prefix = "spring.datasource1")
	public DataSource dataSource1() {
		//profiles에 따라 db 변경
			return DataSourceBuilder.create()
									.url(env.getProperty("alan.url"))
									.driverClassName(env.getProperty("alan.driverClass"))
									.username(env.getProperty("alan.username"))
									.password(env.getProperty("alan.password"))
									.build();
	}
	
	@Bean
    public DataSourceTransactionManager transactionManager1() {
        DataSourceTransactionManager manager = new DataSourceTransactionManager();
        manager.setDataSource(dataSource1());
        return manager;
    }
	
	@Bean
    public SqlSessionFactory sqlSessionFactory(DataSource dataSource)throws Exception{
            final SqlSessionFactoryBean sessionFactory = new SqlSessionFactoryBean();
            sessionFactory.setDataSource(dataSource);
            
            PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
            sessionFactory.setMapperLocations(resolver.getResources("classpath:mybatis/mapper/**/*.xml"));
            sessionFactory.setConfigLocation(applicationContext.getResource("classpath:mybatis/mybatis-config-datasource01.xml"));
            sessionFactory.getObject().getConfiguration().setMapUnderscoreToCamelCase(true);
            
            return sessionFactory.getObject();
    }
 
    @Bean
    public SqlSessionTemplate sqlSessionTemplate(SqlSessionFactory sqlSessionFactory) throws Exception {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
    
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
    	//로컬일때에만 (테스트용)
    	if(profiles.equals("local")) {
	    	registry.addResourceHandler("/productImage/**")
	                .addResourceLocations("file:///C:/product_images/");
    	}
    }
}
