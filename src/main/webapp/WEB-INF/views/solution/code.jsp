<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="code.type.name.wrong" var="codeTypeNameWrong"></spring:message>
<spring:message code="code.type.name.space.wrong" var="codeTypeNameSpaceWrong"></spring:message>
<spring:message code="code.type.code.wrong" var="codeTypeCodeWrong"></spring:message>
<spring:message code="code.type.code.space.wrong" var="codeTypeCodeSpaceWrong"></spring:message>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["codeTypeNameWrong"] = '${codeTypeNameWrong}';
_MULTILANG["codeTypeNameSpaceWrong"] = '${codeTypeNameSpaceWrong}';
_MULTILANG["codeTypeCodeWrong"] = '${codeTypeCodeWrong}';
_MULTILANG["codeTypeCodeSpaceWrong"] = '${codeTypeCodeSpaceWrong}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/solution/code.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/solution/code.js?${resource_version}"></script>

</head>
<body id="page-top">
	<!-- 헤더 공통 -->
	<%@include file="/WEB-INF/views/common/header.jsp"%>
	<div id="wrapper">
		<!-- 사이드바 공통 -->
		<%@include file="/WEB-INF/views/common/sidebar.jsp"%>
		<!--// 사이드바 공통 -->
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="code.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/codes"><spring:message code="code.nav2"/></a></li>
					</ol>
					<spring:message code="code.nav2"/>
				</div>
				<!-- 관리자 계정 타입 -->
				<div class="board-cards">
					<div class="card mb-3 code-card-body" id="accountTypeList">
						<div class="card-header"><i class="fas fa-table"></i> 관리자 계정 타입 코드 목록</div>
						<div class="card-body">
							<div class="dataTables_wrapper dt-bootstrap4">
								<table class="table custom-table table-hover">
									<thead>
										<tr>
											<th>관리자 계정 타입 코드</th>
											<th>관리자 계정 타입 기본</th>
											<th>관리자 계정 타입 한국어</th>
											<th>관리자 계정 타입 영어</th>
											<th>관리자 계정 타입 중국어</th>
											<th>관리자 계정 타입 일본어</th>
											<th><spring:message code="common.registerDate"/></th>
											<th><spring:message code="common.useYn"/></th>
											<th></th>
										</tr>
									</thead>
									<tbody id="tbody-accountTypeList">
										<c:choose>
											<c:when test="${not empty data.accountTypeList}">
												<c:forEach var="accountType" items="${data.accountTypeList}">
													<tr id="${accountType.accountTypeId}">
														<td class="code-input-td">
															<input adept-param="false" name="accountTypeCode" type="text" class="form-control" value="${accountType.accountTypeCode }" readonly>
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="accountTypeNameDefault" type="text" class="form-control" value="${accountType.accountTypeNameDefault }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="accountTypeNameKo" type="text" class="form-control" value="${accountType.accountTypeNameKo }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="accountTypeNameUs" type="text" class="form-control" value="${accountType.accountTypeNameUs }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="accountTypeNameCn" type="text" class="form-control" value="${accountType.accountTypeNameCn }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="accountTypeNameJp" type="text" class="form-control" value="${accountType.accountTypeNameJp }">
														</td>
														<td class="code-date-td">
															<fmt:formatDate value="${accountType.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" />
														</td>
														<td class="code-select-td">
															<select adept-param="true" name="useYn" aria-controls="dataTable" class="form-control">
																<option ${accountType.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
																<option ${accountType.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
															</select>
														</td>
														<td class="code-button-td">
															<input adept-param="true" type="hidden" name="accountTypeId" value="${accountType.accountTypeId}">
															<button class="btn btn-primary" onclick="javascript:updateType('tbody-accountTypeList',${accountType.accountTypeId},'/code/accountType'); return false;"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
															<button class="btn btn-warning" onclick="javascript:removeType('accountTypeId',${accountType.accountTypeId},'/code/accountType'); return false;"><spring:message code="common.btn.delete"/><img class="image_icon" src="/resources/images/icon/icon_delete_black.png"/></button>
														</td>
													</tr>
												</c:forEach>
											</c:when>
											<c:otherwise>
												<tr>
													<td class="noData" colspan="9">
														<img src="${resource_path }/images/icon/nodata.png">
													</td>
												</tr>
											</c:otherwise>
										</c:choose>
									</tbody>
								</table>
							</div>
							<div class="form-row" id="account-type-form">
								<div class="col-md-2 mb-2">
									<label for="accountTypeCode">관리자 계정 타입 코드</label>
									<input adept-param="true" black-check="true" maxlength="10" name="accountTypeCode" id="accountTypeCode" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="accountTypeNameDefault">관리자 계정 타입 기본</label>
									<input adept-param="true" black-check="false" maxlength="20" name="accountTypeNameDefault" id="accountTypeNameDefault" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="accountTypeNameKo">관리자 계정 타입 한국어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="accountTypeNameKo" id="accountTypeNameKo" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="accountTypeNameUs">관리자 계정 타입 영어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="accountTypeNameUs" id="accountTypeNameUs" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="accountTypeNameCn">관리자 계정 타입 중국어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="accountTypeNameCn" id="accountTypeNameCn" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="accountTypeNameJp">관리자 계정 타입 일본어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="accountTypeNameJp" id="accountTypeNameJp" type="text" class="form-control" autocomplete="off" value="">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-12 mb-12 center-block">
									<button class="btn btn-primary btn-add" onclick="javascript:addType('account-type-form','/code/accountType'); return false;"><spring:message code="common.btn.add"/></button>
								</div>
							</div>
						</div>
						<div class="card-footer small text-muted"><spring:message code="code.cm1"/></div>
					</div>
				</div>
				<!-- 관리자 계정 타입 코드 끝 -->

				<!-- 앱 타입 코드 -->
				<div class="board-cards">
					<div class="card mb-3 code-card-body" id="appTypeList">
						<div class="card-header"><i class="fas fa-table"></i> 앱 타입 코드 목록</div>
						<div class="card-body">
							<div class="dataTables_wrapper dt-bootstrap4">
								<table class="table custom-table table-hover">
									<thead>
										<tr>
											<th>앱 타입 코드</th>
											<th>앱 타입 기본</th>
											<th>앱 타입 한국어</th>
											<th>앱 타입 영어</th>
											<th>앱 타입 중국어</th>
											<th>앱 타입 일본어</th>
											<th><spring:message code="common.registerDate"/></th>
											<th><spring:message code="common.useYn"/></th>
											<th></th>
										</tr>
									</thead>
									<tbody id="tbody-appTypeList">
										<c:choose>
											<c:when test="${not empty data.appTypeList}">
												<c:forEach var="appType" items="${data.appTypeList}">
													<tr id="${appType.appTypeId}">
														<td class="code-input-td">
															<input adept-param="false" name="appTypeCode" type="text" class="form-control" value="${appType.appTypeCode }" readonly>
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="appTypeNameDefault" type="text" class="form-control" value="${appType.appTypeNameDefault }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="appTypeNameKo" type="text" class="form-control" value="${appType.appTypeNameKo }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="appTypeNameUs" type="text" class="form-control" value="${appType.appTypeNameUs }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="appTypeNameCn" type="text" class="form-control" value="${appType.appTypeNameCn }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="appTypeNameJp" type="text" class="form-control" value="${appType.appTypeNameJp }">
														</td>
														<td class="code-date-td">
															<fmt:formatDate value="${app.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" />
														</td>
														<td class="code-select-td">
															<select adept-param="true" name="useYn" aria-controls="dataTable" class="form-control">
																<option ${appType.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
																<option ${appType.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
															</select>
														</td>
														<td class="code-button-td">
															<input adept-param="true" type="hidden" name="appTypeId" value="${appType.appTypeId}">
															<button class="btn btn-primary" onclick="javascript:updateType('tbody-appTypeList',${appType.appTypeId},'/code/appType');"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
															<button class="btn btn-warning" onclick="javascript:removeType('appTypeId',${appType.appTypeId},'/code/appType'); return false;"><spring:message code="common.btn.delete"/><img class="image_icon" src="/resources/images/icon/icon_delete_black.png"/></button>
														</td>
													</tr>
												</c:forEach>
											</c:when>
											<c:otherwise>
												<tr>
													<td class="noData" colspan="9">
														<img src="${resource_path }/images/icon/nodata.png">
													</td>
												</tr>
											</c:otherwise>
										</c:choose>
									</tbody>
								</table>
							</div>
							<div class="form-row" id="app-type-form">
								<div class="col-md-2 mb-2">
									<label for="appTypeCode">앱 타입 코드</label>
									<input adept-param="true" black-check="true" maxlength="10"  name="appTypeCode" id="appTypeCode" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="appTypeNameDefault">앱 타입 기본</label>
									<input adept-param="true" black-check="false" maxlength="20" name="appTypeNameDefault" id="appTypeNameDefault"  type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="appTypeNameKo">앱 타입 한국어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="appTypeNameKo" id="appTypeNameKo" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="appTypeNameUs">앱 타입 영어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="appTypeNameUs" id="appTypeNameUs" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="appTypeNameCn">앱 타입 중국어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="appTypeNameCn" id="appTypeNameCn" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="appTypeNameJp">앱 타입 일본어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="appTypeNameJp" id="appTypeNameJp" type="text" class="form-control" autocomplete="off" value="">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-12 mb-12 center-block">
									<button class="btn btn-primary btn-add" onclick="javascript:addType('app-type-form','/code/appType'); return false;"><spring:message code="common.btn.add"/></button>
								</div>
							</div>
						</div>
						<div class="card-footer small text-muted"><spring:message code="code.cm1"/></div>
					</div>
				</div>
				<!-- 앱 타입 코드 끝 -->

				<!-- 디스 플레이 타입  -->
				<div class="board-cards">
					<div class="card mb-3 code-card-body" id="displayTypeList">
						<div class="card-header"><i class="fas fa-table"></i> 디스플레이 타입 코드 목록</div>
						<div class="card-body">
							<div class="dataTables_wrapper dt-bootstrap4">
								<table class="table custom-table table-hover">
									<thead>
										<tr>
											<th>디스플레이 타입 코드</th>
											<th>디스플레이 타입 기본</th>
											<th>디스플레이 타입 한국어</th>
											<th>디스플레이 타입 영어</th>
											<th>디스플레이 타입 중국어</th>
											<th>디스플레이 타입 일본어</th>
											<th><spring:message code="common.registerDate"/></th>
											<th><spring:message code="common.useYn"/></th>
											<th></th>
										</tr>
									</thead>
									<tbody id="tbody-displayTypeList">
										<c:choose>
											<c:when test="${not empty data.displayTypeList}">
												<c:forEach var="displayType" items="${data.displayTypeList}">
													<tr id="${displayType.displayTypeId}">
														<td class="code-input-td">
															<input adept-param="false" name="displayTypeCode" type="text" class="form-control" value="${displayType.displayTypeCode }" readonly>
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="displayTypeNameDefault" type="text" class="form-control" value="${displayType.displayTypeNameDefault }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="displayTypeNameKo" type="text" class="form-control" value="${displayType.displayTypeNameKo }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="displayTypeNameUs" type="text" class="form-control" value="${displayType.displayTypeNameUs }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="displayTypeNameCn" type="text" class="form-control" value="${displayType.displayTypeNameCn }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="displayTypeNameJp" type="text" class="form-control" value="${displayType.displayTypeNameJp }">
														</td>
														<td class="code-date-td">
															<fmt:formatDate value="${app.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" />
														</td>
														<td class="code-select-td">
															<select adept-param="true" name="useYn" aria-controls="dataTable" class="form-control">
																<option ${displayType.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
																<option ${displayType.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
															</select>
														</td>
														<td class="code-button-td">
															<input adept-param="true" type="hidden" name="displayTypeId" value="${displayType.displayTypeId}">
															<button class="btn btn-primary" onclick="javascript:updateType('tbody-displayTypeList',${displayType.displayTypeId},'/code/displayType'); return false;"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
															<button class="btn btn-warning" onclick="javascript:removeType('displayTypeId',${displayType.displayTypeId},'/code/displayType'); return false;"><spring:message code="common.btn.delete"/><img class="image_icon" src="/resources/images/icon/icon_delete_black.png"/></button>
														</td>
													</tr>
												</c:forEach>
											</c:when>
											<c:otherwise>
												<tr>
													<td class="noData" colspan="9">
														<img src="${resource_path }/images/icon/nodata.png">
													</td>
												</tr>
											</c:otherwise>
										</c:choose>
									</tbody>
								</table>
							</div>
							<div class="form-row" id="display-type-form">
								<div class="col-md-2 mb-2">
									<label for="displayTypeCode">디스플레이 타입 코드</label>
									<input adept-param="true" black-check="true" maxlength="10"  name="displayTypeCode" id="displayTypeCode" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="displayTypeNameDefault">디스플레이 타입 기본</label>
									<input adept-param="true" black-check="false" maxlength="20" name="displayTypeNameDefault" id="displayTypeNameDefault"  type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="displayTypeNameKo">디스플레이 타입 한국어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="displayTypeNameKo" id="displayTypeNameKo"  type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="displayTypeNameUs">디스플레이 타입 영어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="displayTypeNameUs" id="displayTypeNameUs" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="displayTypeNameCn">디스플레이 타입 중국어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="displayTypeNameCn" id="displayTypeNameCn" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="displayTypeNameJp">디스플레이 타입 일본어</label>
									<input adept-param="true" black-check="false" maxlength="20" name="displayTypeNameJp" id="displayTypeNameJp" type="text" class="form-control" autocomplete="off" value="">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-12 mb-12 center-block">
									<button class="btn btn-primary btn-add" onclick="javascript:addType('display-type-form','/code/displayType'); return false;"><spring:message code="common.btn.add"/></button>
								</div>
							</div>
						</div>
						<div class="card-footer small text-muted"><spring:message code="code.cm1"/></div>
					</div>
				</div>
				<!-- 디스 플레이 타입 끝 -->
				<!-- 리소스 타입  -->
				<div class="board-cards">
					<div class="card mb-3 code-card-body" id="resourceTypeList">
						<div class="card-header"><i class="fas fa-table"></i> <spring:message code="code.title2"/></div>
						<div class="card-body">
							<div class="dataTables_wrapper dt-bootstrap4">
								<table class="table custom-table table-hover">
									<thead>
										<tr>
											<th><spring:message code="code.file.code"/></th>
											<th><spring:message code="code.file.default"/></th>
											<th><spring:message code="code.file.ko"/></th>
											<th><spring:message code="code.file.us"/></th>
											<th><spring:message code="code.file.cn"/></th>
											<th><spring:message code="code.file.jp"/></th>
											<th><spring:message code="common.registerDate"/></th>
											<th><spring:message code="common.useYn"/></th>
											<th></th>
										</tr>
									</thead>
									<tbody id="tbody-resourceTypeList">
										<c:choose>
											<c:when test="${not empty data.resourceTypeList}">
												<c:forEach var="resourceType" items="${data.resourceTypeList}">
													<tr id="${resourceType.resourceTypeId}">
														<td class="code-input-td">
															<input adept-param="false" name="resourceTypeCode" type="text" class="form-control" value="${resourceType.typeCode }" readonly>
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="resourceTypeNameDefault" type="text" class="form-control" value="${resourceType.resourceTypeNameDefault }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="resourceTypeNameKo" type="text" class="form-control" value="${resourceType.resourceTypeNameKo }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="resourceTypeNameUs" type="text" class="form-control" value="${resourceType.resourceTypeNameUs }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="resourceTypeNameCn" type="text" class="form-control" value="${resourceType.resourceTypeNameCn }">
														</td>
														<td class="code-input-td">
															<input adept-param="true" name="resourceTypeNameJp" type="text" class="form-control" value="${resourceType.resourceTypeNameJp }">
														</td>
														<td class="code-date-td">
															<fmt:formatDate value="${resource.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" />
														</td>
														<td class="code-select-td">
															<select adept-param="true" name="useYn" aria-controls="dataTable" class="form-control">
																<option ${resourceType.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
																<option ${resourceType.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
															</select>
														</td>
														<td class="code-button-td">
															<input adept-param="true" type="hidden" name="resourceTypeId" value="${resourceType.resourceTypeId}">
															<button class="btn btn-primary" onclick="javascript:updateType('tbody-resourceTypeList',${resourceType.resourceTypeId},'/code/resourceType'); return false;"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
															<button class="btn btn-warning" onclick="javascript:removeType('resourceTypeId',${resourceType.resourceTypeId},'/code/resourceType'); return false;"><spring:message code="common.btn.delete"/><img class="image_icon" src="/resources/images/icon/icon_delete_black.png"/></button>
														</td>
													</tr>
												</c:forEach>
											</c:when>
											<c:otherwise>
												<tr>
													<td class="noData" colspan="9">
														<img src="${resource_path }/images/icon/nodata.png">
													</td>
												</tr>
											</c:otherwise>
										</c:choose>
									</tbody>
								</table>
							</div>
							<div class="form-row" id="resource-type-form">
								<div class="col-md-2 mb-2">
									<label for="resourceTypeCode"><spring:message code="code.file.code"/></label>
									<input adept-param="true" black-check="true" maxlength="10" name="typeCode" id="typeCode" type="text" class="form-control" autocomplete="off"  value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="resourceTypeNameDefault"><spring:message code="code.file.default"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="resourceTypeNameDefault" id="resourceTypeNameDefault"  type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="resourceTypeNameKo"><spring:message code="code.file.ko"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="resourceTypeNameKo" id="resourceTypeNameKo"  type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="resourceTypeNameUs"><spring:message code="code.file.us"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="resourceTypeNameUs" id="resourceTypeNameUs" type="text" class="form-control" autocomplete="off"  value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="resourceTypeNameCn"><spring:message code="code.file.cn"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="resourceTypeNameCn" id="resourceTypeNameCn" type="text" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="resourceTypeNameJp"><spring:message code="code.file.jp"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="resourceTypeNameJp" id="resourceTypeNameJp" type="text" class="form-control" autocomplete="off" value="">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-12 mb-12 center-block">
									<button class="btn btn-primary btn-add" onclick="javascript:addType('resource-type-form','/code/resourceType'); return false;"><spring:message code="common.btn.add"/></button>
								</div>
							</div>
						</div>
						<div class="card-footer small text-muted"><spring:message code="code.cm2"/></div>
					</div>
				</div>
				<!-- 리소스 타입  끝-->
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