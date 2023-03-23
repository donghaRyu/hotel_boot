package com.alan.main;

import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfig{
	@Bean
	  public OpenAPI api() {
	    Info info = new Info()
	      .title("호텔 솔루션 API")
	      .version("V1.0")
	      .contact(new Contact()
	              .name("ALAN 호텔 웹 페이지")
	              .url("https://hotel.alancorp.co.kr/"))
	      .license(new License()
	              .name("Apache License Version 2.0")
	              .url("http://www.apache.org/license/LICENSE-2.0"));

			//-------------------- 인가 방식 지정 ---------------------
	    SecurityScheme auth = new SecurityScheme()
	      .type(SecurityScheme.Type.APIKEY).in(SecurityScheme.In.COOKIE).name("accessToken");
	    SecurityRequirement securityRequirement = new SecurityRequirement().addList("basicAuth");

	    return new OpenAPI()
	      .components(new Components().addSecuritySchemes("basicAuth", auth))
	      .addSecurityItem(securityRequirement)
	      .info(info);
	  }
	@Bean
	public GroupedOpenApi cmsOpenApi() {
		String[] paths = {"/**"};
		 
        return GroupedOpenApi.builder()
                .group("CMS 전체 API v1")
                .pathsToMatch(paths)
                .build();
	}
	@Bean
    public GroupedOpenApi accountOpenApi() {
        String[] paths = {"/accounts/**","/account/**","/loginCheck"};
 
        return GroupedOpenApi.builder()
                .group("관리자 계정 API v1")
                .pathsToMatch(paths)
                .build();
    }
	@Bean
    public GroupedOpenApi codeOpenApi() {
        String[] paths = {"/codes/**","/code/**"};
 
        return GroupedOpenApi.builder()
                .group("코드 API v1")
                .pathsToMatch(paths)
                .build();
    }
	@Bean
    public GroupedOpenApi companyOpenApi() {
        String[] paths = {"/companys/**","/addrSearchPopup"};
 
        return GroupedOpenApi.builder()
                .group("업체 API v1")
                .pathsToMatch(paths)
                .build();
    }
	@Bean
    public GroupedOpenApi displayOpenApi() {
        String[] paths = {"/display/**","/displays/**"};
 
        return GroupedOpenApi.builder()
                .group("디스플레이 API v1")
                .pathsToMatch(paths)
                .build();
    }
	@Bean
    public GroupedOpenApi excelOpenApi() {
        String[] paths = {"/excel/**"};
 
        return GroupedOpenApi.builder()
                .group("엑셀 API v1")
                .pathsToMatch(paths)
                .build();
    }
	public GroupedOpenApi mobileAppOpenApi() {
		String[] paths = {"/api/**"};
		 
        return GroupedOpenApi.builder()
                .group("모바일 앱 API v1")
                .pathsToMatch(paths)
                .build();
	}
}
