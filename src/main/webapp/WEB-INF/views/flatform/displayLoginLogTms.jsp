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
<link href="${resource_path }/css/flatform/displayLoginLogTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/flatform/displayLoginLogTms.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="displayLoginLog.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/display/displayLogs"><spring:message code="displayLoginLog.nav2"/></a></li>
					</ol>
					<spring:message code="displayLoginLog.title"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<form name="frm" action="/display/displayLogs" method="get">
							<input type="hidden" name="currPage" value="${data.currPage }">
							<input type="hidden" name="pageRow" value="${data.pageRow }">
							<input type="hidden" name="startDate" value="${data.startDate }">
							<input type="hidden" name="endDate" value="${data.endDate }">
							<input type="hidden" name="companyId" value="${data.companyId }">
						</form>
						<div class="table-responsive">
							<div id="dataTable_wrapper" class="dataTables_wrapper dt-bootstrap4">

								<!-- 검색폼 -->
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
											<label for="companyIdForm" class="col-sm-1 control-label search-form-cell"><spring:message code="displayLoginLog.company"/></label>
											<select class="form-control full-width" name="companyIdForm" id="companyIdForm">
												<option	value="0"><spring:message code="common.all"/></option>
												<c:forEach var="companyIdList" items="${data.companyIdList }">
													<option value="${companyIdList.companyId }" ${data.companyId eq companyIdList.companyId  ? 'selected' : ''} >${companyIdList.companyName }</option>
												</c:forEach>
											</select>
										</div>
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setDisplayLoginLogSearchForm();"><spring:message code="common.btn.search"/><img src="/resources/images/icon/icon_search_white.png"/></button>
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
												<th><spring:message code="common.rownum"/></th>
												<th><spring:message code="displayLoginLog.company"/></th>
												<th><spring:message code="displayLoginLog.roomName"/></th>
												<th><spring:message code="displayLoginLog.model"/></th>
												<th><spring:message code="displayLoginLog.displayTypeName"/></th>
												<th><spring:message code="displayLoginLog.actionType"/></th>
												<th><spring:message code="displayLoginLog.loginIp"/></th>
												<th><spring:message code="displayLoginLog.serverIp"/></th>
												<th><spring:message code="displayLoginLog.accessToken"/></th>
												<th><spring:message code="common.registerDate"/></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${not empty data.displayLogList }">
													<c:forEach var="displayLogVo" items="${data.displayLogList }" varStatus="status">
														<tr>
															<td>${displayLogVo.rownum }</td>
															<td>${displayLogVo.companyName }</td>
															<td>${displayLogVo.roomName }</td>
															<td>${displayLogVo.model }</td>
															<td>${displayLogVo.displayTypeName}</td>
															<td>
																<c:choose>
																	<c:when test="${displayLogVo.loginActionType eq 0}">
																		<spring:message code="displayLoginLog.login"/><img title="<spring:message code="displayLoginLog.login"/>" src="/resources/images/icon/icon_login.png"/>
																	</c:when>
																	<c:when test="${displayLogVo.loginActionType eq 1}">
																		<spring:message code="displayLoginLog.logout"/><img title="<spring:message code="displayLoginLog.logout"/>" src="/resources/images/icon/icon_logout.png"/>
																	</c:when>
																	<c:when test="${displayLogVo.loginActionType eq 2}">
																		<spring:message code="displayLoginLog.sessionOut"/><img title="<spring:message code="displayLoginLog.sessionOut"/>" src="/resources/images/icon/icon_timeout.png"/>
																	</c:when>
																	<c:when test="${displayLogVo.loginActionType eq 3}">
																		<spring:message code="displayLoginLog.duplicate"/><img title="<spring:message code="displayLoginLog.duplicate"/>" src="/resources/images/icon/icon_duplicate.png"/>
																	</c:when>
																	<c:otherwise></c:otherwise>
																</c:choose>
															</td>
															<td>${displayLogVo.loginIp}</td>
															<td>${displayLogVo.serverIp}</td>
															<td>${displayLogVo.accessToken}</td>
															<td><fmt:formatDate value="${displayLogVo.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
														</tr>
													</c:forEach>
												</c:when>
												<c:otherwise>
													<tr>
														<td class="noData" colspan="10">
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