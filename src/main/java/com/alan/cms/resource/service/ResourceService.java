package com.alan.cms.resource.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.alan.cms.resource.vo.ResourceVo;

public interface ResourceService {

	public abstract HashMap<String,Object> getResourceListTms(HttpServletRequest req, ResourceVo resourceVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getResourceListCms(HttpServletRequest req, ResourceVo resourceVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getResourceTms(HttpServletRequest req,ResourceVo resourceVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getResourceCms(HttpServletRequest req,ResourceVo resourceVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getModifyResourceInfoTms(HttpServletRequest req, ResourceVo resourceVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getModifyResourceInfoCms(HttpServletRequest req, ResourceVo resourceVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> addResourceTms(MultipartHttpServletRequest mRequest, HttpServletRequest request, MultipartFile[] files, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addResourceCms(MultipartHttpServletRequest mRequest, HttpServletRequest request, MultipartFile[] files, Locale locale) throws Exception;

	public abstract HashMap<String,Object> getResourceInfoTms(HttpServletRequest req, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getResourceInfoCms(HttpServletRequest req, Locale locale) throws Exception;

	public abstract HashMap<String,Object> updateResourceTms(MultipartHttpServletRequest mRequest, HttpServletRequest request, MultipartFile[] files, Locale locale) throws Exception;
	public abstract HashMap<String,Object> updateResourceCms(MultipartHttpServletRequest mRequest, HttpServletRequest request, MultipartFile[] files, Locale locale) throws Exception;


	public abstract HashMap<String,Object> getResourceByTypeCodeTms(HttpServletRequest request, ResourceVo resourceVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getResourceByTypeCodeCms(HttpServletRequest request, ResourceVo resourceVo, Locale locale) throws Exception;

	public abstract HashMap<String,Object> removeResourceTms(HttpServletRequest request, ResourceVo resourceVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeResourceCms(HttpServletRequest request, ResourceVo resourceVo, Locale locale) throws Exception;




}

