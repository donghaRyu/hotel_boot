<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="common.wrong.file" var="commonWrongFile"/>
<spring:message code="room.no.excel" var="roomNoExcel"></spring:message>
<spring:message code="iot.no.delete" var="iotNoDelete"></spring:message>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["commonWrongFile"] = '${commonWrongFile}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["roomNoExcel"] = '${roomNoExcel}';
_MULTILANG["iotNoDelete"] = '${iotNoDelete}';
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/iot/iotReceiverTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/excelTms.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/common/excelTms.js?${resource_version}"></script>
<script src="${resource_path }/js/iot/iotReceiverTms.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="iot.manage"/></li>
						<li class="breadcrumb-item active"><a href="/iot/receivers"><spring:message code="iot.receiver.manage"/></a></li>
					</ol>
					<spring:message code="iot.receiver.manage"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<form name="frm" action="/iot/receivers" method="get">
							<input type="hidden" name="currPage" value="${data.currPage }">
							<input type="hidden" name="pageRow" value="${data.pageRow }">
							<input type="hidden" name="startDate" value="${data.startDate }">
							<input type="hidden" name="endDate" value="${data.endDate }">
							<input type="hidden" name="useYn" value="${data.useYn }">
							<input type="hidden" name="searchText" value="${data.searchText }">
							<input type="hidden" name="companyId" value="${data.companyId}">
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
										<div class="form-inline form-group search-form-row" id="companyPositionInfoWrap">
											<label for="companyIdForm" class="col-sm-1 control-label search-form-cell"><spring:message code="iot.company"/></label>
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
											<label for="searchTextForm" class="col-sm-1 control-label search-form-cell"><spring:message code="common.btn.search"/></label>
											<div class="col-sm-3 search-form-cell">
												<input type="text" id="searchTextForm" name="searchTextForm" class="form-control searchTextForm" placeholder="<spring:message code="iotReceiver.mac.search"/>" value="${data.searchText }">
											</div>
										</div>
										<!--// 공통 -->
										<!-- 검색 버튼 영역 -->
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setIotReceiverSearchForm();"><spring:message code="common.btn.search"/><img src="/resources/images/icon/icon_search_white.png"/></button>
											</div>
										</div>
										<!--// 검색 버튼 영역 -->
									</div>
								</div>
								<!--// 검색폼 끝 -->
								<div class="col-sm-12 col-md-12 custom-table-info">
									<div class="dataTables_info" id="dataTable_info" role="status" aria-live="polite"><b><fmt:formatNumber value="${data.total}" pattern="#,###" /></b> <spring:message code="common.rowResult"/></div>
								</div>
								<div class="row common-row">
									<div class="common-search-row">
										<div>
										<!-- 엑셀 업로드 -->
											<form id="iotReceiverListExcel" method="post" enctype="multipart/form-data">
												<div class="col-sm-12 col-md-12 excelUploadWrap">
													<div class="filebox">
														<input class="uploadName" id="uploadName" value="<spring:message code="iot.btn.selectFile"/>" disabled="disabled">
														<label title="<spring:message code="iot.title.findFile"/>" for="excelFile"><spring:message code="iot.btn.findFile"/><img src="/resources/images/icon/icon_search_black.png"/></label>
														<input type="file" id="excelFile" name="excelFile" class="upload-hidden" onchange="javascript:setExecFileName(this,'uploadName');">
														<button title="<spring:message code="iot.title.upload"/>" class="btn btn-primary" type="button" onclick="javascript:excelUpload('excelFile','iotReceiverListExcel','/excel/iotReceiverListExcelUpload');"><spring:message code="iot.btn.upload"/></button>
														<div class="excel-upload-div">
															<button title="<spring:message code="iot.title.excelSample"/>" class="btn btn-white" type="button" onclick="javascript:openCompanyIdSelectLayer();"><spring:message code="iot.btn.excelSample"/><img src="/resources/images/icon/icon_download_black.png"/></button>
															<button title="<spring:message code="iot.title.excel"/>" class="btn btn-white" type="button" onclick="javascript:excelDownLoad();"><spring:message code="iot.btn.excel"/><img src="/resources/images/icon/icon_download_black.png"/></button>
														</div>
													</div>
												</div>
											</form>
										<!-- 엑셀 업로드 끝 -->
										</div>
									</div>
								</div>
								<div class="page-row-div row">
									<div class="page-row-child select-delete">
										<button class="btn iot-delete-btn" onclick="javascript:removeIotReceiverList();"><spring:message code="iot.select.delete"/></button>&nbsp;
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
											<!-- 엑셀 다운로드 관련 프로퍼티 설정 -->
											<tr id="excelHeaderInfo" orderName="selectIotReceiverList" searchFormId="frm" saveFileName="IoT리시버현황">
												<th>
													<div class="custom-control custom-checkbox">
														<input id="iot_checkbox_all" type="checkbox" class="custom-control-input" children_name="iot_checkbox" onchange="checkBoxAllCheck(this);">
														<label class="custom-control-label" for="iot_checkbox_all"></label>
													</div>
												</th>
												<!-- 다운로드-->
												<th class="excel-cell" keyParam="ROWNUM" valueParam="<spring:message code="common.rownum"/>"><spring:message code="common.rownum"/></th>
												<th class="excel-cell" keyParam="COMPANY_NAME" valueParam="<spring:message code="iot.company"/>"><spring:message code="iot.company"/></th>
												<th class="excel-cell" keyParam="ROOM_NAME" valueParam="<spring:message code="iot.room.name"/>"><spring:message code="iot.room.name"/></th>
												<th class="excel-cell" keyParam="RECEIVER_MAC_ADDRESS" valueParam="<spring:message code="iot.macAddress"/>"><spring:message code="iot.macAddress"/></th>
												<th class="excel-cell" keyParam="RECEIVER_POSITION" valueParam="<spring:message code="iotReceiver.position"/>"><spring:message code="iotReceiver.position"/></th>
												<th class="excel-cell" keyParam="RECEIVER_ALIAS" valueParam="<spring:message code="iotReceiver.alias"/>"><spring:message code="iotReceiver.alias"/></th>
												<th><spring:message code="common.useYn"/></th>
												<th><spring:message code="common.registerDate"/></th>
												<th></th>
											</tr>
											<!-- 양식 다운로드 프로퍼티 설정 -->
											<tr id="excelSampleHeaderInfo" saveFileName="IoT리시버등록" style="display: none;">
												<th class="excel-cell" keyParam="COMPANY_ID" valueParam="<spring:message code="iot.company"/>"></th>
												<th class="excel-cell" keyParam="ROOM_ID" valueParam="<spring:message code="iot.room.name"/>"></th>
												<th class="excel-cell" keyParam="RECEIVER_MAC_ADDRESS" valueParam="<spring:message code="iot.macAddress"/>"><spring:message code="iot.macAddress"/></th>
												<th class="excel-cell" keyParam="RECEIVER_POSITION" valueParam="<spring:message code="iotReceiver.position"/>"><spring:message code="iotReceiver.position"/></th>
												<th class="excel-cell" keyParam="RECEIVER_ALIAS" valueParam="<spring:message code="iotReceiver.alias"/>"><spring:message code="iotReceiver.alias"/></th>
												<th class="excel-cell" keyParam="USE_YN" valueParam="<spring:message code="common.useYn"/>"><spring:message code="common.useYn"/></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${not empty data.iotReceiverList }">
													<c:forEach var="iotReceiver" items="${data.iotReceiverList }" varStatus="status">
														<tr>
															<td>
																<div class="custom-control custom-checkbox">
																	<input id="iot_checkbox_${status.index}" iotReceiver-id="${iotReceiver.iotReceiverId}" company-id="${iotReceiver.companyId }" room-id="${iotReceiver.roomId }" type="checkbox" name="iot_checkbox" class="custom-control-input" onchange="javascript:checkBoxOneCheck(this,'iotReceiver_checkbox_all');">
																	<label class="custom-control-label" for="iot_checkbox_${status.index}"></label>
																</div>
															</td>
															<td>${iotReceiver.rownum }</td>
															<td>${iotReceiver.companyName }</td>
															<td>${iotReceiver.roomName }</td>
															<td>${iotReceiver.receiverMacAddress}</td>
															<td>${iotReceiver.receiverPosition }</td>
															<td>${iotReceiver.receiverAlias }</td>
															<td>${iotReceiver.useYn}</td>
															<td><fmt:formatDate value="${iotReceiver.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
															<td><button class="btn btn-primary" onclick="javascript:moveToPageWithReturnUrl('/iot/receiver/${iotReceiver.iotReceiverId}');"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>&nbsp;<button class="btn btn-warning" onclick="javascript:removeIotReceiver(iot_checkbox_${status.index});"><spring:message code="common.btn.delete"/><img src="/resources/images/icon/icon_delete_black.png"/></button>&nbsp;<%-- <button class="btn btn-primary" onclick="javascript:getScreenShot('${room.roomMacAddress}','screen_shot');">스크린샷</button> --%></td>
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
						<button class="btn btn-primary btn-add" onclick="javascript:moveToPageWithReturnUrl('/iot/receiver');"><spring:message code="common.btn.add"/></button>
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
	<div class="modal fade" id="companyIdModal" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-sm" role="document">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title"><spring:message code="modal.select.company"/></h5>
				</div>
				<div class="modal-body" id="companyIdModalBody">
					<div id="tree"></div>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-primary" onclick="javascript:getSampleFile(); return false;"><spring:message code="common.btn.ok"/></button>
					<button type="button" class="btn btn-secondary" onclick="javascript:hideCompanyListModal();"><spring:message code="common.btn.cancel"/></button>
				</div>
			</div>
		</div>
	</div>
</body>
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
</html>