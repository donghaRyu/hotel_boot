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
<link href="${resource_path }/css/manage/frontCallLogTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/manage/frontCallLogTms.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="frontcall.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/manage/frontCallLogs"><spring:message code="frontcall.nav2"/></a></li>
					</ol>
					<spring:message code="frontcall.nav2"/>
				</div>
				<div class="card mb-3">
					<div class="card-header"><i class="fas fa-table"></i> <spring:message code="frontcall.title1"/></div>
					<div class="card-body">
						<div class="table-responsive">
							<div id="dataTable_wrapper" class="dataTables_wrapper dt-bootstrap4">
								<div class="row">
									<div class="table-responsive">
										<table class="table table-hover custom-table">
											<thead>
												<tr>
													<th><spring:message code="frontcall.company"/></th>
													<th><spring:message code="frontcall.room.name"/></th>
													<th><spring:message code="frontcall.cate"/></th>
													<th><spring:message code="common.registerDate"/></th>
												</tr>
											</thead>
											<tbody>
												<c:choose><%-- roomNotiInterruption 표시 추가 20220519 --%>
													<c:when test="${not empty data.roomNotiBeingProcessedList }">
														<c:forEach var="room" items="${data.roomNotiBeingProcessedList }" varStatus="status">
															<tr>
																<td>${room.companyName }</td>
																<td>${room.roomName }</td>
																<td>
																	<c:if test="${room.roomNotiInterruption eq 'Y'}">
																		<span class="marker card-interruption"></span>&nbsp;<spring:message code="room.interrupte.request"/>&nbsp;
																	</c:if>
																	<c:if test="${room.roomNotiCleaning eq 'Y'}">
																		<span class="marker card-cleaning"></span>&nbsp;<spring:message code="room.clean.request"/>&nbsp;
																	</c:if>
																	<c:if test="${room.roomNotiWater eq 'Y'}">
																		<span class="marker card-water"></span>&nbsp;<spring:message code="room.water.request"/>&nbsp;
																	</c:if>
																	<c:if test="${room.roomNotiTowel eq 'Y'}">
																		<span class="marker card-towel"></span>&nbsp;<spring:message code="room.towel.request"/>&nbsp;
																	</c:if>
																	<c:if test="${room.roomNotiEtc eq 'Y'}">
																		<span class="marker card-etc"></span>&nbsp;<spring:message code="room.etc.request"/>&nbsp;
																	</c:if>

																</td>
																<td>
																	<c:choose>
																		<c:when test="${not empty room.updateDate}">
																			<fmt:formatDate value="${room.updateDate}" pattern="yyyy-MM-dd HH:mm:ss" />
																		</c:when>
																		<c:otherwise>
																			<fmt:formatDate value="${room.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" />
																		</c:otherwise>
																	</c:choose>
																</td>
															</tr>
														</c:forEach>
													</c:when>
													<c:otherwise>
														<tr>
															<td class="noData" colspan="4">
																<img src="${resource_path }/images/icon/nodata.png">
															</td>
														</tr>
													</c:otherwise>
												</c:choose>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
					</div>
					<div class="card-footer small text-muted"><spring:message code="frontcall.cm1"/></div>
				</div>
				<div class="card mb-3">
					<div class="card-header"><i class="fas fa-table"></i> <spring:message code="frontcall.title2"/></div>
					<div class="card-body">
						<form name="frm" action="/manage/frontCallLogs" method="get">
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
											<label for="compnayIdForm" class="col-sm-1 control-label search-form-cell">가맹점</label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="companyIdForm" id="companyIdForm">
													<option	value="0"><spring:message code="common.all"/></option>
													<c:forEach var="companyIdList" items="${data.companyIdList }">
														<option value="${companyIdList.companyId }" ${data.companyId eq companyIdList.companyId  ? 'selected' : ''} >${companyIdList.companyName }</option>
													</c:forEach>
												</select>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setFronCallLogSearchForm();"><spring:message code="common.btn.search"/><img src="/resources/images/icon/icon_search_white.png"/></button>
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
												<th><spring:message code="frontcall.company"/></th>
												<th><spring:message code="frontcall.room.name"/></th>
												<th><spring:message code="frontcall.cate"/></th>
												<th><spring:message code="frontCallLog.request.status"/></th>
												<th><spring:message code="common.registerDate"/></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${not empty data.roomNotiLogList }">
													<c:forEach var="roomNoti" items="${data.roomNotiLogList }" varStatus="status">
														<tr>
															<td>${roomNoti.rownum }</td>
															<td>${roomNoti.companyName }</td>
															<td>${roomNoti.roomName }</td>
															<td>
																<c:choose>
																	<c:when test="${roomNoti.roomNotiType eq 'roomNotiInterruption'}">
																	<span class="marker card-interruption"></span>&nbsp;<spring:message code="room.interrupte.request"/>
																	</c:when>
																	<c:when test="${roomNoti.roomNotiType eq 'roomNotiCleaning'}">
																	<span class="marker card-cleaning"></span>&nbsp;<spring:message code="room.clean.request"/>
																	</c:when>
																	<c:when test="${roomNoti.roomNotiType eq 'roomNotiWater'}">
																	<span class="marker card-water"></span>&nbsp;<spring:message code="room.water.request"/>
																	</c:when>
																	<c:when test="${roomNoti.roomNotiType eq 'roomNotiTowel'}">
																	<span class="marker card-towel"></span>&nbsp;<spring:message code="room.towel.request"/>
																	</c:when>
																	<c:when test="${roomNoti.roomNotiType eq 'roomNotiEtc'}">
																	<span class="marker card-etc"></span>&nbsp;<spring:message code="room.etc.request"/>
																	</c:when>
																	<c:otherwise>
																	-
																	</c:otherwise>
																</c:choose>
															</td>
															<td>
																<c:choose>
																	<c:when test="${roomNoti.roomNotiFlag eq 'Y'}">
																		<spring:message code="frontCallLog.request"/>
																	</c:when>
																	<c:when test="${roomNoti.roomNotiFlag eq 'N'}">
																		<spring:message code="frontCallLog.cancel.request"/>
																	</c:when>
																</c:choose>
															</td>
															<td><fmt:formatDate value="${roomNoti.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
														</tr>
													</c:forEach>
												</c:when>
												<c:otherwise>
													<tr>
														<td class="noData" colspan="6">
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
					<div class="card-footer small text-muted"><spring:message code="frontcall.cm2"/></div>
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