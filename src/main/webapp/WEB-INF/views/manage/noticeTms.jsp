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
<spring:message code="notice.used.notices" var="noticeUsedNotices"/>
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
_MULTILANG["noticeUsedNotices"] = '${noticeUsedNotices}';
_MULTILANG["noticeNoNotice"] = '${noticeNoNotice}';
_MULTILANG["noticeSelect"] = '${noticeSelect}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/manage/noticeTms.css?${resource_version}" rel="stylesheet" >
<%-- <link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" > --%>
<script src="${resource_path }/js/manage/noticeTms.js?${resource_version}"></script>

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
						<li class="breadcrumb-item"><spring:message code="notice.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/notices"><spring:message code="notice.nav2"/></a></li>
					</ol>
					<spring:message code="notice.title"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body notice-body">
						<div class="col-sm-12 col-md-12 select-channel-div">
							<select class="form-control select-channel-select " name="companyId" id="companyId">
								<option value="0"><spring:message code="room.select.channel"/></option>
								<c:forEach var="companyIdList" items="${data.companyIdList }">
									<option value="${companyIdList.companyId }">${companyIdList.companyName }</option>
								</c:forEach>
							</select>
							<button id="joinChannelButton" class="btn btn-primary select-channel-button" onclick="joinRoomManageChannel();"><spring:message code="room.btn.channelJoin"/></button>
							<button id="outChannelButton" class="btn btn-danger select-channel-button" onclick="outRoomManageChannel();" style="display: none;"><spring:message code="room.btn.outChannel"/></button>
						</div>
						<div class="col-sm-12 col-md-12 notice-wrap" id="notice-area">
							<!--
							<div class="notice-room-info">
								<div class="notice-room-info-allcheck-wrap">
									<select class="form-control clientBuildingTypeId" name="clientBuildingTypeId" id="clientBuildingTypeId">
										<c:forEach var="list" items="${data.clientBuildingTypeIdList }">
											<option ${data.clientBuildingTypeId eq list.clientBuildingTypeId ? 'selected':'' } value="${list.clientBuildingTypeId }">${list.clientBuildingTypeName }</option>
										</c:forEach>
									</select>
									<div class="custom-control custom-checkbox allCheck">
										<input id="client_checkbox_all" type="checkbox" class="custom-control-input all-checkbox">
										<label class="custom-control-label" for="client_checkbox_all">전체 선택</label>
									</div>
								</div>
								<div class="notice-room-info-discription-wrap">
									<p>※ 전송 하기 버튼 을 누르기 전에 객실을 선택 해주세요.</p>
								</div>
							</div>
							<div class="notice-room-list-div">
								<div class="room-list" id="room-list">
									<c:choose>
										<c:when test="${not empty data.clientList }">
											<c:set var="dept1" value="" />
											<c:forEach var="clientDept" items="${data.clientList}">
												<c:if test="${clientDept.clientFloorTypeId ne dept1}">
													<c:set var="dept1" value="${clientDept.clientFloorTypeId}" />
													<div class="room-list-header">
														<strong>${clientDept.clientFloorTypeName}</strong>
														<div class="room-list-checkbox-wrap">
															<div class="custom-control custom-checkbox">
																<input id="${clientDept.clientFloorTypeId}_client_checkbox_all" type="checkbox" class="custom-control-input parent-checkbox" children_name="${clientDept.clientFloorTypeId}_client_checkbox" onchange="checkBoxAllCheck(this,'parent-checkbox');">
																<label class="custom-control-label" for="${clientDept.clientFloorTypeId}_client_checkbox_all">모두선택</label>
															</div>
														</div>
													</div>
													<div class="room-list-body">
														<ul class="room-list-body-ul">
															<c:forEach var="client" items="${data.clientList}">
																<c:if test="${client.clientFloorTypeId eq dept1}">
																	<li class="room-list-body-li">
																		<div class="room-list-checkbox-wrap">
																			<div class="custom-control custom-checkbox">
																				<input id="${client.clientId }_client_checkbox" client-mac-address="${client.clientMacAddress}" type="checkbox" class="custom-control-input child-checkbox" name="${clientDept.clientFloorTypeId}_client_checkbox" onchange="checkBoxOneCheck(this , '${clientDept.clientFloorTypeId}_client_checkbox_all' ,'parent-checkbox');">
																				<label class="custom-control-label" for="${client.clientId }_client_checkbox">${client.clientName } 호</label>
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
												<h3>등록된 셋탑 정보가 없습니다.</h3>
											</div>
										</c:otherwise>
									</c:choose>
								</div>
							</div>
							<div class="notice-write-div">
								<div class="notice-wirte-nomal-div">
									<div class="notice-wirte-nomal-wrap" id="noticeWrap">
										<div class="notice-wirte-nomal-title">
											<span>일반 공지 를 객실에 전송 합니다. 각 페이지 노출 영역에 상시 노출 됩니다. 공백 으로 전송시 노출 되지 않습니다. </span>
										</div>
										<input type="text" name="messageKo" class="form-control notice-message" placeholder="한국어">
										<input type="text" name="messageUs" class="form-control notice-message" placeholder="영어">
										<input type="text" name="messageCn" class="form-control notice-message" placeholder="중국어">
										<input type="text" name="messageJp" class="form-control notice-message" placeholder="일본어">
										<button class="btn btn-primary" onclick="pushNoticeMessage('notice');">일반 공지 전송 하기</button>
									</div>
								</div>
								<div class="notice-wirte-emergency-div">
									<div class="notice-wirte-emergency-wrap" id="emergencyNoticeWrap">
										<div class="notice-wirte-emergency-title">
											<span>긴급 공지 를 객실에 전송 합니다. TV 화면 에 긴급 노출이 되고 일정 시간뒤 사라집니다.</span>
										</div>
										<input type="text" name="messageKo" class="form-control notice-message" placeholder="한국어">
										<input type="text" name="messageUs" class="form-control notice-message" placeholder="영어">
										<input type="text" name="messageCn" class="form-control notice-message" placeholder="중국어">
										<input type="text" name="messageJp" class="form-control notice-message" placeholder="일본어">

										<button class="btn btn-danger" onclick="pushNoticeMessage('emergency_notice');">긴급 공지 전송 하기</button>
									</div>
								</div>
							</div>
							 -->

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