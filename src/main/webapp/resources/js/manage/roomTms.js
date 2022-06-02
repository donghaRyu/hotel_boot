/**
 *
 */
//ManageChannelFrame 객체를 관리하는 Object Map
var manageChannelContainer = {
	iotUseYn : "Y"
	,beforeFrontData : null
	,beforeIotData : null
	,manageChannelFrame : null
	,manageSocket : null
	,alarmOnOff: true
	,setIotUseYn : function(iotUseYn){
		this.iotUseYn = iotUseYn;
	}
	,getIotUseYn : function(){
		return this.iotUseYn;
	}
	,setBeforeFrontData : function(beforeFrontData){
		this.beforeFrontData = beforeFrontData;
	}
	,getBeforeFrontData : function(){
		return this.beforeFrontData;
	}
	,setBeforeIotData : function(beforeIotData){
		this.beforeIotData = beforeIotData;
	}
	,getBeforeIotData : function(){
		return this.beforeIotData;
	}
	,setManageChannelFrame : function(manageChannelFrame){
		this.manageChannelFrame = manageChannelFrame;
	}
	,getManageChannelFrame : function(){
		return this.manageChannelFrame;
	}
	,setManageSocket : function(manageSocket){
		this.manageSocket = manageSocket;
	}
	,getManageSocket : function(){
		return this.manageSocket;
	}
	,setAlarmOnOff : function(alarmOnOff){
		this.alarmOnOff = alarmOnOff;
	}
	,getAlarmOnOff : function(){
		return this.alarmOnOff;
	}
	,playAlarm : function(){
		if(this.alarmOnOff)$("#jquery_jplayer_1").jPlayer("play", 0);
	}
	,sendMessage : function(obj,callback){
		if(this.manageSocket.readyState === 1){
			this.manageSocket.send(JSON.stringify(obj));
		}else{
			defaultNotice(_MULTILANG.roomNoConnectServer, "red", "right", 2000, null, {x: 'right', y: 'top'} , null);
		}
		if(typeof callback === "function")callback();
	}
}

//ManageChannelFrame 생성자 함수
var ManageChannelFrame = function(sortType,viewType,rowType,roomList,playOnOff){
	this.sortType = sortType;
	this.viewType = viewType;
	this.rowType = rowType;
	this.roomList = roomList;
	this.playOnOff = playOnOff;
	this.isConnected = false;
}
ManageChannelFrame.prototype.setSortType = function(sortType){
	this.sortType = sortType;
}
ManageChannelFrame.prototype.getSortType = function(){
	return this.sortType;
}
ManageChannelFrame.prototype.setViewType = function(viewType){
	this.viewType = viewType;
}
ManageChannelFrame.prototype.getViewType = function(){
	return this.viewType;
}
ManageChannelFrame.prototype.setRowType = function(rowType){
	this.rowType = rowType;
}
ManageChannelFrame.prototype.getRowType = function(){
	return this.rowType;
}
ManageChannelFrame.prototype.setRoomList = function(roomList){
	this.roomList = roomList;
}
ManageChannelFrame.prototype.getRoomList = function(){
	return this.roomList;
}
ManageChannelFrame.prototype.setIsConnected = function(isConnected){
	this.isConnected = isConnected;
}
ManageChannelFrame.prototype.getIsConnected = function(){
	return this.isConnected;
}
ManageChannelFrame.prototype.renderChannelInfo = function(callback){
	var target = $("div#companyChannel");
	//컨테이너 영역 제거
	$(target).find("div.manager-container").remove();

	var html = '';
	html += '<div class="manager-container">';
	html += '	<ul class="manager-container-row '+this.viewType+'">';

	if(this.roomList.length){

		var dept1 = "";
		var dept2 = "";

		for(var i in this.roomList){

			var room = this.roomList[i];

			if(room.roomBuildingTypeName != dept1){
				dept1 = room.roomBuildingTypeName;
				dept2 = "";
				html += '    					<li>';
				html += '			        		<div class="room_building">';
				html += '								<h1>'+room.roomBuildingTypeName+'</h1>';
				html += '							</div>';
				html += '			        	</li>';
			}

			if(this.sortType === 'floor'){
				if(room.roomFloorTypeName != dept2){
					dept2 = room.roomFloorTypeName;
					html += '					        	<li>';
					html += '					        		<div class="room_floor">';
					html += '										<h3>'+room.roomFloorTypeName+'</h3>';
					html += '									</div>';
					html += '					        	</li>';
				}
			}else if(this.sortType === 'room'){
				if(room.roomTypeName != dept2){
					dept2 = room.roomTypeName;
					html += '					        	<li>';
					html += '					        		<div class="room_floor">';
					html += '										<h3>'+room.roomTypeName+'</h3>';
					html += '									</div>';
					html += '					        	</li>';
				}
			}else{
				if(this.roomList[i].roomFloorTypeName != dept2){
					dept2 = room.roomFloorTypeName;
					html += '					        	<li>';
					html += '					        		<div class="room_floor">';
					html += '										<h3>'+room.roomFloorTypeName+'</h3>';
					html += '									</div>';
					html += '					        	</li>';
				}
			}
			html += '					<li class="manager-container-cell" id="'+room.roomId+'" onclick="javascript:openRoomEditPop('+room.companyId+','+room.roomId+');">';
			var cardType = "card-default";
			var roomStatusStr = new Array();
			roomStatusStr.push(room.roomNotiInterruption);
			roomStatusStr.push(room.roomNotiCleaning);
			roomStatusStr.push(room.roomNotiWater);
			roomStatusStr.push(room.roomNotiTowel);
			roomStatusStr.push(room.roomNotiEtc);

			var count = 0;

			for(var i in roomStatusStr){
				if(roomStatusStr[i] === 'Y'){
					count = count + 1;
				}
			}

			if(count < 2){
				if(room.roomNotiInterruption === 'Y'){
					cardType = "card-interruption";
				}else if(room.roomNotiCleaning === 'Y'){
					cardType = "card-cleaning";
				}else if(room.roomNotiWater === 'Y'){
					cardType = "card-water";
				}else if(room.roomNotiTowel === 'Y'){
					cardType = "card-towel";
				}else if(room.roomNotiEtc === 'Y'){
					cardType = "card-etc";
				}
			}else{
				cardType = "card-red";
			}

			var border = room.roomUserGrade === 'VIP' ?  'border-vip' : 'border-default';


			html += '						<div class="room-card '+border+' '+cardType+'" room-noti-interruption="'+room.roomNotiInterruption+'" room-noti-cleaning="'+room.roomNotiCleaning+'" room-noti-water="'+room.roomNotiWater+'" room-noti-towel="'+room.roomNotiTowel+'" room-noti-etc="'+room.roomNotiEtc+'">';
			html += '							<div class="room-card-header">';
			html += '								<span class="room-name">'+room.roomName+'</span>';
			html += '									<span style="display:'+ (room.roomUserGrade === 'VIP' ? 'inline' : 'none') +';"class="room-vip">vip</span>';
			html += '								<span class="room-lang"><img src="/resources/images/flag/icon_flag_' + room.roomUserRegion + '.png"></span>';
			html += '							</div>';
			html += '							<div class="room-card-body">';
			html += '								<span>' + room.roomUserName + '</span>';
			html += '							</div>';
			html += '							<div class="room-card-footer">';
			html += '							</div>';
			html += '						</div>';
			html += '					</li>';
		}


	}else{
		html += '				<li>';
		html += '					<br><br><br><br><br><br><br><br>';
		html += '					<strong>'+_MULTILANG.roomNodata+'</strong>';
		html += '					<br><br><br><br><br><br><br><br>';
		html += '				</li>';

	}
	html += '   </ul>';
	html += '</div>';
	$(target).append(html);

	if(callback && typeof callback === "function"){
		callback();
	}
}

ManageChannelFrame.prototype.removeChennlInfo = function(callback){
	//컨테이너 영역 제거
	var target = $("div#companyChannel");
	$(target).find("div.manager-container").remove();
	if(callback && typeof callback === "function"){
		callback();
	}
}
$(document).ready(function(){
	//소켓 연결 및 관리 컨테이너에 저장
	socketInit();
	$("button#joinChannelButton").removeAttr("disabled");
	//기본값 셋팅  정렬,아이콘크기,
	var manageChannelFrame = new ManageChannelFrame('floor','cell-small',null,null,true);
	manageChannelContainer.setManageChannelFrame(manageChannelFrame);

	authExtention();
	//룸아이콘 변경 이벤트
	$(".select-icon-radio-label").on("click",function(){
		$(".select-icon-radio-label").removeClass("active");
		$(this).addClass("active");
		var val = $(this).attr("for");
		$(".manager-container-row").removeClass("cell-small cell-medium cell-large");
		$(".manager-container-row").addClass(val);
		manageChannelFrame.setViewType(val);
	});

	$("#sortType").on("change",function(){
		//소켓 로그아웃
		outRoomManageChannel();
		if(manageChannelContainer.getManageChannelFrame().getIsConnected()){
			manageChannelFrame.setSortType($(this).val());
			joinRoomManageChannel();
		}else{
			defaultAlert(_MULTILANG.roomNoConnect,null,null,null);
		}
	});

	$("#jquery_jplayer_1").jPlayer({
		ready: function (event) {
			$(this).jPlayer("setMedia", {
				mp3: "/resources/media/alarm1.mp3"
			});
		}
		,swfPath: "/resources/lib/jquery/jplayer"
		,supplied: "mp3"
	});

	$("#alarmToggleButton").on("change",function(){

		manageChannelContainer.setAlarmOnOff($(this).prop('checked'));
	});


});

var intervalId;
/**
 * 로그인 세션 갱신
 * @returns
 */
function authExtention(){
	intervalId = setInterval(function(){
		$.ajax({
			type	: "GET",
			url		: "/manage/authExtention",
			data  : null,
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){

			}
		});
	}, 3000000);
}

function socketInit() {
	if(isNull(_MULTILANG.wsUri)){
		defaultAlert(_MULTILANG.roomNohost,null,null,null);
		return;
	}
	//쿠키에서 토큰 가져오기
	var _url = _MULTILANG.wsUri+"?lang="+getCookie("lang")+"&accessToken="+getCookie("accessToken");
	var manageSocket = new WebSocket(_url);
	manageSocket.onopen = function(e){
		defaultNotice(_MULTILANG.roomNotiJoin, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
		$("button#joinChannelButton").removeAttr("disabled");
		$("button#joinChannelButton").removeAttr("disabled");
		//컨데이터에 저장
		manageChannelContainer.setManageSocket(manageSocket);
		//재연결 로직
		if($("select[name=companyIdForm]").val() != 0){
			joinRoomManageChannel();
		}
	};
	manageSocket.onmessage = function(e) {
		var message = JSON.parse(e.data);
		switch ( message.header.topic ) {
		//셋탑 프론트콜 요청
		case TOPIC_MANAGE:
			console.group();
			console.log(JSON.stringify(message,null,4));
			console.groupEnd();
			playNoti(message);
			updateRoom(message);
			updateRoomEditPop(message);
			console.log( new Date().yyyymmddhhmmsssss() );
			break;
		case TOPIC_IOT:
			console.group();
			console.log(JSON.stringify(message,null,4));
			console.groupEnd();
			playNoti(message);
			updateRoom(message);
			updateRoomEditPop(message);
			console.log( new Date().yyyymmddhhmmsssss() );
			break;
		case TOPIC_FRONT:
			console.group();
			console.log(JSON.stringify(message,null,4));
			console.groupEnd();
			playNoti(message);
			updateRoom(message);
			updateRoomEditPop(message);
			console.log( new Date().yyyymmddhhmmsssss() );
			break;
		//관리자 채널 접속 로그인 결과 콜백 메세지
		case TOPIC_A_LOGIN:
			if(message.body.publisher.id === Number(_ACCOUNT_ID)){
				$("select#companyIdForm").attr('disabled', 'disabled');
				$("button#joinChannelButton").hide();
				$("button#joinChannelButton").attr("disabled");
				$("button#outChannelButton").show();
				$("button#outChannelButton").removeAttr("disabled");

				manageChannelContainer.getManageChannelFrame().setIsConnected(true);
				defaultNotice($("select[name=companyIdForm] option:selected").text() + " " + _MULTILANG.roomJoin, "blue", "right", 5000, null, {x: 'right', y: 'top'} ,null);
			}
			break;
		//관리자 채널 접속 로그아웃 결과 콜백 메세지
		case TOPIC_A_LOGOUT:
			if(message.body.publisher.id === Number(_ACCOUNT_ID)){
				manageChannelContainer.getManageChannelFrame().setRoomList(null);
				manageChannelContainer.getManageChannelFrame().removeChennlInfo(function(){
					$("select#companyIdForm").removeAttr("disabled");
					$("button#joinChannelButton").show();
					$("button#joinChannelButton").removeAttr("disabled");
					$("button#outChannelButton").hide();
					$("button#outChannelButton").attr('disabled', 'disabled');
				});
				manageChannelContainer.getManageChannelFrame().setIsConnected(false);
				defaultNotice($("select[name=companyIdForm] option:selected").text() + " " + _MULTILANG.roomNotiChannelClose, "red", "right", 5000, null, {x: 'right', y: 'top'} ,null);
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

/**
 * room 아이디에 해당하는 방정보 수정 팝업을 렌더링한다.
 * @param roomId
 * @returns
 */
function openRoomEditPop(companyId,roomId){
	$("#room-info-modal-body").empty();
	$("#room-info-modal-header").empty();

	$.ajax({
		type	: "GET",
		url		: "/manage/room/" + companyId + "/" + roomId,
		data  : null,
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			if(data.result === XHR_REQUEST_FAIL){
				defaultAlert(_MULTILANG.roomDataFail, null,null,null);
				return;
			}

			var header = $("#room-info-modal-header");
			var body = $("#room-info-modal-body");

			var headerHtml = '<h5 class="modal-title" id="exampleModalLabel">'+data.room.roomName+' '+_MULTILANG.roomInfo+'</h5>';
			var bodyHtml = '';

			var companyId			= data.room.companyId;
			var selectedVip 		= data.room.roomUserGrade === 'VIP' ? 		'selected' : '';
			var selectedGold		= data.room.roomUserGrade === 'GOLD' ? 		'selected' : '';
			var selectedSilver 		= data.room.roomUserGrade === 'SILVER' ? 	'selected' : '';
			var selectedBronze 		= data.room.roomUserGrade === 'BRONZE' ? 	'selected' : '';
			var selectedNone 		= data.room.roomUserGrade === 'NONE' ? 		'selected' : '';
			var selectedKo			= data.room.roomUserRegion === 'ko' ? 		'selected' : '';
			var selectedUs			= data.room.roomUserRegion === 'us' ? 		'selected' : '';
			var selectedCn			= data.room.roomUserRegion === 'cn' ? 		'selected' : '';
			var selectedJp			= data.room.roomUserRegion === 'jp' ? 		'selected' : '';

			var interruptionCheckedY 	= data.room.roomNotiInterruption === 'Y' ? 		'checked' : '';
			var interruptionCheckedN 	= data.room.roomNotiInterruption === 'N' ? 		'checked' : '';
			var cleaningCheckedY 		= data.room.roomNotiCleaning === 'Y' ? 			'checked' : '';
			var cleaningCheckedN 		= data.room.roomNotiCleaning === 'N' ? 			'checked' : '';
			var waterCheckedY 			= data.room.roomNotiWater === 'Y' ? 			'checked' : '';
			var waterCheckedN 			= data.room.roomNotiWater === 'N' ? 			'checked' : '';
			var towelCheckedY 			= data.room.roomNotiTowel === 'Y' ? 			'checked' : '';
			var towelCheckedN 			= data.room.roomNotiTowel === 'N' ? 			'checked' : '';
			var etcCheckedY 			= data.room.roomNotiEtc === 'Y' ? 				'checked' : '';
			var etcCheckedN 			= data.room.roomNotiEtc === 'N' ? 				'checked' : '';

			headerHtml += '		<div class="informationDiv">';
			headerHtml += '			<input name="roomUserName" id="roomUserName" type="text" class="form-control" value="'+data.room.roomUserName+'" placeholder="'+_MULTILANG.roomUserName+'">';
			headerHtml += '			<select class="form-control" name="roomUserRegion" id="roomUserRegion">';
			headerHtml += '				<option '+selectedKo+' value="ko">'+_MULTILANG.commonLangKo+'</option>';
			headerHtml += '				<option '+selectedUs+' value="us">'+_MULTILANG.commonLangUs+'</option>';
			headerHtml += '				<option '+selectedCn+' value="cn">'+_MULTILANG.commonLangCn+'</option>';
			headerHtml += '				<option '+selectedJp+' value="jp">'+_MULTILANG.commonLangJp+'</option>';
			headerHtml += '			</select>';
			headerHtml += '			<select class="form-control" name="roomUserGrade" id="roomUserGrade">';
			headerHtml += '				<option '+selectedVip+' value="VIP">VIP</option>';
			headerHtml += '				<option '+selectedGold+' value="GOLD">GOLD</option>';
			headerHtml += '				<option '+selectedSilver+' value="SILVER">SILVER</option>';
			headerHtml += '				<option '+selectedBronze+' value="BRONZE">BRONZE</option>';
			headerHtml += '				<option '+selectedNone+' value="NONE">'+_MULTILANG.roomNomember+'</option>';
			headerHtml += '			</select>';
			headerHtml += '		</div>';


			bodyHtml += '<div class="form-row">';
			bodyHtml += '	<input type="hidden" name="roomId" value="'+roomId+'">';
			bodyHtml += '	<input type="hidden" name="companyId" value="'+companyId+'">';
			bodyHtml += '<div class="row" id="row1">';
			bodyHtml += '	<div class="card shadow mb-4">';
			bodyHtml += '		<div class="card-header py-3">';
			bodyHtml += '			<h5>'+_MULTILANG.roomUserFrontcall+'</h5>';
			bodyHtml += '		</div>';
			bodyHtml += '		<div class="card-body frontCall" id="'+roomId+'-room">';
			bodyHtml += '			<div class="frontCallDiv frontCallDiv1">';
			bodyHtml += '				<div class="interruption-yn '+ (interruptionCheckedY === 'checked' ? 'interruption-yn-on' : 'off') +'" >';
			bodyHtml += '					<div class="col-md-6 mb-6 names frontCallDivChild">';
			bodyHtml += '						<strong id="interruptionS">'+_MULTILANG.roomInterrupteRequest+'</strong>';
			bodyHtml += '					</div>';
			bodyHtml += '					<div class="col-md-6 mb-6 frontcall-rarid-wrap namechecks interruptionDiv">';
			bodyHtml += '						<div class="custom-control custom-radio">';
			bodyHtml += '							<input type="radio" name="interruption-yn" value="Y" onChange="javascript:matchDndMur(this); return false;" merge-type="front" id="interruption-y"  class="frontCall custom-control-input" '+interruptionCheckedY+'>';
			bodyHtml += '							<label class="custom-control-label" for="interruption-y">'+_MULTILANG.roomRadioWait+'</label>';
			bodyHtml += '						</div>';
			bodyHtml += '						<div class="custom-control custom-radio">';
			bodyHtml += '							<input type="radio" name="interruption-yn" value="N" onChange="javascript:matchDndMur(this); return false;"  merge-type="front" id="interruption-n" class="frontCall custom-control-input" '+interruptionCheckedN+'>';
			bodyHtml += '							<label class="custom-control-label" for="interruption-n">'+_MULTILANG.roomRadioComplete+'</label>';
			bodyHtml += '						</div>';
			bodyHtml += '					</div>';
			bodyHtml += '				</div>';
			bodyHtml += '				<div class="cleaning-yn '+ (cleaningCheckedY === 'checked' ? 'cleaning-yn-on' : 'off') +'" >';
			bodyHtml += '					<div class="col-md-6 mb-6 names frontCallDivChild">';
			bodyHtml += '						<strong id="roomCleanS">'+_MULTILANG.roomCleanRequest+'</strong>';
			bodyHtml += '					</div>';
			bodyHtml += '					<div class="col-md-6 mb-6 frontcall-rarid-wrap namechecks roomCleanDiv">';
			bodyHtml += '						<div class="custom-control custom-radio">';
			bodyHtml += '							<input type="radio" name="cleaning-yn" value="Y" onChange="javascript:matchDndMur(this); return false;" merge-type="front" id="cleaning-y"  class="custom-control-input" '+cleaningCheckedY+'>';
			bodyHtml += '							<label class="custom-control-label" for="cleaning-y">'+_MULTILANG.roomRadioWait+'</label>';
			bodyHtml += '						</div>';
			bodyHtml += '						<div class="custom-control custom-radio">';
			bodyHtml += '							<input type="radio" name="cleaning-yn" value="N" onChange="javascript:matchDndMur(this); return false;" merge-type="front" id="cleaning-n"  class="custom-control-input" '+cleaningCheckedN+'>';
			bodyHtml += '							<label class="custom-control-label" for="cleaning-n">'+_MULTILANG.roomRadioComplete+'</label>';
			bodyHtml += '						</div>';
			bodyHtml += '					</div>';
			bodyHtml += '				</div>';
			bodyHtml += '				<div class="water-yn '+ (waterCheckedY === 'checked' ? 'water-yn-on' : 'off') +'" >';
			bodyHtml += '					<div class="col-md-6 mb-6 names frontCallDivChild">';
			bodyHtml += '						<strong id="roomWaterS">'+_MULTILANG.roomWaterRequest+'</strong>';
			bodyHtml += '					</div>';
			bodyHtml += '					<div class="col-md-6 mb-6 frontcall-rarid-wrap namechecks roomWaterDiv">';
			bodyHtml += '						<div class="custom-control custom-radio">';
			bodyHtml += '							<input type="radio" name="water-yn" value="Y" onChange="javascript:matchDndMur(this); return false;" merge-type="none" id="water-y" class="custom-control-input" '+waterCheckedY+'>';
			bodyHtml += '							<label class="custom-control-label" for="water-y">'+_MULTILANG.roomRadioWait+'</label>';
			bodyHtml += '						</div>';
			bodyHtml += '						<div class="custom-control custom-radio">';
			bodyHtml += '							<input type="radio" name="water-yn" value="N" onChange="javascript:matchDndMur(this); return false;" merge-type="none" id="water-n" class="custom-control-input" '+waterCheckedN+'>';
			bodyHtml += '							<label class="custom-control-label" for="water-n">'+_MULTILANG.roomRadioComplete+'</label>';
			bodyHtml += '						</div>';
			bodyHtml += '					</div>';
			bodyHtml += '				</div>';
			bodyHtml += '			</div>';
			bodyHtml += '			<div class="frontCallDiv frontCallDiv2">';
			bodyHtml += '				<div class="towel-yn '+ (towelCheckedY === 'checked' ? 'towel-yn-on' : 'off') +'" >';
			bodyHtml += '					<div class="col-md-6 mb-6 names frontCallDivChild">';
			bodyHtml += '						<strong id="roomTowelS">'+_MULTILANG.roomTowelRequest+'</strong>';
			bodyHtml += '					</div>';
			bodyHtml += '					<div class="col-md-6 mb-6 frontcall-rarid-wrap namechecks roomTowelDiv">';
			bodyHtml += '						<div class="custom-control custom-radio">';
			bodyHtml += '							<input type="radio" name="towel-yn" value="Y" onChange="javascript:matchDndMur(this); return false;" merge-type="none" id="towel-y" class="custom-control-input" '+towelCheckedY+'>';
			bodyHtml += '							<label class="custom-control-label" for="towel-y">'+_MULTILANG.roomRadioWait+'</label>';
			bodyHtml += '						</div>';
			bodyHtml += '						<div class="custom-control custom-radio">';
			bodyHtml += '							<input type="radio" name="towel-yn" value="N" onChange="javascript:matchDndMur(this); return false;" merge-type="none" id="towel-n" class="custom-control-input" '+towelCheckedN+'>';
			bodyHtml += '							<label class="custom-control-label" for="towel-n">'+_MULTILANG.roomRadioComplete+'</label>';
			bodyHtml += '						</div>';
			bodyHtml += '					</div>';
			bodyHtml += '				</div>';
			bodyHtml += '				<div class="etc-yn '+ (etcCheckedY === 'checked' ? 'etc-yn-on' : 'off') +'" >';
			bodyHtml += '					<div class="col-md-6 mb-6 names frontCallDivChild">';
			bodyHtml += '						<strong id="roomEtcS">'+_MULTILANG.roomEtcRequest+'</strong>';
			bodyHtml += '					</div>';
			bodyHtml += '					<div class="col-md-6 mb-6 frontcall-rarid-wrap namechecks roomEtcDiv">';
			bodyHtml += '						<div class="custom-control custom-radio">';
			bodyHtml += '							<input type="radio" name="etc-yn" value="Y" onChange="javascript:matchDndMur(this); return false;" merge-type="none" id="etc-y" class="custom-control-input" '+etcCheckedY+'>';
			bodyHtml += '							<label class="custom-control-label" for="etc-y">'+_MULTILANG.roomRadioWait+'</label>';
			bodyHtml += '						</div>';
			bodyHtml += '						<div class="custom-control custom-radio">';
			bodyHtml += '							<input type="radio" name="etc-yn" value="N" onChange="javascript:matchDndMur(this); return false;" merge-type="none" id="etc-n" class="custom-control-input" '+etcCheckedN+'>';
			bodyHtml += '							<label class="custom-control-label" for="etc-n">'+_MULTILANG.roomRadioComplete+'</label>';
			bodyHtml += '						</div>';
			bodyHtml += '					</div>';
			bodyHtml += '				</div>';
			bodyHtml += '			</div>';
			bodyHtml += '		</div>';
			bodyHtml += '	</div>';
			bodyHtml += '</div>';

//////////////////기기 정보////////////////////////////////////////
			if(manageChannelContainer.getIotUseYn() === "Y"){
				bodyHtml += '<div class="row" id="row2">';
				bodyHtml += '	<div class="card shadow mb-4">';
				bodyHtml += '		<div class="card-header py-3">';
				bodyHtml += '			<h5>'+_MULTILANG.roomIotInfo+'</h5>';
				bodyHtml += '		</div>';
				bodyHtml += '		<div class="card-body" id="switchBox">';

				if(data.iotList.length>0){
					var iotList = data.iotList;
					var iotGroupIdList = iotList.filter(function(item1, idx1){
					    return iotList.findIndex(function(item2, idx){
					        return item1.iotGroupId == item2.iotGroupId
					    }) == idx1;
					});

					bodyHtml += '			<div class="nameDiv">';
					bodyHtml += '				<div class="turnAll">';
					bodyHtml += '					<span class="swName">'+_MULTILANG.roomAllOff+'</span>';
					bodyHtml += '						<label class="switch">';
					bodyHtml += '						<input type="checkbox" id="iot_checkbox_all" children_name="iot_checkbox" onchange="checkBoxAllCheck(this);">';
					bodyHtml += '					<span class="slider round"></span>';
					bodyHtml += '				</div>';
					bodyHtml += '			</div>';

					//그룹 박스 만들기
					for (var i = 0; i < iotGroupIdList.length; i++) {
						bodyHtml += '		<div class="card border-left-primary shadow py-2 group-div"  iotGroupId='+iotGroupIdList[i].iotGroupId+'>';
						bodyHtml += '			<div class="sNames">';
						bodyHtml += '			<strong>'+iotGroupIdList[i].iotGroupName+'</strong>';
						bodyHtml += '			</div>';
						bodyHtml += '			<hr/>';

						for (var j = 0; j < iotList.length; j++) {
							if(iotList[j].iotGroupId == iotGroupIdList[i].iotGroupId){
								bodyHtml += '	<div class="sensors">';
								//Single Type일때
								if(iotList[j].attrType=="S"){
									var checkValue = data.iotList[j].iotStatus ==="0"?		'checked':'';

									bodyHtml += '	<div class="single-div">';
									bodyHtml += '	<span class="iot-name iotNameKo">'+iotList[j].iotName+'</span>';
									bodyHtml += '		<label class="switch">';

									//전등일때 => 일괄소등 기능 추가
									if(iotList[j].iotTypeCode === "IT_001"){
										bodyHtml += '		<input type="checkbox" class="iot-data" id="'+iotList[j].iotId+'" iot-type="'+iotList[j].iotTypeCode+'" name="iot_checkbox" onchange="javascript:checkBoxOneCheck(this , \'iot_checkbox_all\');" '+checkValue+'>';
									}else if(iotList[j].iotTypeCode === "IT_002"){
										bodyHtml += '		<input type="checkbox" class="iot-data" id="'+iotList[j].iotId+'" iot-type="'+iotList[j].iotTypeCode+'" onchange="javascript:checkPower(this);" '+checkValue+'>';
									//DND,MUR
									}else if(iotList[j].iotTypeCode === "IT_008" || iotList[j].iotTypeCode === "IT_009" ){
										bodyHtml += '		<input type="checkbox" class="iot-data '+iotList[j].iotTypeCode+'" id="'+iotList[j].iotId+'" iot-type="'+iotList[j].iotTypeCode+'" onchange="javascript:matchDndMur(this); return false;" merge-type="iot" '+checkValue+'>';
									}else{
										bodyHtml += '		<input type="checkbox" class="iot-data" id="'+iotList[j].iotId+'" iot-type="'+iotList[j].iotTypeCode+'" '+checkValue+'>';
									}

									bodyHtml += '			<span class="slider round"></span>';
									bodyHtml += '		</label>';
									bodyHtml += '	</div>';
								//Range Type일때
								}else if(iotList[j].attrType=="R"){
									bodyHtml += '	<div class="range-div">';
									bodyHtml += '		<div class="status-div">';
									bodyHtml += '		<span class="range-Name">'+iotList[j].iotName+'</span>';

									//기기 타입별 기능
									var status = iotList[j].iotStatus;
									switch (iotList[j].iotTypeCode) {
									case "IT_003":

										if(status != 0){
											status = (status/10).toFixed(0);
										}

										bodyHtml += '		<input type="text" class="form-control range-input iot-data currTemp" id="'+iotList[j].iotId+'" iot-type="'+iotList[j].iotTypeCode+'" value="'+status+'" readonly="readonly">';
										break;
									case "IT_004":

										if(status != 0){
											status = (status/10).toFixed(0);
										}

										bodyHtml += '		<img class="upDownImg up" src="" max-value="'+iotList[j].maxValue+'" min-value="'+iotList[j].minValue+'" onclick="upDownRange(this);"></img>'
										bodyHtml += '		<input type="text" class="form-control range-input iot-data"  id="'+iotList[j].iotId+'" iot-type="'+iotList[j].iotTypeCode+'" value="'+status+'" readonly="readonly">';
										bodyHtml += '		<img class="upDownImg down" src="" max-value="'+iotList[j].maxValue+'" min-value="'+iotList[j].minValue+'" onclick="upDownRange(this);"></img>'
										break;
									default:
										bodyHtml += '		<img class="upDownImg up" src="" max-value="'+iotList[j].maxValue+'" min-value="'+iotList[j].minValue+'" onclick="upDownRange(this);"></img>'
										bodyHtml += '		<input type="text" class="form-control range-input iot-data" id="'+iotList[j].iotId+'" iot-type="'+iotList[j].iotTypeCode+'" value="'+iotList[j].iotStatus+'" readonly="readonly">';
										bodyHtml += '		<img class="upDownImg down" src="" max-value="'+iotList[j].maxValue+'" min-value="'+iotList[j].minValue+'" onclick="upDownRange(this);"></img>'
										break;
									}

									bodyHtml += '		</div>'
									bodyHtml += '	</div>'
								}else{}
								bodyHtml += '	</div>';
							}
						}
						bodyHtml += '		</div>';
					}
					bodyHtml += '		</div>';
					bodyHtml += '	</div>';
					bodyHtml += '</div>';
					$(body).append(bodyHtml);
				//등록된 기기가 없을때
				}else{
					var noHtml ='';
					noHtml += '<div class="nameDiv">';
					noHtml += '		<h3 class="noDevice">'+_MULTILANG.roomNoDevice+'</h3>';
					noHtml += '</div>';
					$(body).append(bodyHtml);
					$("#switchBox").append(noHtml);
				}
			}else{
				$(body).append(bodyHtml);
			}

			$(header).prepend(headerHtml);
			$("#roomInfoModal").modal();
			chkTurnOffAll();
			checkPowerTemper();
			//캐싱 데이터 업데이트
			manageChannelContainer.setBeforeIotData(makeIotData());
			manageChannelContainer.setBeforeFrontData(makeFrontCallData());
			headerHtml = null;
			bodyHtml = null;
		}
	});
}

/**
 * @author 김태경
 * @returns
 * @desc 객실 상태 팝업 업데이트 버튼 클릭시 호출 팝업이 떳을때 캐싱된 getDiffRoomStatusObject(), getDiffIotStatusArray() 함수를 이용하여 변경 내역을 TOPIC_MANAGE 토픽으로 전송한다.
 */
function roomInfoUpdate(){
	console.log( new Date().yyyymmddhhmmsssss() );
	//#########################FrontCall 변동사항 체크#############################
	var compareFrontCallResultObject = getDiffRoomStatusObject();
	var compareIotResultArray = getDiffIotStatusArray();

	if((compareFrontCallResultObject && Object.keys(compareFrontCallResultObject).length > 0) || (compareIotResultArray && compareIotResultArray.length > 0 )){
		var message 	= new Object();
		var header		= new Object();
		var body		= new Object();
		header.topic = TOPIC_MANAGE;
		header.lang = getCookie("lang");
		header.accessToken = getCookie("accessToken");
		message.header= header;
		body.companyId = $("#room-info-modal-body").find("input[name=companyId]").val();
		body.roomId = $("#room-info-modal-body").find("input[name=roomId]").val();

		if(compareFrontCallResultObject && Object.keys(compareFrontCallResultObject).length > 0){
			body["frontCall"] = compareFrontCallResultObject
		}

		if(compareIotResultArray && compareIotResultArray.length > 0){
			body["iot"] = compareIotResultArray;
		}

		message.header = header;
		message.body = body;



		manageChannelContainer.sendMessage(message,function(){
			//$('#roomInfoModal').modal('hide');
		});
	}
	//manageChannelContainer.setBeforeIotData(null);
	//manageChannelContainer.setBeforeFrontData(null);

}

/**
 * @author 김태경
 * @returns
 * @desc 가맹점아이디와 정렬타입을 잔달하여 룸리스트를 가져와서 manageChannelContainer.getManageChannelFrame().renderChannelInfo() 를 호출하여 룸리스트를 렌더링후 가맹점 소켓채널에 로그인 시킨다.
 */
function joinRoomManageChannel(){
	var companyId = $("select#companyIdForm").val();
	if(companyId == 0){
		defaultAlert(_MULTILANG.roomNoCompany,null,function(){
			$("select[name=companyIdForm]").focus();
		},null);
		return;
	}
	var param = {
		"companyId" : companyId
		,"sortType"	: manageChannelContainer.getManageChannelFrame().getSortType()
	}

	$.ajax({
		type	: "POST",
		url		: "/manage/rooms/company",
		data  : JSON.stringify(param),
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			if(data.result === XHR_REQUEST_SUCCESS){
				//접속 버튼 -> 퇴장 버튼으로 변경
				manageChannelContainer.setIotUseYn(data.iotUseYn);
				manageChannelContainer.getManageChannelFrame().setRoomList(data.roomList);
				manageChannelContainer.getManageChannelFrame().renderChannelInfo(function(){
					var message = {
						"header" : {
							"topic" : TOPIC_A_LOGIN
							,"lang" : getCookie("lang")
							,"accessToken" : getCookie("accessToken")
						},
						"body"	:  {
							"companyId" : $("select[name=companyIdForm]").val()
						}
					}

					manageChannelContainer.sendMessage(message,null);
				});
			}
		}
	});
}

/**
 * @author 김태경
 * @returns
 * @desc 가맹점 채널 로그아웃
 */
function outRoomManageChannel(){
	var message = {
		"header" : {
			"topic" : TOPIC_A_LOGOUT
			,"lang" : getCookie("lang")
			,"accessToken" : getCookie("accessToken")
		},
		"body"	:  {
			"companyId" : $("select[name=companyIdForm]").val()
		}
	}
	manageChannelContainer.sendMessage(message,null);
}

/**
 * @author 정지원
 * @returns
 * @desc
 */
function chkTurnOffAll() {
	var obj_list = $(".switch").find("input[type=checkbox]");
	var light_length = 0;
	$(obj_list).each(function() {
		if($(this).attr("iot-type")=="IT_001"){
			light_length++;
		}
	});

	var onCount = 0;
	$("#switchBox").find(".sensors").find("input[type=checkbox]").each(function() {
		if($(this).prop("checked") && $(this).attr("iot-type")=="IT_001"){
			onCount++;
		}
	});
	if(light_length == onCount){
		$("#iot_checkbox_all").prop("checked",true);
	}else{
		$("#iot_checkbox_all").prop("checked",false);
	}

}

/**
 * @author 김태경
 * @param obj
 * @returns
 * @desc onChange 이벤트에 matchDndMur 호출한 input 객체로부터 DND MUR 에 대한 상태를 동기화 하고 UI 변경 changeFrontCallUi 호출한다.
 */
function matchDndMur(obj) {
	//가맹점이 iot 사용상태일 경우
	if(manageChannelContainer.getIotUseYn() === "Y"){
		//프론트 콜 이벤트중 방해금지와 청소요청일때 화면 상태 병합
		if($(obj).attr("merge-type") === "front"){
			//프론트콜 방해금지
			if($(obj).attr("name") === "interruption-yn"){
				if($(obj).val() === "Y"){
					$("div#row1 input[name=cleaning-yn][value=N]").prop("checked",true);
					$("div#row2 .IT_008").prop("checked",true);
					$("div#row2 .IT_009").prop("checked",false);
				}else{
					$("div#row2 .IT_008").prop("checked",false);
				}
			//프론트콜 청소요청
			}else if($(obj).attr("name") === "cleaning-yn"){
				if($(obj).val() === "Y"){
					$("div#row1 input[name=interruption-yn][value=N]").prop("checked",true);
					$("div#row2 .IT_009").prop("checked",true);
					$("div#row2 .IT_008").prop("checked",false);
				}else{
					$("div#row2 .IT_009").prop("checked",false);
				}
			}
		//iot 이벤트중 방해금지와 청소요청일때 화면 상태 병합
		}else if($(obj).attr("merge-type") === "iot"){
			//iot 방해 금지
			if($(obj).attr("iot-type") === "IT_008"){
				if($(obj).prop("checked")){
					$("div#row1 input[name=interruption-yn][value=Y]").prop("checked",true);
					$("div#row1 input[name=cleaning-yn][value=N]").prop("checked",true);
					$("div#row2 .IT_009").prop("checked",false);
				}else{
					$("div#row1 input[name=interruption-yn][value=N]").prop("checked",true);
				}
			//iot 청소요청
			}else if($(obj).attr("iot-type") === "IT_009"){
				if($(obj).prop("checked")){
					$("div#row1 input[name=cleaning-yn][value=Y]").prop("checked",true);
					$("div#row1 input[name=interruption-yn][value=N]").prop("checked",true);
					$("div#row2 .IT_008").prop("checked",false);
				}else{
					$("div#row1 input[name=cleaning-yn][value=N]").prop("checked",true);
				}
			}
		}
	}else{
		//프론트콜 방해금지
		if($(obj).attr("name") === "interruption-yn"){
			if($(obj).val() === "Y"){
				$("div#row1 input[name=cleaning-yn][value=N]").prop("checked",true);
			}
		//프론트콜 청소요청
		}else if($(obj).attr("name") === "cleaning-yn"){
			if($(obj).val() === "Y"){
				$("div#row1 input[name=interruption-yn][value=N]").prop("checked",true);
			}
		}
	}
	changeFrontCallUi();
}

function changeFrontCallUi(){
	$("div#room-info-modal-body div#row1 input[type=radio]:checked").each(function (index, item){
		$(item).parents("div." + $(item).attr("name"))
		.addClass($(item).val() === "Y" ? $(item).attr("name") + "-on" : "off")
		.removeClass($(item).val() === "Y" ? "off" : $(item).attr("name") + "-on");
	});
}

//Range upDownFunction
function upDownRange(obj){
	var	max = $(obj).attr("max-value");
	var	min = $(obj).attr("min-value");
	var val_obj = $(obj).parent(".status-div").find(".range-input");
	var	value = val_obj.val();
	var range = 1;

	switch ($(val_obj).attr("iot-type")) {
	//온도기기일때 -> 전원이 켜져있어야 설정온도를 조절할 수 있다.
	case "IT_004":
		if($(obj).hasClass("up") && (max/10).toFixed(0) >= Number(value)+Number(range)){
			$(val_obj).val(Number(value)+Number(range));
		}
		if($(obj).hasClass("down") && (min/10).toFixed(0) <= Number(value)-Number(range)){
			$(val_obj).val(Number(value)-Number(range));
		}
		break;
	//Fan 일때
	case "IT_005":
		range = 5;
		if($(obj).hasClass("up") && max >= Number(value)+Number(range)){
			$(val_obj).val(Number(value)+Number(range));
		}
		if($(obj).hasClass("down") && min <= Number(value)-Number(range)){
			$(val_obj).val(Number(value)-Number(range));
		}
		break;
	default:
		if($(obj).hasClass("up") && max >= Number(value)+Number(range)){
			$(val_obj).val(Number(value)+Number(range));
		}
		if($(obj).hasClass("down") && min <= Number(value)-Number(range)){
			$(val_obj).val(Number(value)-Number(range));
		}
		break;
	}
}

/**
 * @author 정지원
 * @returns
 * @desc 현재 팝업의 프론트콜 상태를 객체로 리턴한다.
 */
function makeFrontCallData() {
	var roomUserGrade 			= $("#room-info-modal-header").find("select[name=roomUserGrade]").val();
	var roomUserRegion 			= $("#room-info-modal-header").find("select[name=roomUserRegion]").val();
	var roomUserName 			= $("#room-info-modal-header").find("input[name=roomUserName]").val();
	var roomNotiInterruption  	= $("#room-info-modal-body").find("input[name=interruption-yn]:checked").val();
	var roomNotiCleaning		= $("#room-info-modal-body").find("input[name=cleaning-yn]:checked").val();
	var roomNotiWater			= $("#room-info-modal-body").find("input[name=water-yn]:checked").val();
	var roomNotiTowel			= $("#room-info-modal-body").find("input[name=towel-yn]:checked").val();
	var roomNotiEtc				= $("#room-info-modal-body").find("input[name=etc-yn]:checked").val();
	var roomCheckIn				= "Y";

	var resultList = new Object();
	resultList.roomUserGrade 		    =roomUserGrade;
	resultList.roomUserRegion 			=roomUserRegion;
	resultList.roomCheckIn				=roomCheckIn;
	resultList.roomUserName 			=roomUserName;
	resultList.roomNotiInterruption   	=roomNotiInterruption;
	resultList.roomNotiCleaning			=roomNotiCleaning;
	resultList.roomNotiWater			=roomNotiWater;
	resultList.roomNotiTowel			=roomNotiTowel;
	resultList.roomNotiEtc				=roomNotiEtc;
	return resultList;
}

/**
 * @author 정지원
 * @returns
 * @desc 현재 팝업의 iot 상태를 배열로 리턴한다.
 */
function makeIotData() {
	var iotData = new Array();
	if($(".sensors").length>0){
		$(".sensors").find(".iot-data").each(function() {
			//타입별 status가 다르기 때문에 만들어준다.
			if($(this).attr("type")=="checkbox"){
				var iotObj = {
						iotId 		: Number($(this).attr("id"))
						,iotStatus 	: $(this).prop("checked") ? 0 : 1
						,iotType  : $(this).attr("iot-type")
				}
			}else if($(this).attr("type")=="text"){
				var iotStatus = Number($(this).val());
				if($(this).attr("iot-type") =="IT_003" ||$(this).attr("iot-type") =="IT_004" ){
					iotStatus = Number($(this).val())*10
				}
				var iotObj = {
						iotId 		: Number($(this).attr("id"))
						,iotStatus 	: iotStatus
						,iotType  : $(this).attr("iot-type")
				}
			}
			iotData.push(iotObj);
		});
	}
	return iotData;
}

/**
 * @author 김태경
 * @returns
 * @desc  beforeFrontData 변수에 캐싱된 값과 현재 객실 팝업의 상태를 비교하여 변경 내역을 객체로 리턴한다.
 */
function getDiffRoomStatusObject(){
	var before = manageChannelContainer.getBeforeFrontData();
	var after = makeFrontCallData();
	var obj = new Object();
	for(var prop in before){
		if(before[prop] != after[prop]){
			obj[prop] = after[prop];
		}
	}
	return obj;
}
/**
 * @author 김태경
 * @returns
 * @desc iot beforeIotData 변수에 캐싱된 값과 현재 객실 팝업의 상태를 비교하여 변경 내역을 배열로 리턴한다.
 */
function getDiffIotStatusArray(){
	var before = manageChannelContainer.getBeforeIotData();
	var after = makeIotData();

	var resultArray = new Array();
	before.sort(function (a, b) {
		if (a.iotId > b.iotId) {
			return 1;
		}
		if (a.iotId < b.iotId) {
			return -1;
		}
		// a must be equal to b
		return 0;
	});

	after.sort(function (a, b) {
		if (a.iotId > b.iotId) {
			return 1;
		}
		if (a.iotId < b.iotId) {
			return -1;
		}
		// a must be equal to b
		return 0;
	});

	for(var i = 0; i < before.length; i++){
		if(before[i].iotStatus != after[i].iotStatus){
			resultArray.push(after[i])
		}
	}
	return resultArray;
}
/**
 * @author 김태경
 * @param message
 * @returns
 * @desc 메세지에 따른 noti 노출과 알람을 재생한다.
 */
function playNoti(message){
	if(message.body.frontCall){
		if(message.body.publisher.authType === "ROOT_MANAGER" || message.body.publisher.authType === "COMPANY_MANAGER"){
			defaultNotice(_MULTILANG.roomNotiFrontcallManage, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
			manageChannelContainer.playAlarm();
		}else{
			defaultNotice(_MULTILANG.roomNotiFrontcall, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
			manageChannelContainer.playAlarm();
		}
	}else if(message.body.iot){
		var play = false;
		target : for(var i in message.body.iot){
			if(message.body.iot[i].iotType === "IT_008" || message.body.iot[i].iotType === "IT_009"){
				play = true;
				break target;
			}
		}

		if(play){
			defaultNotice(_MULTILANG.roomNotiFrontcall, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
			manageChannelContainer.playAlarm();
		}
	}
}
/**
 * @author 김태경
 * @param myStr
 * @returns
 * @desc 카멜케이스 문자열을 대쉬케이스 로 변경 한다.  ex) userId  -->  user-id
 */
function camelCaseToDash( myStr ) {
    return myStr.replace( /([a-z])([A-Z])/g, '$1-$2' ).toLowerCase();
}

/**
 * @author 김태경
 * @param message
 * @returns
 * @desc 소켓 메세지를 받아 객실리스트의 UI 상태를 변경한다.
 */
function updateRoom(message){
	var frontCallObj = message.body.frontCall;
	var iotArray = message.body.iot;
	var target = $(".manager-container-row").find("#" + message.body.roomId);
	var roomCard = $(target).find(".room-card");
	//프론트 콜이 존재 하는경우
	if(frontCallObj && Object.keys(frontCallObj).length > 0){
		$.each(frontCallObj, function( key, value ) {

			var attrKey = camelCaseToDash(key);
			//DND
			if(value === "Y" & attrKey === "room-noti-interruption"){
				$(roomCard).attr("room-noti-cleaning", "N");
			}
			//MUR
			if(value === "Y" & attrKey === "room-noti-cleaning"){
				$(roomCard).attr("room-noti-interruption", "N");
			}

			$(roomCard).attr(attrKey,value);
			//룸정보 셋팅
			if(key === "roomUserGrade"){
				$(target).find(".room-card").removeClass('border-vip border-default');
				if(value === 'VIP'){
					$(target).find("div.room-card-header span.room-vip").show();
					$(target).find(".room-card").addClass('border-vip');
				}else{
					$(target).find("div.room-card-header span.room-vip").hide();
					$(target).find(".room-card").addClass('border-default');
				}
			}else if(key === "roomUserName"){
				$(target).find("div.room-card-body span").text(value);
			}else if(key === "roomUserRegion"){
				$(target).find("div.room-card-header span.room-lang img").attr("src", "/resources/images/flag/icon_flag_"+value+".png");
			}
		});
	}

	//iot 가 존재 하는 경우
	if(iotArray && iotArray.length > 0){
		for(var i in iotArray){
			//방해 금지
			if(iotArray[i].iotType === "IT_008") $(roomCard).attr("room-noti-interruption", iotArray[i].iotStatus === 0 ? "Y" : "N");
			//청소 요청
			if(iotArray[i].iotType === "IT_009") $(roomCard).attr("room-noti-cleaning", iotArray[i].iotStatus === 0 ? "Y" : "N");
		}
	}

	var statusArray = new Array();
	statusArray.push($(roomCard).attr("room-noti-interruption"));
	statusArray.push($(roomCard).attr("room-noti-cleaning"));
	statusArray.push($(roomCard).attr("room-noti-water"));
	statusArray.push($(roomCard).attr("room-noti-towel"));
	statusArray.push($(roomCard).attr("room-noti-etc"));

	var count = 0;
	for(var i in statusArray){
		if(statusArray[i] === 'Y'){
			count = count + 1;
		}
	}

	var cardType = "card-default";

 	if(count < 2){
		if($(roomCard).attr("room-noti-interruption") === 'Y'){
			cardType = "card-interruption";
		}else if($(roomCard).attr("room-noti-cleaning") === 'Y'){
			cardType = "card-cleaning";
		}else if($(roomCard).attr("room-noti-water") === 'Y'){
			cardType = "card-water";
		}else if($(roomCard).attr("room-noti-towel") === 'Y'){
			cardType = "card-towel";
		}else if($(roomCard).attr("room-noti-etc") === 'Y'){
			cardType = "card-etc";
		}
	}else{
		cardType = "card-red";
	}

	$(target).find(".room-card").removeClass("card-red card-interruption card-cleaning card-water card-towel card-etc");
	$(target).find(".room-card").addClass(cardType);


}
/**
 * @author 김태경
 * @param message
 * @returns
 * @desc 소켓 메세지를 받아 객실 팝업이 해당 메세지의 객실 팝업이 떠있는경우 팝업내 상태를 변경한다.
 */
function updateRoomEditPop(message){
	var roomId = message.body.roomId;
	//떠잇는 모달이 받은 메세지의 객실과 같은 경우
	if($("div#room-info-modal-body input[name=roomId]") && $("div#room-info-modal-body input[name=roomId]").val() == roomId){
		var header = $("div#room-info-modal-header");
		var body = $("div#room-info-modal-body");
		var frontCallObj = message.body.frontCall;
		var iotArray = message.body.iot;

		if(frontCallObj && Object.keys(frontCallObj).length > 0){
			$.each(frontCallObj, function( key, value ) {
				if(key === "roomUserGrade"){
					$(header).find("select[name=roomUserGrade]").val(value);
				}else if(key === "roomUserRegion"){
					$(header).find("select[name=roomUserRegion]").val(value);
				}else if(key === "roomUserName"){
					$(header).find("input[name=roomUserName]").val(value);
				}else if(key === "roomNotiInterruption"){

					$(body).find("div#row1 input[name=interruption-yn][value="+ (value === "Y" ? "Y" : "N") +"]").prop("checked",true);

					if(value === "Y" && $(body).find("div#row1 input[name=cleaning-yn][value=Y]").prop("checked")){

						$(body).find("div#row1 input[name=cleaning-yn][value=N]").prop("checked",true);
					}

					if(manageChannelContainer.getIotUseYn() === "Y"){
						//방해 금지 동기화
						$(body).find("div#row2 input.IT_008").prop("checked",value === "Y" ? true : false);
						//청소요청 대기중 -> 처리완료로 변경
						if(value === "Y" && $(body).find("div#row2 input.IT_009").prop("checked")){
							$(body).find("div#row2 input.IT_009").prop("checked",false);
						}
					}

				}else if(key === "roomNotiCleaning"){

					$(body).find("div#row1 input[name=cleaning-yn][value="+ (value === "Y" ? "Y" : "N") +"]").prop("checked",true);

					if(value === "Y" && $(body).find("div#row1 input[name=interruption-yn][value=Y]").prop("checked")){
						$(body).find("div#row1 input[name=interruption-yn][value=N]").prop("checked",true);
					}

					if(manageChannelContainer.getIotUseYn() === "Y"){
						//청소요청 동기화
						$(body).find("div#row2 input.IT_009").prop("checked",value === "Y" ? true : false);
						//방해금지 대기중 -> 처리완료로 변경
						if(value === "Y" &&  $(body).find("div#row2 input.IT_008").prop("checked")){
							$(body).find("div#row2 input.IT_008").prop("checked",false);
						}
					}

				}else if(key === "roomNotiWater"){
					$(body).find("div#row1 input[name=water-yn][value="+value+"]").prop("checked",true);
				}else if(key === "roomNotiTowel"){
					$(body).find("div#row1 input[name=towel-yn][value="+value+"]").prop("checked",true);
				}else if(key === "roomNotiEtc"){
					$(body).find("div#row1 input[name=etc-yn][value="+value+"]").prop("checked",true);
				}
			});

			//beforeFrontData 프론트콜 데이터 부분 동기화
			$.each(frontCallObj, function( key, value ) {
				manageChannelContainer.getBeforeFrontData()[key] = value;
				if(key === "roomNotiInterruption"){
					for(var i in manageChannelContainer.getBeforeIotData()){
						if(manageChannelContainer.getBeforeIotData()[i].iotType === "IT_008"){
							manageChannelContainer.getBeforeIotData()[i].iotType = value === "Y" ? 0 : 1;
						}
					}
				}

				if(key === "roomNotiCleaning"){
					for(var i in manageChannelContainer.getBeforeIotData()){
						if(manageChannelContainer.getBeforeIotData()[i].iotType === "IT_009"){
							manageChannelContainer.getBeforeIotData()[i].iotType = value === "Y" ? 0 : 1;
						}
					}
				}

			});

		}

		if(iotArray && iotArray.length > 0){
			for(var i in iotArray){
				var iotType = iotArray[i].iotType;
				var iotId = iotArray[i].iotId;
				var iotStatus = iotArray[i].iotStatus;
				//설정 온도 현재온도
				if(iotType=="IT_003" || iotType=="IT_004"){
					if(iotStatus != 0){
						iotStatus = iotStatus / 10;
					}
					$(body).find("#"+iotId).val(iotStatus);
				//팬
				}else if(iotType === "IT_005"){
					$(body).find("#"+iotId).val(iotStatus);
				//방해금지
				}else if(iotType=="IT_008"){
					$(body).find("#"+iotId).prop("checked",iotStatus == 0 ? true : false);
					var yn = iotStatus == 0 ? "Y" : "N";
					$(body).find("div#row1 input[name=interruption-yn][value="+yn+"]").prop("checked",true);
				//청소요청
				}else if(iotType=="IT_009"){
					$(body).find("#"+iotId).prop("checked",iotStatus == 0 ? true : false);
					var yn = iotStatus == 0 ? "Y" : "N";
					$(body).find("div#row1 input[name=cleaning-yn][value="+yn+"]").prop("checked",true);
				//그외 모든 iot
				}else{
					$(body).find("#"+iotId).prop("checked",iotStatus == 0 ? true : false);
				}
			}

			//beforeIotData 부분 동기화
			for(var i in iotArray ){
				for(var j in manageChannelContainer.getBeforeIotData()){
					if(iotArray[i].iotId === manageChannelContainer.getBeforeIotData()[j].iotId){
						manageChannelContainer.getBeforeIotData()[j].iotStatus = iotArray[i].iotStatus;
					}
				}

				if(iotArray[i].iotType === "IT_008"){
					manageChannelContainer.getBeforeFrontData()["roomNotiInterruption"] = iotArray[i].iotStatus == 0 ? "Y" : "N";
				}

				if(iotArray[i].iotType === "IT_009"){
					manageChannelContainer.getBeforeFrontData()["roomNotiCleaning"] = iotArray[i].iotStatus == 0 ? "Y" : "N";
				}
			}

		}
		changeFrontCallUi();
		chkTurnOffAll();
		checkPowerTemper();
	}
}

/**
 * @author 정지원
 * @param obj
 * @returns
 * @desc 전원 ON/OFF 여부판단
 */
function checkPower(obj) {
	if(!$(obj).prop("checked")){
		$(obj).parents(".group-div").find(".sensors").each(function() {
			$(this).find(".upDownImg").removeAttr("onclick");
			$(this).find(".up").attr("src",RESOURCE_PATH+'/images/icon/move_up_off.png');
			$(this).find(".down").attr("src",RESOURCE_PATH+'/images/icon/move_down_off.png');
		});
	}else{
		$(obj).parents(".group-div").find(".sensors").each(function() {
			$(this).find(".upDownImg").attr("onclick","upDownRange(this)");
			$(this).find(".up").attr("src",RESOURCE_PATH+'/images/icon/move_up_on.png');
			$(this).find(".down").attr("src",RESOURCE_PATH+'/images/icon/move_down_on.png');
		});
	}
}

function checkPowerTemper(){
	$("#switchBox").find(".sensors").find("input[type=checkbox]").each(function() {
		if($(this).attr("iot-type")=="IT_002"){
			checkPower(this);
		}
	});
}

