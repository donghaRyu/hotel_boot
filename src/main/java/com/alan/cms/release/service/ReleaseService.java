package com.alan.cms.release.service;

import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;

import com.alan.cms.release.vo.ReleaseVo;

public interface ReleaseService {
	public abstract HashMap<String,Object> getReleaseList(HttpServletRequest req, ReleaseVo releaseVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> getReleaseInfo(HttpServletRequest req, ReleaseVo releaseVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> addRelease(HttpServletRequest req, ReleaseVo releaseVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> modifyRelease(HttpServletRequest req, ReleaseVo releaseVo, Locale locale) throws Exception;
	public abstract HashMap<String,Object> removeRelease(HttpServletRequest req, ReleaseVo releaseVo, Locale locale) throws Exception;

}
