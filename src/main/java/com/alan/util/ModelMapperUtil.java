package com.alan.util;

import org.modelmapper.ModelMapper;

import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 정지원
 * @desc null인 필드 제외하고 전부다 mapping 시 추가
 * modelMapper.getConfiguration()
 * 				.setSkipNullEnabled(true);
 */

/**
 * @author 정지원
 * @desc 필드 명이 다른데 mapping 시키고 싶을때  => ex).TestVo의 testId를 TestVo2의 accountId로 mapping
 * modelMapper.createTypeMap(TestVo.class, TestVo2.class)
 * 			.addMapping(TestVo::getTestId, TestVo2::setAccountId);
 */

//map
@Configuration
public class ModelMapperUtil{

    private final ModelMapper modelMapper = new ModelMapper();

    @Bean
    public ModelMapper strictMapper() {
        // 매핑 전략 설정 :  Source, Destination의 이름과 타입이 똑같아야 한다
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT);
        return modelMapper;
    }

    @Bean
    public ModelMapper standardMapper() {
    	// 매핑 전략 설정 : 모든 Destination 객체의 프라퍼티 토큰들은 매칭되어야 한다
    	//			     모든 Source 객체의 프로퍼티들은 하나 이상의 토큰이 매칭되어야 한다
    	modelMapper.getConfiguration()
    			.setMatchingStrategy(MatchingStrategies.STANDARD);
    	return modelMapper;
    }

    @Bean
    public ModelMapper looseMapper() {
    	// 매핑 전략 설정 : 느슨하게 필드명을 맞추어 mapping =>필드명이 정확하지 않게 매핑될수 있다. 주의
    	modelMapper.getConfiguration()
    			.setMatchingStrategy(MatchingStrategies.LOOSE);
    	return modelMapper;
    }

}
