<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>

<spring:message code="code.type.name.wrong" 		var="codeTypeNameWrong"></spring:message>
<spring:message code="code.type.name.space.wrong" 	var="codeTypeNameSpaceWrong"></spring:message>
<spring:message code="code.type.code.wrong" 		var="codeTypeCodeWrong"></spring:message>
<spring:message code="code.type.code.space.wrong" 	var="codeTypeCodeSpaceWrong"></spring:message>
<spring:message code="iotTypeAttr.insert.msg" 		var="iotTypeAttrInsertMsg"></spring:message>


<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["codeTypeNameWrong"] 		= '${codeTypeNameWrong}';
_MULTILANG["codeTypeNameSpaceWrong"] 	= '${codeTypeNameSpaceWrong}';
_MULTILANG["codeTypeCodeWrong"] 		= '${codeTypeCodeWrong}';
_MULTILANG["codeTypeCodeSpaceWrong"] 	= '${codeTypeCodeSpaceWrong}';
_MULTILANG["iotTypeAttrInsertMsg"] 		= '${iotTypeAttrInsertMsg}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/iot/iotTypeAttr.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/iot/iotTypeAttr.js?${resource_version}"></script>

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
						<li class="breadcrumb-item"><spring:message code="iot.manage"/></li>
						<li class="breadcrumb-item active"><a href="/iot/typeAttrs"><spring:message code="iot.type.manage"/></a></li>
					</ol>
					<spring:message code="iot.type.manage"/>
				</div>
				<!-- 관리자 계정 타입 -->
				<div class="board-cards">
					<div class="card mb-3 code-card-body" id="iotTypeList">
						<div class="card-header"><i class="fas fa-table"></i><spring:message code="iotTypeAttr.type.list"/></div>
						<div class="card-body">
							<div class="dataTables_wrapper dt-bootstrap4">
								<table class="table custom-table table-hover">
									<thead>
										<tr>
											<th><spring:message code="iotTypeAttr.type.code"/></th>
											<th><spring:message code="iotTypeAttr.type.name.default"/></th>
											<th><spring:message code="iotTypeAttr.type.name.ko"/></th>
											<th><spring:message code="iotTypeAttr.type.name.us"/></th>
											<th><spring:message code="iotTypeAttr.type.name.cn"/></th>
											<th><spring:message code="iotTypeAttr.type.name.jp"/></th>
											<th><spring:message code="iotTypeAttr.attr.code"/></th>
											<th><spring:message code="common.registerDate"/></th>
											<th><spring:message code="common.useYn"/></th>
											<th></th>
										</tr>
									</thead>
									<tbody id="tbody-iotTypeList">
										<c:choose>
											<c:when test="${not empty data.iotTypeList}">
												<c:forEach var="iotType" items="${data.iotTypeList}">
													<tr id="${iotType.iotTypeId}">
														<td class="iot-input-td  iot-code">
															<input adept-param="false" name="iotTypeCode" type="text" class="form-control" value="${iotType.iotTypeCode }" readonly>
														</td>
														<td class="iot-input-td">
															<input adept-param="true" name="iotTypeNameDefault" type="text" class="form-control" value="${iotType.iotTypeNameDefault }">
														</td>
														<td class="iot-input-td">
															<input adept-param="true" name="iotTypeNameKo" type="text" class="form-control" value="${iotType.iotTypeNameKo }">
														</td>
														<td class="iot-input-td">
															<input adept-param="true" name="iotTypeNameUs" type="text" class="form-control" value="${iotType.iotTypeNameUs }">
														</td>
														<td class="iot-input-td">
															<input adept-param="true" name="iotTypeNameCn" type="text" class="form-control" value="${iotType.iotTypeNameCn }">
														</td>
														<td class="iot-input-td">
															<input adept-param="true" name="iotTypeNameJp" type="text" class="form-control" value="${iotType.iotTypeNameJp }">
														</td>
														<td class="iot-select-td  iot-code">
															<select adept-param="true" name="iotTypeAttrId" id="iotTypeAttrId" aria-controls="dataTable" class="form-control">
																<c:forEach var="iotTypeAttr" items="${data.iotTypeAttrList}">
																	<c:if test="${iotTypeAttr.useYn ne 'N' }">
																		<option ${iotType.iotTypeAttrId eq iotTypeAttr.iotTypeAttrId ? 'selected' : '' } value="${iotTypeAttr.iotTypeAttrId }">${iotTypeAttr.iotTypeAttrCode }</option>
																	</c:if>
																</c:forEach>
															</select>
														</td>
														<td class="iot-date-td">
															<fmt:formatDate value="${iotType.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" />
														</td>
														<td class="iot-select-td">
															<select adept-param="true" name="useYn" aria-controls="dataTable" class="form-control">
																<option ${iotType.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
																<option ${iotType.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
															</select>
														</td>
														<td class="iot-button-td">
															<input adept-param="true" type="hidden" name="iotTypeId" value="${iotType.iotTypeId}">
															<button class="btn btn-primary" onclick="javascript:updateType('tbody-iotTypeList',${iotType.iotTypeId},'/iot/type'); return false;"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
															<button class="btn btn-warning" onclick="javascript:removeType('iotTypeId',${iotType.iotTypeId},'/iot/type'); return false;"><spring:message code="common.btn.delete"/><img class="image_icon" src="/resources/images/icon/icon_delete_black.png"/></button>
														</td>
													</tr>
												</c:forEach>
											</c:when>
											<c:otherwise>
												<tr>
													<td class="noData" colspan="10">
														<img src="${resource_path }/images/icon/nodata.png">
													</td>
												</tr>
											</c:otherwise>
										</c:choose>
									</tbody>
								</table>
							</div>
							<div class="form-row" id="iot-type-form">
								<div class="col-md-2 mb-2">
									<label for="iotTypeCode"><spring:message code="iotTypeAttr.type.code"/></label>
									<input adept-param="true" black-check="true" maxlength="10" name="iotTypeCode" id="iotTypeCode" type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotTypeNameDefault"><spring:message code="iotTypeAttr.type.name.default"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="iotTypeNameDefault" id="iotTypeNameDefault" type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotTypeNameKo"><spring:message code="iotTypeAttr.type.name.ko"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="iotTypeNameKo" id="iotTypeNameKo" type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotTypeNameUs"><spring:message code="iotTypeAttr.type.name.us"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="iotTypeNameUs" id="iotTypeNameUs" type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotTypeNameCn"><spring:message code="iotTypeAttr.type.name.cn"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="iotTypeNameCn" id="iotTypeNameCn" type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotTypeNameJp"><spring:message code="iotTypeAttr.type.name.jp"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="iotTypeNameJp" id="iotTypeNameJp" type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="iotTypeAttrId"><spring:message code="iotTypeAttr.attr.code"/></label>
									<select adept-param="true" black-check="false" name="iotTypeAttrId" id="iotTypeAttrId" aria-controls="dataTable" class="form-control">
										<c:forEach var="iotTypeAttr" items="${data.iotTypeAttrList}">
											<c:if test="${iotTypeAttr.useYn ne 'N' }">
												<option value="${iotTypeAttr.iotTypeAttrId }">${iotTypeAttr.iotTypeAttrCode }</option>
											</c:if>
										</c:forEach>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select adept-param="true" black-check="false" name="useYn" id="useYn" class="form-control" >
										<option value="Y"><spring:message code="common.use"/></option>
										<option value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-12 mb-12 center-block">
									<button class="btn btn-primary btn-add" onclick="javascript:addType('iot-type-form','/iot/type'); return false;"><spring:message code="common.btn.add"/></button>
								</div>
							</div>
						</div>
						<div class="card-footer small text-muted"><spring:message code="code.cm1"/></div>
					</div>
				</div>
				<!-- 관리자 계정 타입 코드 끝 -->

				<!-- 앱 타입 코드 -->
				<div class="board-cards">
					<div class="card mb-3 code-card-body" id="iotTypeAttrList">
						<div class="card-header"><i class="fas fa-table"></i><spring:message code="iotTypeAttr.attr.list"/></div>
						<div class="card-body">
							<div class="dataTables_wrapper dt-bootstrap4">
								<table class="table custom-table table-hover">
									<thead>
										<tr>
											<th><spring:message code="iotTypeAttr.attr.code"/></th>
											<th><spring:message code="iotTypeAttr.default.value"/></th>
											<th><spring:message code="iotTypeAttr.maxValue"/></th>
											<th><spring:message code="iotTypeAttr.minValue"/></th>
											<th><spring:message code="iotTypeAttr.attr.type"/></th>
											<th><spring:message code="common.registerDate"/></th>
											<th><spring:message code="common.useYn"/></th>
											<th></th>
										</tr>
									</thead>
									<tbody id="tbody-iotTypeAttrList">
										<c:choose>
											<c:when test="${not empty data.iotTypeAttrList}">
												<c:forEach var="iotTypeAttr" items="${data.iotTypeAttrList}">
													<tr id="${iotTypeAttr.iotTypeAttrId}">
														<td class="iot-input-td iot-code">
															<input adept-param="false" name="iotTypeAttrCode" type="text" class="form-control" value="${iotTypeAttr.iotTypeAttrCode }" readonly>
														</td>
														<td class="iot-input-td">
															<input adept-param="true" name="defaultValue" type="text" class="form-control" value="${iotTypeAttr.defaultValue }">
														</td>
														<td class="iot-input-td">
															<input adept-param="true" name="maxValue" type="text" class="form-control" value="${iotTypeAttr.maxValue }">
														</td>
														<td class="iot-input-td">
															<input adept-param="true" name="minValue" type="text" class="form-control" value="${iotTypeAttr.minValue }">
														</td>
														<td class="iot-input-td">
															<input adept-param="true" name="attrType" type="text" class="form-control" value="${iotTypeAttr.attrType }">
														</td>
														<td class="iot-date-td">
															<fmt:formatDate value="${iotTypeAttr.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" />
														</td>
														<td class="iot-select-td">
															<select adept-param="true" name="useYn" aria-controls="dataTable" class="form-control">
																<option ${iotTypeAttr.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
																<option ${iotTypeAttr.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
															</select>
														</td>
														<td class="iot-button-td">
															<input adept-param="true" type="hidden" name="iotTypeAttrId" value="${iotTypeAttr.iotTypeAttrId}">
															<button class="btn btn-primary" onclick="javascript:updateType('tbody-iotTypeAttrList',${iotTypeAttr.iotTypeAttrId},'/iot/typeAttr');"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
															<button class="btn btn-warning" onclick="javascript:removeType('iotTypeAttrId',${iotTypeAttr.iotTypeAttrId},'/iot/typeAttr'); return false;"><spring:message code="common.btn.delete"/><img class="image_icon" src="/resources/images/icon/icon_delete_black.png"/></button>
														</td>
													</tr>
												</c:forEach>
											</c:when>
											<c:otherwise>
												<tr>
													<td class="noData" colspan="8">
														<img src="${resource_path }/images/icon/nodata.png">
													</td>
												</tr>
											</c:otherwise>
										</c:choose>
									</tbody>
								</table>
							</div>
							<div class="form-row" id="iot-type-attr-form">
								<div class="col-md-2 mb-2">
									<label for="iotTypeAttrCode"><spring:message code="iotTypeAttr.attr.code"/></label>
									<input adept-param="true" black-check="true" maxlength="10"  name="iotTypeAttrCode" id="iotTypeAttrCode" type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="defaultValue"><spring:message code="iotTypeAttr.default.value"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="defaultValue" id="defaultValue"  type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="maxValue"><spring:message code="iotTypeAttr.maxValue"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="maxValue" id="maxValue" type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="minValue"><spring:message code="iotTypeAttr.minValue"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="minValue" id="minValue" type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="attrType"><spring:message code="iotTypeAttr.attr.type"/></label>
									<input adept-param="true" black-check="false" maxlength="20" name="attrType" id="attrType" type="text" class="form-control" autocomplete="off" value=>
								</div>
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select adept-param="true" black-check="false" name="useYn" id="useYn" class="form-control" >
										<option value="Y"><spring:message code="common.use"/></option>
										<option value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-12 mb-12 center-block">
									<button class="btn btn-primary btn-add" onclick="javascript:addType('iot-type-attr-form','/iot/typeAttr'); return false;"><spring:message code="common.btn.add"/></button>
								</div>
							</div>
						</div>
						<div class="card-footer small text-muted"><spring:message code="code.cm1"/></div>
					</div>
				</div>
				<!-- 앱 타입 코드 끝 -->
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