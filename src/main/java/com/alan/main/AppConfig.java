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
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

@Configuration
@MapperScan(value= {"com.alan.cms.*.dao"})
public class AppConfig {
	
	private static final Logger logger = LoggerFactory.getLogger(AppConfig.class);
	
	@Autowired
	ApplicationContext applicationContext;
	
	private static final String profiles = System.getProperty("spring.profiles.active");
	
	@Bean
	@Primary
	@ConfigurationProperties(prefix = "spring.datasource1")
	public DataSource dataSource1() {
		
		//profiles에 따라 db 변경
		if(profiles.equals("dev")) {
			return DataSourceBuilder.create()
									.url("jdbc:log4jdbc:mariadb://localhost:3306/hotel_solution?characterEncoding=UTF-8&allowMultiQueries=true")
									.driverClassName("net.sf.log4jdbc.sql.jdbcapi.DriverSpy")
									.username("root")
									.password("alaneoqkr!@#")
									.build();
		}else {
			return DataSourceBuilder.create()
									.url("jdbc:log4jdbc:mariadb://192.168.0.18:3306/hotel_solution?characterEncoding=UTF-8&allowMultiQueries=true")
									.driverClassName("net.sf.log4jdbc.sql.jdbcapi.DriverSpy")
									.username("root")
									.password("alan")
									.build();
		}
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
}
