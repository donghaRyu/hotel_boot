package com.alan.cms.resource.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.util.FileCopyUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.resource.service.ResourceServiceImpl;
import com.alan.cms.resource.vo.ResourceVo;
import com.alan.util.StringTool;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="리소스", description="리소스 관련 api")
@Controller
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.file.properties"})
public class ResourceController {

	@Autowired
	ResourceServiceImpl resourceService;

	@Autowired
	private Environment env;

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 리소스 리스트 페이지로 이동
	 */
	@Operation(summary = "리소스 리스트 조회", 
			description = "리소스 리스트를 조회한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/resource", method = RequestMethod.GET)
	public ModelAndView resource(HttpServletRequest req, Locale locale, ModelAndView mav, ResourceVo resourceVo) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", resourceService.getResourceListTms(req,resourceVo,locale));
			mav.setViewName("/flatform/resourceTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", resourceService.getResourceListCms(req,resourceVo,locale));
			mav.setViewName("/flatform/resourceCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 리소스 등록 페이지로 이동
	 */
	@Operation(summary = "리소스 등록 페이지", 
			description = "리소스 등록 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/resource/write", method = RequestMethod.GET)
	public ModelAndView addResource(HttpServletRequest req, Locale locale, ModelAndView mav) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", resourceService.getResourceInfoTms(req,locale));
			mav.setViewName("/flatform/resourceWriteTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			mav.addObject("data", resourceService.getResourceInfoCms(req,locale));
			mav.setViewName("/flatform/resourceWriteCms");
		}else {
			mav.setViewName("/error/404");
		}
		return mav;
	}

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 리소스 수정 페이지로 해당 리소스 정보를 가지고 이동한다
	 */
	@Operation(summary = "리소스 수정 페이지", 
			description = "리소스 수정 페이지로 이동한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/resource/modify/{resourceId}", method = RequestMethod.GET)
	public ModelAndView modifyResource(HttpServletRequest req, Locale locale, ModelAndView mav, 
			@Parameter(description="리소스 아이디", required=true)@PathVariable int resourceId) throws Exception{
		AccountVo accountVo = (AccountVo)req.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			mav.addObject("data", resourceService.getModifyResourceInfoTms(req, new ResourceVo().setResourceId(resourceId), locale));
			mav.setViewName("/flatform/resourceModifyTms");
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			HashMap<String,Object> resultMap = resourceService.getModifyResourceInfoCms(req, new ResourceVo().setResourceId(resourceId), locale);
			if(resultMap.get("result").equals( Constant.XHR_REQUEST_FAIL)) {
				mav.setViewName("/error/404");
				return mav;
			}
			mav.addObject("data",resultMap);
			mav.setViewName("/flatform/resourceModifyCms");
		}else {
			mav.setViewName("/error/404");
		}
		if(!StringUtils.isEmpty(req.getParameter("returnUrl"))) {
			mav.addObject("returnUrl", req.getParameter("returnUrl"));
		}
		return mav;
	}


	//여기서 부터 작업. 후 update,delete,add 코드 부분 보안 코드 (대상의 companyId 비교 로직) 추가해야함.

	/**
	 * @author 김태경
	 * @param req
	 * @param locale
	 * @return
	 * @throws Exception
	 * @desc 리소스 를 업데이트 한다.
	 */
	@Operation(summary = "리소스 수정", 
			description = "리소스를 수정한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/resource/modify", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> modifyResourceProc(MultipartHttpServletRequest mRequest, HttpServletRequest request, 
			@Parameter(description="MultipartFile 배열 객체", required=true)@RequestParam("files[]") MultipartFile[] files, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return resourceService.updateResourceTms(mRequest, request, files, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return resourceService.updateResourceCms(mRequest, request, files, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @param mRequest
	 * @param response
	 * @param files
	 * @return
	 * @desc 파일을 업로드 하고 썸네일을 만들고 결과를 리턴 한다.
	 */
	@Operation(summary = "파일을 업로드 하고 썸네일을 만들고 결과를 리턴", 
			description = "파일을 업로드 하고 썸네일을 만들고 결과를 리턴한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/resource/write", method = RequestMethod.POST)
	public @ResponseBody HashMap<String,Object> addResourceProc(MultipartHttpServletRequest mRequest, HttpServletRequest request, 
			@Parameter(description="MultipartFile 배열 객체", required=true)@RequestParam("files[]") MultipartFile[] files, Locale locale) throws Exception{
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return resourceService.addResourceTms(mRequest, request, files, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return resourceService.addResourceCms(mRequest, request, files, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @param request
	 * @param response
	 * @param resourceId
	 * @throws Exception
	 * @desc 파일을 다운로드 한다.
	 */
	@Operation(summary = "파일 다운로드", 
			description = "파일을 다운로드 한다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value = "/resource/download/{resourceId}", method = RequestMethod.GET)
	public void resourceDownloadProc(HttpServletRequest request, HttpServletResponse response,
			@Parameter(description="리소스 아이디", required=true)@PathVariable String resourceId, Locale locale) throws Exception{
		ResourceVo resourceVo = new ResourceVo();
		resourceVo.setResourceId(Integer.parseInt(resourceId));

		HashMap<String,Object> result = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			result = resourceService.getResourceTms(request,resourceVo,locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			result = resourceService.getResourceCms(request,resourceVo,locale);
		}else {
			response.sendRedirect("/error/404");
		}

		if(result.get("result").equals(Constant.XHR_REQUEST_FAIL)) {
			response.sendRedirect("/error/404");
		}

		resourceVo = (ResourceVo) result.get("resource");
		//로컬 파일 저장 베이스 폴더
		String uploadRealPath = env.getProperty("file.upload.realPath");
		//로컬 파일 저장 실제 경로
		String realPath = uploadRealPath + resourceVo.getTypeCode() + "/" + resourceVo.getResourceName();

        File file = new File(realPath);
        String browser = StringTool.getBrowser(request);
        String fileName = resourceVo.getResourceNameOrigin();

        if (browser.contains("MSIE")) {
               String docName = URLEncoder.encode(fileName,"UTF-8").replaceAll("\\+", "%20");
               response.setHeader("Content-Disposition", "attachment;filename=" + docName + ";");
        } else if (browser.contains("Firefox")) {
               String docName = new String(fileName.getBytes("UTF-8"), "ISO-8859-1");
               response.setHeader("Content-Disposition", "attachment; filename=\"" + docName + "\"");
        } else if (browser.contains("Opera")) {
               String docName = new String(fileName.getBytes("UTF-8"), "ISO-8859-1");
               response.setHeader("Content-Disposition", "attachment; filename=\"" + docName + "\"");
        } else if (browser.contains("Chrome")) {
               String docName = new String(fileName.getBytes("UTF-8"), "ISO-8859-1");
               response.setHeader("Content-Disposition", "attachment; filename=\"" + docName + "\"");
        }
        response.setHeader("Content-Type", "application/octet-stream");
        response.setContentLength((int)file.length());
        response.setHeader("Content-Transfer-Encoding", "binary;");
        response.setHeader("Pragma", "no-cache;");
        response.setHeader("Expires", "-1;");

        OutputStream out = response.getOutputStream();
        FileInputStream fis = null;

        try {
            fis = new FileInputStream(file);
            FileCopyUtils.copy(fis, out);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException ioe) {
                    ioe.printStackTrace();
                }
            }
            out.flush();
        }
	}

	/**
	 * @author 김태경
	 * @param request
	 * @param locale
	 * @param typeCode
	 * @return
	 * @throws Exception
	 * @desc 전달받은 리소스 타입에 따른 리소스 리스트를 가져온다.
	 */
	@Operation(summary = "전달받은 리소스 타입에 따른 리소스 리스트 조회", 
			description = "전달받은 리소스 타입에 따른 리소스 리스트를 가져온다.")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/resource/type", method = RequestMethod.POST)
	@ResponseBody
	public HashMap<String,Object> resourceTypeProc(HttpServletRequest request, Locale locale,
			@Parameter(description="ResourceVo 객체", required=true)@RequestBody ResourceVo resourceVo) throws Exception{
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return resourceService.getResourceByTypeCodeTms(request,resourceVo,locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return resourceService.getResourceByTypeCodeCms(request,resourceVo,locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @param request
	 * @param locale
	 * @param resourceVo
	 * @return
	 * @throws Exception
	 * @desc 리소스를 삭제한다 ( 물리 삭제 ) : 현재 사용안함
	 */
	@Operation(summary = "리소스를 삭제한다 ( 물리 삭제 ) : 현재 사용안함", 
			description = "리소스를 삭제한다 ( 물리 삭제 ) : 현재 사용안함")
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "성공", content = @Content(mediaType="application/json")),
	        @ApiResponse(responseCode = "400", description = "잘못된 요청")
	})
	@RequestMapping(value="/resource", method = RequestMethod.DELETE)
	@ResponseBody
	public HashMap<String,Object> removeResourceProc(HttpServletRequest request, Locale locale,@RequestBody ResourceVo resourceVo) throws Exception{
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_SYSUSER) {
			return resourceService.removeResourceTms(request, resourceVo, locale);
		}else if(accountVo.getAccountTypeId() == Constant.ACCOUNT_TYPE_COMPANY_USER) {
			return resourceService.removeResourceCms(request, resourceVo, locale);
		}else {
			HashMap<String,Object> resultMap = new HashMap<String,Object>();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			return resultMap;
		}
	}
}
