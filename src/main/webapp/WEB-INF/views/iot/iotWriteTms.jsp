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
<spring:message code="iot.group.name"				var="iotGroupName"/>
<spring:message code="iot.group.name"				var="iotGroupSelect"/>
<spring:message code="iot.controller.name"			var="iotControllerName"/>
<spring:message code="iot.controller.select"		var="iotControllerSelect"/>
<spring:message code="iot.receiver.name"			var="iotReceiverName"/>
<spring:message code="iot.receiver.select"			var="iotReceiverSelect"/>
<spring:message code="iot.group.allow.count"		var="iotGroupAllowCount"/>
<spring:message code="iot.allow.count"				var="iotAllowCount"/>
<spring:message code="iot.company.choice.msg"		var="iotCompanyChoiceMsg"/>
<spring:message code="iot.room.choice.msg"			var="iotRoomChoiceMsg"/>
<spring:message code="iot.type.choice.msg"			var="iotTypeChoiceMsg"/>
<spring:message code="iot.group.choice.msg"			var="iotGroupChoiceMsg"/>
<spring:message code="iot.controller.choice.msg"	var="iotControllerChoiceMsg"/>
<spring:message code="iot.receiver.choice.msg"		var="iotReceiverChoiceMsg"/>
<spring:message code="iot.insert.name.default.msg"	var="iotInsertNameDefaultMsg"/>
<spring:message code="iot.insert.name.ko.msg"		var="iotInsertNameKoMsg"/>
<spring:message code="iot.insert.name.us.msg"		var="iotInsertNameUsMsg"/>
<spring:message code="iot.insert.name.cn.msg"		var="iotInsertNameCnMsg"/>
<spring:message code="iot.insert.name.jp.msg"		var="iotInsertNameJpMsg"/>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["commonUse"] 				= '${commonUse}';
_MULTILANG["commonNotUse"]				= '${commonNotUse}';
_MULTILANG["iotRoomName"] 				= '${iotRoomName}';
_MULTILANG["iotRoomChoice"] 			= '${iotRoomChoice}';
_MULTILANG["iotGroupName"] 				= '${iotGroupName}';
_MULTILANG["iotGroupSelect"] 			= '${iotGroupSelect}';
_MULTILANG["iotControllerName"] 		= '${iotControllerName}';
_MULTILANG["iotControllerSelect"] 		= '${iotControllerSelect}';
_MULTILANG["iotReceiverName"] 			= '${iotReceiverName}';
_MULTILANG["iotReceiverSelect"] 		= '${iotReceiverSelect}';
_MULTILANG["iotGroupAllowCount"] 		= '${iotGroupAllowCount}';
_MULTILANG["iotAllowCount"] 			= '${iotAllowCount}';
_MULTILANG["iotCompanyChoiceMsg"] 		= '${iotCompanyChoiceMsg}';
_MULTILANG["iotRoomChoiceMsg"] 			= '${iotRoomChoiceMsg}';
_MULTILANG["iotTypeChoiceMsg"] 			= '${iotTypeChoiceMsg}';
_MULTILANG["iotGroupChoiceMsg"] 		= '${iotGroupChoiceMsg}';
_MULTILANG["iotControllerChoiceMsg"] 	= '${iotControllerChoiceMsg}';
_MULTILANG["iotReceiverChoiceMsg"] 		= '${iotReceiverChoiceMsg}';
_MULTILANG["iotInsertNameDefaultMsg"] 	= '${iotInsertNameDefaultMsg}';
_MULTILANG["iotInsertNameKoMsg"] 		= '${iotInsertNameKoMsg}';
_MULTILANG["iotInsertNameUsMsg"] 		= '${iotInsertNameUsMsg}';
_MULTILANG["iotInsertNameCnMsg"] 		= '${iotInsertNameCnMsg}';
_MULTILANG["iotInsertNameJpMsg"] 		= '${iotInsertNameJpMsg}';


</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/iot/iotWriteTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/iot/iotWriteTms.js?${resource_version}"></script>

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
						<li class="breadcrumb-item"><a href="/iots"><spring:message code="iot.manage"/></a></li>
						<c:choose>
							<c:when test="${empty data.iot }">
								<li class="breadcrumb-item active"><spring:message code="iot.register"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item active"><spring:message code="iot.modify"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.iot }">
							<spring:message code="iot.register"/>
						</c:when>
						<c:otherwise>
							<spring:message code="iot.modify"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<input type="hidden" name="iotId" value="${data.iot.iotId }">
						<input type="hidden" name="defaultValue" value="${data.iot.iotStatus }">
						<div class="form-group">
							<div class="form-row" id="companyIdWrap">
								<div class="col-md-2 mb-2">
									<label for="companyId"><spring:message code="iot.company"/></label>
									<select class="form-control" name="companyId" id="companyId" onchange="javascript:getRoomList(this);">
										<option value="0"><spring:message code="iot.company.choice"/></option>
										<c:forEach var="companyList" items="${data.companyList }">
											<option ${data.iot.companyId eq companyList.companyId ? 'selected':'' } value="${companyList.companyId }">${companyList.companyName }</option>
										</c:forEach>
									</select>
								</div>
								<c:choose>
									<c:when test="${data.iot ne null}">
										<div class="col-md-2 mb-2" id="roomListWrap" >
											<label for="roomId"><spring:message code="iot.room.name"/></label>
											<select class="form-control" name="roomId" id="roomId" onchange="javascript:getIotInfoList(${data.iot.companyId },this);">
												<option value="0"><spring:message code="iot.room.choice"/></option>
												<c:forEach var="roomList" items="${data.roomList}">
													<option ${data.iot.roomId eq roomList.roomId ? 'selected':'' } value="${roomList.roomId}">${roomList.roomName}</option>
												</c:forEach>
											</select>
										</div>
									</c:when>
								</c:choose>
							</div>
							<div class="form-row" id="iotInfoWrap">
								<div class="col-md-2 mb-2" id="typeListWrap" >
									<label for="iotTypeId"><spring:message code="iot.type.name"/></label>
									<select class="form-control" name="iotTypeId" id="iotTypeId" onchange="javascript:selectType(this);">
										<option value="0"><spring:message code="iot.type.select"/></option>
										<c:forEach var="type" items="${data.typeList }">
											<option ${data.iot.iotTypeId eq type.iotTypeId ? 'selected':'' } value="${type.iotTypeId}">${type.iotTypeNameDefault }</option>
										</c:forEach>
									</select>
								</div>
								<c:if test="${data.iot ne null}">
									<div class="col-md-2 mb-2" id="groupListWrap">
										<label for="iotGroupId"><spring:message code="iot.group.name"/></label>
										<select class="form-control" name="iotGroupId" id="iotGroupId" onchange="javascript:selectGroup(this);">
											<option value="0"><spring:message code="iot.group.select"/></option>
											<c:forEach var="group" items="${data.groupList }">
												<option ${data.iot.iotGroupId eq group.iotGroupId ? 'selected':'' } value="${group.iotGroupId}">${group.iotGroupName }</option>
											</c:forEach>
										</select>
									</div>
									<div class="col-md-2 mb-2" id="controllerListWrap" >
										<label for="iotControllerId"><spring:message code="iot.controller.name"/></label>
										<select class="form-control" name="iotControllerId" id="iotControllerId">
											<option value="0"><spring:message code="iot.controller.select"/></option>
											<c:forEach var="controller" items="${data.controllerList }">
												<option ${data.iot.iotControllerId eq controller.iotControllerId ? 'selected':'' } value="${controller.iotControllerId}">${controller.controllerAlias }</option>
											</c:forEach>
										</select>
									</div>
									<div class="col-md-2 mb-2" id="receiverListWrap" >
										<label for="iotReceiverId"><spring:message code="iot.receiver.name"/></label>
										<select class="form-control" name="iotReceiverId" id="iotReceiverId">
											<option value="0"><spring:message code="iot.receiver.select"/></option>
											<c:forEach var="receiver" items="${data.receiverList }">
												<option ${data.iot.iotReceiverId eq receiver.iotReceiverId ? 'selected':'' } value="${receiver.iotReceiverId}">${receiver.receiverAlias }</option>
											</c:forEach>
										</select>
									</div>
								</c:if>
							</div>
							<div class="form-row" id="iotGroupWrap">
								<div class="col-md-2 mb-2" id="statusWrap" >
									<label for="iotStatus"><spring:message code="iot.status"/></label>
									<input maxlength="20" name="iotStatus" id="iotStatus" type="text" class="form-control" value="${data.iot.iotStatus }" placeholder="<spring:message code="iot.status"/>" readonly>
								</div>
								<c:if test="${data.iot ne null}">
									<div class="col-md-2 mb-2" id="groupWrap" >
										<label for="iotGroupCount"><spring:message code="iot.group.allow.count"/></label>
										<input maxlength="20" name="iotGroupCount" id="iotGroupCount" type="text" class="form-control" value="${data.iot.iotGroupCount }" placeholder="<spring:message code="iot.allow.count"/>" readonly>
									</div>
								</c:if>
							</div>

							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="iotNameDefault"><spring:message code="iot.name.default"/></label>
									<input maxlength="20" name="iotNameDefault" id="iotNameDefault" type="text" class="form-control" value="${data.iot.iotNameDefault }" placeholder="<spring:message code="iot.insert.name.default"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotNameKo"><spring:message code="iot.name.ko"/></label>
									<input maxlength="20" name="iotNameKo" id="iotNameKo" type="text" class="form-control" value="${data.iot.iotNameKo }" placeholder="<spring:message code="iot.insert.name.ko"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotNameUs"><spring:message code="iot.name.us"/></label>
									<input maxlength="20" name="iotNameUs" id="iotNameUs" type="text" class="form-control" value="${data.iot.iotNameUs }" placeholder="<spring:message code="iot.insert.name.us"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotNameCn"><spring:message code="iot.name.cn"/></label>
									<input maxlength="20" name="iotNameCn" id="iotNameCn" type="text" class="form-control" value="${data.iot.iotNameCn }" placeholder="<spring:message code="iot.insert.name.cn"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotNameJp"><spring:message code="iot.name.jp"/></label>
									<input maxlength="20" name="iotNameJp" id="iotNameJp" type="text" class="form-control" value="${data.iot.iotNameJp }" placeholder="<spring:message code="iot.insert.name.jp"/>">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select class="form-control" name="useYn" id="useYn">
										<option ${data.iot.useYn eq 'Y' ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.iot.useYn eq 'N' ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
							</div>
						</div>
				        <div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<c:choose>
									<c:when test="${empty data.iot }">
										<button class="btn btn-primary" onclick="javascript:updateIot(); return false;"><spring:message code="common.btn.add"/></button>
									</c:when>
									<c:otherwise>
										<button class="btn btn-primary" onclick="javascript:updateIot(); return false;"><spring:message code="common.btn.update"/></button>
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