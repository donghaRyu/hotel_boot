<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="login.no.id" var="loginNoId"/>
<spring:message code="login.no.pw" var="loginNoPw"/>
<spring:message code="login.wrong.id" var="loginWrongId"/>
<spring:message code="login.wrong.pw" var="loginWrongPw"/>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["loginNoId"] = '${loginNoId}';
_MULTILANG["loginNoPw"] = '${loginNoPw}';
_MULTILANG["loginWrongId"] = '${loginWrongId}';
_MULTILANG["loginWrongPw"] = '${loginWrongPw}';
</script>
<link rel="stylesheet" type="text/css" href="${resource_path}/css/home/login.css?${resource_version}" >
<script src="${resource_path}/lib/jquery/backstretch/jquery.backstretch.min.js" type="text/javascript" ></script>
<script src="${resource_path}/lib/RSA/jsencrypt.min.js" type="text/javascript"></script>
<script src="${resource_path}/js/home/login.js?${resource_version}" type="text/javascript"></script>
</head>
<body class="bg-dark">
	<div class="container">
		<div class="card card-login mx-auto mt-5">
			<div class="card-header"><h2>ALAN</h2></div>
			<div class="card-body">
				<form name="loginForm">
					<div class="form-group">
						<div class="form-label-group">
							<input type="text" id="account" name="account" autocomplete="off" class="form-control" placeholder="<spring:message code="login.id"/>" required="required" autofocus="autofocus" value="">
							<label for="account"><spring:message code="login.id"/></label>
						</div>
					</div>
					<div class="form-group">
						<div class="form-label-group">
							<input type="password" id="accountPassword_tmp" autocomplete="off" name="accountPassword_tmp" class="form-control" placeholder="<spring:message code="login.pw"/>" required="required" value="">
							<input type="hidden" id="accountPassword" name="accountPassword">
							<label for="accountPassword_tmp"><spring:message code="login.pw"/></label>
						</div>
					</div>
					<div class="form-group">
						<div class="checkbox">
							<label>
								<input type="checkbox" name="saveId" id="saveId" value="remember-me">&nbsp;<spring:message code="login.check.auto"/>
							</label>
						</div>
					</div>
					<div class="form-group">
						<select class="form-control" name="lang" id="lang">
							<option value="ko"><spring:message code="common.lang.ko"/></option>
							<option value="us"><spring:message code="common.lang.us"/></option>
							<option value="cn"><spring:message code="common.lang.cn"/></option>
							<option value="jp"><spring:message code="common.lang.jp"/></option>
						</select>
					</div>
					<a class="btn btn-primary btn-block" href="#" onclick="javascript:login(); return false;"><spring:message code="login.btn.login"/></a>
				</form>
			</div>
		</div>
	</div>
</body>
</html>