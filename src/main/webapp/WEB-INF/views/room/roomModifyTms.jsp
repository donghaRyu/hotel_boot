<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="roomModify.noroom" 		var="roomModifyNoroom"></spring:message>
<spring:message code="roomModify.noip" 		var="roomModifyNoip"></spring:message>
<spring:message code="roomModify.nomac" 		var="roomModifyNomac"></spring:message>
<spring:message code="roomModify.noos" 		var="roomModifyNoos"></spring:message>
<spring:message code="roomModify.nomodel" 		var="roomModifyNomodel"></spring:message>
<spring:message code="roomModify.nocompany" 		var="roomModifyNocompany"></spring:message>
<spring:message code="roomModify.notheme" 		var="roomModifyNotheme"></spring:message>
<spring:message code="roomModify.noposition" 		var="roomModifyNoposition"></spring:message>
<spring:message code="roomModify.space.mac" 		var="roomModifySpaceMac"></spring:message>
<spring:message code="roomModify.space.ip" 		var="roomModifySpaceIp"></spring:message>
<spring:message code="roomModify.space.room" 		var="roomModifySpaceRoom"></spring:message>
<spring:message code="common.requirLogin" 		var="commonRequirLogin"></spring:message>
<spring:message code="roomModify.b.code" 		var="roomModifyBcode"></spring:message>
<spring:message code="roomModify.r.code" 		var="roomModifyRcode"></spring:message>
<spring:message code="roomModify.f.code" 		var="roomModifyFcode"></spring:message>
<spring:message code="roomModify.theme" 		var="roomModifyTheme"></spring:message>
<spring:message code="common.use" 				var="commonUse"></spring:message>
<spring:message code="common.notUse" 				var="commonNotUse"></spring:message>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["roomModifyNoroom"] = '${roomModifyNoroom}';
_MULTILANG["roomModifyNoip"] = '${roomModifyNoip}';
_MULTILANG["roomModifyNomac"] = '${roomModifyNomac}';
_MULTILANG["roomModifyNoos"] = '${roomModifyNoos}';
_MULTILANG["roomModifyNomodel"] = '${roomModifyNomodel}';
_MULTILANG["roomModifyNocompany"] = '${roomModifyNocompany}';
_MULTILANG["roomModifyNotheme"] = '${roomModifyNotheme}';
_MULTILANG["roomModifyNoposition"] = '${roomModifyNoposition}';
_MULTILANG["roomModifySpaceMac"] = '${roomModifySpaceMac}';
_MULTILANG["roomModifySpaceIp"] = '${roomModifySpaceIp}';
_MULTILANG["roomModifySpaceRoom"] = '${roomModifySpaceRoom}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["roomModifyBcode"] = '${roomModifyBcode}';
_MULTILANG["roomModifyRcode"] = '${roomModifyRcode}';
_MULTILANG["roomModifyFcode"] = '${roomModifyFcode}';
_MULTILANG["roomModifyTheme"] = '${roomModifyTheme}';
_MULTILANG["commonUse"] = '${commonUse}';
_MULTILANG["commonNotUse"] = '${commonNotUse}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/room/roomModifyTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/room/roomModifyTms.js?${resource_version}"></script>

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
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="roomModify.nav1"/></li>
						<li class="breadcrumb-item"><a href="/rooms"><spring:message code="roomModify.nav2"/></a></li>
						<c:choose>
							<c:when test="${empty data.room }">
								<li class="breadcrumb-item active"><spring:message code="roomModify.nav3"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item active"><spring:message code="roomModify.nav4"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.room }">
							<spring:message code="roomModify.nav3"/>
						</c:when>
						<c:otherwise>
							<spring:message code="roomModify.nav4"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<input type="hidden" name="roomId" value="${data.room.roomId }">
						<div class="form-group">
							<div class="form-row" id="roomPositionInfoWrap">
								<div class="col-md-2 mb-2">
									<label for="roomName"><spring:message code="roomModify.roomName"/></label>
									<input maxlength="20" name="roomName" id="roomName" type="text" class="form-control" value="${data.room.roomName }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="companyId"><spring:message code="roomModify.company"/></label>
									<select class="form-control" name="companyId" id="companyId" onchange="javascript:getRoomPositionInfo(this);">
										<option value="0"><spring:message code="roomModify.select.company"/></option>
										<c:forEach var="companyIdList" items="${data.companyIdList }">
											<option ${data.room.companyId eq companyIdList.companyId ? 'selected':'' } value="${companyIdList.companyId }">${companyIdList.companyName }</option>
										</c:forEach>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select class="form-control" name="useYn" id="useYn">
										<option ${data.room.useYn eq 'Y' ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.room.useYn eq 'N' ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
								<c:if test="${not empty data.room }">
									<div class="col-md-2 mb-2 roomPosition">
										<label for="roomBuildingTypeId"><spring:message code="roomModify.b.code"/></label>
										<select class="form-control" name="roomBuildingTypeId" id="roomBuildingTypeId">
											<c:forEach var="roomBuildingType" items="${data.roomBuildingTypeList }">
												<option ${data.room.roomBuildingTypeId eq roomBuildingType.roomBuildingTypeId ? 'selected':'' } value="${roomBuildingType.roomBuildingTypeId }">${roomBuildingType.roomBuildingTypeName }</option>
											</c:forEach>
										</select>
									</div>
									<div class="col-md-2 mb-2 roomPosition">
										<label for="roomFloorTypeId"><spring:message code="roomModify.f.code"/></label>
										<select class="form-control" name="roomFloorTypeId" id="roomFloorTypeId">
											<c:forEach var="roomFloorType" items="${data.roomFloorTypeList }">
												<option ${data.room.roomFloorTypeId eq roomFloorType.roomFloorTypeId ? 'selected':'' } value="${roomFloorType.roomFloorTypeId }">${roomFloorType.roomFloorTypeName }</option>
											</c:forEach>
										</select>
									</div>
									<div class="col-md-2 mb-2 roomPosition">
										<label for="roomTypeId"><spring:message code="roomModify.r.code"/></label>
										<select class="form-control" name="roomTypeId" id="roomTypeId">
											<c:forEach var="roomType" items="${data.roomTypeList }">
												<option ${data.room.roomTypeId eq roomType.roomTypeId ? 'selected':'' } value="${roomType.roomTypeId }">${roomType.roomTypeName }</option>
											</c:forEach>
										</select>
									</div>
								</c:if>
							</div>
						</div>
				        <div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<c:choose>
									<c:when test="${empty data.room }">
										<button class="btn btn-primary" onclick="javascript:updateRoom(); return false;"><spring:message code="common.btn.add"/></button>
									</c:when>
									<c:otherwise>
										<button class="btn btn-primary" onclick="javascript:updateRoom(); return false;"><spring:message code="common.btn.update"/></button>
									</c:otherwise>
								</c:choose>
								<button class="btn btn-warning" onclick="javascript:moveToReutrnUrl(); return false;"><spring:message code="common.btn.cancel"/></button>
							</div>
						</div>
					</div>
					<div class="card-footer small text-muted"><spring:message code="roomModify.cm"/></div>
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