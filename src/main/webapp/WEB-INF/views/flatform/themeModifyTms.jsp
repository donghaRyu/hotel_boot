<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>

<spring:message code="themeModify.no.template" var="themeModifyNoTemplate"></spring:message>
<spring:message code="common.requirLogin" var="commonRequirLogin"></spring:message>
<spring:message code="themeModify.lang.change" var="themeModifyLangChange"></spring:message>
<spring:message code="themeModify.page.name.changed" var="themeModifyPageNameChanged"></spring:message>
<spring:message code="themeModify.page.no" var="themeModifyPageNo"></spring:message>
<spring:message code="themeModify.change.page.alias" var="themeModifyChangePageAlias"></spring:message>
<spring:message code="themeModify.add" var="themeModifyAdd"></spring:message>
<spring:message code="themeModify.btn.background" var="themeModifyBtnBackground"></spring:message>
<spring:message code="common.btn.add" var="commonBtnAdd"></spring:message>
<spring:message code="common.btn.delete" var="commonBtnDelete"></spring:message>
<spring:message code="themeModify.page.added" var="themeModifyPageAdded"></spring:message>
<spring:message code="themeModify.V001" var="themeModifyV001"></spring:message>
<spring:message code="themeModify.V002" var="themeModifyV002"></spring:message>
<spring:message code="themeModify.V003" var="themeModifyV003"></spring:message>
<spring:message code="themeModify.V004" var="themeModifyV004"></spring:message>
<spring:message code="themeModify.V005" var="themeModifyV005"></spring:message>
<spring:message code="themeModify.V006" var="themeModifyV006"></spring:message>
<spring:message code="themeModify.V007" var="themeModifyV007"></spring:message>
<spring:message code="themeModify.V008" var="themeModifyV008"></spring:message>
<spring:message code="themeModify.V009" var="themeModifyV009"></spring:message>
<spring:message code="themeModify.V010" var="themeModifyV010"></spring:message>
<spring:message code="themeModify.ui.set" var="themeModifyUiSet"></spring:message>
<spring:message code="themeModify.btn.close" var="themeModifyBtnClose"></spring:message>
<spring:message code="themeModify.btn.adept" var="themeModifyBtnAdept"></spring:message>
<spring:message code="themeModify.set.multilang.image" var="themeModifySetMultilangImage"></spring:message>
<spring:message code="themeModify.select.file" var="themeModifySelectFile"></spring:message>
<spring:message code="themeModify.multilang" var="themeModifyMultilang"></spring:message>
<spring:message code="themeModify.lang.ko" var="themeModifyLangKo"></spring:message>
<spring:message code="themeModify.lang.us" var="themeModifyLangUs"></spring:message>
<spring:message code="themeModify.lang.cn" var="themeModifyLangCn"></spring:message>
<spring:message code="themeModify.lang.jp" var="themeModifyLangJp"></spring:message>
<spring:message code="themeModify.lang.ko.focus" var="themeModifyLangKoFocus"></spring:message>
<spring:message code="themeModify.lang.us.focus" var="themeModifyLangUsFocus"></spring:message>
<spring:message code="themeModify.lang.cn.focus" var="themeModifyLangCnFocus"></spring:message>
<spring:message code="themeModify.lang.jp.focus" var="themeModifyLangJpFocus"></spring:message>
<spring:message code="themeModify.select.desc" var="themeModifySelectDesc"></spring:message>
<spring:message code="themeModify.set.multilang.text" var="themeModifySetMultilangText"></spring:message>
<spring:message code="themeModify.input.text" var="themeModifyInputText"></spring:message>
<spring:message code="themeModify.input.desc" var="themeModifyInputDesc"></spring:message>
<spring:message code="themeModify.subject" var="themeModifySubject"></spring:message>
<spring:message code="themeModify.content" var="themeModifyContent"></spring:message>
<spring:message code="themeModify.set.position" var="themeModifySetPosition"></spring:message>
<spring:message code="themeModify.set.position.desc" var="themeModifySetPositionDesc"></spring:message>
<spring:message code="themeModify.set.position.default" var="themeModifySetPositionDefault"></spring:message>
<spring:message code="themeModify.set.position.top" var="themeModifySetPositionTop"></spring:message>
<spring:message code="themeModify.set.position.bottom" var="themeModifySetPositionBottom"></spring:message>
<spring:message code="themeModify.set.position.left" var="themeModifySetPositionLeft"></spring:message>
<spring:message code="themeModify.set.position.right" var="themeModifySetPositionRight"></spring:message>
<spring:message code="themeModify.set.action" var="themeModifySetAction"></spring:message>
<spring:message code="themeModify.set.action.desc" var="themeModifySetActionDesc"></spring:message>
<spring:message code="themeModify.no.action" var="themeModifyNoAction"></spring:message>

<spring:message code="themeModify.action.A001" var="themeModifyActionA001"></spring:message>
<spring:message code="themeModify.action.A002" var="themeModifyActionA002"></spring:message>
<spring:message code="themeModify.action.A003" var="themeModifyActionA003"></spring:message>
<spring:message code="themeModify.action.A004" var="themeModifyActionA004"></spring:message>
<spring:message code="themeModify.action.A005" var="themeModifyActionA005"></spring:message>

<spring:message code="themeModify.action.lang.ko" var="themeModifyActionLangKo"></spring:message>
<spring:message code="themeModify.action.lang.us" var="themeModifyActionLangUs"></spring:message>
<spring:message code="themeModify.action.lang.cn" var="themeModifyActionLangCn"></spring:message>
<spring:message code="themeModify.action.lang.jp" var="themeModifyActionLangJp"></spring:message>

<spring:message code="themeModify.action.front.interruption" var="themeModifyActionFrontInterruption"></spring:message>
<spring:message code="themeModify.action.front.cleaning" var="themeModifyActionFrontCleaning"></spring:message>
<spring:message code="themeModify.action.front.water" var="themeModifyActionFrontWater"></spring:message>
<spring:message code="themeModify.action.front.towel" var="themeModifyActionFrontTowel"></spring:message>
<spring:message code="themeModify.action.front.etc" var="themeModifyActionFrontEtc"></spring:message>

<spring:message code="themeModify.action.native.tv" var="themeModifyActionNativeTv"></spring:message>
<spring:message code="themeModify.action.native.weather" var="themeModifyActionNativeWeather"></spring:message>
<spring:message code="themeModify.action.native.payment" var="themeModifyActionNativePayment"></spring:message>
<spring:message code="themeModify.iot.light" var="themeModifyActionNativeIotLight"></spring:message>
<spring:message code="themeModify.iot.temperature" var="themeModifyActionNativeIotTemperature"></spring:message>
<spring:message code="themeModify.iot.ventilation" var="themeModifyActionNativeIotVentilation"></spring:message>
<spring:message code="themeModify.iot.etc" var="themeModifyActionNativeIotEtc"></spring:message>
<spring:message code="themeModify.iot.doorlock" var="themeModifyActionNativeIotDoorlock"></spring:message>
<spring:message code="themeModify.iot.cardkey" var="themeModifyActionNativeIotCardkey"></spring:message>
<spring:message code="themeModify.iot.curtain" var="themeModifyActionNativeIotCurtain"></spring:message>
<spring:message code="themeModify.action.native.iot" var="themeModifyActionNativeIot"></spring:message>
<spring:message code="themeModify.action.native.youyube" var="themeModifyActionNativeYoutube"></spring:message>
<spring:message code="themeModify.action.native.netfilx" var="themeModifyActionNativeNetflix"></spring:message>




<spring:message code="themeModify.set.display" var="themeModifySetDisplay"></spring:message>
<spring:message code="themeModify.check.noDisplay" var="themeModifyCheckNoDisplay"></spring:message>
<spring:message code="themeModify.page" var="themeModifyPage"></spring:message>
<spring:message code="themeModify.adept.desc" var="themeModifyAdeptdesc"></spring:message>

<spring:message code="themeModify.set.theme.name" var="themeModifySetThemeName"></spring:message>
<spring:message code="themeModify.ph.theme.name" var="themeModifyPhThemeName"></spring:message>
<spring:message code="themeModify.no.select.template" var="themeModifyNoSelectTemplate"></spring:message>
<spring:message code="themeModify.set.page.name" var="themeModifySetPageName"></spring:message>
<spring:message code="themeModify.ph.set.page.name" var="themeModifyPhSetPageName"></spring:message>
<spring:message code="themeModify.saved.theme.name" var="themeModifySavedThemeName"></spring:message>
<spring:message code="themeModify.wrong.theme.name" var="themeModifyWrongThemeName"></spring:message>
<spring:message code="themeModify.delete.page.confirm" var="themeModifyDeletePageConfirm"></spring:message>
<spring:message code="themeModify.deleted.page" var="themeModifyDeletedPage"></spring:message>
<spring:message code="themeModify.no.page.name" var="themeModifyNoPageName"></spring:message>
<spring:message code="themeModify.data.load.fail" var="themeModifyDataLoadFail"></spring:message>
<spring:message code="themeModify.max" var="themeModifyMax"></spring:message>
<spring:message code="common.btn.ok" var="commonBtnOk"></spring:message>
<spring:message code="common.btn.cancel" var="commonBtnCancel"></spring:message>
<spring:message code="themeModify.is" var="themeModifyIs"></spring:message>
<spring:message code="themeModify.added" var="themeModifyAdded"></spring:message>
<spring:message code="themeModify.at.page" var="themeModifyAtPage"></spring:message>
<spring:message code="themeModify.no.more.delete" var="themeModifyNoMoreDelete"></spring:message>
<spring:message code="themeModify.deleted" var="themeModifyDeleted"></spring:message>
<spring:message code="themeModify.btn.save" var="themeModifyBtnSave"></spring:message>
<spring:message code="themeModify.delete" var="themeModifyDelete"></spring:message>
<spring:message code="room.server.error" var="roomServerError"/>
<spring:message code="room.try" var="roomTry"/>
<spring:message code="themeModify.select.image" var="themeModifySelectImage"/>
<spring:message code="themeModify.btn.page.delete" var="themeModifyBtnPageDelete"/>
<spring:message code="themeModify.empty.page" var="themeModifyEmptyPage"/>
<spring:message code="themeModify.after.img" var="themeModifyAfterImg"/>
<spring:message code="themeModify.korean" 	var="themeModifyKorean"/>
<spring:message code="themeModify.english"	var="themeModifyEnglish"/>
<spring:message code="themeModify.chinese"	var="themeModifyChinese"/>
<spring:message code="themeModify.japanese" var="themeModifyJapanese"/>
<spring:message code="themeModify.upload.one" var="themeModifyUploadOne"/>
<spring:message code="themeModify.upload.adept" var="themeModifyUploadAdept"/>
<spring:message code="themeModify.select.imageType" var="themeModifySelectImageType"/>
<spring:message code="themeModify.focus" var="themeModifyFocus"/>
<spring:message code="themeModify.click.icon" var="themeModifyClickIcon"/>
<spring:message code="themeModify.upload.success" var="themeModifyUploadSuccess"/>
<spring:message code="themeModify.validation.imageVideo" var="themeModifyValidationImageVideo"/>
<spring:message code="themeModify.normal" var="themeModifyNormal"/>
<spring:message code="themeModify.access.right" var="themeModifyAccessRight"/>
<spring:message code="themeModify.server.error" var="themeModifyServerError"/>
<spring:message code="themeModify.try" var="themeModifyTry"/>
<spring:message code="themeModify.no.connect" var="themeModifyNoConnect"/>
<spring:message code="themeModify.default.image" var="themeModifyDefaultImage"/>
<spring:message code="themeModify.focus.image" var="themeModifyFocusImage"/>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script type="text/javascript">
_MULTILANG["wsUri"] = '${data.websocketUri}';
_MULTILANG["themeModifyNoTemplate"] = '${themeModifyNoTemplate}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["themeModifyLangChange"] = '${themeModifyLangChange}';
_MULTILANG["themeModifyPageNameChanged"] = '${themeModifyPageNameChanged}';
_MULTILANG["themeModifyPageNo"] = '${themeModifyPageNo}';
_MULTILANG["themeModifyChangePageAlias"] = '${themeModifyChangePageAlias}';
_MULTILANG["themeModifyAdd"] = '${themeModifyAdd}';
_MULTILANG["themeModifyBtnBackground"] = '${themeModifyBtnBackground}';
_MULTILANG["commonBtnAdd"] = '${commonBtnAdd}';
_MULTILANG["commonBtnDelete"] = '${commonBtnDelete}';
_MULTILANG["themeModifyPageAdded"] = '${themeModifyPageAdded}';
_MULTILANG["themeModifyV001"] = '${themeModifyV001}';
_MULTILANG["themeModifyV002"] = '${themeModifyV002}';
_MULTILANG["themeModifyV003"] = '${themeModifyV003}';
_MULTILANG["themeModifyV004"] = '${themeModifyV004}';
_MULTILANG["themeModifyV005"] = '${themeModifyV005}';
_MULTILANG["themeModifyV006"] = '${themeModifyV006}';
_MULTILANG["themeModifyV007"] = '${themeModifyV007}';
_MULTILANG["themeModifyV008"] = '${themeModifyV008}';
_MULTILANG["themeModifyV009"] = '${themeModifyV009}';
_MULTILANG["themeModifyV010"] = '${themeModifyV010}';
_MULTILANG["themeModifyUiSet"] = '${themeModifyUiSet}';
_MULTILANG["themeModifyBtnClose"] = '${themeModifyBtnClose}';
_MULTILANG["themeModifyBtnAdept"] = '${themeModifyBtnAdept}';
_MULTILANG["themeModifySetMultilangImage"] = '${themeModifySetMultilangImage}';
_MULTILANG["themeModifySelectFile"] = '${themeModifySelectFile}';
_MULTILANG["themeModifyMultilang"] = '${themeModifyMultilang}';
//el 내에서 - 사용시 변수명 읽히지 않음.
_MULTILANG["themeModifyLang-ko"] = '${themeModifyLangKo}';
_MULTILANG["themeModifyLang-us"] = '${themeModifyLangUs}';
_MULTILANG["themeModifyLang-cn"] = '${themeModifyLangCn}';
_MULTILANG["themeModifyLang-jp"] = '${themeModifyLangJp}';
_MULTILANG["themeModifyLang-ko-focus"] = '${themeModifyLangKoFocus}';
_MULTILANG["themeModifyLang-us-focus"] = '${themeModifyLangUsFocus}';
_MULTILANG["themeModifyLang-cn-focus"] = '${themeModifyLangCnFocus}';
_MULTILANG["themeModifyLang-jp-focus"] = '${themeModifyLangJpFocus}';
_MULTILANG["themeModifySelectDesc"] = '${themeModifySelectDesc}';
_MULTILANG["themeModifySetMultilangText"] = '${themeModifySetMultilangText}';
_MULTILANG["themeModifyInputText"] = '${themeModifyInputText}';
_MULTILANG["themeModifyInputDesc"] = '${themeModifyInputDesc}';
_MULTILANG["themeModify-subject"] = '${themeModifySubject}';
_MULTILANG["themeModify-content"] = '${themeModifyContent}';
_MULTILANG["themeModifySetPosition"] = '${themeModifySetPosition}';
_MULTILANG["themeModifySetPositionDesc"] = '${themeModifySetPositionDesc}';
_MULTILANG["themeModifySetPositionDefault"] = '${themeModifySetPositionDefault}';
_MULTILANG["themeModifySetPosition-top"] = '${themeModifySetPositionTop}';
_MULTILANG["themeModifySetPosition-bottom"] = '${themeModifySetPositionBottom}';
_MULTILANG["themeModifySetPosition-left"] = '${themeModifySetPositionLeft}';
_MULTILANG["themeModifySetPosition-right"] = '${themeModifySetPositionRight}';
_MULTILANG["themeModifySetAction"] = '${themeModifySetAction}';
_MULTILANG["themeModifySetActionDesc"] = '${themeModifySetActionDesc}';
_MULTILANG["themeModifyNoAction"] = '${themeModifyNoAction}';
_MULTILANG["themeModifyActionA001"] = '${themeModifyActionA001}';
_MULTILANG["themeModifyActionA002"] = '${themeModifyActionA002}';
_MULTILANG["themeModifyActionA003"] = '${themeModifyActionA003}';
_MULTILANG["themeModifyActionA004"] = '${themeModifyActionA004}';
_MULTILANG["themeModifyActionA005"] = '${themeModifyActionA005}';

_MULTILANG["themeModifyActionLang-ko"] = '${themeModifyActionLangKo}';
_MULTILANG["themeModifyActionLang-us"] = '${themeModifyActionLangUs}';
_MULTILANG["themeModifyActionLang-cn"] = '${themeModifyActionLangCn}';
_MULTILANG["themeModifyActionLang-jp"] = '${themeModifyActionLangJp}';

_MULTILANG["themeModifyActionFront-roomNotiInterruption"] = '${themeModifyActionFrontInterruption}';
_MULTILANG["themeModifyActionFront-roomNotiCleaning"] = '${themeModifyActionFrontCleaning}';
_MULTILANG["themeModifyActionFront-roomNotiWater"] = '${themeModifyActionFrontWater}';
_MULTILANG["themeModifyActionFront-roomNotiTowel"] = '${themeModifyActionFrontTowel}';
_MULTILANG["themeModifyActionFront-roomNotiEtc"] = '${themeModifyActionFrontEtc}';

_MULTILANG["themeModifyActionNative-tv"] = '${themeModifyActionNativeTv}';
_MULTILANG["themeModifyActionNative-weather"] = '${themeModifyActionNativeWeather}';
_MULTILANG["themeModifyActionNative-payment"] = '${themeModifyActionNativePayment}';
_MULTILANG["themeModifyActionNative-iot-light"] = '${themeModifyActionNativeIotLight}';
_MULTILANG["themeModifyActionNative-iot-temperature"] = '${themeModifyActionNativeIotTemperature}';
_MULTILANG["themeModifyActionNative-iot-ventilation"] = '${themeModifyActionNativeIotVentilation}';
_MULTILANG["themeModifyActionNative-iot-etc"] = '${themeModifyActionNativeIotEtc}';
_MULTILANG["themeModifyActionNative-iot-doorlock"] = '${themeModifyActionNativeIotDoorlock}';
_MULTILANG["themeModifyActionNative-iot-cardkey"] = '${themeModifyActionNativeIotCardkey}';
_MULTILANG["themeModifyActionNative-iot-curtain"] = '${themeModifyActionNativeIotCurtain}';
_MULTILANG["themeModifyActionNative-iot"] = '${themeModifyActionNativeIot}';
_MULTILANG["themeModifyActionNative-youtube"] = '${themeModifyActionNativeYoutube}';
_MULTILANG["themeModifyActionNative-netflix"] = '${themeModifyActionNativeNetflix}';


_MULTILANG["themeModifySetDisplay"] = '${themeModifySetDisplay}';
_MULTILANG["themeModifyCheckNoDisplay"] = '${themeModifyCheckNoDisplay}';

_MULTILANG["themeModifyPage"] = '${themeModifyPage}';
_MULTILANG["themeModifyAdeptdesc"] = '${themeModifyAdeptdesc}';

_MULTILANG["themeModifySetThemeName"] = '${themeModifySetThemeName}';
_MULTILANG["themeModifyPhThemeName"] = '${themeModifyPhThemeName}';
_MULTILANG["themeModifyNoSelectTemplate"] = '${themeModifyNoSelectTemplate}';
_MULTILANG["themeModifySetPageName"] = '${themeModifySetPageName}';
_MULTILANG["themeModifyPhSetPageName"] = '${themeModifyPhSetPageName}';
_MULTILANG["themeModifySavedThemeName"] = '${themeModifySavedThemeName}';
_MULTILANG["themeModifyWrongThemeName"] = '${themeModifyWrongThemeName}';
_MULTILANG["themeModifyDeletePageConfirm"] = '${themeModifyDeletePageConfirm}';
_MULTILANG["themeModifyDeletedPage"] = '${themeModifyDeletedPage}';
_MULTILANG["themeModifyNoPageName"] = '${themeModifyNoPageName}';
_MULTILANG["themeModifyDataLoadFail"] = '${themeModifyDataLoadFail}';
_MULTILANG["themeModifyMax"] = '${themeModifyMax}';
_MULTILANG["commonBtnOk"] = '${commonBtnOk}';
_MULTILANG["commonBtnCancel"] = '${commonBtnCancel}';
_MULTILANG["themeModifyIs"] = '${themeModifyIs}';
_MULTILANG["themeModifyAdded"] = '${themeModifyAdded}';
_MULTILANG["themeModifyAtPage"] = '${themeModifyAtPage}';
_MULTILANG["themeModifyNoMoreDelete"] = '${themeModifyNoMoreDelete}';
_MULTILANG["themeModifyDeleted"] = '${themeModifyDeleted}';
_MULTILANG["themeModifyBtnSave"] = '${themeModifyBtnSave}';
_MULTILANG["themeModifyDelete"] = '${themeModifyDelete}';
_MULTILANG["roomServerError"] = '${roomServerError}';
_MULTILANG["roomTry"] = '${roomTry}';
_MULTILANG["themeModifySelectImage"] = '${themeModifySelectImage}';
_MULTILANG["themeModifyBtnPageDelete"] = '${themeModifyBtnPageDelete}';
_MULTILANG["themeModifyEmptyPage"] = '${themeModifyEmptyPage}';
_MULTILANG["themeModifyAfterImg"] = '${themeModifyAfterImg}';
_MULTILANG["themeModifyKorean"] = '${themeModifyKorean}';
_MULTILANG["themeModifyEnglish"] = '${themeModifyEnglish}';
_MULTILANG["themeModifyChinese"] = '${themeModifyChinese}';
_MULTILANG["themeModifyJapanese"] = '${themeModifyJapanese}';
_MULTILANG["themeModifyUploadOne"] = '${themeModifyUploadOne}';
_MULTILANG["themeModifyUploadAdept"] = '${themeModifyUploadAdept}';
_MULTILANG["themeModifySelectImageType"] = '${themeModifySelectImageType}';
_MULTILANG["themeModifyFocus"] = '${themeModifyFocus}';
_MULTILANG["themeModifyClickIcon"] = '${themeModifyClickIcon}';
_MULTILANG["themeModifyUploadSuccess"] = '${themeModifyUploadSuccess}';
_MULTILANG["themeModifyValidationImageVideo"] = '${themeModifyValidationImageVideo}';
_MULTILANG["themeModifyNormal"] = '${themeModifyNormal}';
_MULTILANG["themeModifyAccessRight"] = '${themeModifyAccessRight}';
_MULTILANG["themeModifyServerError"] = '${themeModifyServerError}';
_MULTILANG["themeModifyTry"] = '${themeModifyTry}';
_MULTILANG["themeModifyNoConnect"] = '${themeModifyNoConnect}';
_MULTILANG["themeModifyDefaultImage"] = '${themeModifyDefaultImage}';
_MULTILANG["themeModifyFocusImage"] = '${themeModifyFocusImage}';

var _mode = '${mode}';
var _theme = '${data.theme.themeData}';
var _themeId = '${data.theme.themeId}';
var _resource_path = '${resource_path}';
//var _themeResourceList = '${data.theme.themeResourceList}';

if(_mode === "MODIFY"){
	//제이슨 데이터만 파싱처리
	_theme = JSON.parse(_theme);
}
</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/flatform/themeModifyTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/flatform/themeModifyTms.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="themeModify.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/themes"><spring:message code="themeModify.nav2"/></a></li>
						<c:choose>
							<c:when test="${empty data.theme}">
								<li class="breadcrumb-item"><spring:message code="themeModify.nav3"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item"><spring:message code="themeModify.nav4"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.theme}">
							<spring:message code="themeModify.title1"/>
						</c:when>
						<c:otherwise>
							<spring:message code="themeModify.title2"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<div class="template-header-div search-form-wrap">
							<div class="col-sm-12 col-md-12 search-form">
								<div class="form-inline form-group search-form-row">
									<label class="col-sm-1 control-label search-form-cell"><spring:message code="themeModify.company"/></label>
									<input maxlength="20" class="form-control searchTextForm" value="${data.company.companyName}" readonly="readonly">
									<input type="hidden" id="iotUseYn" value="${data.company.iotUseYn}">
								</div>
								<div class="form-inline form-group search-form-row">
									<label class="col-sm-1 control-label search-form-cell"><spring:message code="themeModify.name"/></label>
									<input id="theme-name" maxlength="20" class="form-control searchTextForm" value="${not empty data.theme.themeName ? data.theme.themeName : ''}" placeholder="<spring:message code="themeModify.ph.name"/>">
								</div>
								<div class="form-inline form-group search-form-row">
									<input type="hidden" value="${data.company.companyId }" name="companyId">
									<label class="col-sm-1 control-label search-form-cell"><spring:message code="themeModify.page.type"/></label>
									<div class="col-sm-2 search-form-cell">
										<select class="form-control full-width" name="layoutTemplatePageType" onchange="javascript:getLayoutTemplateList();">
											<option selected value=""><spring:message code="common.all"/></option>
											<option value="default"><spring:message code="themeModify.page.type.default"/></option>
											<option value="slider"><spring:message code="themeModify.page.type.slide"/></option>
										</select>
									</div>
								</div>
								<div class="form-inline form-group search-form-row">
									<label class="col-sm-1 control-label search-form-cell"><spring:message code="themeModify.template"/></label>
									<div class="col-sm-2 search-form-cell">
										<div class="form-group">
											<select class="form-control full-width" name="layoutTemplateCode" onchange="ThemeMaker.renderTemplateImage(this.value); return false;" >
												<c:choose>
													<c:when test="${not empty data.layoutTemplateList }">
														<c:forEach var="layoutTemplate" items="${data.layoutTemplateList}">
															<option value="${layoutTemplate.layoutTemplateCode }">${layoutTemplate.layoutTemplateName }</option>
														</c:forEach>
													</c:when>
													<c:otherwise>
														<option value=""><spring:message code="themeModify.no.template"/></option>
													</c:otherwise>
												</c:choose>
											</select>
										</div>
									</div>
									<div class="col-sm-2 search-form-cell">
										<div id="templateImageWrap">
											<img id="templateImage" onerror="this.src='${resource_path }/images/noImg.png'" src="http://192.168.0.18:8082/resources/images/T001.png">
										</div>
									</div>
								</div>
								<div class="form-inline form-group search-form-row">
									<div class="col-sm-12 search-button-area">
										<button class="btn btn-primary common-btn-search" onclick="javascript:ThemeMaker.openThemePageAliasPopup(); return false;"><spring:message code="themeModify.make.page"/></button>
									</div>
								</div>
							</div>
						</div>
						<div class="search-form-wrap">
							<div class="col-sm-12 col-md-12 search-form">
								<div class="form-inline form-group search-form-row">
									<img class="theme-example-img" alt="" src="${resource_path}/images/themeExampleImg.png">
								</div>
							</div>
						</div>
						<div class="return-file-upload">
							<strong class="red-strong"><U><spring:message code="themeModify.after.img"/></U></strong> <strong><spring:message code="themeModify.able.select.img"/></strong>&nbsp;&nbsp;<a class="file-upload-atag" href="/resource"><spring:message code="themeModify.go.add.img"/>></a>
						</div>
						<div id="template-body-div" class="template-body-div">
							<%-- <div id="template-body-header" class="form-row">
								<div class="col-md-6 mb-3 form-group form-inline">
									<label for="theme-name"><strong><spring:message code="themeModify.name"/></strong></label>&nbsp;&nbsp;&nbsp;&nbsp;
									<input id="theme-name" maxlength="20" class="form-control" value="${not empty data.theme.themeName ? data.theme.themeName : ''}" placeholder="<spring:message code="themeModify.ph.name"/>">
								</div>
								<div class="col-md-6 mb-3 lang-icon-div">
									<a class="lang-icon-a" href="#" onclick="javascript:ThemeMaker.reRenderByRegion('ko'); return false;" >
										<img class="lang-icon-img" id="lang_ko_image" src="${resource_path}/images/icon/icon_flag_kr.png">
									</a>
									<a class="lang-icon-a" href="#" onclick="javascript:ThemeMaker.reRenderByRegion('us'); return false;">
										<img class="lang-icon-img" id="lang_us_image" src="${resource_path}/images/icon/icon_flag_us.png">
									</a>
									<a class="lang-icon-a" href="#" onclick="javascript:ThemeMaker.reRenderByRegion('cn'); return false;">
										<img class="lang-icon-img" id="lang_cn_image" src="${resource_path}/images/icon/icon_flag_cn.png">
									</a>
									<a class="lang-icon-a" href="#" onclick="javascript:ThemeMaker.reRenderByRegion('jp'); return false;">
										<img class="lang-icon-img" id="lang_jp_image" src="${resource_path}/images/icon/icon_flag_jp.png">
									</a>
								</div>
							</div> --%>
						</div>
						<div class="save-delete-btn-div">
							<button class="btn btn-primary" onclick="javascript:ThemeMaker.addTheme();"><spring:message code="themeModify.btn.save"/></button>
							<button class="btn btn-warning" onclick="javascript:ThemeMaker.removePage();"><spring:message code="themeModify.btn.page.delete"/><img src="/resources/images/icon/icon_delete_black.png"/></button>
						</div>
					</div>
				</div>
			</div>
			<!-- 푸터 공통-->
			<%@include file="/WEB-INF/views/common/footer.jsp"%>
			<!--// 푸터 공통-->

			<!-- 레이어 팝업 디자인 -->
			<div id="template-layer-popup" class="container-fluid custom-themeModify-wrap">

			</div>
		</div>
		<!--// 컨텐츠 -->
	</div>
	<!-- /#wrapper -->
	<%@include file="/WEB-INF/views/common/logoutModal.jsp"%>
</body>
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
</html>