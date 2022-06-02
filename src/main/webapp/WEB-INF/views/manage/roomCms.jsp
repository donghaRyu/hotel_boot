<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<spring:message code="room.no.connectServer" var="roomNoConnectServer"/>
<spring:message code="room.nodata" var="roomNodata"/>
<spring:message code="room.no.connect" var="roomNoConnect"/>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<spring:message code="room.nohost" var="roomNohost"/>
<spring:message code="room.noti.join" var="roomNotiJoin"/>
<spring:message code="room.noti.frontcall" var="roomNotiFrontcall"/>
<spring:message code="room.noti.frontcall.manage" var="roomNotiFrontcallManage"/>
<spring:message code="room.noti.update" var="roomNotiUpdate"/>
<spring:message code="room.join" var="roomJoin"/>
<spring:message code="room.server.error" var="roomServerError"/>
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
<spring:message code="room.iot.info" var="roomIotInfo"/>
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
<spring:message code="room.check.in" 	var="roomCheckIn"/>
<spring:message code="room.check.out" 	var="roomCheckOut"/>

<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["roomNoConnectServer"] = '${roomNoConnectServer}';
_MULTILANG["roomNodata"] = '${roomNodata}';
_MULTILANG["roomNoConnect"] = '${roomNoConnect}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["roomNohost"] = '${roomNohost}';
_MULTILANG["roomNotiFrontcall"] = '${roomNotiFrontcall}';
_MULTILANG["roomNotiFrontcallManage"] = '${roomNotiFrontcallManage}';
_MULTILANG["roomNotiJoin"] = '${roomNotiJoin}';
_MULTILANG["roomNotiUpdate"] = '${roomNotiUpdate}';
_MULTILANG["roomJoin"] = '${roomJoin}';
_MULTILANG["roomNotiChannelClose"] = '${roomNotiChannelClose}';
_MULTILANG["roomServerError"] = '${roomServerError}';
_MULTILANG["roomTry"] = '${roomTry}';
_MULTILANG["roomDataFail"] = '${roomDataFail}';
_MULTILANG["roomInfo"] = '${roomInfo}';
_MULTILANG["commonLangKo"] = '${commonLangKo}';
_MULTILANG["commonLangUs"] = '${commonLangUs}';
_MULTILANG["commonLangCn"] = '${commonLangCn}';
_MULTILANG["commonLangJp"] = '${commonLangJp}';
_MULTILANG["roomUserInfo"] = '${roomUserInfo}';
_MULTILANG["roomUserGrade"] = '${roomUserGrade}';
_MULTILANG["roomNomember"] = '${roomNomember}';
_MULTILANG["roomUserName"] = '${roomUserName}';
_MULTILANG["roomUserFrontcall"] = '${roomUserFrontcall}';
_MULTILANG["roomInterrupteRequest"] = '${roomInterrupteRequest}';
_MULTILANG["roomCleanRequest"] = '${roomCleanRequest}';
_MULTILANG["roomRadioWait"] = '${roomRadioWait}';
_MULTILANG["roomRadioComplete"] = '${roomRadioComplete}';
_MULTILANG["roomWaterRequest"] = '${roomWaterRequest}';
_MULTILANG["roomTowelRequest"] = '${roomTowelRequest}';
_MULTILANG["roomEtcRequest"] = '${roomEtcRequest}';
_MULTILANG["roomNoCompany"] = '${roomNoCompany}';
_MULTILANG["roomUserLang"] = '${roomUserLang}';
_MULTILANG["wsUri"] = '${data.websocketUri}';
_MULTILANG["roomManager"] = '${roomManager}';
_MULTILANG["roomIotInfo"] = '${roomIotInfo}';
_MULTILANG["roomDeviceStatusChange"] = '${roomDeviceStatusChange}';
_MULTILANG["roomPower"] = '${roomPower}';
_MULTILANG["roomCurrentTemp"] = '${roomCurrentTemp}';
_MULTILANG["roomSetTemp"] = '${roomSetTemp}';
_MULTILANG["roomAirVolume"] = '${roomAirVolume}';
_MULTILANG["roomAllOff"] = '${roomAllOff}';
_MULTILANG["roomOtherDevice"] = '${roomOtherDevice}';
_MULTILANG["roomLight"] = '${roomLight}';
_MULTILANG["roomPowerOff"] = '${roomPowerOff}';
_MULTILANG["roomNoDevice"] = '${roomNoDevice}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/lib/bootstrap4-toggle/css/bootstrap4-toggle.min.css" rel="stylesheet">
<link href="${resource_path }/css/manage/roomCms.css?${resource_version}" rel="stylesheet" >
<%-- <link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" > --%>
<script src="${resource_path }/lib/jquery/jplayer/jquery.jplayer.min.js"></script>
<script src="${resource_path }/lib/bootstrap4-toggle/js/bootstrap4-toggle.min.js"></script>
<script src="${resource_path }/js/manage/roomCms.js?${resource_version}"></script>
</head>

<body id="page-top">
	<!-- mp3 재생  -->
	<div id="jquery_jplayer_1" class="jp-jplayer" style="width: 0px; height: 0px;"></div>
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
						<li class="breadcrumb-item"><spring:message code="room.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/rooms"><spring:message code="room.nav2"/></a></li>
					</ol>
					<spring:message code="room.title"/>
				</div>
				<div class="card mb-3 common-card">
					<input name="companyIdForm" id="companyIdForm" type="hidden"  value="${data.companyId }">
					<div class="card-body manage-body">
						<div id="companyChannel">
							<div class="col-sm-12 col-md-3 manage-body-select">
								<p><strong><spring:message code="room.icon"/></strong></p>
								<div class="custom-control custom-radio">
									<input type="radio" name="view-types" id="cell-small" class="custom-control-input" ${data.viewType eq 'cell-small' ? 'checked' : '' }>
									<label class="select-icon-radio-label custom-control-label ${data.viewType eq 'cell-small' ? 'active' : '' }" for="cell-small"><spring:message code="room.icon.tiny"/></label>
								</div>
								<div class="custom-control custom-radio">
									<input type="radio" name="view-types" id="cell-medium" class="custom-control-input" ${data.viewType eq 'cell-medium' ? 'checked' : '' }>
									<label class="select-icon-radio-label custom-control-label ${data.viewType eq 'cell-medium' ? 'active' : '' }" for="cell-medium"><spring:message code="room.icon.normal"/></label>
								</div>
								<div class="custom-control custom-radio">
									<input type="radio" name="view-types" id="cell-large" class="custom-control-input" ${data.viewType eq 'cell-large' ? 'checked' : '' }>
									<label class="select-icon-radio-label custom-control-label ${data.viewType eq 'cell-large' ? 'active' : '' }" for="cell-large"><spring:message code="room.icon.large"/></label>
								</div>
								<spring:message code="room.alarm"/>&nbsp;&nbsp;&nbsp;<input id="alarmToggleButton" type="checkbox" checked data-toggle="toggle" data-size="sm">
							</div>
							<div class="col-sm-12 col-md-3 manage-body-select">
								<label for="typeCode"></label>
								<select class="form-control" id="sortType">
									<option ${data.sortType eq 'floor' ? 'selected':'' } value="floor"><spring:message code="room.sort.f"/></option>
									<option ${data.sortType eq 'room' ? 'selected':'' } value="room"><spring:message code="room.sort.r"/></option>
								</select>
							</div>
							<div class="col-sm-12 col-md-5 manage-body-select">
								<div class="marker-discription">
									<span class="marker card-interruption"></span>&nbsp;<span><spring:message code="room.interrunpt"/></span>&nbsp;
									<span class="marker card-cleaning"></span>&nbsp;<span><spring:message code="room.clean"/></span>&nbsp;
									<span class="marker card-water"></span>&nbsp;<span><spring:message code="room.water"/></span>&nbsp;
									<span class="marker card-towel"></span>&nbsp;<span><spring:message code="room.towel"/></span>&nbsp;
									<span class="marker card-etc"></span>&nbsp;<span><spring:message code="room.etc"/></span>&nbsp;
									<span class="marker card-red"></span>&nbsp;<span><spring:message code="room.two.req"/></span>&nbsp;
								</div>
							</div>
							<%-- <div class="manager-container">
						        <ul class="manager-container-row ${data.viewType}">
						        	<c:choose>
						        		<c:when test="${not empty data.roomList }">
						        			<c:set var="dept1" value="" />
						        			<c:set var="dept2" value="" />
						        			<c:forEach var="room" items="${data.roomList}">
						        				<c:if test="${room.roomBuildingTypeName ne dept1}">
						        					<c:set var="dept1" value="${room.roomBuildingTypeName}" />
						        					<li>
										        		<div class="room_building">
															<h1>${room.roomBuildingTypeName}</h1>
														</div>
										        	</li>
						        				</c:if>

						        				<c:choose>
						        					<c:when test="${data.sortType eq 'floor' }">
						        						<c:if test="${room.roomFloorTypeName ne dept2}">
								        					<c:set var="dept2" value="${room.roomFloorTypeName}" />
												        	<li>
												        		<div class="room_floor">
																	<h3>${room.roomFloorTypeName}</h3>
																</div>
												        	</li>
								        				</c:if>
						        					</c:when>
						        					<c:when test="${data.sortType eq 'room' }">
						        						<c:if test="${room.roomTypeName ne dept2}">
								        					<c:set var="dept2" value="${room.roomTypeName}" />
												        	<li>
												        		<div class="room_floor">
																	<h3>${room.roomTypeName}</h3>
																</div>
												        	</li>
								        				</c:if>
						        					</c:when>
						        					<c:otherwise>
						        						<c:if test="${room.roomFloorTypeName ne dept2}">
								        					<c:set var="dept2" value="${room.roomFloorTypeName}" />
												        	<li>
												        		<div class="room_floor">
																	<h3>${room.roomFloorTypeName}</h3>
																</div>
												        	</li>
								        				</c:if>
						        					</c:otherwise>
						        				</c:choose>
												<li class="manager-container-cell" id="${room.roomId }" onclick="javascript:openRoomEditPop(${room.companyId },${room.roomId });">
													<c:set var="cardType" value="card-default"/>
													<c:set var="roomStatusStr" value="${room.roomNotiInterruption},${room.roomNotiCleaning},${room.roomNotiWater},${room.roomNotiTowel},${room.roomNotiEtc}"/>
													<c:set var="roomStatusArray" value="${fn:split(roomStatusStr,',')}" />
													<c:set var="count" value="0"/>
													<c:forEach var="roomStatus" items="${roomStatusArray}" varStatus="index">
														<c:if test="${roomStatus eq 'Y'}">
															<c:set var="count" value="${count + 1}"/>
														</c:if>
													</c:forEach>

													<c:choose>
														<c:when test="${count < 2 }">
															<c:choose>
																<c:when test="${room.roomNotiInterruption eq 'Y' }">
																	<c:set var="cardType" value="card-interruption"/>
																</c:when>
																<c:when test="${room.roomNotiCleaning eq 'Y' }">
																	<c:set var="cardType" value="card-cleaning"/>
																</c:when>
																<c:when test="${room.roomNotiWater eq 'Y' }">
																	<c:set var="cardType" value="card-water"/>
																</c:when>
																<c:when test="${room.roomNotiTowel eq 'Y' }">
																	<c:set var="cardType" value="card-towel"/>
																</c:when>
																<c:when test="${room.roomNotiEtc eq 'Y' }">
																	<c:set var="cardType" value="card-etc"/>
																</c:when>
																<c:otherwise>
																	<c:set var="cardType" value="card-default"/>
																</c:otherwise>
															</c:choose>
														</c:when>
														<c:otherwise>
															<c:set var="cardType" value="card-red"/>
														</c:otherwise>
													</c:choose>
													<div class="room-card ${room.roomUserGrade eq 'VIP' ? 'border-vip' : 'border-default' } ${cardType}" room-noti-interruption="${room.roomNotiInterruption}" room-noti-cleaning="${room.roomNotiCleaning}" room-noti-water="${room.roomNotiWater}" room-noti-towel="${room.roomNotiTowel}" room-noti-etc="${room.roomNotiEtc}">
														<div class="room-card-header">
															<span class="room-name">${room.roomName }</span>
															<c:if test="${room.roomUserGrade eq 'VIP'}">
																<span class="room-vip">vip</span>
															</c:if>
															<span class="room-lang"><img src="/resources/images/flag/icon_flag_${room.roomUserRegion }.png"></span>
														</div>
														<div class="room-card-body">
															<span>${room.roomUserName }</span>
														</div>
														<div class="room-card-footer">
														</div>
													</div>
												</li>
						        			</c:forEach>
						        		</c:when>
						        		<c:otherwise>
											<li>
												<br><br><br><br><br><br><br><br>
												<strong><spring:message code="room.nodata"/> </strong>
												<br><br><br><br><br><br><br><br>
											</li>
							        	</c:otherwise>
							        </c:choose>
						       </ul>
						    </div> --%>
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
	<!-- 객실 관리 팝업 모달 디자인 -->
	<div class="modal fade" id="roomInfoModal" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
		<div class="modal-dialog manageModal" role="document">
			<div class="modal-content">
				<div class="modal-header" id="room-info-modal-header">
					<!-- <h5 class="modal-title" id="exampleModalLabel">101 호 사용자 정보</h5> -->
					<button type="button" class="close" data-dismiss="modal" aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
				</div>
				<div class="modal-body" id="room-info-modal-body">

				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-primary" onclick="roomInfoUpdate();"><spring:message code="common.btn.update"/></button>
					<button type="button" class="btn btn-warning" data-dismiss="modal"><spring:message code="common.btn.cancel"/></button>
				</div>
			</div>
		</div>
	</div>
</body>
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
</html>