<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>

<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/solution/menuModify.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/solution/menuModify.js?${resource_version}"></script>
</head>
<body id="page-top">
	<!-- 헤더 공통 -->
	<%@include file="/WEB-INF/views/common/header.jsp"%>
	<div id="wrapper">
		<!-- 사이드바 공통 -->
		<%@include file="/WEB-INF/views/common/sidebar.jsp"%>
		<!--// 사이드바 공통 -->
		<input type="hidden" name="returnUrl" value="${returnUrl }"/>
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item">솔루션 관리</li>
						<li class="breadcrumb-item active"><a href="menus">메뉴 설정</a></li>
						<c:choose>
							<c:when test="${empty data.menu}">
								<li class="breadcrumb-item active">메뉴 등록</li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item active">메뉴 변경</li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.menu}">
							메뉴 등록
						</c:when>
						<c:otherwise>
							메뉴 변경
						</c:otherwise>
					</c:choose>
				</div>
				<form id="menuForm">
					<input type="hidden" value="${data.menu.menuId }" name="menuId">
					<input type="hidden" name="companyIdList" value="${data.menu.companyIdList }">
					<div class="card mb-3 common-card">

						<div class="card-body">
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="nameDefault">메뉴명 기본</label>
									<input maxlength="25" name="nameDefault" id="nameDefault" class="form-control" autocomplete="off" value="${data.menu.nameDefault }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="nameKo">메뉴명 한국어</label>
									<input maxlength="25" name="nameKo" id="nameKo" class="form-control" autocomplete="off" value="${data.menu.nameKo }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="nameUs">메뉴명 영어</label>
									<input maxlength="25" name="nameUs" id="nameUs" class="form-control" autocomplete="off" value="${data.menu.nameUs }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="nameCn">메뉴명 중국어</label>
									<input maxlength="25" name="nameCn" id="nameCn" class="form-control" autocomplete="off" value="${data.menu.nameCn }">
								</div>
								<div class="col-md-2 mb-2">
									<label for="nameJp">메뉴명 일본어</label>
									<input maxlength="25" name="nameJp" id="nameJp" class="form-control" autocomplete="off" value="${data.menu.nameJp }">
								</div>
							</div>

							<c:choose>
								<c:when test="${empty data.menu }">
									<div class="form-row" id="menu-type-config-div">
										<div class="col-sm-12 col-md-2">
											<label for="menu-type">메뉴 타입</label>
											<select class="form-control" id="menu-type" onchange="javascript:changeMenuType(this);">
												<option value="main">메인 메뉴</option>
												<option value="sub">서브 메뉴</option>
											</select>
										</div>
										<div class="col-md-2 mb-2 sub-type" style="display:none;">
											<label for="menuLink">링크</label>
											<input id="menuLink" name="menuLink" class="form-control" disabled autocomplete="off">
										</div>
										<div class="col-sm-12 col-md-2 sub-type" style="display:none;">
											<label for="parentId">부모 메뉴</label>
											<select class="form-control" id="parentId" name="parentId" disabled onchange="javascript:changeParentMenu(this);">
												<c:forEach var="root" items="${data.rootMenuList }">
													<option value="${root.menuId }">${root.name }</option>
												</c:forEach>
											</select>
										</div>
										<div class="col-sm-12 col-md-2 sub-type" style="display:none;">
											<input type="hidden" name="menuOrderId" value="" disabled>
											<label for="">메뉴 위치</label>
											<ul id="sortable" class="list-group" id="subMenuList">
												<c:forEach var="sub" items="${data.subMenuList }">
													<li class="list-group-item">${sub.name }</li>
												</c:forEach>
												<li class="list-group-item active">메 뉴</li>
											</ul>
										</div>
									</div>
									<br>
								</c:when>
								<c:otherwise>
									<c:if test="${data.menu.parentId ne 0 }">
										<div class="form-row" id="menu-type-config-div">
											<!-- 서브 메뉴일때만 노출 -->
											<div class="col-md-2 mb-2">
												<label for="menuLink">링크</label>
												<input id="menuLink" name="menuLink" value="${data.menu.menuLink }" class="form-control" autocomplete="off">
											</div>
											<div class="col-sm-12 col-md-2">
												<label for="parentId">부모 메뉴</label>
												<select class="form-control" id="parentId" name="parentId" onchange="javascript:changeParentMenu(this);">
													<c:forEach var="root" items="${data.rootMenuList }">
														<option value="${root.menuId }" ${root.menuId eq data.menu.parentId ? 'selected' : ''}>${root.name }</option>
													</c:forEach>
												</select>
											</div>
											<div class="col-sm-12 col-md-2">
												<input type="hidden" name="menuOrderId" value="${data.menu.menuOrderId }">
												<label for="sortable">메뉴 위치</label>
												<ul id="sortable" class="list-group" id="subMenuList">
													<c:forEach var="sub" items="${data.subMenuList }">
														<li class="list-group-item ${sub.menuId eq data.menu.menuId ? 'active' : 'disable-sort-item' }">${sub.name }</li>
													</c:forEach>
												</ul>
											</div>
										</div>
										<br>
									</c:if>
								</c:otherwise>
							</c:choose>
							<div class="form-row" id="accountTypeIdCheckBox">
								<input type="hidden" name="accountTypeIdList" value="${data.menu.accountTypeIdList }">
								<c:forEach var="accountType" items="${data.accountTypeList }">
									<c:choose>
										<c:when test="${accountType.accountTypeId == 2 }">
											<div class="col-md-2 mb-2">
												<div class="custom-control custom-checkbox">
													<input type="checkbox" class="custom-control-input child-checkbox" onchange="javascript:checkedCompanyUser(); return false;" id="${accountType.accountTypeId }" ${fn:contains(data.menu.accountTypeIdList, accountType.accountTypeId) ? 'checked' : ''}>
													<label class="custom-control-label" for="${accountType.accountTypeId }">${accountType.accountTypeName }</label>
												</div>
											</div>
										</c:when>
										<c:otherwise>
											<div class="col-md-2 mb-2">
												<div class="custom-control custom-checkbox">
													<input type="checkbox" class="custom-control-input child-checkbox" onchange="javascript:updateCheckList(); return false;" id="${accountType.accountTypeId }" ${fn:contains(data.menu.accountTypeIdList, accountType.accountTypeId) ? 'checked' : ''}>
													<label class="custom-control-label" for="${accountType.accountTypeId }">${accountType.accountTypeName }</label>
												</div>
											</div>
										</c:otherwise>
									</c:choose>
									
								</c:forEach>
							</div>
				        	<div class="form-row">
				        		<div class="col-md-2 mb-2">
									<label for="useYn">사용 여부</label>
									<select name="useYn" id="useYn" aria-controls="dataTable" class="form-control">
										<option value="Y" ${data.menu.useYn eq 'Y' ? 'selected' : ''} >사용</option>
										<option value="N" ${data.menu.useYn eq 'N' ? 'selected' : ''} >미사용</option>
									</select>
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-12 mb-12 center-block">
									<c:choose>
										<c:when test="${not empty data.menu }">
											<button class="btn btn-primary" type="button" onclick="javascript:modifyMenu(); return false;"><spring:message code="common.btn.update"/></button>
										</c:when>
										<c:otherwise>
											<button class="btn btn-primary" type="button" onclick="javascript:modifyMenu(); return false;"><spring:message code="common.btn.add"/></button>
										</c:otherwise>
									</c:choose>
									<button class="btn btn-warning" type="button" onclick="javascript:moveToReutrnUrl(); return false;"><spring:message code="common.btn.cancel"/></button>
								</div>
							</div>
						</div>
					</div>
				</form>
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
				<div class="modal-body" id="companyIdCheckBox">
					<c:forEach var="companyIdList" items="${data.companyIdList }">
						<div class="custom-control custom-checkbox">
							<input type="checkbox" class="custom-control-input child-checkbox" onchange="javascript:updateCheckList(); return false;" id="${companyIdList.companyId }" ${fn:contains(data.menu.accountTypeIdList, companyIdList.companyId) ? 'checked' : ''}>
							<label class="custom-control-label" for="${companyIdList.companyId }">${companyIdList.companyName }</label>
						</div>
					</c:forEach>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary" onclick="javascript:hideCompanyListModal();"><spring:message code="common.btn.ok"/></button>
				</div>
			</div>
		</div>
	</div>
</body>
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
</html>