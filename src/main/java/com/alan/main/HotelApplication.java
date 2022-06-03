package com.alan.main;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ImportResource;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication(scanBasePackages = {"com.alan"})
@EnableAutoConfiguration
@ImportResource(value = {"classpath:spring/appServlet/servlet-context.xml",
						"classpath:spring/root-context.xml"
})
@PropertySource(value = {"classpath:log4jdbc.log4j2.properties",
						"classpath:config/${spring.profiles.active}.file.properties",
						"classpath:config/${spring.profiles.active}.redis.properties",
						"classpath:config/${spring.profiles.active}.resource.properties",
						"classpath:config/${spring.profiles.active}.websocket.properties"
})
@MapperScan(basePackages = "com.alan")
public class HotelApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(HotelApplication.class, args);
	}
	
	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(HotelApplication.class);
	}

}
