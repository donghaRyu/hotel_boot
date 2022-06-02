package com.alan.cms.theme.service;

import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.FilenameUtils;
import org.imgscalr.Scalr;
import org.jcodec.api.FrameGrab;
import org.jcodec.common.DemuxerTrack;
import org.jcodec.common.NIOUtils;
import org.jcodec.common.SeekableByteChannel;
import org.jcodec.common.model.Picture;
import org.jcodec.containers.mp4.demuxer.MP4Demuxer;
import org.jcodec.scale.AWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.core.env.Environment;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ListOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.display.dao.DisplayDao;
import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.layout.dao.LayoutDao;
import com.alan.cms.layout.vo.LayoutVo;
import com.alan.cms.resource.dao.ResourceDao;
import com.alan.cms.resource.vo.ResourceVo;
import com.alan.cms.room.dao.RoomDao;
import com.alan.cms.room.service.RoomServiceImpl;
import com.alan.cms.room.vo.RoomVo;
import com.alan.cms.theme.dao.ThemeDao;
import com.alan.cms.theme.vo.ThemeVo;
import com.alan.socket.SocketVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.spring.exception.MyBusinessException;
import com.alan.util.QuerystringPageing;
import com.alan.util.StringTool;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class ThemeServiceImpl implements ThemeService {

	@Autowired
	MessageSource messageSource;

	@Autowired
	ThemeDao themeDao;

	@Autowired
	LayoutDao layoutDao;

	@Autowired
	RoomDao roomDao;

	@Autowired
	RoomServiceImpl roomService;

	@Autowired
	CompanyDao companyDao;

	@Autowired
	ResourceDao resourceDao;

	@Autowired
	DisplayDao displayDao;

	@Autowired
	private Environment env;

	@Resource(name="redisTemplateDataBase1")
	private ListOperations<String, Object> listOpsDataBase1;

	@Resource(name="redisTemplateDataBase1")
	private HashOperations<String, String, Object> hashOpsDataBase1;

	@Resource(name="redisTemplateDataBase2")
	private ListOperations<String, Object> listOpsDataBase2;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	//섬네일 파일 생성시 접두어
	private final String THUMBNAIL_PREFIX = "THUMB_";

	/**
	 * @author 김태경
	 * @desc 등록된 레이아웃 템플릿 리스트를 가져온다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getThemeModifyInfoTms(HttpServletRequest req,CompanyVo companyVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("company", companyDao.selectCompany(companyVo).setLang(locale.toString()));
		resultMap.put("layoutTemplateList", layoutDao.selectLayoutIdListAll((LayoutVo) new LayoutVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 등록된 레이아웃 템플릿 리스트를 가져온다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getThemeModifyInfoCms(HttpServletRequest req,Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		resultMap.put("company", companyDao.selectCompany(new CompanyVo().setUseYn("Y").setCompanyId(session.getCompanyId())));
		resultMap.put("layoutTemplateList", layoutDao.selectLayoutIdListAll((LayoutVo) new LayoutVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 편집된 테마정보를 데이터베이스에 저장한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addThemeTms(HttpServletRequest request, Locale locale, ThemeVo themeVo) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		themeDao.insertTheme(themeVo);
		if(themeVo.getThemeId() > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("themeModify.editContinue", null, locale));
			resultMap.put("themeId", themeVo.getThemeId());
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
		}
		return resultMap;
	}


	/**
	 * @author 김태경
	 * @desc 편집된 테마정보를 데이터베이스에 저장한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addThemeCms(HttpServletRequest request, Locale locale, ThemeVo themeVo) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");
		themeVo.setCompanyId(accountVo.getCompanyId());
		themeDao.insertTheme(themeVo);

		if(themeVo.getThemeId() > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("themeModify.editContinue", null, locale));
			resultMap.put("themeId", themeVo.getThemeId());
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
		}
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 테마리스트를 가져온다 (TMS)
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getThemeListTms(HttpServletRequest req, ThemeVo themeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		AccountVo accountVo = (AccountVo)req.getAttribute("user");

		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";
		int companyId = 0;

		if(themeVo.getCurrPage() != 0) {
			currPage = themeVo.getCurrPage();
		}
		if(themeVo.getPageRow() != 0) {
			pageRow = themeVo.getPageRow();
		}
		if(!StringUtils.isEmpty(themeVo.getStartDate())) {
			startDate = themeVo.getStartDate();
		}
		if(!StringUtils.isEmpty(themeVo.getEndDate())) {
			endDate = themeVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			themeVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(themeVo.getUseYn())) {
			useYn = themeVo.getUseYn();
		}
		if(!StringUtils.isEmpty(themeVo.getSearchText())) {
			searchText = themeVo.getSearchText();
		}
		if(themeVo.getCompanyId() != 0) {
			companyId = themeVo.getCompanyId();
		}

		int total = themeDao.selectThemeListCount(themeVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		themeVo.setStart((int)paging.getLimit().get("start"));
		themeVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("useYn",useYn);
		resultMap.put("searchText", searchText);
		resultMap.put("companyId", companyId);

		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y")));

		if(total == 0) {
			resultMap.put("themeList", null);
		}else {
			resultMap.put("themeList", themeDao.selectThemeList(themeVo));
		}

		return resultMap;
	}


	/**
	 * @author 김태경
	 * @desc 테마리스트를 가져온다 (CMS)
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getThemeListCms(HttpServletRequest req, ThemeVo themeVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		AccountVo accountVo = (AccountVo)req.getAttribute("user");

		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		if(themeVo.getCurrPage() != 0) {
			currPage = themeVo.getCurrPage();
		}
		if(themeVo.getPageRow() != 0) {
			pageRow = themeVo.getPageRow();
		}
		if(!StringUtils.isEmpty(themeVo.getStartDate())) {
			startDate = themeVo.getStartDate();
		}
		if(!StringUtils.isEmpty(themeVo.getEndDate())) {
			endDate = themeVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			themeVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(themeVo.getUseYn())) {
			useYn = themeVo.getUseYn();
		}
		if(!StringUtils.isEmpty(themeVo.getSearchText())) {
			searchText = themeVo.getSearchText();
		}

		themeVo.setCompanyId(accountVo.getCompanyId());

		int total = themeDao.selectThemeListCount(themeVo);
		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		themeVo.setStart((int)paging.getLimit().get("start"));
		themeVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		resultMap.put("startDate", startDate);
		resultMap.put("endDate", endDate);
		resultMap.put("useYn",useYn);
		resultMap.put("searchText", searchText);

		if(total == 0) {
			resultMap.put("themeList", null);
		}else {
		}
		resultMap.put("themeList", themeDao.selectThemeList(themeVo));
		return resultMap;
	}

	/**
	 * 수정 페이지 에서 사용
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getThemeTms(HttpServletRequest req, ThemeVo themeVo,CompanyVo companyVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub`
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("theme", themeDao.selectTheme(themeVo));
		resultMap.put("company", companyDao.selectCompany(companyVo.setLang(locale.toString())));
		resultMap.put("websocketUri", env.getProperty("websocket.uri"));
		resultMap.put("layoutTemplateList", layoutDao.selectLayoutIdListAll((LayoutVo)new LayoutVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getThemeCms(HttpServletRequest req, ThemeVo themeVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub`
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		ThemeVo result = themeDao.selectTheme(themeVo);

		if(session.getCompanyId() != result.getCompanyId()) {
			throw new MyBusinessException("",Constant.ERROR_404);
		}
		resultMap.put("company", companyDao.selectCompany(new CompanyVo().setUseYn("Y").setCompanyId(session.getCompanyId())));
		resultMap.put("theme", result);
		resultMap.put("websocketUri", env.getProperty("websocket.uri"));
		resultMap.put("layoutTemplateList", layoutDao.selectLayoutIdListAll((LayoutVo)new LayoutVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateTheme(HttpServletRequest request, Locale locale, ThemeVo themeVo)  throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//해당 테마 사용중인 셋탑리스트
//		ArrayList<RoomVo> useingThemeRoom = roomDao.selectRoomListByThemeId(themeVo);

//		if(!useingThemeRoom.isEmpty()) {
//			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
//			resultMap.put("msg", "현재 테마를 사용중인 단말기 가 존재 합니다. 단말기의 테마를 먼저 변경 해주세요.");
//			return resultMap;
//		}

		int result = themeDao.updateTheme(themeVo);

		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("themeModify.editContinue", null, locale));
			//변경한 테마를 사용하고 잇는 기기들에게 변경 푸시
			ArrayList<DisplayVo> displayVoList = displayDao.selectDisplayListByThemeId(themeVo);

			if(!displayVoList.isEmpty()) {
				AccountVo session = (AccountVo)request.getAttribute("user");
				JsonObject messageObj = new JsonObject();

				//처음부터
				JsonObject headerObj = new JsonObject();
				headerObj.addProperty(Constant.TOPIC, Constant.TOPIC_THEME);
				headerObj.addProperty("lang", locale.toString());
				headerObj.addProperty("accessToken", session.getAccessToken());
				messageObj.add("header", headerObj);

				JsonObject bodyObj =  new JsonObject();
				bodyObj.addProperty("companyId", session.getCompanyId());
				JsonArray displayList = new JsonArray();
				for(DisplayVo d : displayVoList) {
					JsonObject tmp = new JsonObject();
					tmp.addProperty("displayId", d.getDisplayId());
					displayList.add(tmp);
				}
				bodyObj.add("displayList",displayList);

				SocketVo socketVo = new SocketVo();
				//가맹점 관리자
	        	if(session.getCompanyId() != 0 ) {
	        		socketVo.setAuthType(Constant.SOCKET_COMPANY_MANAGER);
	        	//통합 관리자
	        	}else {
	        		socketVo.setAuthType(Constant.SOCKET_ROOT_MANAGER);
	        	}

	        	socketVo.setCompanyId(session.getCompanyId());
	        	socketVo.setId(session.getAccountId());
	        	Gson gson = new Gson();
	        	String jsonString = gson.toJson(socketVo);
	        	JsonObject publisher = new JsonParser().parse(jsonString).getAsJsonObject();
	    		bodyObj.add("publisher", publisher);
				messageObj.add("body",bodyObj);

				listOpsDataBase1.leftPush(Constant.REDIS_CLIENT_PUSH, messageObj.toString());
			}
			resultMap.put("themeId", themeVo.getThemeId());
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
		}
		return resultMap;
	}


	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> removeTheme(HttpServletRequest req, Locale locale, ThemeVo themeVo)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		//해당 테마 사용중인 디스플레이리스트
		ArrayList<DisplayVo> useingThemeRoom = displayDao.selectDisplayListByThemeId(themeVo);

		if(!useingThemeRoom.isEmpty()) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("themeModify.use.theme", null, locale));
			return resultMap;
		}

		int result = themeDao.deleteTheme(themeVo);
		if(result > 0) {
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
		}else {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}

		// TODO Auto-generated method stub
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getLayoutByCompanyTypeTms(HttpServletRequest req, Locale locale, LayoutVo layoutVo)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ArrayList<LayoutVo> layoutVoList = layoutDao.selectLayoutIdListAll((LayoutVo) layoutVo.setLang(locale.toString()).setUseYn("Y"));
		resultMap.put("data", layoutVoList);
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String, Object> getLayoutByCompanyTypeCms(HttpServletRequest req, Locale locale, LayoutVo layoutVo)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ArrayList<LayoutVo> layoutVoList = layoutDao.selectLayoutIdListAll((LayoutVo) layoutVo.setLang(locale.toString()).setUseYn("Y"));
		resultMap.put("data", layoutVoList);
		return resultMap;
	}

	@Override
	public HashMap<String, Object> addThemeResource(MultipartHttpServletRequest mRequest, HttpServletRequest request,HttpServletResponse response,
			Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		AccountVo accountVo = (AccountVo)request.getAttribute("user");

		try {
			//로컬 파일 저장 경로
			String uploadRealPath = env.getProperty("file.upload.realPath");
			//웹리소스 경로
			String resourcePath = env.getProperty("file.dir.path");

			File baseDir = new File(uploadRealPath);
			//경로가 없다면 경로 생성( 권한 필요 )
			if(!baseDir.exists()) {
				baseDir.mkdirs();
			}
			ArrayList<ResourceVo> resourceVoList = new ArrayList<ResourceVo>();

			//파일 만들기
			MultipartFile multipartFile = mRequest.getFile("upload-file");
			String resourceThumbUrl = "";
			String resourceUrl = "";
			if(!StringUtils.isEmpty(multipartFile)) {
				ResourceVo resourceVo = new ResourceVo();
				resourceVo.setCompanyId(Integer.parseInt(mRequest.getParameter("companyId")));
				resourceVo.setResourceLangType(mRequest.getParameter("pageLang"));

				//ResourceTypeId 넣어줘야함 , DB에서 조회? 안돼면 찾아보기
				ResourceVo resourceVoTmp = resourceDao.selectResourceTypeByTypeCode(resourceVo.setTypeCode(mRequest.getParameter("resourceTypeCode")));
				resourceVo.setResourceTypeId(resourceVoTmp.getResourceTypeId());
				resourceVo.setTypeCode(mRequest.getParameter("resourceTypeCode"));
				resourceVo.setResourceNameOrigin(multipartFile.getOriginalFilename());
				resourceVo.setResourceAlias(multipartFile.getOriginalFilename());

				resourceVo.setResourceFileSize(multipartFile.getSize()/1024+" Kb");
				resourceVo.setResourceFileType(multipartFile.getContentType());
				resourceVo.setUseYn("Y");

				String code = resourceVo.getTypeCode() + "/";
				//폴더 구분을 위해 만드는 폴더
				File folderDir = new File(uploadRealPath + code);
				//경로가 없다면 경로 생성( 권한 필요 )
				if(!folderDir.exists()) {
					folderDir.mkdirs();
				}

				//랜덤 파일명 생성 타입코드_랜덤이이름.확장자
				String resourceName = resourceVo.getTypeCode() + "_" +  UUID.randomUUID().toString() + "." + FilenameUtils.getExtension(multipartFile.getOriginalFilename());
				resourceVo.setResourceName(resourceName);
				byte[] bytes = multipartFile.getBytes();
				Path path = Paths.get(uploadRealPath+ code + resourceName);
				Files.write(path, bytes);
				resourceUrl = resourcePath + code + resourceName;
				resourceVo.setResourceUrl(resourceUrl);
				int width = Integer.parseInt(env.getProperty("thumb.file.width"));
				int height = Integer.parseInt(env.getProperty("thumb.file.height"));

				if(multipartFile.getContentType().startsWith("image")) {
					try {
						resourceThumbUrl = resourcePath + code  + this.makeThumbnailByImage(width, height, path.toString(), resourceName, FilenameUtils.getExtension(multipartFile.getOriginalFilename()), uploadRealPath + code);
					}catch (Exception e) {

						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
						return resultMap;
					}
				}else if(multipartFile.getContentType().startsWith("video")) {

					try {
						resourceThumbUrl = resourcePath + code  + this.makeThumbnailByVideo(width, height, path.toString(), resourceName, env.getProperty("thumb.file.extension"), uploadRealPath + code);
					}catch (Exception e) {
						TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
						resultMap.put("result", Constant.XHR_REQUEST_FAIL);
						resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
						return resultMap;
					}
				}else {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg", messageSource.getMessage("resourceWrite.wrong.file", null, locale));
					return resultMap;
				}
				resourceVo.setResourceThumbUrl(resourceThumbUrl);
				resourceVoList.add(resourceVo);
			}
			int result = resourceDao.insertResourceList(resourceVoList);
			if(result > 0) {
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
				//이제 테마데이터로 넣어줄 값을 다시 셀렉해서 테마를 변경해준다.
				resultMap.put("imgUrl",resourceUrl);
				resultMap.put("thumbUrl",resourceThumbUrl);
				return resultMap;
			}else {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
				return resultMap;
			}
		}catch (Exception e) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			e.printStackTrace();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}
	}

	private String makeThumbnailByImage(int width, int height, String filePath, String fileName, String fileExt, String uploadPath) throws Exception {
		Thumbnails.of(filePath).scale(0.5).toFile(uploadPath + THUMBNAIL_PREFIX + fileName);
		return THUMBNAIL_PREFIX + fileName;
	}

	private String makeThumbnailByVideo(int width, int height, String filePath, String fileName, String fileExt, String uploadPath ) throws Exception{
		//파일을 읽어온다.
		File video = new File(filePath);
		double frameNumber = 0d;

		SeekableByteChannel bc = NIOUtils.readableFileChannel(video);
		MP4Demuxer dm = new MP4Demuxer(bc);
		DemuxerTrack vt = dm.getVideoTrack();
		frameNumber = vt.getMeta().getTotalDuration() / 5.0;
		Picture frame = FrameGrab.getNativeFrame(video, frameNumber);
		BufferedImage img = AWTUtil.toBufferedImage(frame);
		BufferedImage destImg = Scalr.resize(img, width, height);

		int pos = fileName .lastIndexOf(".");
		String _fileName = fileName.substring(0, pos);

		String thumbName = uploadPath + THUMBNAIL_PREFIX + _fileName;
		thumbName = thumbName + "." + fileExt;
		File thumbFile = new File(thumbName);
		//이미 파일이 존재할경우에는 저장하지 않는다.
		if (!thumbFile.exists()) {
			thumbFile.createNewFile();
		}
		ImageIO.write(destImg, fileExt.toUpperCase(), thumbFile);
		//저장 파일 경로 리턴
		img.flush();
		destImg.flush();
		return THUMBNAIL_PREFIX + _fileName + "." + fileExt;
	}
}
