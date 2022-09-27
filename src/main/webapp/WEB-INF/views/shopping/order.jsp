<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>

<spring:message code="room.nohost" var="roomNohost"/>
<spring:message code="room.join" var="roomJoin"/>
<spring:message code="room.try" var="roomTry"/>
<spring:message code="room.noTheme" var="roomNoTheme"/>
<spring:message code="room.noSelected" var="roomNoSelected"/>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<spring:message code="room.b.code" var="roomBCode"/>
<spring:message code="room.f.code" var="roomFCode"/>
<spring:message code="room.r.code" var="roomRCode"/>
<spring:message code="common.all" var="commonAll"/>
<spring:message code="common.wrong.file" var="commonWrongFile"/>
<spring:message code="room.no.excel" var="roomNoExcel"/>
<spring:message code="room.server.error" var="roomServerError"/>
<spring:message code="room.reset.complete" var="roomResetComplete"/>
<spring:message code="room.manage.stb" var="roomManageStb"/>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["roomNohost"] = '${roomNohost}';
_MULTILANG["roomJoin"] = '${roomJoin}';
_MULTILANG["roomTry"] = '${roomTry}';
_MULTILANG["roomNoTheme"] = '${roomNoTheme}';
_MULTILANG["roomNoSelected"] = '${roomNoSelected}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["roomBCode"] = '${roomBCode}';
_MULTILANG["roomFCode"] = '${roomFCode}';
_MULTILANG["roomRCode"] = '${roomRCode}';
_MULTILANG["commonAll"] = '${commonAll}';
_MULTILANG["commonWrongFile"] = '${commonWrongFile}';
_MULTILANG["roomNoExcel"] = '${roomNoExcel}';
_MULTILANG["roomServerError"] = '${roomServerError}';
_MULTILANG["roomResetComplete"] = '${roomResetComplete}';
_MULTILANG["roomManageStb"] = '${roomManageStb}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/room/roomTms.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/shopping/order.js?${resource_version}"></script>
<link href="${resource_path }/css/common/excelTms.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/common/excelVer2.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="shopping.shopping.manage"/></li>
						<li class="breadcrumb-item active"><a href="/shopping/orders"><spring:message code="shopping.order.info"/></a></li>
					</ol>
					<spring:message code="shopping.order.info"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<form name="frm" action="/shopping/orders" method="get">
							<input type="hidden" name="currPage" value="${data.currPage }">
							<input type="hidden" name="pageRow" value="${data.pageRow }">
							<input type="hidden" name="startDate" value="${data.startDate }">
							<input type="hidden" name="endDate" value="${data.endDate }">
							<input type="hidden" name="receiptStatus" value="${data.receiptStatus }">
							<input type="hidden" name="orderStatus" value="${data.orderStatus }">
							<input type="hidden" name="companyId" value="${data.companyId}">
							<input type="hidden" name="roomName" value="${data.roomName }">
							<input type="hidden" name="orderCode" value="${data.orderCode }">
							<input type="hidden" name="orderPerson" value="${data.orderPerson }">
							<input type="hidden" name="orderPhone" value="${data.orderPhone }">
						</form>
						<div class="table-responsive">
							<div id="dataTable_wrapper" class="dataTables_wrapper dt-bootstrap4">

								<!-- 검색폼 -->
								<div class="row search-form-wrap">
									<div class="col-sm-12 col-md-12 search-form">
										<!-- 공통 -->
										<div class="form-inline form-group search-form-row">
											<label for="startDate" class="col-sm-1 control-label search-form-cell"><spring:message code="common.registerDate"/>:</label>
											<div class="col-sm-4 search-form-cell">
												<div class="form-inline">
													<input id="startDateForm" name="startDateForm" class="form-control datepicker" value="${data.startDate }"/>
													&nbsp;~&nbsp;
													<input id="endDateForm" name="endDateForm" class="form-control datepicker" value="${data.endDate }">
												</div>
											</div>
										</div>
										<!--// 공통 -->
										<!-- 페이지별 셋팅 -->
										<c:if test="${accountTypeId == 1 }">
											<div class="form-inline form-group search-form-row" id="companyPositionInfoWrap">
												<label for="companyIdForm" class="col-sm-1 control-label search-form-cell"><spring:message code="room.company"/>:</label>
												<div class="col-sm-2 search-form-cell">
													<select class="form-control full-width" name="companyIdForm" id="companyIdForm">
														<option	value="0"><spring:message code="common.all"/></option>
														<c:forEach var="companyIdList" items="${data.companyIdList }">
															<option value="${companyIdList.companyId }" ${data.companyId eq companyIdList.companyId  ? 'selected' : ''} >${companyIdList.companyName }</option>
														</c:forEach>
													</select>
												</div>
											</div>
										</c:if>
										<div class="form-inline form-group search-form-row">
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="shopping.order.status"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="orderStatusForm" id="orderStatusForm">
													<option	value=""><spring:message code="common.all"/></option>
													<option ${data.orderStatus eq '0' ? 'selected' : '' } value="0"><spring:message code="shopping.order.processing"/></option>
													<option ${data.orderStatus eq '2' ? 'selected' : '' } value="2"><spring:message code="shopping.order.failure"/></option>
													<option ${data.orderStatus eq '1' ? 'selected' : '' } value="1"><spring:message code="shopping.order.success"/></option>
													<option ${data.orderStatus eq '3' ? 'selected' : '' } value="3"><spring:message code="shopping.order.cancle"/></option>
												</select>
											</div>
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="shopping.order.getYn"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="receiptStatusForm" id="receiptStatusForm">
													<option	value=""><spring:message code="common.all"/></option>
													<option ${data.receiptStatus eq 'N' ? 'selected' : '' } value="N"><spring:message code="not.received"/></option>
													<option ${data.receiptStatus eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="receipt"/></option>
												</select>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="room.roomName"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<input class="form-control full-width" name="roomNameForm" id="roomNameForm" value="${data.roomName }"/>
											</div>
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="shopping.order.num"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<input class="form-control full-width" name="orderCodeForm" id="orderCodeForm" value="${data.orderCode }"/>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="shopping.order.person"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<input class="form-control full-width" name="orderPersonForm" id="orderPersonForm" value="${data.orderPerson }"/>
											</div>
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="shopping.order.phone"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<input class="form-control full-width" name="orderPhoneForm" id="orderPhoneForm" value="${data.orderPhone }"/>
											</div>
										</div>
										<!--// 페이지별 셋팅 -->
										<!-- 검색 버튼 영역 -->
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setOrderSearchForm();"><spring:message code="common.btn.search"/><img src="/resources/images/icon/icon_search_white.png"/></button>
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
										<!-- 엑셀 다운로드 -->
											<form id="roomListExcel" method="post" enctype="multipart/form-data">
												<div class="col-sm-12 col-md-12 excelUploadWrap">
													<div class="filebox">
														<div class="excel-upload-div">
															<button title="<spring:message code="room.title.excel"/>" class="btn btn-white" type="button" onclick="javascript:excelDownLoad();"><spring:message code="room.btn.excel"/><img src="/resources/images/icon/icon_download_black.png"/></button>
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
									&nbsp;&nbsp;<%-- 해당부분 디자인 수정 요망 --%>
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
											<tr id="excelHeaderInfo" orderName="selectOrderList" searchFormId="frm" saveFileName="주문현황">
												<!-- 다운로드-->
												<th class="excel-cell" keyParam="rownum" valueParam=<spring:message code="common.rownum"/>><spring:message code="common.rownum"/></th>
												<c:if test="${accountTypeId == 1 }">
													<th class="excel-cell" keyParam="company_name" valueParam=<spring:message code="room.company"/>><spring:message code="room.company"/></th>
												</c:if>
												<th class="excel-cell" keyParam="order_code" valueParam=<spring:message code="shopping.order.num"/>><spring:message code="shopping.order.num"/></th>
												<th class="excel-cell" keyParam="room_name" valueParam=<spring:message code="shopping.order.person"/>><spring:message code="noticeLog.roomName"/></th>
												<th class="excel-cell" keyParam="order_total_price" valueParam=<spring:message code="shopping.product.total.price"/>><spring:message code="shopping.product.total.price"/></th>
												<th class="excel-cell" keyParam="order_person" valueParam=<spring:message code="shopping.order.person"/>><spring:message code="shopping.order.person"/></th>
												<th class="excel-cell" keyParam="order_phone" valueParam=<spring:message code="shopping.order.phone"/>><spring:message code="shopping.order.phone"/></th>
												<th class="excel-cell" keyParam="order_status" valueParam=<spring:message code="shopping.order.status"/>><spring:message code="shopping.order.status"/></th>
												<th class="excel-cell" keyParam="receipt_status" valueParam=<spring:message code="shopping.order.get"/>><spring:message code="shopping.order.get"/></th>
												<th class="excel-cell" keyParam="register_date" valueParam=<spring:message code="common.registerDate"/>><spring:message code="common.registerDate"/></th>
												<th></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${not empty data.orderList }">
													<c:forEach var="order" items="${data.orderList }" varStatus="status">
															<tr style="cursor:pointer;" onclick="javascript:moveToPageWithReturnUrl('/shopping/order/${order.orderId}');">
																<td>${order.rownum }</td>
																<c:if test="${accountTypeId == 1 }">
																	<td>${order.companyName }</td>
																</c:if>
																<td>${order.orderCode }</td>
																<td>${order.roomName }
																<td><fmt:formatNumber value="${order.orderTotalPrice}" pattern="#,###" /></td>
																<td>${order.orderPerson }</td>
																<td>${order.orderPhone }</td>
																<td>
																	<c:choose>
																		<c:when test="${order.orderStatus eq '1' }">
																		<spring:message code="shopping.order.success"/>
																		</c:when>
																		<c:when test="${order.orderStatus eq '2' }">
																		<spring:message code="shopping.order.failure"/>
																		</c:when>
																		<c:when test="${order.orderStatus eq '3' }">
																		<spring:message code="shopping.order.cancle"/>
																		</c:when>
																		<c:otherwise>
																		<spring:message code="shopping.order.processing"/>
																		</c:otherwise>
																	</c:choose>
																</td>
																<td onclick="event.cancelBubble=true">
																	<select id="receiptStatusSelect${order.orderId}" name="receiptStatusSelect${order.orderId}" >
																		<option ${order.receiptStatus eq '0' ? 'selected' : '' } value="0"><spring:message code="front.desk"/> <spring:message code="not.received"/></option>
																		<option ${order.receiptStatus eq '1' ? 'selected' : '' } value="1"><spring:message code="front.desk"/> <spring:message code="receipt"/></option>
																		<option ${order.receiptStatus eq '2' ? 'selected' : '' } value="2"><spring:message code="parcel"/> <spring:message code="not.received"/></option>
																		<option ${order.receiptStatus eq '3' ? 'selected' : '' } value="3"><spring:message code="parcel"/> <spring:message code="receipt"/></option>
																	</select>
																</td>
																
																<td><fmt:formatDate value="${order.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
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
					<div class="card-footer small text-muted">${page_menu_cardMessage }</div>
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