<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/solution/release.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
<script src="${resource_path }/js/solution/release.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="release.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/releases"><spring:message code="release.nav2"/></a></li>
					</ol>
					<spring:message code="release.title"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<form name="frm" action="/releases" method="get">
							<input type="hidden" name="currPage" value="${data.currPage }">
							<input type="hidden" name="pageRow" value="${data.pageRow }">
							<input type="hidden" name="startDate" value="${data.startDate }">
							<input type="hidden" name="endDate" value="${data.endDate }">
							<input type="hidden" name="useYn" value="${data.useYn }">
							<input type="hidden" name="searchText" value="${data.searchText }">
							<input type="hidden" name="companyId" value="${data.companyId }">
							<input type="hidden" name="appReleaseFileType" value="${data.appReleaseFileType }">
							<input type="hidden" name="appReleaseForceFlag" value="${data.appReleaseForceFlag }">
							<input type="hidden" name="appTypeId" value="${data.appTypeId }">
						</form>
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
												<input type="text" id="searchTextForm" name="searchTextForm" class="form-control searchTextForm" placeholder="<spring:message code="release.ph.version"/>" value="${data.searchText }">
											</div>
										</div>
										<!--// 공통 -->
										<!-- 페이지별 셋팅 -->
										<div class="form-inline form-group search-form-row">
											<label for="companyIdForm" class="col-sm-1 control-label search-form-cell"><spring:message code="release.company"/>:</label>
											<div class="col-sm-1 search-form-cell">
												<select class="form-control full-width" name="companyIdForm" id="companyIdForm">
													<option	value="0"><spring:message code="common.all"/></option>
													<c:forEach var="companyIdList" items="${data.companyIdList }">
														<option value="${companyIdList.companyId }" ${data.companyId eq companyIdList.companyId  ? 'selected' : ''} >${companyIdList.companyName }</option>
													</c:forEach>
												</select>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="appTypeIdForm" class="col-sm-1 control-label search-form-cell">앱 타입:</label>
											<div class="col-sm-1 search-form-cell">
												<select class="form-control full-width" name="appTypeIdForm" id="appTypeIdForm">
													<option	value="0"><spring:message code="common.all"/></option>
													<c:forEach var="appType" items="${data.appTypeList }">
														<option value="${appType.appTypeId }" ${data.appTypeId eq appType.appTypeId  ? 'selected' : ''} >${appType.appTypeName }</option>
													</c:forEach>
												</select>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="appReleaseFileTypeForm" class="col-sm-1 control-label search-form-cell">파일 타입:</label>
											<div class="col-sm-1 search-form-cell">
												<select class="form-control full-width" name="appReleaseFileTypeForm" id="appReleaseFileTypeForm">
													<option	value=""><spring:message code="common.all"/></option>
													<option value="A" ${data.appReleaseFileType eq 'A' ? 'selected' : '' }><spring:message code="release.android.apk"/></option>
													<option value="B" ${data.appReleaseFileType eq 'B' ? 'selected' : '' }><spring:message code="release.ios.ipa"/></option>
												</select>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="appReleaseForceFlagForm" class="col-sm-1 control-label search-form-cell"><spring:message code="release.setup.type"/>:</label>
											<div class="col-sm-1 search-form-cell">
												<select class="form-control full-width" name="appReleaseForceFlagForm" id="appReleaseForceFlagForm">
													<option	value=""><spring:message code="common.all"/></option>
													<option value="Y" ${data.appReleaseForceFlag eq 'Y' ? 'selected' : '' }><spring:message code="release.setup.auto"/></option>
													<option value="N" ${data.appReleaseForceFlag eq 'N' ? 'selected' : '' }><spring:message code="release.setup.confirm"/></option>
												</select>
											</div>
										</div>
										<!--// 페이지별 셋팅 -->
										<!-- 검색 버튼 영역 -->
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setReleaseSearchForm(); return false;"><spring:message code="common.btn.search"/><img src="/resources/images/icon/icon_search_white.png"/></button>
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
												<th><spring:message code="release.company"/></th>
												<th><spring:message code="release.version"/></th>
												<th>앱 타입</th>
												<th>파일 타입</th>
												<th><spring:message code="release.file.name"/></th>
												<th><spring:message code="release.file.size"/></th>
												<th><spring:message code="release.setup.type"/></ht>
												<th><spring:message code="common.registerDate"/></th>
												<th><spring:message code="common.useYn"/></th>
												<th></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${not empty data.releaseList }">
													<c:forEach var="release" items="${data.releaseList }">
														<tr>
															<td>${release.rownum }</td>
															<td>${release.companyName }</td>
															<td>${release.appReleaseVersion }</td>
															<td>${release.appTypeName }</td>
															<td>
																<c:choose>
																	<c:when test="${release.appReleaseFileType eq 'A' }">
																		<spring:message code="release.android.apk"/>
																	</c:when>
																	<c:when test="${release.appReleaseFileType eq 'B' }">
																		<spring:message code="release.ios.ipa"/>
																	</c:when>
																	<c:otherwise>-</c:otherwise>
																</c:choose>
															</td>
															<td>${release.appReleaseFileName }</td>
															<td>${release.appReleaseFileSize }</td>
															<td>
																<c:choose>
																	<c:when test="${release.appReleaseForceFlag eq 'Y' }">
																		<spring:message code="release.setup.auto"/>
																	</c:when>
																	<c:when test="${release.appReleaseForceFlag eq 'N' }">
																		<spring:message code="release.setup.confirm"/>
																	</c:when>
																	<c:otherwise>-</c:otherwise>
																</c:choose>
															</td>
															<td><fmt:formatDate value="${release.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
															<td>${release.useYn }</td>
															<td>
																<button class="btn btn-primary" type="button" onclick="javascript:moveToPageWithReturnUrl('/release/${release.appReleaseId}');"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
																<button class="btn btn-warning" type="button" onclick="javascript:removeRelease(${release.appReleaseId}); return false;"><spring:message code="common.btn.delete"/><img src="/resources/images/icon/icon_delete_black.png"/></button>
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
						<button class="btn btn-primary btn-add" onclick="javascript:moveToPageWithReturnUrl('/release'); return false;"><spring:message code="common.btn.add"/></button>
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
</html>