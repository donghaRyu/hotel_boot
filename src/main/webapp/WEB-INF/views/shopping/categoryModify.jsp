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
<script src="${resource_path }/js/shopping/categoryModify.js?${resource_version}"></script>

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
		<!--// returnUrl -->
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="shopping.shopping.manage"/></li>
						<li class="breadcrumb-item"><a href="/rooms"><spring:message code="shopping.category"/></a></li>
						<c:choose>
							<c:when test="${empty data.category }">
								<li class="breadcrumb-item active"><spring:message code="shopping.category"/> <spring:message code="registration"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item active"><spring:message code="shopping.category"/> <spring:message code="modify"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.category }">
							<spring:message code="shopping.category"/> <spring:message code="registration"/>
						</c:when>
						<c:otherwise>
							<spring:message code="shopping.category"/> <spring:message code="modify"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<input type="hidden" name="categoryId" value="${data.category.categoryId }">
						<input type="hidden" name="companyId" value="${companyId }">
						<input type="hidden" name="lang" value="${lang }">
						<div class="form-group">
							<div class="form-row" id="roomPositionInfoWrap">
								<c:if test="${accountTypeId == 1 }">
								<div class="col-md-2 mb-2">
									<label for="companyId"><spring:message code="roomModify.company"/></label>
									<select class="form-control" name="companyId" id="companyId">
										<option value="0"><spring:message code="roomModify.select.company"/></option>
										<c:forEach var="companyIdList" items="${company.companyIdList }">
											<option ${data.category.companyId eq companyIdList.companyId ? 'selected':'' } value="${companyIdList.companyId }">${companyIdList.companyName }</option>
										</c:forEach>
									</select>
								</div>
								</c:if>
								<div class="col-md-2 mb-2">
									<label for="roomName" value="카테고리 코드"><spring:message code="shopping.category.code"/></label>
									<input maxlength="20" name="categoryCode" id="categoryCode" type="text" class="form-control" value="${data.category.categoryCode }" placeholder="">
								</div>
								<c:choose>
								<c:when test="${lang == 'ko' }">
									<div class="col-md-2 mb-2">
										<label for="roomName" value="카테고리 한국어"><spring:message code="shopping.category.name"/></label>
										<input maxlength="20" name="categoryNameKo" id="categoryNameKo" type="text" class="form-control" value="${data.category.categoryNameKo }" placeholder="">
									</div>
								</c:when>
								<c:when test="${lang == 'us' }">
									<div class="col-md-2 mb-2">
										<label for="roomName" value="카테고리 영어"><spring:message code="shopping.category.name"/></label>
										<input maxlength="20" name="categoryNameUs" id="categoryNameUs" type="text" class="form-control" value="${data.category.categoryNameUs }" placeholder="">
									</div>
								</c:when>
								<c:when test="${lang == 'cn' }">
									<div class="col-md-2 mb-2">
										<label for="roomName" value="카테고리 중국어"><spring:message code="shopping.category.name"/></label>
										<input maxlength="20" name="categoryNameCn" id="categoryNameCn" type="text" class="form-control" value="${data.category.categoryNameCn }" placeholder="">
									</div>
								</c:when>
								<c:when test="${lang == 'jp' }">
									<div class="col-md-2 mb-2">
										<label for="roomName" value="카테고리 일본어"><spring:message code="shopping.category.name"/></label>
										<input maxlength="20" name="categoryNameJp" id="categoryNameJp" type="text" class="form-control" value="${data.category.categoryNameJp }" placeholder="">
									</div>
								</c:when>
								<c:otherwise>
									<div class="col-md-2 mb-2">
										<label for="roomName" value="카테고리 기본명"><spring:message code="shopping.category.name"/></label>
										<input maxlength="20" name="categoryNameDefault" id="categoryNameDefault" type="text" class="form-control" value="${data.category.categoryNameDefault }" placeholder="">
									</div>
								</c:otherwise>
								</c:choose>

								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select class="form-control" name="useYn" id="useYn">
										<option ${data.category.useYn eq 'Y' ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.category.useYn eq 'N' ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
				
							</div>
						</div>
				        <div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<c:choose>
									<c:when test="${empty data.category }">
										<button class="btn btn-primary" onclick="javascript:updateCategory(); return false;"><spring:message code="common.btn.add"/></button>
									</c:when>
									<c:otherwise>
										<button class="btn btn-primary" onclick="javascript:updateCategory(); return false;"><spring:message code="common.btn.update"/></button>
									</c:otherwise>
								</c:choose>
								<button class="btn btn-warning" onclick="javascript:moveToReutrnUrl(); return false;"><spring:message code="common.btn.cancel"/></button>
							</div>
						</div>
					</div>
					<div class="card-footer small text-muted"></div>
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