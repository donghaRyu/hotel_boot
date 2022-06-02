package com.alan.spring.aop.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface CheckUser {
	int[] checkUser();//여기서 부터 시작 에노테이션에 메소드 사용 권한 정보 셋팅 [1,2,3]
}
