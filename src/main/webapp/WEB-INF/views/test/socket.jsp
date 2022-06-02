<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="room.no.connectServer" var="roomNoConnectServer"/>
<spring:message code="room.nodata" var="roomNodata"/>
<spring:message code="room.no.connect" var="roomNoConnect"/>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<spring:message code="room.nohost" var="roomNohost"/>
<spring:message code="room.noti.join" var="roomNotiJoin"/>
<spring:message code="room.noti.frontcall" var="roomNotiFrontcall"/>
<spring:message code="room.noti.update" var="roomNotiUpdate"/>
<spring:message code="room.join" var="roomJoin"/>
<spring:message code="room.server.error" var="roomServerError"/>
<spring:message code="room.noti.channelClose" var="roomNotiChannelClose"/>
<spring:message code="room.try" var="roomTry"/>
<spring:message code="room.noti.channelClose" var="roomNotiChannelClose"/>
<spring:message code="room.data.fail" var="roomDataFail"/>
<spring:message code="room.info" var="roomInfo"/>
<spring:message code="common.lang.ko" var="commonLangKo"/>
<spring:message code="common.lang.us" var="commonLangUs"/>
<spring:message code="common.lang.cn" var="commonLangCn"/>
<spring:message code="common.lang.jp" var="commonLangJp"/>
<spring:message code="room.user.info" var="roomUserInfo"/>
<spring:message code="room.user.grade" var="roomUserGrade"/>
<spring:message code="room.nomember" var="roomNomember"/>
<spring:message code="room.user.name" var="roomUserName"/>
<spring:message code="room.user.frontcall" var="roomUserFrontcall"/>
<spring:message code="room.interrupte.request" var="roomInterrupteRequest"/>
<spring:message code="room.clean.request" var="roomCleanRequest"/>
<spring:message code="room.radio.wait" var="roomRadioWait"/>
<spring:message code="room.radio.complete" var="roomRadioComplete"/>
<spring:message code="room.water.request" var="roomWaterRequest"/>
<spring:message code="room.radio.complete" var="roomRadioComplete"/>
<spring:message code="room.towel.request" var="roomTowelRequest"/>
<spring:message code="room.etc.request" var="roomEtcRequest"/>
<spring:message code="room.no.company" var="roomNoCompany"/>
<spring:message code="room.user.lang" var="roomUserLang"/>
<spring:message code="room.manager" var="roomManager"/>
<spring:message code="room.client.device" var="roomClientDevice"/>
<spring:message code="room.device.status.change" var="roomDeviceStatusChange"/>
<spring:message code="room.power" 	var="roomPower"/>
<spring:message code="room.currentTemp" 	var="roomCurrentTemp"/>
<spring:message code="room.setTemp" 	var="roomSetTemp"/>
<spring:message code="room.airVolume" 	var="roomAirVolume"/>
<spring:message code="room.all.off" 	var="roomAllOff"/>
<spring:message code="room.other.device" 	var="roomOtherDevice"/>
<spring:message code="room.light" 	var="roomLight"/>
<spring:message code="room.power.off" 	var="roomPowerOff"/>
<spring:message code="room.no.device" 	var="roomNoDevice"/>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["wsUri"] = '${data.websocketUri}';
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/test/socket.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/test/socket.js?${resource_version}"></script>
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
				<div>
					<h1>소켓 이벤트 전송 테스트</h1>
					<h2>메세지 헤더</h2><br>
					<div id="message_header_wrap" class="col-md-3 mb-3">
						<label input="input-access-token">토큰</label><br>
						<input class="form-control" id="input-access-token" name="accessToken" value="${cookie['accessToken'].getValue()}" readonly="readonly"><br>
						<label for="select-topic">토픽</label><br>
						<select class="form-control" id="select-topic" name="topic" onchange="javascript:changeBody(this); return false;">
							<option value="TO001">TOPIC_NOTICE</option>
							<option value="TO002">TOPIC_E_NOTICE</option>
							<option value="TO003">TOPIC_RESET</option>
							<option value="TO004">TOPIC_THEME</option>
							<option value="TO006">TOPIC_A_LOGIN</option>
							<option value="TO007">TOPIC_A_LOGOUT</option>
							<option value="TO009">TOPIC_MANAGE</option>
						</select><br>
					<button class="btn btn-primary" onclick="javascript:test(); return false;">메세지 전송</button>
				</div>
				<br>
				<br>
				<br>
				<br>
				<div>
					<textarea id="request-body" rows="10" cols="80"></textarea>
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

