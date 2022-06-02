<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<spring:message code="displayModify.roomName" var="displayModifyRoomName"/>
<spring:message code="displayModify.select.room" var="displayModifySelectRoom"/>
<spring:message code="displayModify.theme" var="displayModifyTheme"/>
<spring:message code="displayModify.select.theme" var="displayModifySelectTheme"/>
<spring:message code="displayModify.no.company.msg" var="displayModifyNoCompanyMsg"/>
<spring:message code="displayModify.no.room.msg" var="displayModifyNoRoomMsg"/>
<spring:message code="displayModify.no.type.msg" var="displayModifyNoTypeMsg"/>
<spring:message code="displayModify.no.modelName.msg" var="displayModifyNoModelNameMsg"/>
<spring:message code="displayModify.no.os.msg" var="displayModifyNoOsMsg"/>
<spring:message code="displayModify.no.appKey.msg" var="displayModifyNoAppKeyMsg"/>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script type="text/javascript">
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["displayModifyRoomName"] = '${displayModifyRoomName}';
_MULTILANG["displayModifySelectRoom"] = '${displayModifySelectRoom}';
_MULTILANG["displayModifyTheme"] = '${displayModifyTheme}';
_MULTILANG["displayModifySelectTheme"] = '${displayModifySelectTheme}';
_MULTILANG["displayModifyNoCompanyMsg"] = '${displayModifyNoCompanyMsg}';
_MULTILANG["displayModifyNoRoomMsg"] = '${displayModifyNoRoomMsg}';
_MULTILANG["displayModifyNoTypeMsg"] = '${displayModifyNoTypeMsg}';
_MULTILANG["displayModifyNoModelNameMsg"] = '${displayModifyNoModelNameMsg}';
_MULTILANG["displayModifyNoOsMsg"] = '${displayModifyNoOsMsg}';
_MULTILANG["displayModifyNoAppKeyMsg"] = '${displayModifyNoAppKeyMsg}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/flatform/displayModifyTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/flatform/displayModifyTms.js?${resource_version}"></script>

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
						<li class="breadcrumb-item"><spring:message code="displayModify.nav1"/></li>
						<li class="breadcrumb-item"><a href="/disllays"><spring:message code="displayModify.nav2"/></a></li>
						<c:choose>
							<c:when test="${empty data.display }">
								<li class="breadcrumb-item active"><spring:message code="displayModify.add"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item active"><spring:message code="displayModify.modify"/></li>
							</c:otherwise>
						</c:choose>

					</ol>
					<c:choose>
						<c:when test="${empty data.display }">
							<spring:message code="displayModify.add"/>
						</c:when>
						<c:otherwise>
							<spring:message code="displayModify.modify"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<input type="hidden" name="displayId" value="${data.display.displayId }">
						<div class="form-group">
							<div class="form-row">
								<div class="col-md-2 mb-2" id="companyIdWrap">
									<label for="companyId"><spring:message code="displayModify.company"/></label>
									<select class="form-control" name="companyId" id="companyId" onchange="javascript:getRoomList(this);">
										<option value="0"><spring:message code="displayModify.select.company"/></option>
										<c:forEach var="company" items="${data.companyList }">
											<option ${data.display.companyId eq company.companyId ? 'selected':'' } value="${company.companyId }">${company.companyName }</option>
										</c:forEach>
									</select>
								</div>
								<c:if test="${not empty data.display }">
									<div class="col-md-2 mb-2" id="roomListWrap" >
										<label for="roomId"><spring:message code="displayModify.roomName"/></label>
										<select class="form-control" name="roomId" id="roomId">
											<option value="0"><spring:message code="displayModify.select.room"/></option>
											<c:forEach var="room" items="${data.roomList }">
												<option ${data.display.roomId eq room.roomId ? 'selected':'' } value="${room.roomId }">${room.roomName }</option>
											</c:forEach>
										</select>
									</div>
									<div class="col-md-2 mb-2" id="themeListWrap">
										<label for="themeId"><spring:message code="displayModify.theme"/></label>
										<select class="form-control" name="themeId" id="themeId">
											<option value="0"><spring:message code="displayModify.select.theme"/></option>
											<c:forEach var="theme" items="${data.themeList }">
												<option ${data.display.themeId eq theme.themeId ? 'selected':'' } value="${theme.themeId }">${theme.themeName }</option>
											</c:forEach>
										</select>
									</div>
								</c:if>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="displayTypeId"><spring:message code="displayModify.displayType"/></label>
									<select class="form-control" name="displayTypeId" id="displayTypeId">
										<option value="0"><spring:message code="displayModify.select.displayType"/></option>
										<c:forEach var="displayType" items="${data.displayTypeList }">
											<option ${data.display.displayTypeId eq displayType.displayTypeId ? 'selected':'' } value="${displayType.displayTypeId }">${displayType.displayTypeName }</option>
										</c:forEach>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="model"><spring:message code="displayModify.modelName"/></label>
									<input class="form-control" name="model" id="model" value="${data.display.model }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="osVer"><spring:message code="displayModify.os"/></label>
									<input class="form-control" name="osVer" id="osVer" value="${data.display.osVer }">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="appKey"><spring:message code="displayModify.appKey"/></label>
									<input class="form-control" name="appKey" id="appKey" value="${data.display.appKey }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select class="form-control" name="useYn" id="useYn">
										<option ${data.display.useYn eq 'Y' ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.display.useYn eq 'N' ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
								<c:if test="${not empty data.display }">
									<div class="col-md-2 mb-2">
										<label><spring:message code="displayModify.ip"/></label>
										<input class="form-control" value="${data.display.ip }" readonly="readonly">
									</div>
								</c:if>
							</div>
						</div>
				        <div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<c:choose>
									<c:when test="${empty data.display }">
										<button class="btn btn-primary" onclick="javascript:updateDisplay(); return false;"><spring:message code="common.btn.add"/></button>
									</c:when>
									<c:otherwise>
										<button class="btn btn-primary" onclick="javascript:updateDisplay(); return false;"><spring:message code="common.btn.update"/></button>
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