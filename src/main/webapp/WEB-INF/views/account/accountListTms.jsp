<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/account/accountListTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/account/accountListTms.js?${resource_version}"></script>
</head>
<!-- 123 -->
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
						<li class="breadcrumb-item"><spring:message code="accountlist.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/accounts"><spring:message code="accountList.nav2"/></a></li>
					</ol>
					<spring:message code="accountList.title"/>
				</div>
				<!-- DataTables Example -->
				<form name="frm" action="/accounts" method="get">
					<!-- 페이징 -->
					<input type="hidden" name="currPage" value="${data.currPage }">
					<input type="hidden" name="pageRow" value="${data.pageRow }">
					<!-- 검색 폼 -->
					<input type="hidden" name="accountTypeId" value="${data.accountTypeId }">
					<input type="hidden" name="startDate" value="${data.startDate }">
					<input type="hidden" name="endDate" value="${data.endDate }">
					<input type="hidden" name="useYn" value="${data.useYn }">
					<input type="hidden" name="searchText" value="${data.searchText }">
					<input type="hidden" name="companyId" value="${data.companyId }">
				</form>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<div class="table-responsive">
							<div id="dataTable_wrapper" class="dataTables_wrapper dt-bootstrap4">
								<!--  검색 폼 -->
								<div class="row search-form-wrap">
									<div class="col-sm-12 col-md-12 search-form">
										<!-- 공통 -->
										<div class="form-inline form-group search-form-row">
											<label for="startDate" class="col-sm-1 control-label search-form-cell"><spring:message code="common.registerDate"/></label>
											<div class="col-sm-4 search-form-cell">
												<div class="form-inline">
													<input id="startDateForm" name="startDateForm" class="form-control datepicker" value="${data.startDate }"/>
													&nbsp;~&nbsp;
													<input id="endDateForm" name="endDateForm" class="form-control datepicker" value="${data.endDate }">
												</div>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="common.useYn"/></label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="useYnForm" id="useYnForm">
													<option	value=""><spring:message code="common.all"/></option>
													<option ${data.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
													<option ${data.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
												</select>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="searchTextForm" class="col-sm-1 control-label search-form-cell"><spring:message code="common.search"/></label>
											<div class="col-sm-3 search-form-cell">
												<input type="text" id="searchTextForm" name="searchTextForm" class="form-control searchTextForm" placeholder="<spring:message code="accountList.search.account"/>" value="${data.searchText }">
											</div>
										</div>
										<!--// 공통 -->
										<!-- 페이지별 셋팅 -->
										<div class="form-inline form-group search-form-row">
											<label for="accountTypeIdForm" class="col-sm-1 control-label search-form-cell"><spring:message code="accountList.group"/></label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="accountTypeIdForm" id="accountTypeIdForm" onchange="javascript:showHideCompanyAccountType();">
													<option	value="0"><spring:message code="common.all"/></option>
													<c:forEach var="accountTypeIdList" items="${data.accountTypeList }">
														<option value="${accountTypeIdList.accountTypeId }" ${data.accountTypeId eq accountTypeIdList.accountTypeId  ? 'selected' : ''} >${accountTypeIdList.accountTypeName }</option>
													</c:forEach>
												</select>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="companyIdForm" class="col-sm-1 control-label search-form-cell company-account-type" ${data.accountTypeId eq 2 ? 'style="display: flex;"':'style="display: none;"' }><spring:message code="accountList.accountCompany"/></label>
											<div class="col-sm-2 search-form-cell company-account-type"  ${data.accountTypeId eq 2 ? 'style="display: inline-block;"':'style="display: none;"' }>
												<select class="form-control full-width" name="companyIdForm" id="companyIdForm">
													<option	value="0"><spring:message code="common.all"/></option>
													<c:forEach var="companyIdList" items="${data.companyIdList }">
														<option value="${companyIdList.companyId }" ${data.companyId eq companyIdList.companyId  ? 'selected' : ''} >${companyIdList.companyName }</option>
													</c:forEach>
												</select>
											</div>
										</div>
										<!--// 페이지별 셋팅 -->
										<!-- 검색 버튼 영역 -->
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setAccountSearchForm();"><spring:message code="common.btn.search"/><img src="/resources/images/icon/icon_search_white.png"/></button>
											</div>
										</div>
										<!--// 검색 버튼 영역 -->
									</div>
								</div>
								<!--//  검색 폼  끝-->
								<div class="page-row-div row">
									<div class="page-row-child custom-table-info">
										<div class="dataTables_info" id="dataTable_info" role="status" aria-live="polite"><b><fmt:formatNumber value="${data.total}" pattern="#,###" /></b> <spring:message code="common.rowResult"/></div>
									</div>
									<div class="page-search">
										<div class="dataTables_length" id="dataTable_length">
											<label>
												<select id="select_pageRow" aria-controls="dataTable" class="form-control common-search-page-select">
													<option ${data.pageRow eq '10' ? 'selected':'' } value="10">10</option>
													<option ${data.pageRow eq '25' ? 'selected':'' } value="25">25</option>
													<option ${data.pageRow eq '50' ? 'selected':'' } value="50">50</option>
													<option ${data.pageRow eq '100' ? 'selected':'' } value="100">100</option>
												</select> <spring:message code="common.rowCount"/>
											</label>
										</div>
									</div>
								</div>
								<div class="table-responsive">
									<table class="table table-hover custom-table">
										<thead>
											<tr>
												<th><spring:message code="common.rownum"/></th>
												<th><spring:message code="accountList.account"/></th>
												<th><spring:message code="accountList.accountName"/></th>
												<th><spring:message code="accountList.accountTel"/></th>
												<th><spring:message code="accountList.accountLevel"/></th>
												<th><spring:message code="accountList.accountCompany"/></th>
												<th><spring:message code="accountList.accountLoginIp"/></th>
												<th><spring:message code="accountList.accountDeviceType"/></th>
												<th><spring:message code="accountList.loginStatus"/></th>
												<th><spring:message code="accountList.serverIp"/></th>
												<th><spring:message code="common.registerDate"/></th>
												<th><spring:message code="common.useYn"/></th>
												<th></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${not empty data.accountList }">
													<c:forEach var="account" items="${data.accountList }">
														<tr id="${account.accountId }">
															<td>${account.rownum}</td>
															<td>${account.account}</td>
															<td>${account.accountName}</td>
															<td>${account.accountTel}</td>
															<td>${account.accountTypeName }</td>
															<td>${account.companyName }</td>
															<td>${account.loginIp}</td>
															<td>
																<c:choose>
																	<c:when test="${account.loginDeviceType eq 0 }"><spring:message code="accountList.pc"/></c:when>
																	<c:when test="${account.loginDeviceType eq 1 }"><spring:message code="accountList.mo"/></c:when>
																	<c:when test="${account.loginDeviceType eq 2 }"><spring:message code="accountList.ta"/></c:when>
																	<c:when test="${account.loginDeviceType eq 3 }"><spring:message code="accountList.etc"/></c:when>
																	<c:otherwise><spring:message code="common.select.none"/></c:otherwise>
																</c:choose>
															</td>
															<td>
																<c:choose>
																	<c:when test="${account.loginStatus eq 'Y'}">LOG ON</c:when>
																	<c:otherwise>LOG OFF</c:otherwise>
																</c:choose>
															</td>
															<td>${account.serverIp}</td>
															<td class="table-date"><fmt:formatDate value="${account.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
															<td>${account.useYn}</td>
															<td><button type="button" class="btn btn-primary" onclick="javascript:moveToPageWithReturnUrl('/account/${account.accountId}');"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button></td>
														</tr>
													</c:forEach>
												</c:when>
												<c:otherwise>
													<tr>
														<td colspan="13">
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
								<button type="button" class="btn btn-primary btn-add" onclick="moveToPageWithReturnUrl('/account');"><spring:message code="common.btn.add"/></button>
							</div>
						</div>
					</div>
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
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
</html>