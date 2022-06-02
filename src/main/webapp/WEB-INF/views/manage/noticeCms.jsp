<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="notice.noSelect" var="noticeNoSelect"/>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<spring:message code="notice.ck.all" var="noticeCkAll"/>
<spring:message code="notice.send.desc" var="noticeSendDesc"/>
<spring:message code="notice.ck.group" var="noticeCkGroup"/>
<spring:message code="notice.no.room" var="noticeNoRoom"/>
<spring:message code="notice.title.normal" var="noticeTitleNormal"/>
<spring:message code="common.lang.ko" var="commonLangKo"/>
<spring:message code="common.lang.us" var="commonLangUs"/>
<spring:message code="common.lang.cn" var="commonLangCn"/>
<spring:message code="common.lang.jp" var="commonLangJp"/>
<spring:message code="notice.title.emergency" var="noticeTitleEmergency"/>
<spring:message code="notice.btn.emergency" var="noticeBtnEmergency"/>
<spring:message code="notice.btn.normal" var="noticeBtnNormal"/>
<spring:message code="room.noti.join" var="roomNotiJoin"/>
<spring:message code="room.join" var="roomJoin"/>
<spring:message code="room.try" var="roomTry"/>
<spring:message code="room.server.error" var="roomServerError"/>
<spring:message code="notice.access.right" var="noticeAccessRight"/>
<spring:message code="notice.success.send" var="noticeSuccessSend"/>
<spring:message code="notice.success.send" var="noticeSuccessSend"/>
<spring:message code="room.noti.channelClose" var="roomNotiChannelClose"/>
<spring:message code="notice.no.notice" var="noticeNoNotice"/>
<spring:message code="notice.select" var="noticeSelect"/>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["noticeNoSelect"] = '${noticeNoSelect}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["noticeCkAll"] = '${noticeCkAll}';
_MULTILANG["noticeSendDesc"] = '${noticeSendDesc}';
_MULTILANG["noticeCkGroup"] = '${noticeCkGroup}';
_MULTILANG["noticeNoRoom"] = '${noticeNoRoom}';
_MULTILANG["noticeTitleNormal"] = '${noticeTitleNormal}';
_MULTILANG["noticeTitleEmergency"] = '${noticeTitleEmergency}';
_MULTILANG["commonLangKo"] = '${commonLangKo}';
_MULTILANG["commonLangUs"] = '${commonLangUs}';
_MULTILANG["commonLangCn"] = '${commonLangCn}';
_MULTILANG["commonLangJp"] = '${commonLangJp}';
_MULTILANG["noticeBtnEmergency"] = '${noticeBtnEmergency}';
_MULTILANG["noticeBtnNormal"] = '${noticeBtnNormal}';
_MULTILANG["wsUri"] = '${data.websocketUri}';
_MULTILANG["roomNotiJoin"] = '${roomNotiJoin}';
_MULTILANG["roomJoin"] = '${roomJoin}';
_MULTILANG["roomTry"] = '${roomTry}';
_MULTILANG["roomServerError"] = '${roomServerError}';
_MULTILANG["noticeAccessRight"] = '${noticeAccessRight}';
_MULTILANG["noticeSuccessSend"] = '${noticeSuccessSend}';
_MULTILANG["roomNotiChannelClose"] = '${roomNotiChannelClose}';
_MULTILANG["noticeNoNotice"] = '${noticeNoNotice}';
_MULTILANG["noticeSelect"] = '${noticeSelect}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/manage/noticeCms.css?${resource_version}" rel="stylesheet" >
<%-- <link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" > --%>
<script src="${resource_path }/js/manage/noticeCms.js?${resource_version}"></script>

</head>
<body id="page-top">
	<!-- 헤더 공통 -->
	<%@include file="/WEB-INF/views/common/header.jsp"%>
	<div id="wrapper">
		<!-- 사이드바 공통 -->
		<%@include file="/WEB-INF/views/common/sidebar.jsp"%>
		<!--// 사이드바 공통 -->
		<!-- 공간정보 없을시 등록페이지로 이동 -->
		<c:if test="${empty data.roomBuildingTypeIdList }">
			<script type="text/javascript">
				JBOX_MODAL = new jBox("Modal");
				var msg = '${data.msg}';
				defaultAlert(msg,null,function(){
					location.href="/positions";
				},null);
			</script>
		</c:if>
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="notice.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/notices"><spring:message code="notice.nav2"/></a></li>
					</ol>
					<spring:message code="notice.title"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<div class="col-sm-12 col-md-12 notice-wrap" id="notice-area" >
							<div class="notice-room-info">
								<div class="notice-room-info-allcheck-wrap">
									<select class="form-control roomBuildingTypeId" name="roomBuildingTypeId" id="roomBuildingTypeId" onchange="javascript:getRoomListByCompanyId(this); return false;">
										<c:forEach var="list" items="${data.roomBuildingTypeIdList }">
											<option ${data.roomBuildingTypeId eq list.roomBuildingTypeId ? 'selected':'' } value="${list.roomBuildingTypeId }">${list.roomBuildingTypeName }</option>
										</c:forEach>
									</select>
									<div class="custom-control custom-checkbox allCheck">
										<input id="client_checkbox_all" type="checkbox" class="custom-control-input all-checkbox" onchange="javascript:allClientCheck(this);">
										<label class="custom-control-label" for="client_checkbox_all"><spring:message code="notice.ck.all"/></label>
									</div>
								</div>
								<div class="notice-room-info-discription-wrap">
									<p><spring:message code="notice.send.desc"/></p>
									<input type="hidden" id="companyId" name="companyId" value="${data.companyId }"/>
								</div>
							</div>
							<div class="notice-room-list-div">
								<div class="room-list" id="room-list">
									<c:choose>
										<c:when test="${not empty data.roomList }">
											<c:set var="dept1" value="" />
											<c:forEach var="roomDept" items="${data.roomList}">
												<c:if test="${roomDept.roomFloorTypeId ne dept1}">
													<c:set var="dept1" value="${roomDept.roomFloorTypeId}" />
													<div class="room-list-header">
														<strong>${roomDept.roomFloorTypeName}</strong>
														<div class="room-list-checkbox-wrap">
															<div class="custom-control custom-checkbox">
																<input id="${roomDept.roomFloorTypeId}_client_checkbox_all" type="checkbox" class="custom-control-input parent-checkbox" children_name="${roomDept.roomFloorTypeId}_client_checkbox" onchange="checkBoxAllCheck(this,'parent-checkbox');">
																<label class="custom-control-label" for="${roomDept.roomFloorTypeId}_client_checkbox_all"><spring:message code="notice.ck.group"/></label>
															</div>
														</div>
													</div>
													<div class="room-list-body">
														<ul class="room-list-body-ul">
															<c:forEach var="room" items="${data.roomList}">
																<c:if test="${room.roomFloorTypeId eq dept1}">
																	<li class="room-list-body-li"><!-- 선택시 selected class 부여 -->
																		<div class="room-list-checkbox-wrap">
																			<div class="custom-control custom-checkbox">
																				<input id="${room.roomId }_client_checkbox" type="checkbox" class="custom-control-input child-checkbox" name="${roomDept.roomFloorTypeId}_client_checkbox" onchange="checkBoxOneCheck(this , '${roomDept.roomFloorTypeId}_client_checkbox_all' ,'parent-checkbox');">
																				<label class="custom-control-label" for="${room.roomId }_client_checkbox">${room.roomName }</label>
																			</div>
																		</div>
																	</li>
																</c:if>
															</c:forEach>
														</ul>
													</div>
												</c:if>
											</c:forEach>
										</c:when>
										<c:otherwise>
											<div class="no-client-div">
												<h3><spring:message code="notice.no.room"/></h3>
											</div>
										</c:otherwise>
									</c:choose>
								</div>
							</div>
							<div class="notice-write-div">
								<div class="notice-wirte-nomal-div">
									<div class="notice-wirte-nomal-wrap" id="noticeWrap">
										<div class="notice-wirte-nomal-title">
											<span><spring:message code="notice.title.normal"/></span>
											<button class="btn btn-primary notice-btn" onclick="javascript:noticePopup('N');"><spring:message code="notice.used.notices"/></button>
										</div>
										<input type="text" name="messageKo" class="form-control notice-message" placeholder="<spring:message code="common.lang.ko"/>">
										<input type="text" name="messageUs" class="form-control notice-message" placeholder="<spring:message code="common.lang.us"/>">
										<input type="text" name="messageCn" class="form-control notice-message" placeholder="<spring:message code="common.lang.cn"/>">
										<input type="text" name="messageJp" class="form-control notice-message" placeholder="<spring:message code="common.lang.jp"/>">
										<button class="btn btn-primary" onclick="pushNoticeMessage('notice',this);"><spring:message code="notice.btn.normal"/></button>
									</div>
								</div>
								<div class="notice-wirte-emergency-div">
									<div class="notice-wirte-emergency-wrap" id="emergencyNoticeWrap">
										<div class="notice-wirte-emergency-title">
											<span><spring:message code="notice.title.emergency"/></span>
											<button class="btn btn-primary notice-btn" onclick="javascript:noticePopup('E');"><spring:message code="notice.used.notices"/></button>
										</div>
										<input type="text" name="messageKo" class="form-control notice-message" placeholder="<spring:message code="common.lang.ko"/>">
										<input type="text" name="messageUs" class="form-control notice-message" placeholder="<spring:message code="common.lang.us"/>">
										<input type="text" name="messageCn" class="form-control notice-message" placeholder="<spring:message code="common.lang.cn"/>">
										<input type="text" name="messageJp" class="form-control notice-message" placeholder="<spring:message code="common.lang.jp"/>">
										<button class="btn btn-danger" onclick="pushNoticeMessage('emergency_notice',this);"><spring:message code="notice.btn.emergency"/></button>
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
	<!--  공지사항 팝업 모달 디자인 -->
	<div class="modal fade" id="noticeModal" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
		<div class="modal-dialog manageModal" role="document">
			<div class="modal-content">
				<div class="modal-header" id="notice-modal-header">
					<h5><spring:message code="notice.recently.used"/></h5>
					<button type="button" class="close" data-dismiss="modal" aria-label="Close">
						<span aria-hidden="true">&times;</span>
					</button>
				</div>
				<div class="modal-body" id="notice-modal-body">

				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-warning" data-dismiss="modal"><spring:message code="common.btn.cancel"/></button>
					<button type="button" class="btn btn-primary" onclick="noticeAdept();"><spring:message code="notice.adept"/></button>
				</div>
			</div>
		</div>
	</div>
</body>
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
</html>