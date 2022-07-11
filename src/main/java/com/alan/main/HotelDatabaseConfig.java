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
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@PropertySource("classpath:config/${spring.profiles.active}.mariaDB.properties")
@MapperScan(value= {"com.alan.cms.*.dao"}, sqlSessionFactoryRef="sqlSessionTemplateHotel")
public class HotelDatabaseConfig implements WebMvcConfigurer {
	
	private static final Logger logger = LoggerFactory.getLogger(HotelDatabaseConfig.class);
	
	@Autowired
	ApplicationContext applicationContext;
	
	@Autowired
	Environment env;
	
	@Primary
	@Bean(name="dataSourceHotel")
	public DataSource dataSourceHotel() {
		return DataSourceBuilder.create()
								.url(env.getProperty("alan.hotel.url"))
								.driverClassName(env.getProperty("alan.hotel.driverClass"))
								.username(env.getProperty("alan.hotel.username"))
								.password(env.getProperty("alan.hotel.password"))
								.build();
	}
	@Primary
	@Bean(name="transactionManagerHotel")
    public DataSourceTransactionManager transactionManagerHotel() {
        DataSourceTransactionManager managerHotel = new DataSourceTransactionManager();
        managerHotel.setDataSource(dataSourceHotel());
        return managerHotel;
    }
	@Primary
	@Bean(name="sqlSessionFactoryHotel")
    public SqlSessionFactory sqlSessionFactoryHotel(@Qualifier("dataSourceHotel") DataSource dataSource)throws Exception{
            final SqlSessionFactoryBean sessionFactoryHotel = new SqlSessionFactoryBean();
            sessionFactoryHotel.setDataSource(dataSource);
            
            PathMatchingResourcePatternResolver resolverHotel = new PathMatchingResourcePatternResolver();
            sessionFactoryHotel.setMapperLocations(resolverHotel.getResources("classpath:mybatis/mapper/hotel/**/*.xml"));
            sessionFactoryHotel.setConfigLocation(applicationContext.getResource("classpath:mybatis/mybatis-config-datasource01.xml"));
            sessionFactoryHotel.getObject().getConfiguration().setMapUnderscoreToCamelCase(true);
            return sessionFactoryHotel.getObject();
    }
	@Primary
    @Bean(name="sqlSessionTemplateHotel")
    public SqlSessionTemplate sqlSessionTemplateHotel(@Qualifier("sqlSessionFactoryHotel") SqlSessionFactory sqlSessionFactory) throws Exception {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
}
