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
<script src="${resource_path }/js/shopping/category.js?${resource_version}"></script>
<link href="${resource_path }/css/common/excelTms.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/common/excelTms.js?${resource_version}"></script>
</head>

<body id="page-top">
	<!-- 헤더 공통 -->
	<%@include file="/WEB-INF/views/common/header.jsp"%>
	<div id="wrapper">
		<!-- 사이드바 공통 -->
		<%@include file="/WEB-INF/views/common/sidebar.jsp"%>
		<!--// 사이드바 공통 -->
		<!-- returnUrl -->
		<input type="hidden" name="returnUrl" value="${returnUrl }"/>
		<!-- //returnUrl -->
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="room.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/rooms"><spring:message code="room.nav2"/></a></li>
					</ol>
					<spring:message code="room.title"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<div class="table-responsive">
							<div id="dataTable_wrapper" class="dataTables_wrapper dt-bootstrap4">
								<div class="col-sm-12 col-md-12 custom-table-info">
									<div class="dataTables_info" id="dataTable_info" role="status" aria-live="polite"><b><fmt:formatNumber value="${data.total}" pattern="#,###" /></b> <spring:message code="common.rowResult"/></div>
								</div>
								<div class="table-responsive">
									<table class="table table-hover custom-table">
										<thead>
											<!-- 엑셀 다운로드 관련 프로퍼티 설정 -->
											<tr id="excelHeaderInfo" orderName="selectRoomList" searchFormId="frm" saveFileName="객실현황">
												<!-- 다운로드-->
												<th class="excel-cell" keyParam="ROWNUM" valueParam="번호"><spring:message code="common.rownum"/></th>
												<th class="excel-cell" keyParam="COMPANY_NAME" valueParam="가맹점"><spring:message code="room.company"/></th>
												<th class="excel-cell" keyParam="ROOM_BUILDING_TYPE_NAME" valueParam="건물"><spring:message code="shopping.product.name"/></th>
												<th class="excel-cell" keyParam="ROOM_FLOOR_TYPE_NAME" valueParam="층"><spring:message code="room.floor"/></th>
												<th class="excel-cell" keyParam="USE_YN" valueParam="사용여부"><spring:message code="shopping.product.price"/></th>
												<th class="excel-cell" keyParam="USE_YN" valueParam="사용여부"><spring:message code="common.useYn"/></th>
												<th class="excel-cell" keyParam="REGISTER_DATE" valueParam="등록일"><spring:message code="common.registerDate"/></th>
												<th></th>
											</tr>
											<!-- 양식 다운로드 프로퍼티 설정 -->
											<tr id="excelSampleHeaderInfo" saveFileName="객실등록" style="display: none;">
												<th class="excel-cell" keyParam="COMPANY_ID" valueParam="가맹점"></th>
												<th class="excel-cell" keyParam="ROOM_BUILDING_TYPE_ID" valueParam="건물"></th>
												<th class="excel-cell" keyParam="ROOM_FLOOR_TYPE_ID" valueParam="층"></th>
												<th class="excel-cell" keyParam="ROOM_TYPE_ID" valueParam="객실타입"></th>
												<th class="excel-cell" keyParam="ROOM_NAME" valueParam="객실명"></th>
												<th class="excel-cell" keyParam="USE_YN" valueParam="사용여부"></th>
											</tr>
										</thead>
										<tbody>
											<c:forEach var="orderDetail" items="${data.orderDetailList }" varStatus="status">
													<tr>
														<td>${orderDetail.rownum }</td>
														<td>${orderDetail.orderId }</td>
														<td>${orderDetail.productName }</td>
														<td>${orderDetail.orderDetailQuantity }
														<td>${orderDetail.orderDetailPrice }</td>
														<td>${orderDetail.useYn}</td>
														<td><fmt:formatDate value="${orderDetail.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
													</tr>
											</c:forEach>
										</tbody>
									</table>
								</div>
							</div>
						</div>
						<div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<button class="btn btn-warning" onclick="javascript:moveToReutrnUrl('/shopping/orders');"><spring:message code="common.btn.cancel"/></button>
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