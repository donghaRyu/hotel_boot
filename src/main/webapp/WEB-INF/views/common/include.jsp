<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ page import="java.util.Locale" %>
<%
	Locale locale = request.getLocale();
	String language = locale.getDefault().getLanguage();
	request.setAttribute("_MULTILANG_DEFAULT", language);
%>
<spring:message code="common.default.alert.header" var="commonDefaultAlertHeader"></spring:message>
<spring:message code="common.default.notice.content" var="commonDefaultNoticeContent"></spring:message>
<spring:message code="common.confirm.btn.ok" var="commonConfirmBtnOk"></spring:message>
<spring:message code="common.confirm.btn.cancel" var="commonConfirmBtnCancel"></spring:message>
<spring:eval expression="@fileinfo['file.server.host']" var="file_server_host"/>
<spring:eval expression="@fileinfo['file.dir.path']" var="file_dir_path"/>
<script>
//페이지 전역에서 사용하는 다국어 객체:
var _MULTILANG = {};
var _ACCOUNT_ID = '${user.accountId}';
var _FILE_SERVER_HOST = '${file_server_host}';
var _FILE_DIR_PATH = '${file_dir_path}'
var RESOURCE_PATH = '${resource_path}';
//다국어 기본 설정값
var _MULTILANG_DEFAULT = '${_MULTILANG_DEFAULT}';
_MULTILANG["commonDefaultAlertHeader"] = '${commonDefaultAlertHeader}';
_MULTILANG["commonDefaultNoticeContent"] = '${commonDefaultNoticeContent}';
_MULTILANG["commonConfirmBtnOk"] = '${commonConfirmBtnOk}';
_MULTILANG["commonConfirmBtnCancel"] = '${commonConfirmBtnCancel}';
</script>
<link rel="shortcut icon" href="${resource_path}/images/pavicon.ico">
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
<meta name="description" content="alan 관리자  페이지">
<meta name="author" content="alan">
<title>ALAN</title>
<!-- css -->
<link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
<link href="${resource_path}/lib/gijgo-combined-1.9.13/css/gijgo.min.css" rel="stylesheet" type="text/css">
<link href="${resource_path}/lib/startbootstrap-sb-admin/vendor/fontawesome-free/css/all.min.css" rel="stylesheet" type="text/css">
<link href="${resource_path}/lib/startbootstrap-sb-admin/css/sb-admin.css" rel="stylesheet" type="text/css">
<link href="${resource_path}/lib/jquery/jbox/jBox.Confirm.css" rel="stylesheet" type="text/css">
<link href="${resource_path}/lib/jquery/jbox/jBox.css" rel="stylesheet" type="text/css">
<link href="${resource_path}/lib/jquery/jbox/jBox.Image.css" rel="stylesheet" type="text/css">
<link href="${resource_path}/lib/jquery/jbox/jBox.Notice.css" rel="stylesheet" type="text/css">
<link href="${resource_path}/lib/jquery/malihu-custom-scrollbar-plugin-master/jquery.mCustomScrollbar.min.css" rel="stylesheet" type="text/css">
<link href="${resource_path}/css/common/common.css" rel="stylesheet" type="text/css">
<!--// css -->
<!-- javascript -->
<script src="${resource_path}/lib/startbootstrap-sb-admin/vendor/jquery/jquery.min.js"></script>
<script src="${resource_path}/lib/jquery/ui/jquery-ui.min.js"></script>
<script src="${resource_path}/lib/gijgo-combined-1.9.13/js/gijgo.js"></script>
<script src="${resource_path}/lib/gijgo-combined-1.9.13/js/messages/messages.kr-ko.min.js"></script>
<script src="${resource_path}/lib/gijgo-combined-1.9.13/js/messages/messages.ja-jp.min.js"></script>
<script src="${resource_path}/lib/gijgo-combined-1.9.13/js/messages/messages.zh-cn.min.js"></script>
<script src="${resource_path}/lib/startbootstrap-sb-admin/vendor/bootstrap/js/bootstrap.bundle.min.js"></script>
<script src="${resource_path}/lib/startbootstrap-sb-admin/vendor/jquery-easing/jquery.easing.min.js"></script>
<script src="${resource_path}/lib/jquery/toast/jquery.toaster.js"></script>
<script src="${resource_path}/lib/jquery/jbox/jBox.Confirm.min.js"></script>
<script src="${resource_path}/lib/jquery/jbox/jBox.Image.min.js"></script>
<script src="${resource_path}/lib/jquery/jbox/jBox.min.js"></script>
<script src="${resource_path}/lib/jquery/jbox/jBox.Notice.min.js"></script>
<script src="${resource_path}/lib/jquery/malihu-custom-scrollbar-plugin-master/jquery.mCustomScrollbar.concat.min.js"></script>
<script src="${resource_path}/lib/date-util/moment.min.js"></script>

<script src="${resource_path}/lib/jquery/fileDownload/jquery.fileDownload.js"></script>


<script src="${resource_path}/js/common/constant.js?${resource_version}"></script>
<script src="${resource_path}/js/common/common.js?${resource_version}"></script>
<!--// javascript -->
<!--[if lt IE 9]>
   <script src="https://oss.maxcdn.com/html5shiv/3.7.2/html5shiv.min.js"></script>
   <script src="https://oss.maxcdn.com/respond/1.4.2/respond.min.js"></script>
<![endif]-->

