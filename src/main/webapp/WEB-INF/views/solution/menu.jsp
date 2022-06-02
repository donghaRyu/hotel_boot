<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="menu.select.company.type" var="menuSelectCompanyType"/>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<spring:message code="common.error" var="commonError"/>
<spring:message code="menu.link.validation" var="menuLinkValidation"/>
<spring:message code="menu.select.main" var="menuSelectMain"/>
<spring:message code="menu.select.mainsub" var="menuSelectMainsub"/>
<spring:message code="menu.select.submenuMain" var="menuSelectsubmenuMain"/>
<spring:message code="menu.auth.selectmandatory" var="menuAuthSelectmandatory"/>
<spring:message code="menu.location.select" var="menuLocationSelect"/>
<spring:message code="menu.add.menu" var="menuAddMenu"/>
<spring:message code="menu.location.select.necessary" var="menuLocationSelectNecessary"/>
<spring:message code="menu.location.apply" var="menuLocationApply"/>
<spring:message code="menu.link.insert.necessary" var="menuLinkInsertNecessary"/>
<spring:message code="menu.normal.insert.necessary" var="menuNormalInsertNecessary"/>
<spring:message code="menu.korean.insert.necessary" var="menuKoreanInsertNecessary"/>
<spring:message code="menu.english.insert.necessary" var="menuEnglishInsertNecessary"/>
<spring:message code="menu.chinese.insert.necessary" var="menuChineseInsertNecessary"/>
<spring:message code="menu.japanese.insert.necessary" var="menuJapaneseInsertNecessary"/>
<spring:message code="menu.type.select" var="menuTypeSelect"/>
<spring:message code="menu.type.main" var="menuTypeMain"/>
<spring:message code="menu.type.sub" var="menuTypeSub"/>
<spring:message code="menu.auth.select" var="menuAuthSelect"/>
<spring:message code="menu.main.select" var="menuMainSelect"/>
<spring:message code="menu.link" var="menuLink"/>
<spring:message code="menu.lang.default" var="menuLangDefault"/>
<spring:message code="menu.lang.ko" var="menuLangKo"/>
<spring:message code="menu.lang.us"	var="menuLangUs"/>
<spring:message code="menu.lang.cn"	var="menuLangCn"/>
<spring:message code="menu.lang.jp"	var="menuLangJp"/>
<spring:message code="menu.location.select" var="menuLocationSelect"/>
<spring:message code="themeModify.btn.menu.title" var="themeModifyBtnMenuTitle"/>
<spring:message code="menu.select.company" var="menuSelectCompany"/>
<spring:message code="menu.add.linkbar" var="menuAddLinkbar"/>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["menuSelectCompanyType"]  = '${menuSelectCompanyType}';
_MULTILANG["commonRequirLogin"]  = '${commonRequirLogin}';
_MULTILANG["commonError"]  = '${commonError}';
_MULTILANG["menuLinkValidation"]  = '${menuLinkValidation}';
_MULTILANG["menuSelectMain"]  = '${menuSelectMain}';
_MULTILANG["menuSelectMainsub"]  = '${menuSelectMainsub}';
_MULTILANG["menuSelectsubmenuMain"]  = '${menuSelectsubmenuMain}';
_MULTILANG["menuAuthSelectmandatory"]  = '${menuAuthSelectmandatory}';
_MULTILANG["menuLocationSelect"]  = '${menuLocationSelect}';
_MULTILANG["menuAddMenu"]  = '${menuAddMenu}';
_MULTILANG["menuLocationSelectNeccessary"]  = '${menuLocationSelectNeccessary}';
_MULTILANG["menuLocationApply"]  = '${menuLocationApply}';
_MULTILANG["menuLinkInsertNeccessary"]  = '${menuLinkInsertNeccessary}';
_MULTILANG["menuNormalInsertNecessary"]  = '${menuNormalInsertNecessary}';
_MULTILANG["menuKoreanInsertNecessary"]  = '${menuKoreanInsertNecessary}';
_MULTILANG["menuEnglishInsertNecessary"]  = '${menuEnglishInsertNecessary}';
_MULTILANG["menuChineseInsertNecessary"]  = '${menuChineseInsertNecessary}';
_MULTILANG["menuJapaneseInsertNecessary"]  = '${menuJapaneseInsertNecessary}';
_MULTILANG["menuTypeSelect"]  = '${menuTypeSelect}';
_MULTILANG["menuTypeMain"]  = '${menuTypeMain}';
_MULTILANG["menuTypeSub"]  = '${menuTypeSub}';
_MULTILANG["menuAuthSelect"]  = '${menuAuthSelect}';
_MULTILANG["menuMainSelect"]  = '${menuMainSelect}';
_MULTILANG["menuLangDefault"]  = '${menuLangDefault}';
_MULTILANG["menuLink"]  = '${menuLink}';
_MULTILANG["menuLangKo"]  = '${menuLangKo}';
_MULTILANG["menuLangUs"]  = '${menuLangUs}';
_MULTILANG["menuLangCn"]  = '${menuLangCn}';
_MULTILANG["menuLangJp"]  = '${menuLangJp}';
_MULTILANG["menuLocationSelect"]  = '${menuLocationSelect}';
_MULTILANG["menuLocationSelectNecessary"]  = '${menuLocationSelectNecessary}';
_MULTILANG["menuLinkInsertNecessary"]  = '${menuLinkInsertNecessary}';
_MULTILANG["themeModifyBtnMenuTitle"]  = '${themeModifyBtnMenuTitle}';
_MULTILANG["menuSelectCompany"]  = '${menuSelectCompany}';
_MULTILANG["menuAddLinkbar"]  = '${menuAddLinkbar}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/lib/bootstrap4-toggle/css/bootstrap4-toggle.min.css" rel="stylesheet">
<link href="${resource_path }/css/solution/menu.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/lib/bootstrap4-toggle/js/bootstrap4-toggle.min.js"></script>
<script src="${resource_path }/js/solution/menu.js?${resource_version}"></script>
</head>
<body id="page-top">
	<!-- 헤더 공통 -->
	<%@include file="/WEB-INF/views/common/header.jsp"%>
	<div id="wrapper">
		<!-- 사이드바 공통 -->
		<%@include file="/WEB-INF/views/common/sidebar.jsp"%>
		<!--// 사이드바 공통 -->
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="menu.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/menus"><spring:message code="menu.nav2"/></a></li>
					</ol>
					<spring:message code="menu.title"/>
				</div>
				<!-- DataTables Example -->
				<form name="frm" action="/menus" method="get">
					<input type="hidden" name="currPage" value="${data.currPage }">
					<input type="hidden" name="pageRow" value="${data.pageRow }">
					<input type="hidden" name="startDate" value="${data.startDate }">
					<input type="hidden" name="endDate" value="${data.endDate }">
					<input type="hidden" name="useYn" value="${data.useYn }">
					<input type="hidden" name="searchText" value="${data.searchText }">
				</form>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<div class="table-responsive">
							<div id="dataTable_wrapper" class="dataTables_wrapper dt-bootstrap4">
								<!-- 검색폼 -->
								<div class="row search-form-wrap">
									<div class="col-sm-12 col-md-12 search-form">
										<!-- 공통 -->
										<div class="form-inline form-group search-form-row">
											<label for="startDate" class="col-sm-1 control-label search-form-cell"><spring:message code="common.registerDate"/>:</label>
											<div class="col-sm-4  search-form-cell">
												<div class="form-inline">
													<input id="startDateForm" name="startDateForm" class="form-control datepicker" value="${data.startDate }"/>
													&nbsp;~&nbsp;
													<input id="endDateForm" name="endDateForm" class="form-control datepicker" value="${data.endDate }">
												</div>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="common.useYn"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="useYnForm" id="useYnForm">
													<option	value=""><spring:message code="common.all"/></option>
													<option ${data.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
													<option ${data.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
												</select>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="searchTextForm" class="col-sm-1 control-label search-form-cell"><spring:message code="common.notUse"/>:</label>
											<div class="col-sm-3 search-form-cell">
												<input type="text" id="searchTextForm" name="searchTextForm" class="form-control searchTextForm" placeholder="메뉴명 검색" value="${data.searchText }">
											</div>
										</div>
										<!--// 공통 -->
										<!-- 검색 버튼 영역 -->
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setMenuSearchForm(); return false;"><spring:message code="common.btn.search"/></button>
											</div>
										</div>
										<!--// 검색 버튼 영역 -->
									</div>
								</div>
								<!--// 검색폼 끝 -->

								<div class="row">
									<div class="col-sm-12 col-md-12 custom-table-info">
										<div class="dataTables_info" id="dataTable_info" role="status" aria-live="polite"><b><fmt:formatNumber value="${data.total}" pattern="#,###" /></b> <spring:message code="common.rowResult"/></div>
									</div>
									<div class="col-sm-12 col-md-6">
										<div class="dataTables_length" id="dataTable_length">
											<label>
												<select id="select_pageRow" aria-controls="dataTable" class="form-control">
													<option ${data.pageRow eq '10' ? 'selected':'' } value="10">10</option>
													<option ${data.pageRow eq '25' ? 'selected':'' } value="25">25</option>
													<option ${data.pageRow eq '50' ? 'selected':'' } value="50">50</option>
													<option ${data.pageRow eq '100' ? 'selected':'' } value="100">100</option>
												</select> <spring:message code="common.rowCount"/>
											</label>
										</div>
									</div>
									<div class="table-responsive">
										<table class="table table-hover custom-table custom-menu-table">
											<thead>
												<tr>
													<th><spring:message code="menu.type"/></th>
													<th><spring:message code="menu.link"/></th>
													<th><spring:message code="menu.lang.default"/></th>
													<th><spring:message code="menu.lang.ko"/></th>
													<th><spring:message code="menu.lang.us"/></th>
													<th><spring:message code="menu.lang.cn"/></th>
													<th><spring:message code="menu.lang.jp"/></th>
													<th><spring:message code="menu.permission"/></th>
													<th><spring:message code="common.registerDate"/></th>
													<%-- <th>${page_menu_modDate}</th> --%>
													<th><spring:message code="common.useYn"/></th>
													<th></th>
												</tr>
											</thead>
											<tbody>
												<c:choose>
													<c:when test="${not empty data.menuList }">
														<c:forEach var="menu" items="${data.menuList }">
															<tr id="${menu.menuId }">
																<td class="menu-dept-td" >
																	<c:choose>
																		<c:when test="${menu.parentId eq 0}">
																			<spring:message code="menu.type.main"/>
																		</c:when>
																		<c:otherwise>
																			<spring:message code="menu.type.sub"/>
																		</c:otherwise>
																	</c:choose>
																</td>
																<td class="menu-link-td">
																	<c:choose>
																		<c:when test="${menu.parentId ne 0 }">
																			${menu.menuLink}
																		</c:when>
																		<c:otherwise>
																			ROOT
																		</c:otherwise>
																	</c:choose>
																</td>
																<td class="menu-name-td">${menu.nameDefault}</td>
																<td class="menu-name-td">${menu.nameKo}</td>
																<td class="menu-name-td">${menu.nameUs}</td>
																<td class="menu-name-td">${menu.nameCn}</td>
																<td class="menu-name-td">${menu.nameJp}</td>
																<td class="menu-account-type-td">
																	<!-- accountTypeList 1 : 통합 관리자 ,2 : 가맹점 관리자 -->
																	<c:forEach var="accountType" items="${data.accountTypeList}">
																		<div class="custom-control custom-checkbox menu-account-radio-wrap" >
																			<c:if test="${fn:contains(menu.accountTypeIdList, accountType.accountTypeId)}">
																				${accountType.accountTypeName }
																			</c:if>
																		</div>
																	</c:forEach>
																</td>
																<td class="table-date"><fmt:formatDate value="${menu.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
																<%-- <td class="table-date"><fmt:formatDate value="${menu.updateDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td> --%>
																<td class="menu-account-useyn-td">
																	${menu.useYn eq 'Y' ? 'Y':'N' }
																</td>
																<td class="menu-update-button-td">
																	<button type="button" class="btn btn-primary" onclick="javascript:moveToPageWithReturnUrl('/menu/${menu.menuId}');"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
																	<button type="button" class="btn btn-warning" onclick="javascript:removeMenuConfirm(${menu.menuId }); return false;"><spring:message code="common.btn.delete"/><img class="image_icon" src="/resources/images/icon/icon_delete_black.png"/></button>
																</td>
															</tr>
														</c:forEach>
													</c:when>
													<c:otherwise>
														<tr>
															<td class="noData" colspan="11">
																<img src="${resource_path }/images/icon/nodata.png">
															</td>
														</tr>
													</c:otherwise>
												</c:choose>
											</tbody>
										</table>
										<table class="table">
											<tbody>
												<tr>${data.pagination}</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
						<button type="button" class="btn btn-primary btn-add"  onclick="javascript:moveToPageWithReturnUrl('/menu'); return false;"><spring:message code="common.btn.add"/></button>
					</div>

					<div class="card-footer small text-muted"><spring:message code="menu.cm"/></div>
				</div>
			</div>
			<!-- 푸터 공통-->
			<%@include file="/WEB-INF/views/common/footer.jsp"%>
			<!--// 푸터 공통-->
		</div>
		<!--// 컨텐츠 -->
	</div>
	<!-- /#wrapper -->
	<%@include file="/WEB-INF/views/common/logoutModal.jsp"%>
</body>
</html>