<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>

<spring:message code="accountWrite.noName" 		var="accountWriteNoName"></spring:message>
<spring:message code="accountWrite.noTel" 		var="accountWriteNoTel"></spring:message>
<spring:message code="accountWrite.noEmail" 	var="accountWriteNoEmail"></spring:message>
<spring:message code="accountWrite.noId" 		var="accountWriteNoId"></spring:message>
<spring:message code="accountWrite.noPw" 		var="accountWriteNoPw"></spring:message>
<spring:message code="accountWrite.noPw2" 		var="accountWriteNoPw2"></spring:message>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script type="text/javascript">
_MULTILANG["accountWriteNoName"] = 							'${accountWriteNoName}';
_MULTILANG["accountWriteNoTel"] = 							'${accountWriteNoTel}';
_MULTILANG["accountWriteNoEmail"] = 							'${accountWriteNoEmail}';
_MULTILANG["accountWriteNoId"] = 								'${accountWriteNoId}';
_MULTILANG["accountWriteNoPw"] = 								'${accountWriteNoPw}';
_MULTILANG["accountWriteNoPw2"] = 							'${accountWriteNoPw2}';
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/account/accountWriteTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path}/lib/RSA/jsencrypt.min.js" type="text/javascript"></script>
<script src="${resource_path }/js/account/accountWriteTms.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="accountlist.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/accounts"><spring:message code="accountList.nav2"/></a></li>
						<c:choose>
							<c:when test="${empty data.account}">
								<li class="breadcrumb-item active"><spring:message code="accountList.nav3"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item active"><spring:message code="accountList.nav4"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.account}">
							<spring:message code="accountList.nav3"/>
						</c:when>
						<c:otherwise>
							<spring:message code="accountList.nav4"/>
						</c:otherwise>
					</c:choose>
				</div>
				<form>
					<div class="card mb-3 common-card">
						<div class="card-body">
							<div class="form-row">
								<div class="col-md-3 mb-3">
									<input type="hidden" name="accountId" value="${data.account.accountId }">
									<label for="accountTypeId"><spring:message code="accountWrite.selectType"/></label>
									<select name="accountTypeId" id="accountTypeId" aria-controls="dataTable" class="form-control" onchange="javascript:showHideCompanyAccountType();">
										<c:forEach var="accountType" items="${data.accountTypeList }">
											<option ${accountType.accountTypeId eq data.account.accountTypeId ? 'selected':'' } value="${accountType.accountTypeId }">${accountType.accountTypeName }</option>
										</c:forEach>
									</select>
								</div>
								<div class="col-md-3 mb-3 company-account-type" ${data.account.accountTypeId eq 2 ? 'style="display: block;"':'style="display: none;"' }>
									<label for="companyId"><spring:message code="accountWrite.selectCompany"/></label>
									<select name="companyId" id="companyId" aria-controls="dataTable" class="form-control">
										<c:forEach var="companyIdList" items="${data.companyIdList }">
											<option ${companyIdList.companyId eq data.account.companyId ? 'selected':'' } value="${companyIdList.companyId }">${companyIdList.companyName }</option>
										</c:forEach>
									</select>
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-3 mb-3">
									<label for="accountName"><spring:message code="accountWrite.inputName"/></label>
									<input  maxlength="10" name="accountName" id="accountName" class="form-control" autocomplete="off" value="${data.account.accountName }">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="account"><spring:message code="accountWrite.account"/></label>
									<input  maxlength="20" autocomplete="off" name="account" id="account" type="text" class="form-control" value="${data.account.account }" >
								</div>
								<div class="col-md-2 mb-2">
									<label for="newPassword"><spring:message code="accountWrite.pw"/></label>
									<input maxlength="20" name="newPassword" id="newPassword" type="password" class="form-control" autocomplete="off" value="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="newPasswordCheck"><spring:message code="accountWrite.pwck"/></label>
									<input maxlength="20" name="newPasswordCheck" id="newPasswordCheck" type="password" class="form-control" autocomplete="off" value="">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-3 mb-3">
									<label for="accountTel"><spring:message code="accountWrite.inputTel"/></label>
									<input  maxlength="15" name="accountTel" id="accountTel" class="form-control" autocomplete="off" value="${data.account.accountTel }">
								</div>
							</div>
							<div class="form-row">
								<div class="col-md-6 mb-6">
									<label for="mail1"><spring:message code="accountWrite.inputEmail"/></label>
									<div class="col-md-12 mb-12 email-input-wrap">
										<input  maxlength="40" autocomplete="off" type="text" id="mail1" maxlength="40" class="form-control email-input" value="${fn:split(data.account.accountEmail,'@')[0]}">
										<fontface="arial">@</fontface="arial">
										<input autocomplete="off" type="text" id="mail2" maxlength="40" class="form-control email-input" value="${fn:split(data.account.accountEmail,'@')[1]}">
										<select aria-controls="dataTable" class="form-control email-input" onchange="setMailForm(this);">
											<option ${fn:split(data.account.accountEmail,'@')[1] eq '' ? 'selected' : ''} value=""><spring:message code="accountWrite.selfEmail"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'naver.com' ? 'selected' : ''} value="naver.com"><spring:message code="accountWrite.naver.com"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'gmail.com' ? 'selected' : ''} value="gmail.com"><spring:message code="accountWrite.gmail.com"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'hanmail.net' ? 'selected' : ''} value="hanmail.net"><spring:message code="accountWrite.hanmail.net"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'hotmail.com' ? 'selected' : ''} value="hotmail.com"><spring:message code="accountWrite.hotmail.com"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'chollian.net' ? 'selected' : ''} value="chollian.net"><spring:message code="accountWrite.chollian.net"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'hitel.net' ? 'selected' : ''} value="hitel.net"><spring:message code="accountWrite.hitel.net"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'dreamwiz.com' ? 'selected' : ''} value="dreamwiz.com"><spring:message code="accountWrite.dreamwiz.com"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'yahoo.co.kr' ? 'selected' : ''} value="yahoo.co.kr"><spring:message code="accountWrite.yahoo.co.kr"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'lycos.co.kr' ? 'selected' : ''} value="lycos.co.kr"><spring:message code="accountWrite.lycos.co.kr"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'netian.com' ? 'selected' : ''} value="netian.com"><spring:message code="accountWrite.netian.com"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'korea.com' ? 'selected' : ''} value="korea.com"><spring:message code="accountWrite.korea.com"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'orgio.net' ? 'selected' : ''} value="orgio.net"><spring:message code="accountWrite.orgio.net"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'empal.com' ? 'selected' : ''} value="empal.com"><spring:message code="accountWrite.empal.com"/></option>
											<option ${fn:split(data.account.accountEmail,'@')[1] eq 'hanafos.com' ? 'selected' : ''} value="hanafos.com"><spring:message code="accountWrite.hanafos.com"/></option>
										</select>
										<input type="hidden" name="accountEmail">
									</div>
								</div>
							</div>
							<div class="form-row">
								<c:if test="${not empty data.account}">
									<div class="col-md-3 mb-3">
										<label for="loginIp"><spring:message code="accountWrite.ip"/></label>
										<input name="loginIp" id="loginIp" type="text" class="form-control" value="${data.account.loginIp }" disabled="disabled">
									</div>
									<div class="col-md-1 mb-1">
										<label for="loginDeviceType"><spring:message code="accountList.accountDeviceType"/></label>
										<select name="loginDeviceType" aria-controls="dataTable" class="form-control" disabled="disabled">
											<option selected></option>
											<option ${data.account.loginDeviceType eq 0 ? 'selected':'' } value="0"><spring:message code="accountList.pc"/></option>
											<option ${data.account.loginDeviceType eq 1 ? 'selected':'' } value="1"><spring:message code="accountList.mo"/></option>
											<option ${data.account.loginDeviceType eq 2 ? 'selected':'' } value="2"><spring:message code="accountList.ta"/></option>
											<option ${data.account.loginDeviceType eq 3 ? 'selected':'' } value="3"><spring:message code="accountList.etc"/></option>
										</select>
									</div>

								</c:if>
							</div>
							<div class="form-row">
								<c:if test="${not empty data.account}">
									<div class="col-md-4 mb-4">
										<label for="accessToken"><spring:message code="accountList.accessToken"/></label>
										<input name="accessToken" id="accessToken" type="text" class="form-control" value="${data.account.accessToken }" disabled="disabled">
									</div>
									<div class="col-md-3 mb-3">
										<label for="serverIp"><spring:message code="accountList.serverIp"/></label>
										<input name="serverIp" id="serverIp" type="text" class="form-control" value="${data.account.serverIp }" disabled="disabled">
									</div>
								</c:if>
							</div>
							<div class="form-row">
								<c:if test="${not empty data.account}">
									<div class="col-md-3 mb-3">
										<label for="registerDate"><spring:message code="common.registerDate"/></label>
										<input name="registerDate" id="registerDate" type="text" class="form-control" value="<fmt:formatDate value="${data.account.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" />" disabled="disabled">
									</div>
									<div class="col-md-3 mb-3">
										<label for="updateDate"><spring:message code="common.updateDate"/></label>
										<input name="updateDate" id="updateDate" type="text" class="form-control" value="<fmt:formatDate value="${data.account.updateDate}" pattern="yyyy-MM-dd HH:mm:ss" />" disabled="disabled">
									</div>
								</c:if>
							</div>
							<div class="form-row">
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select name="useYn" id="useYn" aria-controls="dataTable" class="form-control">
										<option ${data.account.useYn eq "Y" ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.account.useYn eq "N" ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
							</div>
							<br>
							<div class="form-row">
								<div class="col-md-12 mb-12 center-block">
									<c:choose>
										<c:when test="${not empty data.account }">
											<button class="btn btn-primary" name="accountUpdateButton" onclick="javascript:updateAccount(); return false;"><spring:message code="common.btn.update"/></button>
										</c:when>
										<c:otherwise>
											<button class="btn btn-primary" name="accountUpdateButton" onclick="javascript:addAccount(); return false;"><spring:message code="common.btn.add"/></button>
										</c:otherwise>
									</c:choose>
									<button class="btn btn-warning" onclick="javascript:moveToReutrnUrl(); return false;"><spring:message code="common.btn.cancel"/></button>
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
</body>
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
</html>