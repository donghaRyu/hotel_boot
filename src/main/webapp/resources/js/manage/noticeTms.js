/**
 *
 */
$(document).ready(function(){
	socketInit();
});
function allRoomCheck(obj){
	var bool = $(obj).prop("checked");
	if(bool){
		$("#room-list").find("input.parent-checkbox[type=checkbox]").prop("checked",true).change();
	}else{
		$("#room-list").find("input.parent-checkbox[type=checkbox]").prop("checked",false).change();
	}
}
function pushNoticeMessage(action,obj){
	var roomList = new Array();
	$("input.child-checkbox").each(function(){
		if($(this).is(":checked")){
			var room = {
				"roomId" : $(this).attr("id").split("_")[0]
			}
			roomList.push(room);
		}
	});

	if(roomList.length == 0){
		defaultAlert(_MULTILANG.noticeNoSelect,null,null,null);
		return;
	}

	var companyId = $("#companyId").val();
	var messageKo = action === "notice" ? $("div#noticeWrap").find("input[name=messageKo]").val() : $("div#emergencyNoticeWrap").find("input[name=messageKo]").val();
	var messageUs = action === "notice" ? $("div#noticeWrap").find("input[name=messageUs]").val() : $("div#emergencyNoticeWrap").find("input[name=messageUs]").val();
	var messageCn = action === "notice" ? $("div#noticeWrap").find("input[name=messageCn]").val() : $("div#emergencyNoticeWrap").find("input[name=messageCn]").val();
	var messageJp = action === "notice" ? $("div#noticeWrap").find("input[name=messageJp]").val() : $("div#emergencyNoticeWrap").find("input[name=messageJp]").val();
	var message = {
		"header" : {
			"topic" : action === "notice" ? TOPIC_NOTICE : TOPIC_E_NOTICE
			,"lang" : getCookie("lang")
			,"accessToken" : getCookie("accessToken")
		},
		"body"	:  {
			"companyId" : companyId
			,"messageKo" : messageKo
			,"messageUs" : messageUs
			,"messageCn" : messageCn
			,"messageJp" : messageJp
			,"roomList" : roomList
		}
	}
	manageChannelContainer.sendMessage(message);

}
function removeRoomList(){
	var target = $("#notice-area");
	$(target).empty();
}


function getRoomListByCompanyId(obj){
	var companyId = $("select[name=companyId]").val();
	var roomBuildingTypeId =  $(obj) ? $(obj).val() : 0

	var param = {
		"companyId"	: companyId
		,"roomBuildingTypeId" : roomBuildingTypeId
	}

	$.ajax({
		type	: "POST",
		url		: "/manage/notices",
		data  : JSON.stringify(param),
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			if(data.result === XHR_REQUEST_SUCCESS){
				renderRoomList(data);
			}
		}
	});

}

function renderRoomList(data){

	removeRoomList();

	var html = '';

	html +='<div class="notice-room-info">';
	html +='	<div class="notice-room-info-allcheck-wrap">';
	html +='		<select class="form-control roomBuildingTypeId" name="roomBuildingTypeId" id="roomBuildingTypeId" onChange="javascript:getRoomListByCompanyId(this); return false;">';
	//건물 타입 셀렉트 박스 렌더링
	for(var i in data.roomBuildingTypeIdList){
		var list = data.roomBuildingTypeIdList[i];
		var selected = data.roomBuildingTypeId === list.roomBuildingTypeId ? 'selected':'';
		html += '		<option '+selected+' value="'+list.roomBuildingTypeId+'">'+list.roomBuildingTypeName+'</option>';
	}
	html +='		</select>';
	html +='		<div class="custom-control custom-checkbox allCheck">';
	html +='			<input id="room_checkbox_all" type="checkbox" class="custom-control-input all-checkbox" onChange="javascript:allRoomCheck(this);">';
	html +='			<label class="custom-control-label" for="room_checkbox_all">'+_MULTILANG.noticeCkAll+'</label>';
	html +='		</div>';
	html +='	</div>';
	html +='	<div class="notice-room-info-discription-wrap">';
	html +='		<p>'+_MULTILANG.noticeSendDesc+'</p>';
	html +='	</div>';
	html +='</div>';

	//기기 리스트 렌더링
	html +='<div class="notice-room-list-div">';
	html +='	<div class="room-list" id="room-list">';


	if(data.roomList && data.roomList.length > 0){
		var dept1 = "";
		for(var j in data.roomList){

			var roomDept = data.roomList[j];
			if(dept1 != roomDept.roomFloorTypeId){

				dept1  = roomDept.roomFloorTypeId;

				html +='						<div class="room-list-header">';
				html +='							<strong>'+roomDept.roomFloorTypeName+'</strong>';
				html +='							<div class="room-list-checkbox-wrap">';
				html +='								<div class="custom-control custom-checkbox">';
				html +='									<input id="'+roomDept.roomFloorTypeId+'_room_checkbox_all" type="checkbox" class="custom-control-input parent-checkbox" children_name="'+roomDept.roomFloorTypeId+'_room_checkbox" onchange="checkBoxAllCheck(this,\'parent-checkbox\');">';
				html +='									<label class="custom-control-label" for="'+roomDept.roomFloorTypeId+'_room_checkbox_all">'+_MULTILANG.noticeCkGroup+'</label>';
				html +='								</div>';
				html +='							</div>';
				html +='						</div>';
				html +='						<div class="room-list-body">';
				html +='							<ul class="room-list-body-ul">';

				for(var j in data.roomList){
					var room = data.roomList[j];
					if(room.roomFloorTypeId === dept1){
						html +='										<li class="room-list-body-li">';
						html +='											<div class="room-list-checkbox-wrap">';
						html +='												<div class="custom-control custom-checkbox">';
						html +='													<input id="'+room.roomId+'_room_checkbox" type="checkbox" class="custom-control-input child-checkbox" name="'+roomDept.roomFloorTypeId+'_room_checkbox" onchange="checkBoxOneCheck(this , \''+roomDept.roomFloorTypeId+'_room_checkbox_all\' ,\'parent-checkbox\');">';
						html +='													<label class="custom-control-label" for="'+room.roomId+'_room_checkbox">'+room.roomName+'</label>';
						html +='												</div>';
						html +='											</div>';
						html +='										</li>';
					}
				}
				html +='							</ul>';
				html +='						</div>';
			}
		}
	}else{
		html +='				<div class="no-room-div">';
		html +='					<h3>'+_MULTILANG.noticeNoRoom+'</h3>';
		html +='				</div>';
	}
	html +='	</div>';
	html +='</div>';






	html +='<div class="notice-write-div">';
	html +='	<div class="notice-wirte-nomal-div">';
	html +='		<div class="notice-wirte-nomal-wrap" id="noticeWrap">';
	html +='			<div class="notice-wirte-nomal-title">';
	html +='				<span>'+_MULTILANG.noticeTitleNormal+'</span>';
	html +='				<button class="btn btn-primary notice-btn" onclick="javascript:noticePopup(\'N\');">'+_MULTILANG.noticeUsedNotices+'</button>';
	html +='			</div>';
	html +='			<input type="text" name="messageKo" class="form-control notice-message" placeholder="'+_MULTILANG.commonLangKo+'">';
	html +=' 			<input type="text" name="messageUs" class="form-control notice-message" placeholder="'+_MULTILANG.commonLangUs+'">';
	html +=' 			<input type="text" name="messageCn" class="form-control notice-message" placeholder="'+_MULTILANG.commonLangCn+'">';
	html +=' 			<input type="text" name="messageJp" class="form-control notice-message" placeholder="'+_MULTILANG.commonLangJp+'">';
	html +=' 			<button class="btn btn-primary" onclick="pushNoticeMessage(\'notice\',this);">'+_MULTILANG.noticeBtnNormal+'</button>';
	html +=' 		</div>';
	html +=' 	</div>';
	html +=' 	<div class="notice-wirte-emergency-div">';
	html +=' 		<div class="notice-wirte-emergency-wrap" id="emergencyNoticeWrap">';
	html +=' 			<div class="notice-wirte-emergency-title">';
	html +=' 				<span>'+_MULTILANG.noticeTitleEmergency+'</span>';
	html +='				<button  class="btn btn-primary notice-btn" onclick="javascript:noticePopup(\'E\');">'+_MULTILANG.noticeUsedNotices+'</button>';
	html +=' 			</div>';
	html +=' 			<input type="text" name="messageKo" class="form-control notice-message" placeholder="'+_MULTILANG.commonLangKo+'">';
	html +=' 			<input type="text" name="messageUs" class="form-control notice-message" placeholder="'+_MULTILANG.commonLangUs+'">';
	html +=' 			<input type="text" name="messageCn" class="form-control notice-message" placeholder="'+_MULTILANG.commonLangCn+'">';
	html +=' 			<input type="text" name="messageJp" class="form-control notice-message" placeholder="'+_MULTILANG.commonLangJp+'">';
	html +=' 			<button class="btn btn-danger" onclick="pushNoticeMessage(\'emergency_notice\',this);">'+_MULTILANG.noticeBtnEmergency+'</button>';
	html +=' 		</div>';
	html +=' 	</div>';
	html +=' </div>';

	var target = $("#notice-area");
	$(target).append(html);
}

//Socket 객체
var manageChannelContainer = {
	manageSocket : null

	,setManageSocket : function(manageSocket) {
		this.manageSocket = manageSocket;
	}
	,getManageSocket : function(){
		return this.manageSocket;
	}
	,sendMessage : function(obj,callback) {
		if(this.manageSocket.readyState ===1){
			this.manageSocket.send(JSON.stringify(obj));
		}else{
			defaultNotice(_MULTILANG.roomNoConnectServer, "red", "right", 2000, null, {x: 'right', y: 'top'} , null);
		}
		if(typeof callback === "function")callback();
	}
}
//소켓서버 접근
function socketInit(){
	if(isNull(_MULTILANG.wsUri)){
		defaultAlert(_MULTILANG.noticeAccessRight,null,null,null);
		return;
	}
	var _url = _MULTILANG.wsUri+"?lang="+getCookie("lang")+"&accessToken="+getCookie("accessToken");
	var manageSocket = new WebSocket(_url);
	manageSocket.onopen = function(e){
		//객체 저장
		defaultNotice(_MULTILANG.roomNotiJoin, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);

		manageChannelContainer.setManageSocket(manageSocket);
		if($("select[name=companyId]").val() != 0){
			joinRoomManageChannel();
		}
	};
	manageSocket.onmessage = function(e) {
		var message = JSON.parse(e.data);
		console.log(message);
		switch ( message.header.topic ) {
		//관리자 채널 접속 로그인 결과 콜백 메세지
		case TOPIC_A_LOGIN:
			if(message.body.publisher.id === Number(_ACCOUNT_ID)){
				defaultNotice($("select[name=companyId] option:selected").text() + " " + _MULTILANG.roomJoin, "blue", "right", 5000, null, {x: 'right', y: 'top'} ,null);
			}
			break;
		//관리자 채널 접속 로그아웃 결과 콜백 메세지
		case TOPIC_A_LOGOUT:
			if(message.body.publisher.id === Number(_ACCOUNT_ID)){
				defaultNotice($("select[name=companyId] option:selected").text() + " " + _MULTILANG.roomNotiChannelClose, "blue", "right", 5000, null, {x: 'right', y: 'top'} ,null);
			}
			break;
		case TOPIC_NOTICE:
			if(message.body.publisher.id === Number(_ACCOUNT_ID)){
				defaultNotice(_MULTILANG.noticeSuccessSend, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
				$("#noticeWrap").find("input[type=text]").each(function() {
					$(this).val("");
				});
			}
			break;
		case TOPIC_E_NOTICE:
			if(message.body.publisher.id === Number(_ACCOUNT_ID)){
				defaultNotice(_MULTILANG.noticeSuccessSend, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
				$("#emergencyNoticeWrap").find("input[type=text]").each(function() {
					$(this).val("");
				});
			}
			break;
		}
	};
	manageSocket.onerror = function(e){
		console.log(e)
		defaultNotice(_MULTILANG.roomServerError, "red", "right", 2000, null, {x: 'right', y: 'top'} , function(){
			location.href = "/";
		});
	};

	manageSocket.onclose = function(e){
		console.log(e);
		if(e.code === 4500){
			location.href = "/";
		}else{
			defaultNotice(_MULTILANG.roomTry, "red", "right", 2000, null, {x: 'right', y: 'top'} , null);
			setTimeout(function(){
				socketInit();
			},3000);
		}
	};
}
//가맹점 소켓 채널 로그인
function joinRoomManageChannel() {
	if($("select[name=companyId]").val() == 0 ){
		defaultAlert(_MULTILANG.roomNoCompany,null,function(){
			$("select[name=companyIdForm]").focus();
		},null);
		return;
	}

	var message = {
		"header" : {
			"topic" : TOPIC_A_LOGIN
			,"lang" : getCookie("lang")
			,"accessToken" : getCookie("accessToken")
		},
		"body"	:  {
			"companyId" : $("#companyId").val()
		}
	}
	manageChannelContainer.sendMessage(message,function(){
		getRoomListByCompanyId();
		changeSelectChannelBtn();
	});
}

function changeSelectChannelBtn(){
	if($("select#companyId").attr("disabled")){
		$("select#companyId").attr("disabled",false);
		$("button#joinChannelButton").show();
		$("button#outChannelButton").hide();
	}else{
		$("select#companyId").attr("disabled",true);
		$("button#joinChannelButton").hide();
		$("button#outChannelButton").show();
	}
}


function outRoomManageChannel(){
	var message = {
		"header" : {
			"topic" : TOPIC_A_LOGOUT
			,"lang" : getCookie("lang")
			,"accessToken" : getCookie("accessToken")
		},
		"body"	:  {
			"companyId" : $("#companyId").val()
		}
	}
	manageChannelContainer.sendMessage(message,function(){
		removeRoomList();
		changeSelectChannelBtn();
	});
}

/**
 * @author 정지원
 * @param noticeType
 * @desc 이전에 사용한 공지사항(일반공지/긴급공지) 타입별 목록 Rendering
 */
function noticePopup(noticeType) {
	$("#notice-modal-body").find(".table-responsive").remove();
	var companyId = $("#companyId").val();
	var header = $("#notice-modal-header");
	var body = $("#notice-modal-body");

	$.ajax({
		type	: "GET",
		url		: "/manage/notice/" + companyId +"/"+noticeType,
		data  : null,
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){

			if(data.result === XHR_REQUEST_FAIL){
				defaultAlert(data.msg, null,null,null);
				return;
			}

			if(data.noticeLogList.length==0){
				defaultAlert(_MULTILANG.noticeNoNotice, null,null,null);
				return;
			}
			var bodyHtml='';
			bodyHtml+='';
			bodyHtml+='<div class="table-responsive">';
			bodyHtml+='	<table class="table table-hover custom-table">';
			bodyHtml+='		<thead>';
			bodyHtml+='			<tr>';
			bodyHtml+='				<th class="notice-radio-th">'+_MULTILANG.noticeSelect+'</th>';
			bodyHtml+='				<th>'+_MULTILANG.commonLangKo+'</th>';
			bodyHtml+='				<th>'+_MULTILANG.commonLangUs+'</th>';
			bodyHtml+='				<th>'+_MULTILANG.commonLangCn+'</th>';
			bodyHtml+='				<th>'+_MULTILANG.commonLangJp+'</th>';
			bodyHtml+='			</tr>';
			bodyHtml+='		</thead>';
			bodyHtml+='		<tbody>';
			for (var i = 0; i < data.noticeLogList.length; i++) {
				var notice = data.noticeLogList[i];
				bodyHtml+='			<tr class="notice-tr">';
				bodyHtml+='				<td><input type="radio" name="notice-radio" notice-type="'+noticeType+'"/></td>';
				bodyHtml+='				<td class="msg-ko">'+notice.messageKo+'</td>';
				bodyHtml+='				<td class="msg-us">'+notice.messageUs+'</td>';
				bodyHtml+='				<td class="msg-cn">'+notice.messageCn+'</td>';
				bodyHtml+='				<td class="msg-jp">'+notice.messageJp+'</td>';
				bodyHtml+='			</tr>';
			}
			bodyHtml+='		</tbody>';
			bodyHtml+='	</table>';
			bodyHtml+='</div>';
			$(body).append(bodyHtml);
			$("#noticeModal").modal();
		}
	});
}

/**
 * @author 정지원
 * @desc 선택된 공지사항 내용을 적용시킨다.
 */
function noticeAdept() {
	var noticeType = $("input[type=radio]:checked").attr("notice-type");
	var msgKo = $("input[type=radio]:checked").parents(".notice-tr").find(".msg-ko").text();
	var msgUs = $("input[type=radio]:checked").parents(".notice-tr").find(".msg-us").text();
	var msgCn = $("input[type=radio]:checked").parents(".notice-tr").find(".msg-cn").text();
	var msgJp = $("input[type=radio]:checked").parents(".notice-tr").find(".msg-jp").text();
	var noticeWrap;
	if(noticeType=="N"){
		noticeWrap = "noticeWrap";
	}else{
		noticeWrap = "emergencyNoticeWrap";
	}
	$("#"+noticeWrap).find("input[name=messageKo]").val(msgKo);
	$("#"+noticeWrap).find("input[name=messageUs]").val(msgUs);
	$("#"+noticeWrap).find("input[name=messageCn]").val(msgCn);
	$("#"+noticeWrap).find("input[name=messageJp]").val(msgJp);

	$('#noticeModal').modal('hide');
}