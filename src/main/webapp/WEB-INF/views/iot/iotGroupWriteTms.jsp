<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="common.use" 					var="commonUse"></spring:message>
<spring:message code="common.notUse" 				var="commonNotUse"></spring:message>
<spring:message code="iot.company.choice.msg"		var="iotCompanyChoiceMsg"/>
<spring:message code="iot.room.choice.msg"			var="iotRoomChoiceMsg"/>
<spring:message code="iotGroup.insert.code"			var="iotGroupInsertCode"/>
<spring:message code="iotGroup.insert.count"		var="iotGroupInsertCount"/>
<spring:message code="iot.number.only"				var="iotNumberOnly"/>
<spring:message code="iotGroup.insert.name.default"	var="iotGroupInsertNameDefault"/>
<spring:message code="iotGroup.insert.name.ko"		var="iotGroupInsertNameKo"/>
<spring:message code="iotGroup.insert.name.us"		var="iotGroupInsertNameUs"/>
<spring:message code="iotGroup.insert.name.cn"		var="iotGroupInsertNameCn"/>
<spring:message code="iotGroup.insert.name.jp"		var="iotGroupInsertNameJp"/>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["commonUse"] 					= '${commonUse}';
_MULTILANG["commonNotUse"] 					= '${commonNotUse}';
_MULTILANG["iotCompanyChoiceMsg"] 			= '${iotCompanyChoiceMsg}';
_MULTILANG["iotRoomChoiceMsg"] 				= '${iotRoomChoiceMsg}';
_MULTILANG["iotGroupInsertCode"] 			= '${iotGroupInsertCode}';
_MULTILANG["iotGroupInsertCount"] 			= '${iotGroupInsertCount}';
_MULTILANG["iotNumberOnly"] 				= '${iotNumberOnly}';
_MULTILANG["iotGroupInsertNameDefault"] 	= '${iotGroupInsertNameDefault}';
_MULTILANG["iotGroupInsertNameKo"] 			= '${iotGroupInsertNameKo}';
_MULTILANG["iotGroupInsertNameUs"] 			= '${iotGroupInsertNameUs}';
_MULTILANG["iotGroupInsertNameCn"] 			= '${iotGroupInsertNameCn}';
_MULTILANG["iotGroupInsertNameJp"] 			= '${iotGroupInsertNameJp}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/iot/iotGroupWriteTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/iot/iotGroupWriteTms.js?${resource_version}"></script>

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
						<li class="breadcrumb-item"><a href="/iot/groups"><spring:message code="iot.group.manage"/></a></li>
						<c:choose>
							<c:when test="${empty data.iotGroup }">
								<li class="breadcrumb-item active"><spring:message code="iotGroup.add.group"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item active"><spring:message code="iotGroup.modify.group"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.iotGroup }">
							<spring:message code="iotGroup.add.group"/>
						</c:when>
						<c:otherwise>
							<spring:message code="iotGroup.modify.group"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<input type="hidden" name="iotGroupId" value="${data.iotGroup.iotGroupId }">
						<div class="form-group">
							<div class="form-row" id="companyIdWrap">
								<div class="col-md-2 mb-2">
									<label for="companyId"><spring:message code="iot.company"/></label>
									<select class="form-control" name="companyId" id="companyId">
										<option value="0"><spring:message code="iot.company.choice"/></option>
										<c:forEach var="companyList" items="${data.companyList }">
											<option ${data.iotGroup.companyId eq companyList.companyId ? 'selected':'' } value="${companyList.companyId }">${companyList.companyName }</option>
										</c:forEach>
									</select>
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="iotGroupCode"><spring:message code="iotGroup.group.code"/></label>
									<input maxlength="20" name="iotGroupCode" id="iotGroupCode" type="text" class="form-control" value="${data.iotGroup.iotGroupCode }" placeholder="<spring:message code="iotGroup.insert.code"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotGroupCount"><spring:message code="iot.group.allow.count"/></label>
									<c:choose>
										<c:when test="${empty data.iotGroup }">
											<input maxlength="20" name="iotGroupCount" id="iotGroupCount" type="text" class="form-control" value="" placeholder="<spring:message code="iotGroup.insert.count"/>">
										</c:when>
										<c:otherwise>
											<input maxlength="20" name="iotGroupCount" id="iotGroupCount" type="text" class="form-control" value="${data.iotGroup.iotGroupCount }" placeholder="<spring:message code="iotGroup.insert.count"/>"  readonly>
										</c:otherwise>
									</c:choose>
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="iotGroupNameDefault"><spring:message code="iotGroup.name.default"/></label>
									<input maxlength="20" name="iotGroupNameDefault" id="iotGroupNameDefault" type="text" class="form-control" value="${data.iotGroup.iotGroupNameDefault }" placeholder="<spring:message code="iotGroup.insert.name.default"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotGroupNameKo"><spring:message code="iotGroup.name.ko"/></label>
									<input maxlength="20" name="iotGroupNameKo" id="iotGroupNameKo" type="text" class="form-control" value="${data.iotGroup.iotGroupNameKo }" placeholder="<spring:message code="iotGroup.insert.name.ko"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotGroupNameUs"><spring:message code="iotGroup.name.us"/></label>
									<input maxlength="20" name="iotGroupNameUs" id="iotGroupNameUs" type="text" class="form-control" value="${data.iotGroup.iotGroupNameUs }" placeholder="<spring:message code="iotGroup.insert.name.us"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotGroupNameCn"><spring:message code="iotGroup.name.cn"/></label>
									<input maxlength="20" name="iotGroupNameCn" id="iotGroupNameCn" type="text" class="form-control" value="${data.iotGroup.iotGroupNameCn }" placeholder="<spring:message code="iotGroup.insert.name.cn"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotGroupNameJp"><spring:message code="iotGroup.name.jp"/></label>
									<input maxlength="20" name="iotGroupNameJp" id="iotGroupNameJp" type="text" class="form-control" value="${data.iotGroup.iotGroupNameJp }" placeholder="<spring:message code="iotGroup.insert.name.jp"/>">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select class="form-control" name="useYn" id="useYn">
										<option ${data.iotGroup.useYn eq 'Y' ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.iotGroup.useYn eq 'N' ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
							</div>
						</div>
				        <div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<c:choose>
									<c:when test="${empty data.iotGroup }">
										<button class="btn btn-primary" onclick="javascript:updateGroup(); return false;"><spring:message code="common.btn.add"/></button>
									</c:when>
									<c:otherwise>
										<button class="btn btn-primary" onclick="javascript:updateGroup(); return false;"><spring:message code="common.btn.update"/></button>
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