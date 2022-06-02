package com.alan.api.display.service;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;

import com.alan.api.common.RestResultVo;
import com.alan.cms.display.vo.DisplayVo;

public interface ApiDisplayService {

	public abstract ResponseEntity<RestResultVo> getCompanyList(HttpServletRequest req, HttpServletResponse res, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> getCompanyInfoByCompanyId(HttpServletRequest req, int companyId, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> addDisplay(HttpServletRequest req, DisplayVo displayVo, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> getReleaseUpdateInfo(HttpServletRequest req, Locale locale) throws Exception;
	public abstract ResponseEntity<InputStreamResource> getReleaseFile(HttpServletRequest req,Locale locale, int appReleaseId) throws Exception;
	public abstract ResponseEntity<RestResultVo> getTheme(HttpServletRequest req, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> getFileServerHost(HttpServletRequest req, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> getRoomInfo(HttpServletRequest req, Locale locale) throws Exception;
	public abstract ResponseEntity<RestResultVo> getIotInfo(HttpServletRequest req, Locale locale) throws Exception;
}
