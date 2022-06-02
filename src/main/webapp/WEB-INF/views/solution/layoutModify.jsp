<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<spring:message code="layoutModify.template.name.wrong" var="layoutModifTemplateNameWrong"/>
<spring:message code="layoutModify.template.code.wrong" var="layoutModifyTemplateCodeWrong"/>
<spring:message code="layoutModify.template.code.space.wrong" var="layoutModifyTemplateCodeSpaceWrong"/>
<spring:message code="layoutModify.template.data.wrong" var="layoutModifyTemplateDataWrong"/>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["layoutModifTemplateNameWrong"] = '${layoutModifTemplateNameWrong}';
_MULTILANG["layoutModifyTemplateCodeWrong"] = '${layoutModifyTemplateCodeWrong}';
_MULTILANG["layoutModifyTemplateCodeSpaceWrong"] = '${layoutModifyTemplateCodeSpaceWrong}';
_MULTILANG["layoutModifyTemplateDataWrong"] = '${layoutModifyTemplateDataWrong}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
</script>
<link href="${resource_path }/css/solution/layoutModify.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/solution/layoutModify.js?${resource_version}"></script>

</head>
<body id="page-top">
	<!-- 헤더 공통 -->
	<%@include file="/WEB-INF/views/common/header.jsp"%>
	<div id="wrapper">
		<!-- 사이드바 공통 -->
		<%@include file="/WEB-INF/views/common/sidebar.jsp"%>
		<input type="hidden" name="returnUrl" value="${returnUrl }">
		<!--// 사이드바 공통 -->
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="layoutModify.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/layouts"><spring:message code="layoutModify.nav2"/></a></li>
						<c:choose>
							<c:when test="${empty data.layout.layoutTemplateId }">
								<li class="breadcrumb-item"><spring:message code="layoutModify.nav3"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item"><spring:message code="layoutModify.nav4"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.layout.layoutTemplateId }">
							<spring:message code="layoutModify.title1"/>
						</c:when>
						<c:otherwise>
							<spring:message code="layoutModify.title2"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<input type="hidden" name="layoutTemplateId" value="${data.layout.layoutTemplateId }">
						<div class="form-row">
							<div class="col-md-2 mb-2" >
								<label for="resourceAlias"><spring:message code="layout.name.default"/></label>
								<input name="layoutTemplateNameDefault" type="text" class="form-control" maxlength="40" value="${data.layout.layoutTemplateNameDefault }">
							</div>
							<div class="col-md-2 mb-2" >
								<label for="resourceAlias"><spring:message code="layout.name.ko"/></label>
								<input name="layoutTemplateNameKo" type="text" class="form-control" maxlength="40" value="${data.layout.layoutTemplateNameKo }">
							</div>
							<div class="col-md-2 mb-2" >
								<label for="resourceAlias"><spring:message code="layout.name.us"/></label>
								<input name="layoutTemplateNameUs" type="text" class="form-control" maxlength="40" value="${data.layout.layoutTemplateNameUs }">
							</div>
							<div class="col-md-2 mb-2" >
								<label for="resourceAlias"><spring:message code="layout.name.cn"/></label>
								<input name="layoutTemplateNameCn" type="text" class="form-control" maxlength="40" value="${data.layout.layoutTemplateNameCn }">
							</div>
							<div class="col-md-2 mb-2" >
								<label for="resourceAlias"><spring:message code="layout.name.jp"/></label>
								<input name="layoutTemplateNameJp" type="text" class="form-control" maxlength="40" value="${data.layout.layoutTemplateNameJp }">
							</div>
							<div class="col-md-2 mb-2">
								<label for="resourceAlias"><spring:message code="layout.type.code"/></label>
								<input maxlength="10" name="layoutTemplateCode" type="text" class="form-control" maxlength="10" value="${data.layout.layoutTemplateCode }">
							</div>
							<div class="col-md-2 mb-2">
								<label for="layoutTemplatePageType"><spring:message code="layout.page.type"/></label>
								<select class="form-control" name="layoutTemplatePageType" id="layoutTemplatePageType">
									<option ${data.layout.layoutTemplatePageType eq 'default' ? 'selected' : '' } value="default"><spring:message code="layout.page.default"/></option>
									<option ${data.layout.layoutTemplatePageType eq 'slider' ? 'selected' : '' } value="slider"><spring:message code="layout.page.slide"/></option>
								</select>
							</div>
							<div class="col-md-2 mb-2">
								<label for="useYn"><spring:message code="common.useYn"/></label>
								<select class="form-control" name="useYn" id="useYn">
									<option ${data.layout.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
									<option ${data.layout.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
								</select>
							</div>
						</div>
						<div class="form-row">
							<div class="col-md-12 mb-2">
								<label for="typeCode">JSON TEMPLATE DATA</label>
								<textarea id="layoutTemplateData" name="layoutTemplateData" class="form-control" rows="20">${data.layout.layoutTemplateData }</textarea>
							</div>
						</div>
						<div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<c:choose>
									<c:when test="${empty data.layout.layoutTemplateId}">
										<button class="btn btn-primary" onclick="javascript:updateLayout(); return false;"><spring:message code="common.btn.add"/></button>
									</c:when>
									<c:otherwise>
										<button class="btn btn-primary" onclick="javascript:updateLayout(); return false;"><spring:message code="common.btn.update"/></button>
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