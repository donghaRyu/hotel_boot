<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="common.use" 					var="commonUse"></spring:message>
<spring:message code="common.notUse" 				var="commonNotUse"></spring:message>
<spring:message code="iot.room.name"				var="iotRoomName"/>
<spring:message code="iot.room.choice"				var="iotRoomChoice"/>
<spring:message code="iot.company.choice.msg"		var="iotCompanyChoiceMsg"/>
<spring:message code="iot.room.choice.msg"			var="iotRoomChoiceMsg"/>
<spring:message code="iot.insert.mac"				var="iotInsertMac"/>
<spring:message code="iot.insert.alias"				var="iotInsertAlias"/>
<spring:message code="iot.insert.position"			var="iotInsertPosition"/>
<spring:message code="iotController.all.controller.move"			var="iotControllerAllControllerMove"/>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["commonUse"] 				= '${commonUse}';
_MULTILANG["commonNotUse"] 				= '${commonNotUse}';
_MULTILANG["iotRoomName"] 				= '${iotRoomName}';
_MULTILANG["iotRoomChoice"] 			= '${iotRoomChoice}';
_MULTILANG["iotCompanyChoiceMsg"] 		= '${iotCompanyChoiceMsg}';
_MULTILANG["iotRoomChoiceMsg"] 			= '${iotRoomChoiceMsg}';
_MULTILANG["iotInsertMac"] 				= '${iotInsertMac}';
_MULTILANG["iotInsertAlias"] 			= '${iotInsertAlias}';
_MULTILANG["iotInsertPosition"] 		= '${iotInsertPosition}';
_MULTILANG["iotControllerAllControllerMove"] 		= '${iotControllerAllControllerMove}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/iot/iotControllerWriteTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/iot/iotControllerWriteTms.js?${resource_version}"></script>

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
						<li class="breadcrumb-item"><spring:message code="iot.manage"/></li>
						<li class="breadcrumb-item"><a href="/iot/controllers"><spring:message code="iot.controller.manage"/></a></li>
						<c:choose>
							<c:when test="${empty data.iotController }">
								<li class="breadcrumb-item active"><spring:message code="iotController.add.controller"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item active"><spring:message code="iotController.modify.controller"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.iotController }">
							<spring:message code="iotController.add.controller"/>
						</c:when>
						<c:otherwise>
							<spring:message code="iotController.modify.controller"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<input type="hidden" name="iotControllerId" value="${data.iotController.iotControllerId }">
						<input type="hidden" id="beforeMacAddress" value="${data.iotController.controllerMacAddress }">
						<input type="hidden" id="roomIdCache" value="${data.iotController.roomId }">
						<div class="form-group">
							<div class="form-row" id="companyIdWrap">
								<div class="col-md-2 mb-2">
									<label for="companyId"><spring:message code="iot.company"/></label>
									<select class="form-control" name="companyId" id="companyId" onchange="javascript:getRoomList(this);">
										<option value="0"><spring:message code="iot.company.choice"/></option>
										<c:forEach var="companyList" items="${data.companyList }">
											<option ${data.iotController.companyId eq companyList.companyId ? 'selected':'' } value="${companyList.companyId }">${companyList.companyName }</option>
										</c:forEach>
									</select>
								</div>
								<c:choose>
									<c:when test="${data.iotController ne null}">
										<div class="col-md-2 mb-2" id="roomListWrap" >
											<label for="roomId"><spring:message code="iot.room.name"/></label>
											<select class="form-control" name="roomId" id="roomId">
												<option value="0"><spring:message code="iot.room.choice"/></option>
												<c:forEach var="roomList" items="${data.roomList}">
													<option ${data.iotController.roomId eq roomList.roomId ? 'selected':'' } value="${roomList.roomId}">${roomList.roomName}</option>
												</c:forEach>
											</select>
										</div>
									</c:when>
								</c:choose>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="controllerMacAddress"><spring:message code="iot.macAddress"/></label>
									<input maxlength="20" name="controllerMacAddress" id="controllerMacAddress" type="text" class="form-control" value="${data.iotController.controllerMacAddress }" placeholder="<spring:message code="iot.insert.mac"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="controllerAlias"><spring:message code="iotController.alias"/></label>
									<input maxlength="20" name="controllerAlias" id="controllerAlias" type="text" class="form-control" value="${data.iotController.controllerAlias }" placeholder="<spring:message code="iot.insert.alias"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="controllerPosition"><spring:message code="iotController.position"/></label>
									<input maxlength="20" name="controllerPosition" id="controllerPosition" type="text" class="form-control" value="${data.iotController.controllerPosition }" placeholder="<spring:message code="iot.insert.position"/>">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select class="form-control" name="useYn" id="useYn">
										<option ${data.iotController.useYn eq 'Y' ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.iotController.useYn eq 'N' ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
							</div>
						</div>
				        <div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<c:choose>
									<c:when test="${empty data.iotController }">
										<button class="btn btn-primary" onclick="javascript:updateController(); return false;"><spring:message code="common.btn.add"/></button>
									</c:when>
									<c:otherwise>
										<button class="btn btn-primary" onclick="javascript:updateController(); return false;"><spring:message code="common.btn.update"/></button>
									</c:otherwise>
								</c:choose>
								<button class="btn btn-warning" onclick="javascript:moveToReutrnUrl(); return false;"><spring:message code="common.btn.cancel"/></button>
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