<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="common.wrong.file" var="commonWrongFile"/>
<spring:message code="releaseWrite.wrong.version" var="releaseWriteWrongVersion"/>
<spring:message code="releaseWrite.space.wrong.version" var="releaseWriteSpaceWrongVersion"/>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<spring:message code="release.no.file" var="releaseNoFile"/>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["commonWrongFile"] = '${commonWrongFile}';
_MULTILANG["releaseWriteWrongVersion"] = '${releaseWriteWrongVersion}';
_MULTILANG["releaseWriteSpaceWrongVersion"] = '${releaseWriteSpaceWrongVersion}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["releaseNoFile"] = '${releaseNoFile}';
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/solution/releaseWrite.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
<script src="${resource_path }/js/solution/releaseWrite.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="releaseWrite.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/release"><spring:message code="releaseWrite.nav2"/></a></li>
						<c:choose>
							<c:when test="${empty data.release.appReleaseId }">
								<li class="breadcrumb-item"><spring:message code="releaseWrite.nav3"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item"><spring:message code="releaseWrite.nav4"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.release.appReleaseId }">
							<spring:message code="releaseWrite.title1"/>
						</c:when>
						<c:otherwise>
							<spring:message code="releaseWrite.title2"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<form id="releaseUpdateForm">
							<%-- <input type="hidden" name="appReleaseId" value="${not empty data.release ? data.release.appReleaseId : 0}"> --%>
							<input type="hidden" name="appReleaseId" value="${data.release.appReleaseId}" ${empty data.release ? 'disabled' : ''}>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="companyId"><spring:message code="releaseWrite.select.company"/></label>
									<select name="companyId" id="companyId" aria-controls="dataTable" class="form-control">
										<c:forEach var="companyIdList" items="${data.companyIdList }">
											<option ${companyIdList.companyId eq data.release.companyId ? 'selected':'' } value="${companyIdList.companyId }">${companyIdList.companyName }</option>
										</c:forEach>
									</select>
								</div>
								<div class="col-md-2.1 mb-2.1">
									<label for="appReleaseFile"><spring:message code="releaseWrite.select.file"/></label>
									<div class="filebox">
										<input id="uploadName" class="uploadName" value="<spring:message code="releaseWrite.ph.select.file"/>" disabled="disabled">
										<label title="<spring:message code="releaseWrite.select.file"/>" for="appReleaseFile"><spring:message code="releaseWrite.btn.find"/><img src="/resources/images/icon/icon_search_white.png"/></label>
										<input type="file" id="appReleaseFile" name="appReleaseFile" class="upload-hidden" onchange="javascript:setReleaseFileName(this,'uploadName');">
									</div>
								</div>
								<div class="col-md-2 mb-2">
									<label for="appReleaseFileName"><spring:message code="release.file.name"/></label>
									<input name="appReleaseFileName" id="appReleaseFileName" class="form-control" autocomplete="off" readonly="readonly" value="${data.release.appReleaseFileName }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="appReleaseFileSize"><spring:message code="release.file.size"/></label>
									<input name="appReleaseFileSize" id="appReleaseFileSize" class="form-control" autocomplete="off" readonly="readonly" value="${data.release.appReleaseFileSize }">
								</div>
								<div class="col-md-3 mb-3">
									<label for="appReleaseFileRealPath"><spring:message code="releaseWrite.file.path"/></label>
									<input name="appReleaseFileRealPath" id="appReleaseFileRealPath" class="form-control" autocomplete="off" readonly="readonly" value="${data.release.appReleaseFileRealPath }">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="appTypeId">앱 타입을 선택 하세요</label>
									<select name="appTypeId" id="appTypeId" aria-controls="dataTable" class="form-control">
										<c:forEach var="appType" items="${data.appTypeList }">
											<option ${data.release.appTypeId eq appType.appTypeId ? 'selected' : '' } value="${appType.appTypeId }" >${appType.appTypeName }</option>
										</c:forEach>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="appReleaseFileType">파일 타입을 선택 하세요</label>
									<select name="appReleaseFileType" id="appReleaseFileType" aria-controls="dataTable" class="form-control">
										<option ${data.release.appReleaseFileType eq "A" ? 'selected':'A' } value="A"><spring:message code="release.android.apk"/></option>
										<option ${data.release.appReleaseFileType eq "B" ? 'selected':'B' } value="B"><spring:message code="release.ios.ipa"/></option>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="appReleaseForceFlag"><spring:message code="releaseWrite.select.setup.type"/></label>
									<select name="appReleaseForceFlag" id="appReleaseForceFlag" aria-controls="dataTable" class="form-control">
										<option ${data.release.appReleaseForceFlag eq 'Y' ? 'selected' : '' } value="Y" ><spring:message code="release.setup.auto"/></option>
										<option ${data.release.appReleaseForceFlag eq 'N' ? 'selected' : '' } value="N" ><spring:message code="release.setup.confirm"/></option>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select name="useYn" id="useYn" aria-controls="dataTable" class="form-control">
										<option ${data.release.useYn eq "Y" ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.release.useYn eq "N" ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="appReleaseVersion"><spring:message code="release.version"/></label>
									<input maxlength="10" name="appReleaseVersion" id="appReleaseVersion" class="form-control" value="${data.release.appReleaseVersion }">
								</div>
							</div>
							<br>
							<div class="form-row">
								<div class="col-md-12 mb-12 center-block">
									<c:choose>
										<c:when test="${empty data.release.appReleaseId }">
											<button class="btn btn-primary" type="button" onclick="javascript:updateRelease(); return false;"><spring:message code="common.btn.add"/></button>
										</c:when>
										<c:otherwise>
											<button class="btn btn-primary" type="button" onclick="javascript:updateRelease(); return false;"><spring:message code="common.btn.update"/></button>
										</c:otherwise>
									</c:choose>
									<button class="btn btn-warning" onclick="javascript:moveToReutrnUrl(); return false;"><spring:message code="common.btn.cancel"/></button>
								</div>
							</div>
						</form>
					</div>
					<div style="display:none;" id="upload-progressbar-div" class="progress active progress-striped">
						<div class="progress-bar" role="progressbar" aria-valuenow="0" aria-valuemin="0" aria-valuemax="100"></div>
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
</html>