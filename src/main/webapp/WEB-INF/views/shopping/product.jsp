<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>

<spring:message code="room.nohost" var="roomNohost"/>
<spring:message code="room.join" var="roomJoin"/>
<spring:message code="room.try" var="roomTry"/>
<spring:message code="room.noTheme" var="roomNoTheme"/>
<spring:message code="room.noSelected" var="roomNoSelected"/>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<spring:message code="room.b.code" var="roomBCode"/>
<spring:message code="room.f.code" var="roomFCode"/>
<spring:message code="room.r.code" var="roomRCode"/>
<spring:message code="common.all" var="commonAll"/>
<spring:message code="common.wrong.file" var="commonWrongFile"/>
<spring:message code="room.no.excel" var="roomNoExcel"/>
<spring:message code="room.server.error" var="roomServerError"/>
<spring:message code="room.reset.complete" var="roomResetComplete"/>
<spring:message code="room.manage.stb" var="roomManageStb"/>
<spring:message code="shopping.category.name" var="categoryName"/>
<spring:message code="common.delete" var="commonDelete"/>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["roomNohost"] = '${roomNohost}';
_MULTILANG["roomJoin"] = '${roomJoin}';
_MULTILANG["roomTry"] = '${roomTry}';
_MULTILANG["roomNoTheme"] = '${roomNoTheme}';
_MULTILANG["roomNoSelected"] = '${roomNoSelected}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["roomBCode"] = '${roomBCode}';
_MULTILANG["roomFCode"] = '${roomFCode}';
_MULTILANG["roomRCode"] = '${roomRCode}';
_MULTILANG["commonAll"] = '${commonAll}';
_MULTILANG["commonWrongFile"] = '${commonWrongFile}';
_MULTILANG["roomNoExcel"] = '${roomNoExcel}';
_MULTILANG["roomServerError"] = '${roomServerError}';
_MULTILANG["roomResetComplete"] = '${roomResetComplete}';
_MULTILANG["roomManageStb"] = '${roomManageStb}';
_MULTILANG["categoryName"] = '${categoryName}';
_MULTILANG["commonDelete"] = '${commonDelete}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/room/roomTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/excelCms.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/common/excelVer2.js?${resource_version}"></script>
<script src="${resource_path }/js/shopping/product.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="shopping.shopping.manage"/></li>
						<li class="breadcrumb-item active"><a href="/shopping/products"><spring:message code="shopping.product.info"/></a></li>
					</ol>
					<spring:message code="shopping.product.info"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<form name="frm" action="/shopping/products" method="get">
							<input type="hidden" name="currPage" value="${data.currPage }">
							<input type="hidden" name="pageRow" value="${data.pageRow }">
							<input type="hidden" name="startDate" value="${data.startDate }">
							<input type="hidden" name="endDate" value="${data.endDate }">
							<input type="hidden" name="useYn" value="${data.useYn }">
							<input type="hidden" name="categoryId" value="${data.categoryId }">
							<input type="hidden" name="companyId" value="${data.companyId}">
							<input type="hidden" name="productName" value="${data.productName }">
						</form>
						<div class="table-responsive">
							<div id="dataTable_wrapper" class="dataTables_wrapper dt-bootstrap4">

								<!-- 검색폼 -->
								<div class="row search-form-wrap">
									<div class="col-sm-12 col-md-12 search-form">
										<!-- 공통 -->
										<div class="form-inline form-group search-form-row">
											<label for="startDate" class="col-sm-1 control-label search-form-cell"><spring:message code="common.registerDate"/>:</label>
											<div class="col-sm-4 search-form-cell">
												<div class="form-inline">
													<input id="startDateForm" name="startDateForm" class="form-control datepicker" value="${data.startDate }"/>
													&nbsp;~&nbsp;
													<input id="endDateForm" name="endDateForm" class="form-control datepicker" value="${data.endDate }">
												</div>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="common.useYn"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="useYnForm" id="useYnForm">
													<option	value=""><spring:message code="common.all"/></option>
													<option ${data.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
													<option ${data.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
												</select>
											</div>
										</div>
										<!--// 공통 -->
										<!-- 페이지별 셋팅 -->
										
											<div class="form-inline form-group search-form-row" id="companyPositionInfoWrap">
											<c:if test="${accountTypeId == 1 }">
												<label for="companyIdForm" class="col-sm-1 control-label search-form-cell"><spring:message code="room.company"/>:</label>
												<div class="col-sm-2 search-form-cell">
													<select class="form-control full-width" name="companyIdForm" id="companyIdForm"  onchange="javascript:getCompanyPositionInfo(this);">
														<option	value="0"><spring:message code="common.all"/></option>
														<c:forEach var="companyIdList" items="${data.companyIdList }">
															<option value="${companyIdList.companyId }" ${data.companyId eq companyIdList.companyId  ? 'selected' : ''} >${companyIdList.companyName }</option>
														</c:forEach>
													</select>
												</div>
											</c:if>
												<!-- 회사가 선택되었을때 해당 회사에 등록되어있는 카테고리 name 불러옴 추후 구현-->
												<c:if test="${data.companyId ne 0}">
													<c:if test="${accountTypeId == 2 }">
													<label for="categoryIdForm" class="col-sm-1 control-label search-form-cell"><spring:message code="shopping.category"/>:</label>
													</c:if>
													<div class="col-sm-2 search-form-cell companyPositionForm">
														<select class="form-control full-width" name="categoryIdForm" id="categoryIdForm">
															<option value="0"><spring:message code="shopping.category.name"/></option>
															<c:forEach var="categoryList" items="${data.categoryList }">
																<option value="${categoryList.categoryId }" ${data.categoryId eq categoryList.categoryId ? 'selected':'' }>${categoryList.categoryName }</option>
															</c:forEach>
														</select>
													</div>
												</c:if>
											</div>
										
										<div class="form-inline form-group search-form-row">
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="shopping.product.name"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<input class="form-control full-width" name="productNameForm" id="productNameForm" value="${data.productName }"/>
											</div>
										</div>
										<!--// 페이지별 셋팅 -->
										<!-- 검색 버튼 영역 -->
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setProductSearchForm();"><spring:message code="common.btn.search"/><img src="/resources/images/icon/icon_search_white.png"/></button>
											</div>
										</div>
										<!--// 검색 버튼 영역 -->
									</div>
								</div>
								<!--// 검색폼 끝 -->
								<div class="col-sm-12 col-md-12 custom-table-info">
									<div class="dataTables_info" id="dataTable_info" role="status" aria-live="polite"><b><fmt:formatNumber value="${data.total}" pattern="#,###" /></b> <spring:message code="common.rowResult"/></div>
								</div>
								<div class="row common-row">
									<div class="common-search-row">
										<div>
										<!-- 엑셀 다운로드 -->
											<form id="productListExcel" method="post" enctype="multipart/form-data">
												<div class="col-sm-12 col-md-12 excelUploadWrap">
													<div class="filebox">
														<%-- <input class="uploadName" id="uploadName" value="<spring:message code="room.btn.selectFile"/>" disabled="disabled">
														<label title="<spring:message code="room.title.findFile"/>" for="excelFile"><spring:message code="room.btn.findFile"/><img src="/resources/images/icon/icon_search_black.png"/></label>
														<input type="file" id="excelFile" name="excelFile" class="upload-hidden" onchange="javascript:setExecFileName(this,'uploadName');">
														<button title="<spring:message code="room.title.upload"/>" class="btn btn-primary" type="button" onclick="javascript:excelUpload('excelFile','productListExcel','/excel/productListExcelUpload');"><spring:message code="room.btn.upload"/></button> --%>
														<div class="excel-upload-div">
															<%-- <button title="<spring:message code="room.title.excelSample"/>" class="btn btn-white" type="button" onclick="javascript:excelSampleDownLoad('/excel/productSampleDownload');"><spring:message code="room.btn.excelSample"/><img src="/resources/images/icon/icon_download_black.png"/></button> --%>
															<button title="<spring:message code="room.title.excel"/>" class="btn btn-white" type="button" onclick="javascript:excelDownLoad();"><spring:message code="room.btn.excel"/><img src="/resources/images/icon/icon_download_black.png"/></button>
														</div>
													</div>
												</div>
											</form>
										<!-- 엑셀 업로드 끝 -->
										</div>
									</div>
								</div>
								<div class="page-row-div row">
									<div class="page-row-child select-delete">
										<button class="btn room-delete-btn" onclick="javascript:removeProductList();"><spring:message code="room.btn.chdel"/></button>&nbsp;
									</div>
									<div class="page-search">
										<div class="dataTables_length" id="dataTable_length">
											<label>
												<select id="select_pageRow" aria-controls="dataTable" class="form-control common-search-page-select">
													<option ${data.pageRow eq '10' ? 'selected':'' } value="10">10</option>
													<option ${data.pageRow eq '25' ? 'selected':'' } value="25">25</option>
													<option ${data.pageRow eq '50' ? 'selected':'' } value="50">50</option>
													<option ${data.pageRow eq '100' ? 'selected':'' } value="100">100</option>
												</select> <spring:message code="common.rowCount"/>
											</label>
										</div>
									</div>
								</div>
								<div class="table-responsive">
									<table class="table table-hover custom-table">
										<thead>
											<!-- 엑셀 다운로드 관련 프로퍼티 설정 -->
											<tr id="excelHeaderInfo" orderName="selectProductList" searchFormId="frm" saveFileName="상품현황">
												<th>
													<div class="custom-control custom-checkbox">
														<input id="product_checkbox_all" type="checkbox" class="custom-control-input" children_name="product_checkbox" onchange="checkBoxAllCheck(this);">
														<label class="custom-control-label" for="product_checkbox_all"></label>
													</div>
												</th>
												<!-- 다운로드-->
												<th class="excel-cell" keyParam="rownum" valueParam=<spring:message code="common.rownum"/>><spring:message code="common.rownum"/></th>
												<c:if test="${accountTypeId == 1 }">
													<th class="excel-cell" keyParam="company_name" valueParam=<spring:message code="room.company"/>><spring:message code="room.company"/></th>
												</c:if>
												<th class="excel-cell" keyParam="category_name" valueParam=<spring:message code="shopping.category.name"/>><spring:message code="shopping.category.name"/></th>
												<th class="excel-cell" keyParam="product_name" valueParam=<spring:message code="shopping.product.name"/>><spring:message code="shopping.product.name"/></th>
												<th valueParam=<spring:message code="shopping.product.image"/>><spring:message code="shopping.product.image"/></th>
												<th class="excel-cell" keyParam="product_price" valueParam=<spring:message code="shopping.product.price"/>><spring:message code="shopping.product.price"/></th>
												<th class="excel-cell" keyParam="product_sold_out_yn" valueParam=<spring:message code="shopping.product.soldoutYn"/>><spring:message code="shopping.product.soldoutYn"/></th>
												<th class="excel-cell" keyParam="use_yn" valueParam=<spring:message code="common.useYn"/>><spring:message code="common.useYn"/></th>
												<th class="excel-cell" keyParam="register_date" valueParam=<spring:message code="common.registerDate"/>><spring:message code="common.registerDate"/></th>
												<th></th>
											</tr>
											<!-- 양식 다운로드 프로퍼티 설정 -->
											<tr id="excelSampleHeaderInfo" saveFileName="상품등록" style="display: none;">
												<th class="excel-cell" keyParam="CATEGORY_CODE" valueParam="카테고리 코드"></th>
												<th class="excel-cell" keyParam="PRODUCT_CODE" valueParam="상품 코드"></th>
												<th class="excel-cell" keyParam="PRODUCT_NAME_DEFAULT" valueParam="상품명 기본"></th>
												<th class="excel-cell" keyParam="PRODUCT_NAME_KO" valueParam="상품명 한국어"></th>
												<th class="excel-cell" keyParam="PRODUCT_NAME_US" valueParam="상품명 영어"></th>
												<th class="excel-cell" keyParam="PRODUCT_NAME_CN" valueParam="상품명 중국어"></th>
												<th class="excel-cell" keyParam="PRODUCT_NAME_JP" valueParam="상품명 일본어"></th>
												<th class="excel-cell" keyParam="PRODUCT_DETAIL_DEFAULT" valueParam="상품 설명 기본"></th>
												<th class="excel-cell" keyParam="PRODUCT_DETAIL_KO" valueParam="상품 설명 한국어"></th>
												<th class="excel-cell" keyParam="PRODUCT_DETAIL_US" valueParam="상품 설명 영어"></th>
												<th class="excel-cell" keyParam="PRODUCT_DETAIL_CN" valueParam="상품 설명 중국어"></th>
												<th class="excel-cell" keyParam="PRODUCT_DETAIL_JP" valueParam="상품 설명 일본어"></th>
												<th class="excel-cell" keyParam="PRODUCT_PRICE" valueParam="상품 가격"></th>
												<c:if test="${accountTypeId == 1 }">
													<th class="excel-cell" keyParam="COMPANY_ID" valueParam="회사코드"></th>
												</c:if>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${not empty data.productList }">
													<c:forEach var="product" items="${data.productList }" varStatus="status">
														<tr>
															<td>
																<div class="custom-control custom-checkbox">
																	<input id="product_checkbox_${status.index}" product-id="${product.categoryId}" company-id="${product.companyId }" type="checkbox" name="product_checkbox" class="custom-control-input" onchange="javascript:checkBoxOneCheck(this,'product_checkbox_all');">
																	<label class="custom-control-label" for="product_checkbox_${status.index}"></label>
																</div>
															</td>
															<td>${product.rownum }</td>
															<c:if test="${accountTypeId == 1 }">
																<td>${product.companyName }</td>
															</c:if>
															<td>${product.categoryName }</td>
															<td>${product.productName }</td>
															<c:choose>
																<c:when test="${product.productImg eq null || product.productImg eq ''}">
																	<td></td>
																</c:when>
																<c:otherwise>
																	<td><img id="img${status.index }" src="${product.productImg }" height="50" width="50" onclick="openImg(${status.index });"/></td>
																</c:otherwise>
															</c:choose>
															<td><fmt:formatNumber value="${product.productPrice }" pattern="#,###" /></td>
															<td>${product.productSoldOutYn }</td>
															<td>${product.useYn}</td>
															<td><fmt:formatDate value="${product.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
															<td><button class="btn btn-primary" onclick="javascript:moveToPageWithReturnUrl('/shopping/product/${product.productId}');"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
															&nbsp;<button class="btn btn-warning" onclick="javascript:removeProduct(${product.productId},${product.companyId});"><spring:message code="common.btn.delete"/><img src="/resources/images/icon/icon_delete_black.png"/></button>&nbsp;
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
									<table class="table">
										<tbody>
											<tr>${data.pagination}</tr>
										</tbody>
									</table>
								</div>
							</div>
						</div>
						<button class="btn btn-primary btn-add" onclick="javascript:moveToPageWithReturnUrl('/shopping/product');"><spring:message code="common.btn.add"/></button>
					</div>
					<div class="card-footer small text-muted">${page_menu_cardMessage }</div>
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
	<div class="modal fade" id="companyIdModal" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-sm" role="document">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title"><spring:message code="modal.select.company"/></h5>
				</div>
				<div class="modal-body" id="companyIdModalBody">
					<div id="tree"></div>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-primary" onclick="javascript:getSampleFile(); return false;"><spring:message code="common.btn.ok"/></button>
					<button type="button" class="btn btn-secondary" onclick="javascript:hideCompanyListModal();"><spring:message code="common.btn.cancel"/></button>
				</div>
			</div>
		</div>
	</div>
</body>
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
<script>
	//이미지 클릭시 새창으로 이미지 열기(크게 보기)
	function openImg(index){
		window.open($('#img'+index).attr("src"));
	}
</script>
</html>