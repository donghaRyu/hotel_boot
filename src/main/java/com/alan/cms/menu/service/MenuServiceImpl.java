package com.alan.cms.menu.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

import com.alan.cms.account.dao.AccountDao;
import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.code.dao.CodeDao;
import com.alan.cms.code.vo.AccountTypeVo;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.menu.dao.MenuDao;
import com.alan.cms.menu.vo.MenuVo;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.util.QuerystringPageing;
import com.alan.util.StringTool;

@Service
public class MenuServiceImpl implements MenuService {

	@Autowired
	MenuDao menuDao;

	@Autowired
	MessageSource messageSource;

	@Autowired
	AccountDao accountDao;

	@Autowired
	CompanyDao companyDao;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	@Autowired
	CodeDao codeDao;

	/**
	 * @author 김태경
	 * @desc redis 에서 메뉴정보를 찾아 리턴한다.
	 */
	@SuppressWarnings("unchecked")
	@CheckUser(checkUser= {Constant.ACCOUNT_TYPE_SYSUSER,Constant.ACCOUNT_TYPE_COMPANY_USER})
	@Override
	public HashMap<String,Object> getMenuListByAccountType(HttpServletRequest req,Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		AccountVo session = (AccountVo)req.getAttribute("user");
		int accountTypeId = session.getAccountTypeId();
		int comapnyId = session.getCompanyId();
		ArrayList<MenuVo> menuList = new ArrayList<MenuVo>();

		menuList = (ArrayList<MenuVo>)hashOpsDataBase2.get(Constant.REDIS_MENU_CACHE, Integer.toString(comapnyId));
		if(!StringUtils.isEmpty(menuList)) {
			resultMap.put("data",menuList);
		}else {
			menuCacheUpdate();
			menuList = (ArrayList<MenuVo>)hashOpsDataBase2.get(Constant.REDIS_MENU_CACHE, Integer.toString(comapnyId));
		}

		//컨버팅
		for(MenuVo vo: menuList) {
			String name;
			switch (locale.toString()) {
			case "ko":
				name = vo.getNameKo();
				break;
			case "us":
				name = vo.getNameUs();
				break;
			case "cn":
				name = vo.getNameCn();
				break;
			case "jp":
				name = vo.getNameJp();
				break;
			default:
				name = vo.getNameDefault();
				break;
			}
			vo.setName(name);
		}

		resultMap.put("data", menuList);
		resultMap.put("locale", locale.toString());
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @throws Exception
	 * @desc 메뉴를 캐싱한다.
	 */
	public void menuCacheUpdate() throws Exception {
		ArrayList<AccountTypeVo> accountTypeVoList = codeDao.selectAccountTypeListAll((AccountTypeVo)new AccountTypeVo().setUseYn("Y"));
		ArrayList<CompanyVo> companyIdList = companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y"));
		for(AccountTypeVo vo : accountTypeVoList) {
			if(vo.getAccountTypeId() == 1) {
				ArrayList<MenuVo> menuList = new ArrayList<MenuVo>();
				menuList = menuDao.selectMenuListByAccountType((MenuVo)new MenuVo().setAccountTypeId(vo.getAccountTypeId()).setUseYn("Y"));
				if(menuList.size()>0) {
					hashOpsDataBase2.put(Constant.REDIS_MENU_CACHE,Integer.toString(0),menuList); //0: root관리자 companyId
				}
			}else if(vo.getAccountTypeId() == 2) {
				for(CompanyVo companyVo : companyIdList) {
					ArrayList<MenuVo> menuList = new ArrayList<MenuVo>();
					menuList = menuDao.selectMenuListByAccountType((MenuVo)new MenuVo().setCompanyId(companyVo.getCompanyId()).setAccountTypeId(vo.getAccountTypeId()).setUseYn("Y"));
					if(menuList.size()>0) {
						hashOpsDataBase2.put(Constant.REDIS_MENU_CACHE,Integer.toString(companyVo.getCompanyId()),menuList);
					}
				}
			}
		}
	}

	/**
	 * @author 김태경
	 * @desc 전체 메뉴 리스트를 가져온다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String,Object> getMenuList(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		int currPage = 1;
		int pageRow = 25;

		String startDate = "";
		String endDate = "";
		String useYn = "";
		String searchText = "";

		if(menuVo.getCurrPage() != 0) {
			currPage = menuVo.getCurrPage();
		}
		if(menuVo.getPageRow() != 0) {
			pageRow = menuVo.getPageRow();
		}

		if(!StringUtils.isEmpty(menuVo.getStartDate())) {
			startDate = menuVo.getStartDate();
		}
		if(!StringUtils.isEmpty(menuVo.getEndDate())) {
			endDate = menuVo.getEndDate();
			//비교 컬럼에 함수를 쓰지 않기위해 하루를 더함.
			menuVo.setEndDate(StringTool.getDateCalculate(endDate,"d",1));
		}
		if(!StringUtils.isEmpty(menuVo.getUseYn())) {
			useYn = menuVo.getUseYn();
		}
		if(!StringUtils.isEmpty(menuVo.getSearchText())) {
			searchText = menuVo.getSearchText();
		}

		int total = menuDao.selectMenuListCount(menuVo);

		QuerystringPageing paging = new QuerystringPageing(total, currPage, pageRow);

		menuVo.setStart((int)paging.getLimit().get("start"));
		menuVo.setEnd((int) paging.getLimit().get("end"));

		resultMap.put("currPage",currPage);
		resultMap.put("pageRow",pageRow);
		resultMap.put("total",total);
		resultMap.put("pagination",paging.getScript("frm",messageSource.getMessage("common.page.first", null, locale), messageSource.getMessage("common.page.prev", null, locale), messageSource.getMessage("common.page.next", null, locale), messageSource.getMessage("common.page.last", null, locale)));

		//검색폼
		resultMap.put("startDate", startDate);
		resultMap.put("endDate",endDate);
		resultMap.put("useYn",useYn);
		resultMap.put("searchText", searchText);

		resultMap.put("accountTypeList", codeDao.selectAccountTypeList((AccountTypeVo) new AccountTypeVo().setLang(locale.toString()).setUseYn("Y")));
		resultMap.put("menuList",  menuDao.selectMenuList(menuVo));
		resultMap.put("locale",locale);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 메뉴를 삭제한다 ( 하위메뉴 포함 )
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(propagation=Propagation.REQUIRED,rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> removeMenu(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		// TODO Auto-generated method stub
		MenuVo before = menuDao.selectMenu(menuVo);

		int result = 0;
		//루트 메뉴 삭제
		if(before.getParentId() == 0 ) {
			ArrayList<MenuVo> menuVoList = menuDao.selectSubMenuList(menuVo); // useYn 값 없음
			menuVoList.add(menuVo);
			result = menuDao.deleteMenuList(menuVoList);
		}else {
			menuDao.updateOrderIdDecreaseByOrderId(before);
			result = menuDao.deleteMenu(menuVo);
		}

		if(result > 0) {
			menuCacheUpdate();
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
			return resultMap;
		}else {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
			return resultMap;
		}

	}

	/**
	 * @author 김태경
	 * @desc 자식 메뉴 리스트를 가져온다 ( 본인 미포함 )
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getSubMenuList(HttpServletRequest req, int menuId, Locale locale)
			throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		MenuVo menuVo = new MenuVo();
		menuVo.setMenuId(menuId);
		ArrayList<MenuVo> subMenuList = menuDao.selectSubMenuList(menuVo.setLang(locale.toString())); //useYn 값 없음
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("subMenuList",subMenuList);
		return resultMap;
	}


	/**
	 * @author 김태경
	 * @desc 메뉴 등록 또는 수정 페이지에서 사용할 관리자 타입 리스트 하위 메뉴 리스트
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> getModifyMenuInfo(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception {
		HashMap<String, Object> resultMap = new HashMap<String, Object>();
		//수정 페이지
		if(menuVo.getMenuId() != 0) {
			MenuVo menu = menuDao.selectMenu(menuVo.setLang(locale.toString()));
			resultMap.put("menu", menu);
			//서브 메뉴일 경우
			if(menu.getParentId() != 0) {
				//서브 메뉴 쿼리 파라미터가 parentId : X menuId : OK 이기때문에 parentId 를 menuId 로 셋팅 selectSubMenuList() 메서드 공동 사용 menu.js menuModify.js
				MenuVo param = new MenuVo().setMenuId(menu.getParentId()).setLang(locale.toString());
				resultMap.put("subMenuList", menuDao.selectSubMenuList(new MenuVo().setMenuId(param.getMenuId()).setLang(locale.toString()))); //useYn 값 없음
				resultMap.put("rootMenuList", menuDao.selectRootMenuList(new MenuVo().setLang(locale.toString())));
			//루트 메뉴 일경우
			}
		//등록 페이지
		}else {
			ArrayList<MenuVo> rootMenuList = menuDao.selectRootMenuList(new MenuVo().setLang(locale.toString()));
			resultMap.put("rootMenuList", rootMenuList);
			if(rootMenuList.size() > 0) {
				MenuVo initSubMenu = rootMenuList.get(0);

				resultMap.put("subMenuList", menuDao.selectSubMenuList(new MenuVo().setMenuId(initSubMenu.getMenuId()).setLang(locale.toString()))); //useYn 값 없음
			}
		}
		resultMap.put("accountTypeList", codeDao.selectAccountTypeList((AccountTypeVo) new AccountTypeVo().setLang(locale.toString()).setUseYn("Y")));
		//권한관련 comapny select를 위해 추가 // 추후 주석 재정립 22.06.16
		resultMap.put("companyIdList", companyDao.selectCompanyIdList(new CompanyVo().setUseYn("Y")));
		
		return resultMap;
	}




	/**
	 * @author 김태경
	 * @desc 루트 메뉴 또는 서브 메뉴를 등록한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(propagation=Propagation.REQUIRED,rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> addMenu(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//루트 등록
		if(menuVo.getParentId() == 0) {
			int result = menuDao.insertMenu(menuVo);
			if(result > 0) {
				//메뉴 그룹 아이디 업데이트
				menuVo.setGroupId(menuVo.getMenuId());
				int result2 = menuDao.updateMenu(menuVo);
				if(result2 > 0) {
					menuCacheUpdate();
					resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
					resultMap.put("msg",messageSource.getMessage("common.insert.success", null, locale));
				}else {
					TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
					resultMap.put("result", Constant.XHR_REQUEST_FAIL);
					resultMap.put("msg",messageSource.getMessage("common.insert.fail", null, locale));
				}
			}else {
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg",messageSource.getMessage("common.insert.fail", null, locale));
			}
			return resultMap;
		//서브 등록
		}else {
			MenuVo parent = menuDao.selectMenu(new MenuVo().setMenuId(menuVo.getParentId()));
			if(!parent.getUseYn().equals(menuVo.getUseYn()) && menuVo.getUseYn().equals("Y")) {
				parent.setUseYn(menuVo.getUseYn());
				menuDao.updateMenu(parent);
			}

			//로직 추가해야함.
			//새로 입력 받은 권한 정보
			String accountTypeIdList = menuVo.getAccountTypeIdList();

			//부모와 자식의 권한정보가 다를경우
			if(!accountTypeIdList.equals(parent.getAccountTypeIdList())) {

				String [] accountTypeIdListArr = accountTypeIdList.split(",");
				//부모 메뉴에는 없는 권한
				ArrayList<String> plus =  new ArrayList<String>();
				for(String id : accountTypeIdListArr) {
					if(!parent.getAccountTypeIdList().contains(id)) {
						plus.add(id);
					}
				}

				String [] parentAccountTypeIdListArr = parent.getAccountTypeIdList().split(",");
				ArrayList<String> parentAccountTypeIdArrayList = new ArrayList<String>();
				//부모꺼를 템프로
				for(String s : parentAccountTypeIdListArr) {
					if(s.trim().length() > 0) {
						parentAccountTypeIdArrayList.add(s);
					}
				}
				//추가된 거를 템프로
				for(String s : plus) {
					if(!parentAccountTypeIdArrayList.contains(s)) {
						parentAccountTypeIdArrayList.add(s);
					}
				}
				String parentAccountTypeIdList = parentAccountTypeIdArrayList.toString().replace("[", "").replace("]", "").replaceAll("\\p{Z}", "");
				parent.setAccountTypeIdList(parentAccountTypeIdList);
				menuDao.updateMenu(parent);
			}

			menuDao.updateOrderIdIncreaseByOrderId(menuVo);
			menuVo.setGroupId(menuVo.getParentId());
			menuVo.setMenuDept(1);
			int insertMenuResult = menuDao.insertMenu(menuVo);
			if(insertMenuResult > 0) {
				menuCacheUpdate();
				resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
				resultMap.put("msg",messageSource.getMessage("common.insert.success", null, locale));
			}else {
				TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg",messageSource.getMessage("common.insert.fail", null, locale));
			}
			return resultMap;
		}
	}

	/**
	 * @author 김태경
	 * @desc 루트 메뉴 또는 서브 메뉴를 변경한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Transactional(propagation=Propagation.REQUIRED,rollbackFor=Throwable.class)
	@Override
	public HashMap<String, Object> updateMenu(HttpServletRequest req, MenuVo menuVo, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		MenuVo before = menuDao.selectMenu(new MenuVo().setMenuId(menuVo.getMenuId()));
		//새로 입력 받은 권한 정보
		String accountTypeIdList = menuVo.getAccountTypeIdList();
		//이전 권한 정보
		String beforeAccountTypeIdList = before.getAccountTypeIdList();

		//루트  메뉴 타입
		if(menuVo.getParentId() == 0) {
			//권한이 변경됨 -> 관련 서브 메뉴 권한 변경
			if(!accountTypeIdList.equals(beforeAccountTypeIdList)) {
				ArrayList<MenuVo> childMenuList = menuDao.selectSubMenuList(new MenuVo().setMenuId(menuVo.getMenuId()));
				//서브 메뉴가 있을경우
				if(childMenuList.size() > 0) {
					String [] beforeAccountTypeIdListArr = beforeAccountTypeIdList.split(",");
					ArrayList<String> minus = new ArrayList<String>();
					//삭제된 값이 있는지 체크 권한 0,318(기존) 0(새로 입력)
					for(String id : beforeAccountTypeIdListArr) {
						if(!accountTypeIdList.contains(id)) {
							minus.add(id);
						}
					}
					//권한변경용 메뉴 리스트 ( 메뉴 아이디와 권한정보만 넘기기위해 )
					ArrayList<MenuVo> paramMenuList = new ArrayList<MenuVo>();
					//서브 메뉴 리스트의  권한정보에 plus 리스트 를 더하고 minus 리스트를 차감한다.
					for(MenuVo vo : childMenuList) {
						MenuVo paramMenuVo = new MenuVo();
						paramMenuVo.setMenuId(vo.getMenuId());
						ArrayList<String> childAccountTypeIdArrayList = new ArrayList<String>();
						String [] childAccountTypeIdListArr = vo.getAccountTypeIdList().split(",");
						for(String s : childAccountTypeIdListArr) {
							if(s.trim().length() > 0 && !childAccountTypeIdArrayList.contains(s)) {	//has s 조건 추가 20220920 hwan
								childAccountTypeIdArrayList.add(s);
							}
						}
						for(String s : minus) {
							childAccountTypeIdArrayList.remove(s);
						}
						paramMenuVo.setAccountTypeIdList(childAccountTypeIdArrayList.toString().replace("[", "").replace("]", "").replaceAll("\\p{Z}", ""));

						paramMenuList.add(paramMenuVo);
					}
					try {
						menuDao.updateMenuList(paramMenuList);
					} catch (Exception e) {
						e.printStackTrace();
						System.out.println(e);
					}
					
				}
			}

			//사용 여부가 변경됨 : 메인 메뉴의 사용여부가 Y -> N 으로 바뀐 경우 하위 서브 메뉴들의 사용여부도 일괄적으로 N 으로 변경한다.
			if(!menuVo.getUseYn().equals(before.getUseYn()) && menuVo.getUseYn().equals("N")) {
				//서브메뉴 리스트
				ArrayList<MenuVo> childMenuList = menuDao.selectSubMenuList(new MenuVo().setMenuId(menuVo.getMenuId()));

				if(childMenuList.size() > 0 ) {
					//권한변경용 메뉴 리스트 ( 메뉴 아이디와 권한정보만 넘기기위해 )
					ArrayList<MenuVo> paramMenuList = new ArrayList<MenuVo>();
					for(MenuVo vo : childMenuList) {
						MenuVo paramMenuVo = new MenuVo();
						paramMenuVo.setMenuId(vo.getMenuId());
						paramMenuVo.setUseYn(menuVo.getUseYn());
						paramMenuList.add(paramMenuVo);
					}
					menuDao.updateMenuList(paramMenuList);
				}
			}
		//서브 메뉴 타입
		}else {

			//변경전 메뉴권한과 입력받은 메뉴권한이 다르거나 부모메뉴가 달라진경우
			if(!accountTypeIdList.equals(beforeAccountTypeIdList) || before.getParentId() != menuVo.getParentId()) {

				String [] accountTypeIdListArr = accountTypeIdList.split(",");
				MenuVo parentMenuVo = menuDao.selectMenu(new MenuVo().setMenuId(menuVo.getParentId()));

				String [] parentAccountTypeIdListArr = parentMenuVo.getAccountTypeIdList().split(",");
				ArrayList<String> parentAccountTypeIdArrayList = new ArrayList<String>();
				for(String s : parentAccountTypeIdListArr) {
					if(s.trim().length() > 0) {
						parentAccountTypeIdArrayList.add(s);
					}
				}
				for(String s : accountTypeIdListArr) {
					if(!parentAccountTypeIdArrayList.contains(s)) {
						parentAccountTypeIdArrayList.add(s);
					}
				}
				String parentAccountTypeIdList = parentAccountTypeIdArrayList.toString().replace("[", "").replace("]", "").replaceAll("\\p{Z}", "");
				parentMenuVo.setAccountTypeIdList(parentAccountTypeIdList);
				MenuVo paramVo = new MenuVo();
				paramVo.setMenuId(parentMenuVo.getMenuId()).setAccountTypeIdList(parentAccountTypeIdList);
				menuDao.updateMenu(paramVo);
			}

			//사용여부가 변경됨 : 서브 메뉴의 사용여부가 N -> Y 로 변경될경우 부모이 사용여부가 N 이면 부모의 사용여부도 Y 로 변경한다.
			if((!menuVo.getUseYn().equals(before.getUseYn()) && menuVo.getUseYn().equals("Y")) || before.getParentId() != menuVo.getParentId()) {
				MenuVo parentVo = menuDao.selectMenu(new MenuVo().setMenuId(menuVo.getParentId()));
				if(parentVo.getUseYn().equals("N")) {
					MenuVo paramVo = new MenuVo();
					paramVo.setMenuId(menuVo.getParentId()).setUseYn(menuVo.getUseYn());
					menuDao.updateMenu(paramVo);
				}
			}

			//그룹 또는 순서가 변경됨
			if(before.getParentId() != menuVo.getParentId() || before.getMenuOrderId() != menuVo.getMenuOrderId()) {
				//이전 그룹 orderId 재배열
				menuDao.updateOrderIdDecreaseByOrderId(before);
				menuDao.updateOrderIdIncreaseByOrderId(menuVo);
			}
		}

		int result = menuDao.updateMenu(menuVo.setGroupId(menuVo.getParentId()));

		if(result > 0) {
			menuCacheUpdate();
			resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
			resultMap.put("msg",messageSource.getMessage("common.update.success", null, locale));
		}else {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg",messageSource.getMessage("common.update.fail", null, locale));
		}

		return resultMap;
	}

}

