<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="company.right.root.group" 		var="companyRightRootGroup"></spring:message>
<spring:message code="company.no.company" 		var="companyNoCompany"></spring:message>
<spring:message code="company.delete.confirm" 		var="companyDeleteConfirm"></spring:message>
<spring:message code="company.delete" 		var="companyDelete"></spring:message>
<spring:message code="common.requirLogin" 		var="commonRequirLogin"></spring:message>
<spring:message code="company.add.confirm" 		var="companyAddConfirm"></spring:message>
<spring:message code="company.added" 		var="companyAdded"></spring:message>
<spring:message code="company.updated" 		var="companyUpdated"></spring:message>
<spring:message code="company.update.confirm" 		var="companyUpdateConfirm"></spring:message>

<spring:message code="company.ceo.wrong" 		var="companyCeoWrong"></spring:message>
<spring:message code="company.tel.wrong" 		var="companyTelWrong"></spring:message>
<spring:message code="company.zip.wrong" 		var="companyZipWrong"></spring:message>
<spring:message code="company.addr.wrong" 		var="companyAddrWrong"></spring:message>
<spring:message code="company.addrd.wrong" 		var="companyAddrdWrong"></spring:message>
<spring:message code="company.bizno.wrong" 		var="companyBiznoWrong"></spring:message>
<spring:message code="company.fax.wrong" 		var="companyFaxWrong"></spring:message>
<spring:message code="company.manager.wrong" 	var="companyManagerWrong"></spring:message>
<spring:message code="company.hp.wrong" 		var="companyHpWrong"></spring:message>
<spring:message code="company.email.wrong" 		var="companyEmailWrong"></spring:message>
<spring:message code="company.sdate.wrong" 		var="companySdateWrong"></spring:message>
<spring:message code="company.edate.wrong" 		var="companyEdateWrong"></spring:message>
<spring:message code="company.right.header1" 	var="companyRightHeader1"></spring:message>
<spring:message code="company.right.header2" 	var="companyRightHeader2"></spring:message>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script type="text/javascript">
_MULTILANG["companyRightRootGroup"] = '${companyRightRootGroup}';
_MULTILANG["companyNoCompany"] = '${companyNoCompany}';
_MULTILANG["companyDeleteConfirm"] = '${companyDeleteConfirm}';
_MULTILANG["companyDelete"] = '${companyDelete}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["companyAddConfirm"] = '${companyAddConfirm}';
_MULTILANG["companyAdded"] = '${companyAdded}';
_MULTILANG["companyUpdated"] = '${companyUpdated}';
_MULTILANG["companyUpdateConfirm"] = '${companyUpdateConfirm}';

_MULTILANG["companyCompanyWrong"] = '${companyCompanyWrong}';
_MULTILANG["companyCeoWrong"] = '${companyCeoWrong}';
_MULTILANG["companyTelWrong"] = '${companyTelWrong}';
_MULTILANG["companyZipWrong"] = '${companyZipWrong}';
_MULTILANG["companyAddrWrong"] = '${companyAddrWrong}';
_MULTILANG["companyAddrdWrong"] = '${companyAddrdWrong}';
_MULTILANG["companyBiznoWrong"] = '${companyBiznoWrong}';
_MULTILANG["companyFaxWrong"] = '${companyFaxWrong}';
_MULTILANG["companyManagerWrong"] = '${companyManagerWrong}';
_MULTILANG["companyHpWrong"] = '${companyHpWrong}';
_MULTILANG["companyEmailWrong"] = '${companyEmailWrong}';
_MULTILANG["companySdateWrong"] = '${companySdateWrong}';
_MULTILANG["companyEdateWrong"] = '${companyEdateWrong}';
_MULTILANG["companyRightHeader1"] = '${companyRightHeader1}';
_MULTILANG["companyRightHeader2"] = '${companyRightHeader2}';
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/solution/company.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/solution/company.js?${resource_version}"></script>
<link href="${resource_path}/lib/gijgo-combined-1.9.13/css/gijgo.min.css" rel="stylesheet" type="text/css">
<!-- <link rel="stylesheet" href="http://code.jquery.com/ui/1.8.18/themes/base/jquery-ui.css" type="text/css" /> -->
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
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="company.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/companys"><spring:message code="company.nav2"/></a></li>
					</ol>
					<spring:message code="company.title"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body company-form-body">
						<div class="col-lg-3 col-md-3 organization-wrap">
							<div class="organization-header">
								<span><spring:message code="company.left.header1"/></span>
							</div>
 							<div class="organization-body">
 								<div id="tree"></div>
 							</div>
 							<div class="organization-footer">
								<div class="button-list-wrap">
									<ul class="button-list-ul">
										<li class="button-list-li">
											<button onclick="javascript:openNewAddCompanyLayer(); return false;" class="company-manage-button btn btn-primary"><spring:message code="company.left.btn.new"/></button>
											<button onclick="javascript:removeCompany(); return false;" class="company-manage-button btn btn-primary"><spring:message code="company.left.btn.remove"/></button>
										</li>
									</ul>
									<ul class="button-list-ul">
										<li class="button-list-li">
											<button onclick="javascript:moveAccountListPage(); return false;" class="company-manage-button btn btn-primary">관리자 리스트 보기</button>
											<button onclick="javascript:moveRoomListPage(); return false;" class="company-manage-button btn btn-primary">객실 리스트 보기</button>
										</li>
									</ul>
								</div>
 							</div>
						</div>
						<div class="col-lg-8 col-md-8 companyInfo-wrap">
							<div class="companyInfo-header">
								<span class="title"><spring:message code="company.right.header1"/></span>
							</div>
							<div class="companyInfo-body" >
								<!-- 회사 미선택 시 -->
								<div id="noData" class="no-data">
									<h1><spring:message code="company.select.company"/></h1>
								</div>
								<!-- 회사 선택 시 -->
								<div id="companyInfo" style="display: none;">
									<div class="form-row">
										<div class="col-lg-4 col-md-4">
											<input type="hidden" name="companyId">
											<input type="hidden" name="groupOrder">
											<input type="hidden" name="companyOrder">
											<input type="hidden" name="companyDept">
											<label for="companyName"><spring:message code="company.company.name"/></label>
											<input maxlength="20" name="companyName" id="companyName" type="text" class="form-control" placeholder="<spring:message code="company.company.name.ph"/>">
										</div>
										<div class="col-lg-4 col-md-4">
											<label for="companyCeoName"><spring:message code="company.right.company.name"/></label>
											<input maxlength="10" name="companyCeoName" id="companyCeoName" type="text" class="form-control" placeholder="<spring:message code="company.right.company.name.ph"/>">
										</div>
										<div class="col-lg-4 col-md-4">
											<label for="companyTel"><spring:message code="company.right.company.tel"/></label>
											<input maxlength="15" name="companyTel" id="companyTel" type="text" class="form-control" placeholder="<spring:message code="company.right.company.tel.ph"/>">
										</div>
									</div>
									<div class="form-row">
										<div class="col-lg-4 col-md-4">
											<label for="companyZipCode"><spring:message code="company.right.company.zipcode"/></label>
											<input maxlength="10" name="companyZipCode" id="companyZipCode" type="text" class="form-control" readonly="readonly" placeholder="<spring:message code="company.right.company.zipcode.ph"/>">
										</div>
										<div class="col-lg-2 col-md-2">
											<button style="position: absolute; bottom: 0;" type="button" class="btn btn-primary" onclick="goAddrPopup('companyAddress'); return false;"><spring:message code="company.right.btn.find"/><img src="/resources/images/icon/icon_search_white.png"/></button>
										</div>
										<div class="col-lg-6 col-md-6">
											<label for="companyAddress"><spring:message code="company.right.btn.addr"/></label>
											<input maxlength="50" name="companyAddress" id="companyAddress" type="text" class="form-control" readonly="readonly" placeholder="<spring:message code="company.right.company.zipcode.ph"/>">
										</div>
									</div>
									<div class="form-row">
										<div class="col-lg-12 col-md-12">
											<label for="companyAddressDetail"><spring:message code="company.right.btn.addr.detail"/></label>
											<input maxlength="50" name="companyAddressDetail" id="companyAddressDetail" type="text" class="form-control" placeholder="<spring:message code="company.right.btn.addr.detail.ph"/>">
										</div>
									</div>
									<div class="form-row">
										<div class="col-lg-6 col-md-6">
											<label for="companyBizNo"><spring:message code="company.right.company.no"/></label>
											<input maxlength="20" name="companyBizNo" id="companyBizNo" type="text" class="form-control" placeholder="<spring:message code="company.right.company.no.ph"/>">
										</div>
										<div class="col-lg-6 col-md-6">
											<label for="companyFax"><spring:message code="company.right.fax.no"/></label>
											<input maxlength="15" name="companyFax" id="companyFax" type="text" class="form-control" placeholder="<spring:message code="company.right.fax.no.ph"/>">
										</div>
									</div>
									<div class="form-row">
										<div class="col-lg-4 col-md-4">
											<label for="companyUserName"><spring:message code="company.right.manager"/></label>
											<input maxlength="10" name="companyUserName" id="companyUserName" type="text" class="form-control" placeholder="<spring:message code="company.right.manager.ph"/>"">
										</div>
										<div class="col-lg-4 col-md-4">
											<label for="companyUserPhone"><spring:message code="company.right.manager.phone"/></label>
											<input maxlength="15" name="companyUserPhone" id="companyUserPhone" type="text" class="form-control" placeholder="<spring:message code="company.right.manager.phone.ph"/>">
										</div>
										<div class="col-lg-4 col-md-4">
											<label for="companyUserEmail"><spring:message code="company.right.manager.email"/></label>
											<input maxlength="50" name="companyUserEmail" id="companyUserEmail" type="email" class="form-control" placeholder="name@example.com">
										</div>
									</div>
									<div class="form-row">
										<!-- 초기 생성시는 없음. -->
										<div class="col-lg-3 col-md-3">
											<label for="iotUseYn"><spring:message code="company.iot.yn"/></label>
											<select class="form-control" name="iotUseYn" id="iotUseYn">
												<option value="Y"><spring:message code="company.iot.y"/></option>
												<option value="N"><spring:message code="company.iot.n"/></option>
											</select>
										</div>
										<div class="col-lg-3 col-md-3">
											<label for="parentId"><spring:message code="company.right.group"/></label>
											<select class="form-control" name="parentId" id="parentId">

											</select>
										</div>
										<div class="col-lg-3 col-md-3">
											<label for="contractDate"><spring:message code="company.right.cont.start"/></label>
											<input id="contractDate" name="contractDate" class="datepicker"/>
											<!-- <input class="form-control" readonly="readonly" id="date" value=""/> -->
										</div>
										<div class="col-lg-3 col-md-3">
											<label for="contractEndDate"><spring:message code="company.right.cont.end"/></label>
											<input id="contractEndDate" name="contractEndDate" class="datepicker"/>
											<!-- <input class="form-control" readonly="readonly" id="date" value=""/> -->
										</div>
									</div>
									<div class="form-row">
										<!-- 초기 생성시는 없음. -->
										<div class="col-lg-3 col-md-3">
											<label for="companyStatus"><spring:message code="company.right.status"/></label>
											<select class="form-control" name="companyStatus" id="companyStatus">
												<option value="A"><spring:message code="company.right.type.a"/></option>
												<option value="B"><spring:message code="company.right.type.b"/></option>
												<option value="C"><spring:message code="company.right.type.c"/></option>
												<option value="D"><spring:message code="company.right.type.d"/></option>
											</select>
										</div>
										<div class="col-lg-3 col-md-3">
											<label for="registerDate"><spring:message code="common.registerDate"/></label>
											<input id="registerDate" name="registerDate" type="text" class="form-control" readonly="readonly" >
										</div>
										<div class="col-lg-3 col-md-3">
											<label for="updateDate"><spring:message code="common.updateDate"/></label>
											<input id="updateDate" name="updateDate" type="text" class="form-control" readonly="readonly" >
										</div>
										<!-- 초기 생성시는 없음. -->
									</div>
									<div class="form-row update-button-row">
										<button class="btn btn-primary company-update-button" id="updateCompanyButton" onclick="javascript:updateCompany(); return false;"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
										<button style="display: none;" class="btn btn-primary company-update-button" id="addCompanyButton" onclick="javascript:addCompany(); return false;"><spring:message code="common.btn.add"/></button>
									</div>
								</div>
							</div>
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