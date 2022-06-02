<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="resourceWrite.size.over" var="resourceWriteSizeOver"></spring:message>
<spring:message code="common.requirLogin" var="commonRequirLogin"></spring:message>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["resourceWriteSizeOver"] = '${resourceWriteSizeOver}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
</script>
<link href="${resource_path }/lib/jquery/fileupload/css/style.css"rel="stylesheet" >
<link href="${resource_path }/lib/jquery/fileupload/css/blueimp-gallery.min.css" rel="stylesheet" >
<link href="${resource_path }/lib/jquery/fileupload/css/jquery.fileupload.css" rel="stylesheet" >
<link href="${resource_path }/lib/jquery/fileupload/css/jquery.fileupload-ui.css" rel="stylesheet" >
<link href="${resource_path }/css/flatform/resourceModifyTms.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/flatform/resourceModifyTms.js?${resource_version}"></script>
</head>
<body id="page-top">
	<!-- 헤더 공통 -->
	<%@include file="/WEB-INF/views/common/header.jsp"%>
	<div id="wrapper">
		<!-- 사이드바 공통 -->
		<%@include file="/WEB-INF/views/common/sidebar.jsp"%>
		<!--// 사이드바 공통 -->
		<input type="hidden" name="returnUrl" value="${returnUrl }">
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="resourceModify.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/resource"><spring:message code="resourceModify.nav2"/></a></li>
						<li class="breadcrumb-item"><spring:message code="resourceModify.nav3"/></li>
					</ol>
					<spring:message code="resourceModify.title"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<form id="resourceUpdateForm">
							<input type="hidden" name="resourceId" value="${data.resource.resourceId }">
							<div class="form-row">
								<div class="col-md-4 mb-4" >
									<%-- <label for="find-file-btn"><spring:message code="resource.thumb"/>	</label> --%>
									<div style="padding: 0.75rem; vertical-align: middle;">
										<img id="resource-preview-image" style="max-width: 100%;" src="${file_server_host }${data.resource.resourceFileType eq 'video/mp4' ? data.resource.resourceThumbUrl : data.resource.resourceUrl}" class="uploadImage" onerror="this.src='${resource_path }/images/noImg.png'" alt="<spring:message code="resourceModify.no.file"/>"/>
										<video id="resource-preview-video" controls>
											<source type="video/mp4">
										</video>
										<br>
										<p id="resource-preview-p"></p>
										<div style="display:none;" id="upload-progressbar-div" class="progress active progress-striped">
											<div class="progress-bar" role="progressbar" aria-valuenow="0" aria-valuemin="0" aria-valuemax="100"></div>
										</div>
										<div style="margin-top: 10px;"class="btn btn-success fileinput-button">
							                	<i class="glyphicon glyphicon-plus"></i>
							                	<span id="find-file-btn"><spring:message code="resourceWrite.btn.find.file"/></span>
							                	<input id="file-to-upload" class="uploadfile" type="file" name="files[]" image-view="resource-preview-image" video-view="resource-preview-video" file-path="resource-preview-p" onchange="javascript:preview(this); return false;">
							                </div>
										<div id="example1"></div>
										<div id="status"></div>
									</div>
								</div>
								<div class="col-md-6">
									<div class="form-row">
										<div class="col-md-4 mb-2">
											<label for="companyId"><spring:message code="resource.company"/></label>
										</div>
										<div class="col-md-4 mb-2">
											<select class="form-control" name="companyId" id="companyId">
												<c:if test="${not empty data.companyIdList }">
													<c:forEach var="companyIdList" items="${data.companyIdList }">
														<option ${data.resource.companyId eq companyIdList.companyId ? 'selected' : '' } value="${companyIdList.companyId }">${companyIdList.companyName }</option>
													</c:forEach>
												</c:if>
											</select>
										</div>
									</div>
									<div class="form-row">
										<div class="col-md-4 mb-1">
											<label for="resourceLangType"><spring:message code="resource.lang.type"/></label>
										</div>
										<div class="col-md-4 mb-1">
											<select class="form-control" name="resourceLangType" id="resourceLangType">
												<option ${data.resource.resourceLangType eq 'common' ? 'selected' : '' } value="common"><spring:message code="resource.lang.common"/></option>
												<option ${data.resource.resourceLangType eq 'ko' ? 'selected' : '' } value="ko"><spring:message code="common.lang.ko"/></option>
												<option ${data.resource.resourceLangType eq 'us' ? 'selected' : '' } value="us"><spring:message code="common.lang.us"/></option>
												<option ${data.resource.resourceLangType eq 'cn' ? 'selected' : '' } value="cn"><spring:message code="common.lang.cn"/></option>
												<option ${data.resource.resourceLangType eq 'jp' ? 'selected' : '' } value="jp"><spring:message code="common.lang.jp"/></option>
											</select>
										</div>
									</div>
									<div class="form-row">
										<div class="col-md-4 mb-2">
											<label for="resourceAlias"><spring:message code="resourceWrite.file.alias"/></label>
										</div>
										<div class="col-md-4 mb-2">
											<input name="resourceAlias" id="resourceAlias" type="text" class="form-control" value="${data.resource.resourceAlias }">
										</div>
									</div>
									<div class="form-row">
										<div class="col-md-4 mb-2">
											<label for="resourceTypeName"><spring:message code="resource.view.type"/></label>
										</div>
										<div class="col-md-4 mb-2">
											<!-- 뷰 타입은 변경 불가 -->
											<%-- <select class="form-control" name="typeCode" id="typeCode">
												<c:if test="${not empty data.resourceTypeList }">
													<c:forEach var="resourceType" items="${data.resourceTypeList }">
														<option ${data.resource.typeCode eq resourceType.typeCode ? 'selected' : '' } value="${resourceType.typeCode }">${resourceType.resourceTypeName }</option>
													</c:forEach>
												</c:if>
											</select> --%>
											<input name="resourceTypeName" id="resourceTypeName" type="text" class="form-control" value="${data.resource.resourceTypeName }" readonly>
										</div>
									</div>
									<div class="form-row">
										<div class="col-md-4 mb-1">
											<label for="useYn"><spring:message code="common.useYn"/></label>
										</div>
										<div class="col-md-4 mb-1">
											<select class="form-control" name="useYn" id="useYn">
												<option ${data.resource.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
												<option ${data.resource.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
											</select>
										</div>
									</div>
								</div>
							</div>
						</form>
						<div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<button class="btn btn-primary" onclick="javascript:updateResource(); return false;"><spring:message code="common.btn.update"/></button>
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