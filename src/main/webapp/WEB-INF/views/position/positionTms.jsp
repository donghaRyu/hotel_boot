<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="positions.select.company" var="positionsSelectCompany"/>
<spring:message code="common.btn.update" var="commonBtnUpdate"/>
<spring:message code="common.btn.add" var="commonBtnAdd"/>
<spring:message code="positions.nocode" var="positionsNocode"/>
<spring:message code="positions.notypecode" var="positionsNotypecode"/>
<spring:message code="common.btn.delete" var="commonBtnDelete"/>
<spring:message code="positions.notypename" var="positionsNotypename"/>
<spring:message code="positions.nospace.c" var="positionsNospaceC"/>
<spring:message code="positions.nospace.n" var="positionsNospaceN"/>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["positionsSelectCompany"] = '${positionsSelectCompany}';
_MULTILANG["commonBtnUpdate"] = '${commonBtnUpdate}';
_MULTILANG["commonBtnAdd"] = '${commonBtnAdd}';
_MULTILANG["positionsNocode"] = '${positionsNocode}';
_MULTILANG["commonBtnDelete"] = '${commonBtnDelete}';
_MULTILANG["positionsNotypecode"] = '${positionsNotypecode}';
_MULTILANG["positionsNotypename"] = '${positionsNotypename}';
_MULTILANG["positionsNospaceC"] = '${positionsNospaceC}';
_MULTILANG["positionsNospaceN"] = '${positionsNospaceN}';
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/position/positionTms.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/position/positionTms.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="positions.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/positions"><spring:message code="positions.nav2"/></a></li>
					</ol>
					<spring:message code="positions.title"/>
				</div>
				<div class="board-cards common-card">
					<div class="card mb-3 code-card-body">
						<div class="card-body">
							<div class="dataTables_wrapper dt-bootstrap4">
								<!--  검색 폼 -->
								<div class="row search-form-wrap">
									<div class="col-sm-12 col-md-12 search-form">
										<!-- 공통 -->
										<div class="form-inline form-group search-form-row">
											<label for="startDate" class="col-sm-1 control-label search-form-cell"><spring:message code="positions.company"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<select name="companyId" class="form-control full-width" onchange="javascript:getCompanyPositionInfoByCompanyId(this);">
													<option value=""><spring:message code="positions.select.company"/></option>
													<c:forEach var="companyIdList" items="${data.companyIdList }">
														<option value="${companyIdList.companyId }">${companyIdList.companyName }</option>
													</c:forEach>
												</select>
											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="dataTables_wrapper dt-bootstrap4" id="roomBuildingTypeListWrap">
								<div class="board-header">
					         		<h3><spring:message code="positions.b.title"/></h3>
					        	</div>
								<table class="table custom-table table-hover">
									<thead>
										<tr>
											<th><spring:message code="positions.b.code"/></th>
											<th><spring:message code="positions.b.name"/></th>
											<th><spring:message code="common.registerDate"/></th>
											<th><spring:message code="common.useYn"/></th>
											<th></th>
										</tr>
									</thead>
									<tbody id="roomBuildingTypeList">
										<tr>
											<td colspan="5"><spring:message code="positions.select.company"/></td>
										</tr>
									</tbody>
								</table>
								<div class="col-md-5 mb-4 code-input-wrap">
									<label for="addTypeCode_0"><spring:message code="positions.b.code"/></label>
									<input maxlength="10" name="addTypeCode" id="addTypeCode_0" type="text" class="form-control" value="" placeholder="<spring:message code="positions.ph.b.c"/>">
								</div>
								<div class="col-md-5 mb-4 code-input-wrap">
									<label for="addTypeName_0"><spring:message code="positions.b.name"/></label>
									<input maxlength="10" name="addTypeName" id="addTypeName_0" type="text" class="form-control" value="" placeholder="<spring:message code="positions.ph.b.n"/>">
								</div>
								<div class="col-md-2 mb-4 code-input-wrap">
									<button class="btn btn-primary btn-add" onclick="javascript:addCode('roomBuildingTypeList');"><spring:message code="common.btn.add"/></button>
								</div>
							</div>
							<div class="dataTables_wrapper dt-bootstrap4" id="roomFloorTypeListWrap">
								<div class="board-header">
					         		<h3><spring:message code="positions.f.title"/></h3>
					        	</div>
								<table class="table custom-table table-hover">
									<thead>
										<tr>
											<th><spring:message code="positions.f.code"/></th>
											<th><spring:message code="positions.f.name"/></th>
											<th><spring:message code="common.registerDate"/></th>
											<th><spring:message code="common.useYn"/></th>
											<th></th>
										</tr>
									</thead>
									<tbody id="roomFloorTypeList">
										<tr>
											<td colspan="5"><spring:message code="positions.select.company"/></td>
										</tr>
									</tbody>
								</table>
								<div class="col-md-5 mb-4 code-input-wrap">
									<label for="addTypeCode_1"><spring:message code="positions.f.code"/></label>
									<input maxlength="10" name="addTypeCode" id="addTypeCode_1" type="text" class="form-control" value="" placeholder="<spring:message code="positions.ph.f.c"/>">
								</div>
								<div class="col-md-5 mb-4 code-input-wrap">
									<label for="addTypeName_1"><spring:message code="positions.f.name"/></label>
									<input maxlength="10" name="addTypeName" id="addTypeName_1" type="text" class="form-control" value="" placeholder="<spring:message code="positions.ph.f.n"/>">
								</div>
								<div class="col-md-2 mb-4 code-input-wrap">
									<button class="btn btn-primary btn-add" onclick="javascript:addCode('roomFloorTypeList');"><spring:message code="common.btn.add"/></button>
								</div>
							</div>
							<div class="dataTables_wrapper dt-bootstrap4" id="roomTypeListWrap">
								<div class="board-header">
					         		<h3><spring:message code="positions.r.title"/></h3>
					        	</div>
								<table class="table custom-table table-hover">
									<thead>
										<tr>
											<th><spring:message code="positions.r.code"/></th>
											<th><spring:message code="positions.r.name"/></th>
											<th><spring:message code="common.registerDate"/></th>
											<th><spring:message code="common.useYn"/></th>
											<th></th>
										</tr>
									</thead>
									<tbody id="roomTypeList">
										<tr>
											<td colspan="5"><spring:message code="positions.select.company"/></td>
										</tr>
									</tbody>
								</table>
								<div class="col-md-5 mb-4 code-input-wrap">
									<label for="addTypeCode_2"><spring:message code="positions.r.code"/></label>
									<input maxlength="10" name="addTypeCode" id="addTypeCode_2" type="text" class="form-control" value="" placeholder="<spring:message code="positions.ph.r.c"/>">
								</div>
								<div class="col-md-5 mb-4 code-input-wrap">
									<label for="addTypeName_2"><spring:message code="positions.r.name"/></label>
									<input maxlength="10" name="addTypeName" id="addTypeName_2" type="text" class="form-control" value="" placeholder="<spring:message code="positions.ph.r.n"/>">
								</div>
								<div class="col-md-2 mb-4 code-input-wrap">
									<button class="btn btn-primary btn-add" onclick="javascript:addCode('roomTypeList');"><spring:message code="common.btn.add"/></button>
								</div>
							</div>
						</div>
						<div class="card-footer small text-muted">
							<spring:message code="positions.cm"/>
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