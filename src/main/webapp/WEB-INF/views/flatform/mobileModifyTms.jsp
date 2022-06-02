<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<spring:message code="mobile.file.none" var="mobileFileNone"></spring:message>
<spring:message code="mobile.name.ko.none" var="mobileNameKoNone"></spring:message>
<spring:message code="mobile.name.default.none" var="mobileNameDefaultNone"></spring:message>
<spring:message code="mobile.name.us.none" var="mobileNameUsNone"></spring:message>
<spring:message code="mobile.name.cn.none" var="mobileNameCnNone"></spring:message>
<spring:message code="mobile.name.jp.none" var="mobileNameJpNone"></spring:message>
<spring:message code="mobile.menu.order.wrong" var="mobileMenuOrderWrong"></spring:message>
<spring:message code="mobile.menu.content.none" var="mobileMenuContentNone"></spring:message>
<spring:message code="mobile.menu.content.file.none" var="mobileMenuContentFileNone"></spring:message>
<spring:message code="mobile.menu.content.multilang.none" var="mobileMenuContentMultilangNone"></spring:message>
<spring:message code="mobile.content.only.image" var="mobileContentOnlyImage"></spring:message>
<spring:message code="common.btn.delete" var="commonBtnDelete"></spring:message>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["mobileFileNone"] = '${mobileFileNone}';
_MULTILANG["mobileNameKoNone"] = '${mobileNameKoNone}';
_MULTILANG["mobileNameDefaultNone"] = '${mobileNameDefaultNone}';
_MULTILANG["mobileNameUsNone"] = '${mobileNameUsNone}';
_MULTILANG["mobileNameCnNone"] = '${mobileNameCnNone}';
_MULTILANG["mobileNameJpNone"] = '${mobileNameJpNone}';
_MULTILANG["mobileMenuOrderWrong"] = '${mobileMenuOrderWrong}';
_MULTILANG["mobileMenuContentNone"] = '${mobileMenuContentNone}';
_MULTILANG["mobileMenuContentFileNone"] = '${mobileMenuContentFileNone}';
_MULTILANG["mobileMenuContentMultilangNone"] = '${mobileMenuContentMultilangNone}';
_MULTILANG["mobileContentOnlyImage"] = '${mobileContentOnlyImage}';
_MULTILANG["commonBtnDelete"] = '${commonBtnDelete}';
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/flatform/mobileModifyTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/flatform/mobileModifyTms.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="mobile.modify.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/mobiles"><spring:message code="mobile.modify.nav2"/></a></li>
						<li class="breadcrumb-item"><spring:message code="${empty data.mobileVo ? 'mobile.modify.nav3' : 'mobile.modify.nav4'}"/></li>
					</ol>
					<spring:message code="${empty data.mobileVo ? 'mobile.modify.title1' : 'mobile.modify.title2'}"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<div class="card-body">
							<form id="resourceUpdateForm">
								<div class="form-group">
									<input type="hidden" name="mode" value="${not empty data.mobileVo ? 'modify' : 'register' }">
									<input type="hidden" name="mobileMenuId" value="${not empty data.mobileVo ? data.mobileVo.mobileMenuId : '0' }">
									<div class="page-header">
						         		<h3><spring:message code="mobile.modify.header1"/></h3>
						        	</div>
						        	<br>
									<div class="form-row">
										<div class="col-md-2 mb-2">
											<input type="hidden" name="beforeCompanyId" value="${not empty data.mobileVo ? data.mobileVo.companyId : '0' }">
											<label for="companyId"><spring:message code="mobile.modify.company"/></label>
											<select name="companyId" id="companyId" aria-controls="dataTable" class="form-control">
												<c:forEach var="company" items="${data.companyIdList }">
													<option value="${company.companyId }" ${company.companyId eq data.mobileVo.companyId ? 'selected' : '' }>${company.companyName }</option>
												</c:forEach>
											</select>
										</div>
										<div class="col-md-2 mb-2">
											<label for="mobileMenuNameDefault"><spring:message code="mobile.modify.name.default"/></label>
											<input maxlength="10" name="mobileMenuNameDefault" id="mobileMenuNameDefault" class="form-control" autocomplete="off" value="${data.mobileVo.mobileMenuNameDefault }">
										</div>
										<div class="col-md-2 mb-2">
											<label for="mobileMenuNameKo"><spring:message code="mobile.modify.name.ko"/></label>
											<input maxlength="10" name="mobileMenuNameKo" id="mobileMenuNameKo" class="form-control" autocomplete="off" value="${data.mobileVo.mobileMenuNameKo }">
										</div>
										<div class="col-md-2 mb-2">
											<label for="mobileMenuNameUs"><spring:message code="mobile.modify.name.us"/></label>
											<input maxlength="10" name="mobileMenuNameUs" id="mobileMenuNameUs" class="form-control" autocomplete="off" value="${data.mobileVo.mobileMenuNameUs }">
										</div>
										<div class="col-md-2 mb-2">
											<label for="mobileMenuNameCn"><spring:message code="mobile.modify.name.cn"/></label>
											<input maxlength="10" name="mobileMenuNameCn" id="mobileMenuNameCn" class="form-control" autocomplete="off" value="${data.mobileVo.mobileMenuNameCn }">
										</div>
										<div class="col-md-2 mb-2">
											<label for="mobileMenuNameJp"><spring:message code="mobile.modify.name.jp"/></label>
											<input maxlength="10" name="mobileMenuNameJp" id="mobileMenuNameJp" class="form-control" autocomplete="off" value="${data.mobileVo.mobileMenuNameJp }">
										</div>
										<div class="col-md-2 mb-2">
											<label for="mobileMenuOrder"><spring:message code="mobile.modify.name.order"/></label>
											<input maxlength="10" name="mobileMenuOrder" oninput="this.value = this.value.replace(/[^0-9.]/g, '').replace(/(\..*)\./g, '$1');" id="mobileMenuOrder" class="form-control" autocomplete="off" value="${data.mobileVo.mobileMenuOrder }">
										</div>
										<div class="col-md-2 mb-2">
											<label for="useYn"><spring:message code="common.useYn"/></label>
											<select name="useYn" id="useYn" aria-controls="dataTable" class="form-control">
												<option value="Y" ${data.mobileVo.useYn eq 'Y' ? 'selected' : '' }><spring:message code="common.use"/></option>
												<option value="N" ${data.mobileVo.useYn eq 'N' ? 'selected' : '' }><spring:message code="common.notUse"/></option>
											</select>
										</div>
									</div>
									<br>
									<div class="page-header">
						         		<h3><spring:message code="mobile.modify.header2"/></h3>
						         		<button class="btn btn-primary" type="button" onclick="javascript:addMobileResourceRow(); return false;"><spring:message code="mobile.modify.btn.add"/></button>
						        	</div>
						        	<br>
						        	<div class="form-row">
										<div class="table-responsive">
											<table
												class="table table-hover custom-table custom-resource-table">
												<thead>
													<tr>
														<th><spring:message code="mobile.modify.thumb"/></th>
														<th><spring:message code="mobile.modify.file.name"/></th>
														<th><spring:message code="mobile.modify.desc.ko"/></th>
														<th><spring:message code="mobile.modify.desc.us"/></th>
														<th><spring:message code="mobile.modify.desc.cn"/></th>
														<th><spring:message code="mobile.modify.desc.jp"/></th>
														<th></th>
													</tr>
												</thead>
												<tbody id="sortable">
													<c:forEach var="mobileResourceVo" items="${data.mobileResourceVoList }" varStatus="i" >
														<tr id="row-rd-${i.index }">
															<td class="preview-td thumbnail-td">
																<label class="label">
																	<img id="resource-preview-image-${i.index }" src="${file_server_host }${mobileResourceVo.mobileResourceThumbUrl}" onerror="this.src='${resource_path }/images/noImg.png'" alt="<spring:message code="resourceModify.no.file"/>"/>
																	<input type="file" existst="true" name="mobileResourceVoList[${i.index }].file" image-view="resource-preview-image-${i.index }" text-view="resource-preview-text-${i.index }" onchange="javascript:preview(this); return false;">
																</label>
															</td>
															<td class="name-td">
																<input type="hidden" name="mobileResourceVoList[${i.index}].mobileResourceId" value="${not empty mobileResourceVo.mobileResourceId ? mobileResourceVo.mobileResourceId : 0 }">
																<input type="hidden" name="mobileResourceVoList[${i.index}].mobileResourceOrder" value="${i.index}">
																<span id="resource-preview-text-${i.index }">${mobileResourceVo.mobileResourceNameOrigin }</span>
															</td>
															<td class="ko-td">
																<input type="text" class="form-control" name="mobileResourceVoList[${i.index}].mobileTitleKo" value="${mobileResourceVo.mobileTitleKo }"><br>
																<textarea class="form-control" name="mobileResourceVoList[${i.index}].mobileDescriptionKo" rows="3">${mobileResourceVo.mobileDescriptionKo }</textarea>
															</td>
															<td class="us-td">
																<input type="text" class="form-control" name="mobileResourceVoList[${i.index}].mobileTitleUs" value="${mobileResourceVo.mobileTitleUs }"><br>
																<textarea class="form-control" name="mobileResourceVoList[${i.index}].mobileDescriptionUs" rows="3">${mobileResourceVo.mobileDescriptionUs }</textarea>
															</td>
															<td class="cn-td">
																<input type="text" class="form-control" name="mobileResourceVoList[${i.index}].mobileTitleCn" value="${mobileResourceVo.mobileTitleCn }"><br>
																<textarea class="form-control" name="mobileResourceVoList[${i.index}].mobileDescriptionCn" rows="3">${mobileResourceVo.mobileDescriptionCn }</textarea>
															</td>
															<td class="jp-td">
																<input type="text" class="form-control" name="mobileResourceVoList[${i.index}].mobileTitleJp" value="${mobileResourceVo.mobileTitleJp }"><br>
																<textarea class="form-control" name="mobileResourceVoList[${i.index}].mobileDescriptionJp" rows="3">${mobileResourceVo.mobileDescriptionJp }</textarea>
															</td>
															<td class="order-td">
																<button class="btn btn-warning" type="button" target="row-rd-${i.index }" onclick="javascript:removeMobileResourceRow(this); return false;"><spring:message code="common.btn.delete"/><img src="/resources/images/icon/icon_delete_black.png"/></button>
															</td>
														</tr>
													</c:forEach>
												</tbody>
											</table>
										</div>
									</div>
									<br>
									<div class="form-row">
										<div class="col-md-12 mb-12 center-block">
											<c:choose>
												<c:when test="${not empty data.mobileVo }">
													<button class="btn btn-primary" type="button" name="accountUpdateButton" onclick="javascript:updateResource(); return false;"><spring:message code="common.btn.update"/></button>
												</c:when>
												<c:otherwise>
													<button class="btn btn-primary" type="button" name="accountUpdateButton" onclick="javascript:updateResource(); return false;"><spring:message code="common.btn.add"/></button>
												</c:otherwise>
											</c:choose>
											<button class="btn btn-warning" type="button" onclick="javascript:moveToReutrnUrl(); return false;"><spring:message code="common.btn.cancel"/></button>
										</div>
									</div>
								</div>
							</form>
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