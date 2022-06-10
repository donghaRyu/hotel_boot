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
<script src="${resource_path }/js/shopping/productModify.js?${resource_version}"></script>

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
						<li class="breadcrumb-item">쇼핑 관리</li>
						<li class="breadcrumb-item"><a href="/shopping/products">상품 정보</a></li>
						<c:choose>
							<c:when test="${empty data.product }">
								<li class="breadcrumb-item active">상품 정보 등록</li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item active">상품 정보 변경</li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.product }">
							상품 정보 등록
						</c:when>
						<c:otherwise>
							상품 정보 변경
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<input type="hidden" name="productId" value="${data.product.productId }">
						<div class="form-group">
							<div class="form-row" id="roomPositionInfoWrap">
								<div class="col-md-2 mb-2">
									<label for="companyId"><spring:message code="roomModify.company"/></label>
									<select class="form-control" name="companyId" id="companyId">
										<option value="0"><spring:message code="roomModify.select.company"/></option>
										<c:forEach var="companyIdList" items="${company.companyIdList }">
											<option ${data.product.companyId eq companyIdList.companyId ? 'selected':'' } value="${companyIdList.companyId }">${companyIdList.companyName }</option>
										</c:forEach>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="companyId"><spring:message code="roomModify.company"/></label>
									<select class="form-control" name="categoryId" id="categoryId">
										<option value="0">카테고리를 선택하세요</option>
										<c:forEach var="categoryList" items="${category.categoryList }">
											<option ${data.product.categoryId eq categoryList.categoryId ? 'selected':'' } value="${categoryList.categoryId }">${categoryList.categoryName }</option>
										</c:forEach>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="productCode">상품 코드</label>
									<input maxlength="20" name="productCode" id="productCode" type="text" class="form-control" value="${data.product.productCode }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="productNameDefault">상품명 기본</label>
									<input maxlength="20" name="productNameDefault" id="productNameDefault" type="text" class="form-control" value="${data.product.productNameDefault }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="productNameKo">상품명 한국어</label>
									<input maxlength="20" name="productNameKo" id="productNameKo" type="text" class="form-control" value="${data.product.productNameKo }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="productNameUs">상품명 영어</label>
									<input maxlength="20" name="productNameUs" id="productNameUs" type="text" class="form-control" value="${data.product.productNameUs }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="productNameCn">상품명 중국어</label>
									<input maxlength="20" name="productNameCn" id="productNameCn" type="text" class="form-control" value="${data.product.productNameCn }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="productNameJp">상품명 일본어</label>
									<input maxlength="20" name="productNameJp" id="productNameJp" type="text" class="form-control" value="${data.product.productNameJp }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="productDetailDefault">상품설명 기본</label>
									<input maxlength="20" name="productDetailDefault" id="productDetailDefault" type="text" class="form-control" value="${data.product.productDetailDefault }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="productDetailKo">상품설명 한국어</label>
									<input maxlength="20" name="productDetailKo" id="productDetailKo" type="text" class="form-control" value="${data.product.productDetailKo }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="productDetailUs">상품설명 영어</label>
									<input maxlength="20" name="productDetailUs" id="productDetailUs" type="text" class="form-control" value="${data.product.productDetailUs }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="productDetailCn">상품설명 중국어</label>
									<input maxlength="20" name="productDetailCn" id="productDetailCn" type="text" class="form-control" value="${data.product.productDetailCn }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="productDetailJp">상품설명 일본어</label>
									<input maxlength="20" name="productDetailJp" id="productDetailJp" type="text" class="form-control" value="${data.product.productDetailJp }" placeholder="<spring:message code="roomModify.ph.roomName"/>">
								</div>
								<div class="col-md-2 mb-2">
									<label for="useYn">상품 매진 여부</label>
									<select class="form-control" name="soldOutYn" id="soldOutYn">
										<option ${data.product.productSoldOutYn eq 'N' ? 'selected':'' } value="N">판매 가능</option>
										<option ${data.product.productSoldOutYn eq 'Y' ? 'selected':'' } value="Y">매진</option>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select class="form-control" name="useYn" id="useYn">
										<option ${data.product.useYn eq 'Y' ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.product.useYn eq 'N' ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
				
							</div>
						</div>
				        <div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<c:choose>
									<c:when test="${empty data.product }">
										<button class="btn btn-primary" onclick="javascript:updateproduct(); return false;"><spring:message code="common.btn.add"/></button>
									</c:when>
									<c:otherwise>
										<button class="btn btn-primary" onclick="javascript:updateproduct(); return false;"><spring:message code="common.btn.update"/></button>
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