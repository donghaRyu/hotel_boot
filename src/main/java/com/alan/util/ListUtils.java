package com.alan.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ListUtils {

	/**
     * @param list 중복이 있는 list
     * @param key  중복 여부를 판단하는 키값
     * @param <T>  generic type
     * @return list
     * @desc list<Object> 특정 값 기준 중복 제거
     */
    public static <T> List<T> deduplication(final ArrayList<T> list, Function<? super T, ?> key) {
    	return list.stream()
        	.filter(deduplication(key))
            .collect(Collectors.toList());
    }

    private static <T> Predicate<T> deduplication(Function<? super T, ?> key) {
    	final Set<Object> set = ConcurrentHashMap.newKeySet();
        return predicate -> set.add(key.apply(predicate));
    }

    //사용 : ListUtils.deduplication(List , Vo입력 ::중복 제거할 key의 get메소드);
}
