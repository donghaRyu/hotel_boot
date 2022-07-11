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
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@PropertySource("classpath:config/${spring.profiles.active}.mariaDB.properties")
@MapperScan(value= {"com.alan.mall.shopping.dao"}, sqlSessionFactoryRef="sqlSessionFactoryMall")
public class MallDatabaseConfig implements WebMvcConfigurer {
	
	private static final Logger logger = LoggerFactory.getLogger(MallDatabaseConfig.class);
	
	@Autowired
	ApplicationContext applicationContext;
	
	@Autowired
	Environment env;
	
	@Bean(name="dataSourceMall")
	public DataSource dataSourceMall() {
		return DataSourceBuilder.create()
								.url(env.getProperty("alan.mall.url"))
								.driverClassName(env.getProperty("alan.mall.driverClass"))
								.username(env.getProperty("alan.mall.username"))
								.password(env.getProperty("alan.mall.password"))
								.build();
	}
	@Bean(name="transactionManagerMall")
    public DataSourceTransactionManager transactionManagerMall() {
        DataSourceTransactionManager managerMall = new DataSourceTransactionManager();
        managerMall.setDataSource(dataSourceMall());
        return managerMall;
    }
	@Bean(name="sqlSessionFactoryMall")
    public SqlSessionFactory sqlSessionFactoryMall(@Qualifier("dataSourceMall") DataSource dataSource)throws Exception{
            final SqlSessionFactoryBean sessionFactoryMall = new SqlSessionFactoryBean();
            sessionFactoryMall.setDataSource(dataSource);
            
            PathMatchingResourcePatternResolver resolverMall = new PathMatchingResourcePatternResolver();
            sessionFactoryMall.setMapperLocations(resolverMall.getResources("classpath:mybatis/mapper/mall/**/*.xml"));
            sessionFactoryMall.setConfigLocation(applicationContext.getResource("classpath:mybatis/mybatis-config-datasource02.xml"));
            sessionFactoryMall.getObject().getConfiguration().setMapUnderscoreToCamelCase(true);
            return sessionFactoryMall.getObject();
    }
    @Bean(name="sqlSessionTemplateMall")
    public SqlSessionTemplate sqlSessionTemplateMall(@Qualifier("sqlSessionFactoryMall") SqlSessionFactory sqlSessionFactory) throws Exception {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
}
