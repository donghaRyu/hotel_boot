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
<link href="${resource_path }/css/solution/layout.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >

<script src="${resource_path }/js/solution/layout.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="layout.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/layouts"><spring:message code="layout.nav2"/></a></li>
					</ol>
					<spring:message code="layout.title"/>
				</div>
				<!-- DataTables Example -->
				<form name="frm" action="/layouts" method="get">
					<input type="hidden" name="currPage" value="${data.currPage }">
					<input type="hidden" name="pageRow" value="${data.pageRow }">
					<input type="hidden" name="searchText" value="${data.searchText }">
					<%-- <input type="hidden" name="companyTypeId" value="${data.companyTypeId }"> --%>
					<input type="hidden" name="useYn" value="${data.useYn }">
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
											<%-- <label for="companyTypeIdForm" class="col-sm-1 control-label search-form-cell">가맹점 타입:</label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="searchTextForm" id="companyTypeIdForm">
													<option	value="0">전체</option>
													<c:if test="${not empty data.companyTypeList }">
														<c:forEach var="companyType" items="${data.companyTypeList }">
															<option ${companyType.companyTypeId eq data.companyTypeId ? 'selected' : '' } value="${companyType.companyTypeId }">${companyType.companyTypeName }</option>
														</c:forEach>
													</c:if>
												</select>
											</div> --%>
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
											<label for="searchTextForm" class="col-sm-1 control-label search-form-cell"><spring:message code="common.btn.search"/>:</label>
											<div class="col-sm-3 search-form-cell">
												<input type="text" id="searchTextForm" name="searchTextForm" class="form-control searchTextForm" placeholder="<spring:message code="layout.ph.name"/>" value="${data.searchText }">
											</div>
										</div>
										<!--// 공통 -->
										<!-- 검색 버튼 영역 -->
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setLayoutSearchForm(); return false;"><spring:message code="common.btn.search"/><img src="/resources/images/icon/icon_search_white.png"/></button>
											</div>
										</div>
										<!--// 검색 버튼 영역 -->
									</div>
								</div>
								<!--// 검색폼 끝 -->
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
												<th><spring:message code="layout.name.default"/></th>
												<th><spring:message code="layout.name.ko"/></th>
												<th><spring:message code="layout.name.us"/></th>
												<th><spring:message code="layout.name.cn"/></th>
												<th><spring:message code="layout.name.jp"/></th>
												<th><spring:message code="layout.type.code"/></th>
												<th><spring:message code="layout.page.type"/></th>
												<th><spring:message code="common.registerDate"/></th>
												<th><spring:message code="common.updateDate"/></th>
												<th><spring:message code="common.useYn"/></th>
												<th></th>
											</tr>
										</thead>


										<tbody>
											<c:choose>
												<c:when test="${not empty data.layoutList }">
													<c:forEach var="layout" items="${data.layoutList }">
														<tr>
															<td>${layout.layoutTemplateNameDefault }</td>
															<td>${layout.layoutTemplateNameKo }</td>
															<td>${layout.layoutTemplateNameUs }</td>
															<td>${layout.layoutTemplateNameCn }</td>
															<td>${layout.layoutTemplateNameJp }</td>
															<td>${layout.layoutTemplateCode }</td>
															<%-- <td>${layout.companyTypeName }</td> --%>
															<c:choose>
																<c:when test="${layout.layoutTemplatePageType eq 'default'}">
																	<td><spring:message code="layout.page.default"/></td>
																</c:when>
																<c:otherwise>
																	<td><spring:message code="layout.page.slide"/></td>
																</c:otherwise>
															</c:choose>
															<td><fmt:formatDate value="${layout.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
															<td><fmt:formatDate value="${layout.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
															<td>${layout.useYn }</td>
															<td><button type="button" class="btn btn-primary" onclick="javascript:moveToPageWithReturnUrl('/layout/${layout.layoutTemplateId}'); return false;"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button></td>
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
						<button class="btn btn-primary btn-add" onclick="javascript:moveToPageWithReturnUrl('/layout'); return false;"><spring:message code="common.btn.add"/></button>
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