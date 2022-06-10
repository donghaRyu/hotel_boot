package com.alan.cms.company.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import org.springframework.util.StringUtils;

import com.alan.cms.code.dao.CodeDao;
import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.company.vo.CompanyVo;
import com.alan.cms.constant.Constant;
import com.alan.spring.aop.annotations.CheckUser;
import com.alan.util.AES256SecureUtil;

@Service
public class CompanyServiceImpl implements CompanyService {

	@Autowired
	CompanyDao companyDao;

	@Autowired
	CodeDao codeDao;

	@Autowired
	MessageSource messageSource;

	/**
	 * @author 김태경
	 * @desc 가맹점을 추가한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> addCompany(HttpServletRequest req, CompanyVo companyVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();

		//암호화
		String normalAddress = "";
		String normalAddressDetail = "";
		String normalUserPhone = "";
		String normalBizNo = "";
		String normalCompanyFax = "";
		String normalCompanyTel = "";
		String normalCompanyEmail = companyVo.getCompanyUserEmail();

		String frontEmail = "";
		String backEmail = "";
		String[] arr = normalCompanyEmail.split("@");
		frontEmail = arr[0];
		backEmail = arr[1];
		normalCompanyEmail = frontEmail + "@" + backEmail;

		AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();

		normalAddress = aes256SecureUtil.aesEncode(companyVo.getCompanyAddress());
		normalAddressDetail = aes256SecureUtil.aesEncode(companyVo.getCompanyAddressDetail());
		normalUserPhone = aes256SecureUtil.aesEncode(companyVo.getCompanyUserPhone());
		normalBizNo = aes256SecureUtil.aesEncode(companyVo.getCompanyBizNo());
		normalCompanyFax = aes256SecureUtil.aesEncode(companyVo.getCompanyFax());
		normalCompanyTel = aes256SecureUtil.aesEncode(companyVo.getCompanyTel());
		normalCompanyEmail = aes256SecureUtil.aesEncode(normalCompanyEmail);

		companyVo.setCompanyAddress(normalAddress);
		companyVo.setCompanyAddressDetail(normalAddressDetail);
		companyVo.setCompanyUserPhone(normalUserPhone);
		companyVo.setCompanyBizNo(normalBizNo);
		companyVo.setCompanyFax(normalCompanyFax);
		companyVo.setCompanyTel(normalCompanyTel);
		companyVo.setCompanyUserEmail(normalCompanyEmail);


		//신규등록
		if(companyVo.getParentId() == 0) {
			//현재 존재 하는 회사의 그룹 최대 값. 없으면 0
			int maxGorupOrder = companyDao.selectMaxGroupOrder();
			//그룹 등록
			companyVo.setGroupOrder(maxGorupOrder + 1);
			companyVo.setCompanyDept(0);
			companyVo.setCompanyOrder(0);
		//그룹에 추가
		}else {
			CompanyVo after =  companyDao.selectCompany(new CompanyVo().setLang(locale.toString()).setCompanyId(companyVo.getParentId()));
			//무보의 자식 개수 그룹 최대 값 자식이 없으면 0
			int maxCompanyOrder = companyDao.selectMaxCompanyOrder(after);
			companyVo.setCompanyOrder(maxCompanyOrder + 1);
			companyVo.setGroupOrder(after.getGroupOrder());
			companyVo.setCompanyDept(after.getCompanyDept() + 1);
		}

		//추가
		int result = companyDao.insertCompany(companyVo);
		//변경 내역 없음
		if(result == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.add.fail", null, locale));
			return resultMap;
		}

		//등록 성공
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("msg", messageSource.getMessage("common.add.success", null, locale));
		ArrayList<CompanyVo> companyList = companyDao.selectCompanyList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y"));

		//복호화
		ArrayList<CompanyVo> companyTreeList = this.makeCompanyTreeList(companyList);
        resultMap.put("companyList",decCompanyVo(companyList));
        resultMap.put("companyTreeList", companyTreeList);
		return resultMap;

	}

	/**
	 * @author 김태경
	 * @desc 가맹점 정보를 변경한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateCompany(HttpServletRequest req, CompanyVo companyVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//암호화
		encCompanyVo(companyVo);

		CompanyVo before = companyDao.selectCompany(companyVo.setLang(locale.toString()));

		//셀렉트 박스 이동은 무조건 해당 그룹에 마지막에 추가
		//루트 -> 루트
		ArrayList<CompanyVo> childCompanyVoList = companyDao.selectChildCompanyList(before);

		for(CompanyVo child : childCompanyVoList) {
			if(companyVo.getParentId() == child.getCompanyId()) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("company.move.wrong", null, locale));
				return resultMap;
			}
		}

		//그룹정보가 달라졌을때만 실행.
		if(companyVo.getParentId() != before.getParentId()) {

			if(before.getParentId() == 0) {
				//루트 > 루트
				if(companyVo.getParentId() == 0) {
					companyDao.updateUseYnCompanyList(childCompanyVoList);
				//루트 > 일반
				}else {
					//이동할 부모 노드
					CompanyVo after = companyDao.selectCompany(new CompanyVo().setLang(locale.toString()).setCompanyId(companyVo.getParentId()));
					//부모의 그룹 번호
					int groupOrder = after.getGroupOrder();
					//이동할 무보의 최대 순서 값
					int companyOrder = companyDao.selectMaxCompanyOrder(after);

					//최종 업데이트할 vo 객체 속성 값 셋팅
					companyVo.setGroupOrder(groupOrder);
					companyVo.setCompanyOrder(companyOrder + 1);
					companyVo.setCompanyDept(after.getCompanyDept() + 1);

					//자식 노드의 그룹 순서와 뎁스를 업데이트
					if(!childCompanyVoList.isEmpty()) {
						for(CompanyVo child : childCompanyVoList) {
							child.setGroupOrder(groupOrder);

							int deptDiff = after.getCompanyDept() + 1 +  child.getCompanyDept();//  child.getCompanyDept(); 첫번째는 루트이기때문에 0 임.

							child.setCompanyDept(deptDiff);
						}
					}
					//본인 노드를 포함 자식 노드의 그룹 오더와 dept 값을 업데이트 (사용 미사용은 값이 있을 경우만 업데이트)
					companyDao.updateChildCompanyList(childCompanyVoList);
					//이동한 그룹의 그룹순서보다 큰 그룹들의 번호를 -1 처리 한다.
					companyDao.decreaseGroupOrder(before);
					//마지막에 추가 되기때문에 그룹내 순서 증가로직 미사용
					//companyDao.increaseCompanyOrder(companyVo);
				}


			}else {

				//일반 > 루트
				if(companyVo.getParentId() == 0) {

					//투르의 맨마지막에 새로 추가 기존 루트 노드들에 새로운 루트 노드가 추가되므로 그룹오더 1증가 시켜서 셋팅
					int groupOrder = companyDao.selectMaxGroupOrder() + 1;

					//최종 업데이트할 vo 객체 속성 값 셋팅
					companyVo.setGroupOrder(groupOrder);
					companyVo.setCompanyOrder(0);
					companyVo.setCompanyDept(0);

					if(!childCompanyVoList.isEmpty()) {
						for(CompanyVo child : childCompanyVoList) {
							child.setGroupOrder(groupOrder);

							//자식 뎁스 - 이전 그룹 뎁스 값을 뺴주면 루트로 부터 뎁스 값이 나옴.
							int deptDiff = child.getCompanyDept() - before.getCompanyDept();

							//루트이기때문에 +0
							child.setCompanyDept(deptDiff);
						}
					}

					//본인 노드를 포함 자식 노드의 그룹 오더와 dept 값을 업데이트 (사용 미사용은 값이 있을 경우만 업데이트)
					companyDao.updateChildCompanyList(childCompanyVoList);
					//일반 그룹의 오더 시퀀스 업데이트 (이전에 가지고 있던 순서 값보다 큰값을을 1씩 차감)
					companyDao.decreaseCompanyOrder(before);

				//일반 > 일반
				}else {
					//이동할 부모 노드
					CompanyVo after = companyDao.selectCompany(new CompanyVo().setLang(locale.toString()).setCompanyId(companyVo.getParentId()));
					//부모의 그룹 번호
					int groupOrder = after.getGroupOrder();
					//이동할 무보의 최대 순서 값
					int companyOrder = companyDao.selectMaxCompanyOrder(after);

					//최종 업데이트할 vo 객체 속성 값 셋팅
					companyVo.setGroupOrder(groupOrder);
					companyVo.setCompanyOrder(companyOrder + 1);
					companyVo.setCompanyDept(after.getCompanyDept() + 1);

					//자식 노드의 그룹 순서와 뎁스를 업데이트
					if(!childCompanyVoList.isEmpty()) {
						for(CompanyVo child : childCompanyVoList) {
							child.setGroupOrder(groupOrder);

							int deptDiff = child.getCompanyDept() - before.getCompanyDept();

							child.setCompanyDept(deptDiff + after.getCompanyDept()  + 1);
						}
					}
					//본인 노드를 포함 자식 노드의 그룹 오더와 dept 값을 업데이트 (사용 미사용은 값이 있을 경우만 업데이트)
					companyDao.updateChildCompanyList(childCompanyVoList);
					//일반 그룹의 오더 시퀀스 업데이트 (이전에 가지고 있던 순서 값보다 큰값을을 1씩 차감)
					companyDao.decreaseCompanyOrder(before);
					//마지막에 추가 되기때문에 그룹내 순서 증가로직 미사용
					//companyDao.increaseCompanyOrder(companyVo);
				}
			}
		}

		int	result = companyDao.updateCompany(companyVo);
		//변경 내역 없음
		if(result == 0) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}

		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
		ArrayList<CompanyVo> companyList = companyDao.selectCompanyList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y"));
		ArrayList<CompanyVo> companyTreeList = this.makeCompanyTreeList(companyList);
		//복호화
        resultMap.put("companyList",decCompanyVo(companyList));
        resultMap.put("companyTreeList", companyTreeList);
		return resultMap;
	}

	/**
	 * @author 김태경
	 * @desc 사용중인 회사 리스트를 가져와서 트리 구조로 변환하여 리스트로 리턴한다.
	 */
	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> selectTreeCompanyList(HttpServletRequest req, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ArrayList<CompanyVo> companyList = companyDao.selectCompanyList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y"));


		ArrayList<CompanyVo> companyTreeList = this.makeCompanyTreeList(companyList);
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		//복호화
        resultMap.put("companyList",decCompanyVo(companyList));
        resultMap.put("companyTreeList", companyTreeList);
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	private ArrayList<CompanyVo> makeCompanyTreeList(ArrayList<CompanyVo> companyList) {

		Map<String, CompanyVo> mapTmp = new HashMap<>();

		//리스트를 아이디를 키로하는 맵으로 변환
        for (CompanyVo companyVo : companyList) {
        	companyVo.setText(companyVo.getCompanyName());
        	companyVo.setHasChildren(false);
        	companyVo.setChecked(false);
        	companyVo.setId(companyVo.getCompanyId());
        	companyVo.setImageCssClass("fas fa-building");

//        	if(companyVo.getUseYn().equals("N")) {
//        		companyVo.setImageCssClass("fas fa-times-circle");
//        	}

        	companyVo.setPrimaryKey(companyVo.getCompanyId());
        	companyVo.setChildren(new ArrayList<CompanyVo>());
        	mapTmp.put(String.valueOf(companyVo.getCompanyId()), companyVo);
        }
        //계층 구조 만들기
        for (CompanyVo current : companyList) {
            String parentId = String.valueOf(current.getParentId());
            //부모 노드가 있는 놈
            if (!parentId.equals("0")) {
            	CompanyVo parent = mapTmp.get(parentId);
            	//부모가 맵상에 존재
                if (parent != null) {
                	parent.setHasChildren(true);
                	parent.setImageCssClass("fas fa-sitemap");

//                	if(parent.getUseYn().equals("N")) {
//                		parent.setImageCssClass("fas fa-times-circle");
//                	}

                	//기존 자식들을 가져옴.
                	ArrayList<CompanyVo> children = parent.getChildren();
                	children.add(current);
                	parent.setChildren(children);
                    mapTmp.put(parentId, parent);
                    mapTmp.put(String.valueOf(current.getCompanyId()), current);
                }
            }
        }

        ArrayList<CompanyVo> companyTreeList = new ArrayList<CompanyVo>();

        for (CompanyVo companyVo : companyList) {
        	if (String.valueOf(companyVo.getParentId()).equals("0")) {
        		CompanyVo root = mapTmp.get(String.valueOf(companyVo.getCompanyId()));
        		companyTreeList.add(root);
        	}
        }

        return companyTreeList;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> selectCompanyTypeList(HttpServletRequest req, Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//resultMap.put("companyTypeList", codeDao.selectCompanyTypeList((CompanyTypeVo)new CompanyTypeVo().setLang(locale.toString()).setUseYn("Y")));
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> removeCompany(HttpServletRequest req, CompanyVo companyVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//현제 회사정보와 그 하위 회사 정보 리스트를 불러온다.
		ArrayList<CompanyVo> childCompanyVoList = companyDao.selectChildCompanyList(companyVo);

		//물리삭제 X 미사용 처리
		for(CompanyVo node : childCompanyVoList) {
			node.setUseYn("N");
		}

		int result = companyDao.updateUseYnCompanyList(childCompanyVoList);
		//추후 company_id 물고 있는데이터 변경 해야함.

		//변경 내역 없음
		if(result == 0) {
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.remove.fail", null, locale));
		}

		resultMap.put("msg", messageSource.getMessage("common.remove.success", null, locale));
		ArrayList<CompanyVo> companyList = companyDao.selectCompanyList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y"));
		ArrayList<CompanyVo> companyTreeList = this.makeCompanyTreeList(companyList);
		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		//복호화
        resultMap.put("companyList",decCompanyVo(companyList));
        resultMap.put("companyTreeList", companyTreeList);
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	@Transactional(
			propagation=Propagation.REQUIRED,
			rollbackFor=Throwable.class)
	public HashMap<String, Object> updateCompanyGroup(HttpServletRequest req, CompanyVo companyVo, Locale locale)
			throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		//암호화
		//encCompanyVo(companyVo);

		CompanyVo before = companyDao.selectCompany(companyVo.setLang(locale.toString()));

		ArrayList<CompanyVo> childCompanyVoList = companyDao.selectChildCompanyList(before);

		for(CompanyVo child : childCompanyVoList) {
			if(companyVo.getParentId() == child.getCompanyId()) {
				resultMap.put("result", Constant.XHR_REQUEST_FAIL);
				resultMap.put("msg", messageSource.getMessage("company.move.wrong", null, locale));
				return resultMap;
			}

		}

		if(before.getParentId() == 0) {
			//루트 > 루트
			//companyVo의 parentId 가 0이면 루트로 이동 이기때문에  companyOrder 값을 groupOrder 값으로 셋팅 해주고 companyOrder 값은 0부터 붙을수 있게 처리(자식노드)
			if(companyVo.getParentId() == 0) {
				companyVo.setGroupOrder(companyVo.getCompanyOrder());
				companyVo.setCompanyOrder(0);

				//1 순서 지켜야함
				companyDao.decreaseGroupOrder(before);
				//2 순서 지켜야함
				companyDao.increaseGroupOrder(companyVo);

				//자식 노드의 그룹 순서와 뎁스를 업데이트
				if(!childCompanyVoList.isEmpty()) {
					for(CompanyVo child : childCompanyVoList) {
						//위에서 셋팅 해준 그룹 시퀀스 값을 자식노드 들에게도 적용.
						child.setGroupOrder(companyVo.getGroupOrder());
						//이동전 뎁스 최상단 값
						int deptDiff = child.getCompanyDept() - before.getCompanyDept();

						child.setCompanyDept(deptDiff);
					}
				}
				//3 순서 지켜야함
				companyDao.updateChildCompanyList(childCompanyVoList);
			//루트 > 일반
			}else {
				//순서1
				companyDao.decreaseGroupOrder(before);
				//순서2
				companyDao.increaseCompanyOrder(companyVo);
				//이동할 부모 노드
				CompanyVo after = companyDao.selectCompany(new CompanyVo().setLang(locale.toString()).setCompanyId(companyVo.getParentId()));
				//부모의 그룹 순서 번호
				int groupOrder = after.getGroupOrder();
				//최종 업데이트할 vo 객체 속성 값 셋팅
				companyVo.setGroupOrder(groupOrder);
				companyVo.setCompanyDept(after.getCompanyDept() + 1);

				//자식 노드의 그룹 순서와 뎁스를 업데이트
				if(!childCompanyVoList.isEmpty()) {
					for(CompanyVo child : childCompanyVoList) {
						child.setGroupOrder(groupOrder);
						int deptDiff = after.getCompanyDept() + 1 +  child.getCompanyDept();//  child.getCompanyDept(); 첫번째는 루트이기때문에 0 임.
						child.setCompanyDept(deptDiff);
					}
				}
				//순서3
				//본인 노드를 포함 자식 노드의 그룹 오더와 dept 값을 업데이트
				companyDao.updateChildCompanyList(childCompanyVoList);
			}
		}else {

			//일반 > 루트
			if(companyVo.getParentId() == 0) {

				companyVo.setGroupOrder(companyVo.getCompanyOrder());
				companyVo.setCompanyOrder(0);

				//순서1
				companyDao.increaseGroupOrder(companyVo);
				//순서2
				companyDao.decreaseCompanyOrder(before);
				companyVo.setCompanyDept(0);

				//자식 노드의 그룹 순서와 뎁스를 업데이트
				if(!childCompanyVoList.isEmpty()) {
					for(CompanyVo child : childCompanyVoList) {
						child.setGroupOrder(companyVo.getGroupOrder());
						int deptDiff = child.getCompanyDept() - before.getCompanyDept();
						child.setCompanyDept(deptDiff);
					}
				}
				//순서3
				//본인 노드를 포함 자식 노드의 그룹 오더와 dept 값을 업데이트
				companyDao.updateChildCompanyList(childCompanyVoList);

			//일반 > 일반
			}else {
				//이동할 부모 노드
				CompanyVo after = companyDao.selectCompany(new CompanyVo().setLang(locale.toString()).setCompanyId(companyVo.getParentId()));
				//부모의 그룹 번호
				int groupOrder = after.getGroupOrder();

				//최종 업데이트할 vo 객체 속성 값 셋팅
				companyVo.setGroupOrder(groupOrder);
				companyVo.setCompanyDept(after.getCompanyDept() + 1);
				//순서1
				companyDao.decreaseCompanyOrder(before);
				//순서2
				companyDao.increaseCompanyOrder(companyVo);

				//자식 노드의 그룹 순서와 뎁스를 업데이트
				if(!childCompanyVoList.isEmpty()) {
					for(CompanyVo child : childCompanyVoList) {
						child.setGroupOrder(groupOrder);

						int deptDiff = child.getCompanyDept() - before.getCompanyDept();

						child.setCompanyDept(deptDiff + after.getCompanyDept()  + 1);
					}
				}
				//순서3
				//본인 노드를 포함 자식 노드의 그룹 오더와 dept 값을 업데이트
				companyDao.updateChildCompanyList(childCompanyVoList);
			}
		}

		int result = companyDao.updateCompanyParent(companyVo);

		//변경 내역 없음
		if(result == 0) {
			TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
			resultMap.put("result", Constant.XHR_REQUEST_FAIL);
			resultMap.put("msg", messageSource.getMessage("common.update.fail", null, locale));
			return resultMap;
		}

		resultMap.put("result", Constant.XHR_REQUEST_SUCCESS);
		resultMap.put("msg", messageSource.getMessage("common.update.success", null, locale));
		ArrayList<CompanyVo> companyList = companyDao.selectCompanyList((CompanyVo)new CompanyVo().setLang(locale.toString()).setUseYn("Y"));
		//복호화
		ArrayList<CompanyVo> companyTreeList = this.makeCompanyTreeList(companyList);

        resultMap.put("companyList",decCompanyVo(companyList));
        resultMap.put("companyTreeList", companyTreeList);
		return resultMap;
	}

	@CheckUser(checkUser = {Constant.ACCOUNT_TYPE_SYSUSER})
	@Override
	public HashMap<String, Object> selectCompanyList(HttpServletRequest req, Locale locale) throws Exception {
		// TODO Auto-generated method stub
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		ArrayList<CompanyVo> companyList = companyDao.selectCompanyList(new CompanyVo().setLang(locale.toString()).setUseYn("Y"));
		//복호화
		resultMap.put("companyList", decCompanyVo(companyList));
		return resultMap;
	}

	//회사 ID LIST를 가져오는 공통 로직
	@Override
	public HashMap<String, Object> getCompanyIdList(Locale locale) throws Exception {
		HashMap<String,Object> resultMap = new HashMap<String,Object>();
		resultMap.put("companyIdList", companyDao.selectCompanyIdList((CompanyVo)new CompanyVo().setUseYn("Y")));
		return resultMap;
	}

	public CompanyVo encCompanyVo(CompanyVo companyVo) throws Exception{
		//암호화
		String normalAddress = "";
		String normalAddressDetail = "";
		String normalUserPhone = "";
		String normalBizNo = "";
		String normalCompanyFax = "";
		String normalCompanyTel = "";
		String normalCompanyEmail = companyVo.getCompanyUserEmail();

		String frontEmail = "";
		String backEmail = "";
		String[] arr = new String[2];
		if(!StringUtils.isEmpty(normalCompanyEmail)) {
			arr = normalCompanyEmail.split("@");
		}
		frontEmail = arr[0];
		backEmail = arr[1];
		normalCompanyEmail = frontEmail + "@" + backEmail;

		AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();

		normalAddress = aes256SecureUtil.aesEncode(companyVo.getCompanyAddress());
		normalAddressDetail = aes256SecureUtil.aesEncode(companyVo.getCompanyAddressDetail());
		normalUserPhone = aes256SecureUtil.aesEncode(companyVo.getCompanyUserPhone());
		normalBizNo = aes256SecureUtil.aesEncode(companyVo.getCompanyBizNo());
		normalCompanyFax = aes256SecureUtil.aesEncode(companyVo.getCompanyFax());
		normalCompanyTel = aes256SecureUtil.aesEncode(companyVo.getCompanyTel());
		normalCompanyEmail = aes256SecureUtil.aesEncode(normalCompanyEmail);

		companyVo.setCompanyAddress(normalAddress);
		companyVo.setCompanyAddressDetail(normalAddressDetail);
		companyVo.setCompanyUserPhone(normalUserPhone);
		companyVo.setCompanyBizNo(normalBizNo);
		companyVo.setCompanyFax(normalCompanyFax);
		companyVo.setCompanyTel(normalCompanyTel);
		companyVo.setCompanyUserEmail(normalCompanyEmail);

		return companyVo;
	}

	public ArrayList<CompanyVo> decCompanyVo(ArrayList<CompanyVo> companyList) throws Exception{
		AES256SecureUtil aes256SecureUtil = new AES256SecureUtil();
		for (int i = 0; i < companyList.size(); i++) {
			companyList.get(i).setCompanyAddress(aes256SecureUtil.aesDecode((companyList.get(i).getCompanyAddress())));
			companyList.get(i).setCompanyAddressDetail(aes256SecureUtil.aesDecode((companyList.get(i).getCompanyAddressDetail())));
			companyList.get(i).setCompanyUserPhone(aes256SecureUtil.aesDecode((companyList.get(i).getCompanyUserPhone())));
			companyList.get(i).setCompanyBizNo(aes256SecureUtil.aesDecode((companyList.get(i).getCompanyBizNo())));
			companyList.get(i).setCompanyFax(aes256SecureUtil.aesDecode((companyList.get(i).getCompanyFax())));
			companyList.get(i).setCompanyTel(aes256SecureUtil.aesDecode((companyList.get(i).getCompanyTel())));
			companyList.get(i).setCompanyUserEmail(aes256SecureUtil.aesDecode((companyList.get(i).getCompanyUserEmail())));
		}
		return companyList;
	}
}
