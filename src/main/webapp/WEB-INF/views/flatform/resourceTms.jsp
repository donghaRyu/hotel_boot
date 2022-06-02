<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="common.requirLogin" var="common.requirLogin"></spring:message>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["requirLogin"] = '${requirLogin}';
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/flatform/resourceTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/flatform/resourceTms.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="resource.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/resource"><spring:message code="resource.nav2"/></a></li>
					</ol>
					<spring:message code="resource.title"/>
				</div>
				<!-- DataTables Example -->
				<form name="frm" action="/resource" method="get">
					<input type="hidden" name="currPage" value="${data.currPage }">
					<input type="hidden" name="pageRow" value="${data.pageRow }">
					<!-- 검색폼 -->
					<input type="hidden" name="endDate" value="${data.endDate }">
					<input type="hidden" name="startDate" value="${data.startDate }">
					<input type="hidden" name="useYn" value="${data.useYn }">
					<input type="hidden" name="searchText" value="${data.searchText }">
					<input type="hidden" name="companyId" value="${data.companyId }">
					<input type="hidden" name="resourceLangType" value="${data.resourceLangType }">
					<input type="hidden" name="resourceTypeId" value="${data.resourceTypeId }">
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
												<input type="text" id="searchTextForm" name="searchTextForm" class="form-control searchTextForm" placeholder="<spring:message code="resource.ph.search"/>" value="${data.searchText }">
											</div>
										</div>
										<!--// 공통 -->
										<!-- 페이지별 셋팅 -->
										<div class="form-inline form-group search-form-row">
											<label for="companyIdForm" class="col-sm-1 control-label search-form-cell"><spring:message code="resource.company"/></label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="companyIdForm" id="companyIdForm">
													<option	value="0">전체</option>
													<c:forEach var="companyIdList" items="${data.companyIdList }">
														<option value="${companyIdList.companyId }" ${data.companyId eq companyIdList.companyId  ? 'selected' : ''} >${companyIdList.companyName }</option>
													</c:forEach>
												</select>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="resourceLangTypeForm" class="col-sm-1 control-label search-form-cell"><spring:message code="resource.lang.type"/></label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="resourceLangTypeForm" id="resourceLangTypeForm">
													<option ${data.resourceLangType eq '' ? 'selected':'' } value=""><spring:message code="common.all"/></option>
													<option ${data.resourceLangType eq 'common' ? 'selected':'' } value="common"><spring:message code="resource.lang.common"/></option>
													<option ${data.resourceLangType eq 'ko' ? 'selected':'' } value="ko"><spring:message code="common.lang.ko"/></option>
													<option ${data.resourceLangType eq 'us' ? 'selected':'' } value="us"><spring:message code="common.lang.us"/></option>
													<option ${data.resourceLangType eq 'cn' ? 'selected':'' } value="cn"><spring:message code="common.lang.cn"/></option>
													<option ${data.resourceLangType eq 'jp' ? 'selected':'' } value="jp"><spring:message code="common.lang.jp"/></option>
												</select>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="reousrceTypeIdForm" class="col-sm-1 control-label search-form-cell"><spring:message code="resource.view.type"/></label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="reousrceTypeIdForm" id="reousrceTypeIdForm">
													<option	value="0"><spring:message code="common.all"/></option>
													<c:forEach var="resourceTypeIdList" items="${data.resourceTypeIdList }">
														<option value="${resourceTypeIdList.resourceTypeId }" ${data.resourceTypeId eq resourceTypeIdList.resourceTypeId  ? 'selected' : ''} >${resourceTypeIdList.resourceTypeName }</option>
													</c:forEach>
												</select>
											</div>
										</div>
										<!--// 페이지별 셋팅 -->
										<!-- 검색 버튼 영역 -->
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setReouseceSearchForm();"><spring:message code="common.btn.search"/><img src="/resources/images/icon/icon_search_white.png"/></button>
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
									<table class="table table-hover custom-table custom-resource-table">
										<thead>
											<tr>
												<th><spring:message code="common.rownum"/></th>
												<th><spring:message code="resource.thumb"/></th>
												<th><spring:message code="resource.company"/></th>
												<th><spring:message code="resource.view.type"/></th>
												<th><spring:message code="resource.lang.type"/></th>
												<th><spring:message code="resource.alias"/></th>
												<th><spring:message code="common.useYn"/></th>
												<th><spring:message code="resource.file.url"/></th>
												<th><spring:message code="common.registerDate"/></th>
												<th></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${not empty data.resourceList }">
													<c:forEach var="resource" items="${data.resourceList }">
													<tr>
														<td>${resource.rownum}</td>
														<td class="thumbnail-td">
															<a href="${file_server_host }${resource.resourceFileType eq 'video/mp4' ? resource.resourceThumbUrl : resource.resourceUrl}" data-jbox-image="resourceList"  title="${resource.resourceName}">
		    													<img src="${file_server_host }${resource.resourceThumbUrl}" onerror="this.src='${resource_path }/images/noImg.png'">
		  													</a>
		   												</td>
														<td>${resource.companyName}</td>
														<td>${resource.resourceTypeName}</td>
														<td>${resource.resourceLangType}</td>
														<td>${resource.resourceAlias }</td>
														<td>${resource.useYn}</td>
														<td>${resource.resourceUrl}</td>
														<td><fmt:formatDate value="${resource.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
														<td class="resource-btn">
															<a href="/resource/download/${resource.resourceId }"><button type="button" class="btn btn-primary"><spring:message code="resource.file.download"/><img src="/resources/images/icon/icon_download_white.png"/></button></a>
															<button type="button" class="btn btn-primary" onclick="javascript:moveToPageWithReturnUrl('/resource/modify/${resource.resourceId}');"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
															<button type="button" class="btn btn-warning" onclick="javascript:removeResource(${resource.resourceId},${resource.companyId },'${resource.resourceUrl }');"><spring:message code="common.btn.delete"/><img src="/resources/images/icon/icon_delete_black.png"/></button>
														</td>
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
									<table class="table custom-table">
										<tbody>
											<tr>${data.pagination}</tr>
										</tbody>
									</table>
								</div>
								<button class="btn btn-primary btn-add" onclick="javascript:location.href='/resource/write';"><spring:message code="common.btn.add"/></button>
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