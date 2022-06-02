<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="multiLangModify.no.code" var="multiLangModifyNoCode"/>
<spring:message code="multiLangModify.no.code.space" var="multiLangModifyNoCodeSpace"/>
<spring:message code="multiLangModify.no.default" var="multiLangModifyNoDefault"/>
<spring:message code="multiLangModify.no.ko" var="multiLangModifyNoKo"/>
<spring:message code="multiLangModify.no.us" var="multiLangModifyNoUs"/>
<spring:message code="multiLangModify.no.cn" var="multiLangModifyNoCn"/>
<spring:message code="multiLangModify.no.jp" var="multiLangModifyNoJp"/>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["multiLangModifyNoCode"] = '${multiLangModifyNoCode}';
_MULTILANG["multiLangModifyNoCodeSpace"] = '${multiLangModifyNoCodeSpace}';
_MULTILANG["multiLangModifyNoDefault"] = '${multiLangModifyNoDefault}';
_MULTILANG["multiLangModifyNoKo"] = '${multiLangModifyNoKo}';
_MULTILANG["multiLangModifyNoUs"] = '${multiLangModifyNoUs}';
_MULTILANG["multiLangModifyNoCn"] = '${multiLangModifyNoCn}';
_MULTILANG["multiLangModifyNoJp"] = '${multiLangModifyNoJp}';
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/solution/multiLangModify.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
<script src="${resource_path }/js/solution/multiLangModify.js?${resource_version}"></script>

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
						<li class="breadcrumb-item"><spring:message code="multiLangModify.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/multiLangs"><spring:message code="multiLangModify.nav2"/></a></li>
						<c:choose>
							<c:when test="${empty data.multiLang}">
								<li class="breadcrumb-item"><spring:message code="multiLangModify.nav3"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item"><spring:message code="multiLangModify.nav4"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.multiLang}">
							<spring:message code="multiLangModify.title1"/>
						</c:when>
						<c:otherwise>
							<spring:message code="multiLangModify.title2"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<form id="multiLangUpdateForm">
							<input type="hidden" name="multiLangId" value="${data.multiLang.multiLangId}">
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="multiLangCode"><spring:message code="multiLangModify.code"/></label>
									<input name="multiLangCode" id="multiLangCode" class="form-control" maxlength="50" value="${data.multiLang.multiLangCode }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="multiLangDefault"><spring:message code="multiLangModify.default"/></label>
									<input name="multiLangDefault" id="multiLangDefault" class="form-control" maxlength="128" value="${data.multiLang.multiLangDefault }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="multiLangKo"><spring:message code="multiLangModify.ko"/></label>
									<input name="multiLangKo" id="multiLangKo" class="form-control" maxlength="128" value="${data.multiLang.multiLangKo }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="multiLangUs"><spring:message code="multiLangModify.us"/></label>
									<input name="multiLangUs" id="multiLangUs" class="form-control" maxlength="128" value="${data.multiLang.multiLangUs }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="multiLangCn"><spring:message code="multiLangModify.cn"/></label>
									<input name="multiLangCn" id="multiLangCn" class="form-control" maxlength="128" value="${data.multiLang.multiLangCn }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="multiLangJp"><spring:message code="multiLangModify.jp"/></label>
									<input name="multiLangJp" id="multiLangJp" class="form-control" maxlength="128" value="${data.multiLang.multiLangJp }">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="multiLangType"><spring:message code="multiLangModify.type"/></label>
									<select name="multiLangType" id="multiLangType" aria-controls="dataTable" class="form-control">
										<option ${data.multiLang.multiLangType eq "A" ? 'selected':'A' } value="A"><spring:message code="multiLangModify.type.ui"/></option>
										<option ${data.multiLang.multiLangType eq "B" ? 'selected':'B' } value="B"><spring:message code="multiLangModify.type.msg"/></option>
										<option ${data.multiLang.multiLangType eq "C" ? 'selected':'C' } value="C"><spring:message code="multiLangModify.type.stb"/></option>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select name="useYn" id="useYn" aria-controls="dataTable" class="form-control">
										<option ${data.multiLang.useYn eq "Y" ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.multiLang.useYn eq "N" ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
							</div>
							<br>
							<div class="form-row">
								<div class="col-md-12 mb-12 center-block">
									<button class="btn btn-primary" onclick="javascript:updateMultiLang(); return false;">
										<c:choose>
											<c:when test="${empty data.multiLang.multiLangId }">
												<spring:message code="common.btn.add"/>
											</c:when>
											<c:otherwise>
												<spring:message code="common.btn.update"/>
											</c:otherwise>
										</c:choose>
									</button>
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