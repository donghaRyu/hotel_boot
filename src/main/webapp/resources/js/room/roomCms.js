/**
 *
 */
$(document).ready(function(){
	//init();
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
});
function roomListModify(){
	var themeId = $("select[name=themeId]").val();

	if(themeId == 0){
		defaultAlert(_MULTILANG.roomNoTheme,null,null,null);
		return;
	}

	var roomIdArray = [];

	$("input[name=room_checkbox]").each(function(){
		if($(this).is(":checked")){
			var paramObj = {
				"roomId" : $(this).attr("room-id")
				,"companyId" : $(this).attr("company-id")
				,"roomMacAddress" : $(this).attr("room-mac-address")
				,"themeId" : themeId
			}
			roomIdArray.push(paramObj);
		}
	});

	if(roomIdArray.length == 0){
		defaultAlert(_MULTILANG.roomNoSelected,null,null,null);
		return;
	}

	$.ajax({
		type	: "PUT",
	  	url		: "/rooms",
	  	data  : JSON.stringify(roomIdArray),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		defaultAlert(data.msg,null,function(){
	  			location.reload();
			},null);

	  	}
	});
}

function removeRoom(roomId){

	defaultConfirm(
	"객실 정보 삭제시 관련된 모든 데이터 (디스플레이, 디바이스)가 삭제 됩니다. 정말 삭제 하시겟습니까?"
	//확인
	,function(){
		var param = {
			"roomId" : roomId
		}
		$.ajax({
			type	: "DELETE",
		  	url		: "/room",
		  	data  : JSON.stringify(param),
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(data, status, xhr){
		  		defaultAlert(data.msg,null,function(){
		  			location.reload();
				},null);

		  	}
		});
	}
	//취소
	,function(){
		return;
	},null);
}

function getCompanyPositionInfo(companyIdFormName, isGroupSearchFormName){
	//요기서 그룹 검색 체크후 렌더링 처리 분기 (그룹 체크시 공간정보 불러오지 않음)
	if($("input[name=" + isGroupSearchFormName + "]").prop("checked")){
		//공간정보 input form 삭제 및  전송 폼 값 초기화
		$("#companyPositionInfoWrap .companyPositionForm").remove();
		$("input[name=roomBuildingTypeId").val(0);
		$("input[name=roomFloorTypeId").val(0);
		$("input[name=roomTypeId").val(0);
	}else{
		//컨트롤러 오류 때문에 빈값 보내기 처리
		var param = {
			"companyId" : 0
		}
		$.ajax({
			type	: "POST",
			url		: "/room/position",
			data  : JSON.stringify(param),
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				if(data.result === XHR_REQUEST_SUCCESS){
					setCompanyPositionInfo(data);
				}else{
					defaultAlert(data.msg,null,function(){
						location.reload();
					},null);
				}
			}
		});
	}
}

function setCompanyPositionInfo(data){
	$("#companyPositionInfoWrap .companyPositionForm").remove();
	var html = '';
	html += '<div class="col-sm-2 search-form-cell companyPositionForm">';
	html += '	<select class="form-control full-width companyPositionForm" name="roomBuildingTypeForm" id="roomBuildingTypeForm">';
	html += '		<option value="0">'+_MULTILANG.roomBCode+'</option>';
	for(var i in data.roomBuildingTypeList){
		html += '<option value="'+data.roomBuildingTypeList[i].roomBuildingTypeId+'">'+data.roomBuildingTypeList[i].roomBuildingTypeName+'</option>';
	}

	html += '	</select>';
	html += '</div>';
	html += '<div class="col-sm-2 search-form-cell companyPositionForm">';
	html += '	<select class="form-control full-width" name="roomFloorTypeForm" id="roomFloorTypeForm">';
	html += '		<option value="0">'+_MULTILANG.roomFCode+'</option>';
	for(var i in data.roomFloorTypeList){
		html += '<option value="'+data.roomFloorTypeList[i].roomFloorTypeId+'">'+data.roomFloorTypeList[i].roomFloorTypeName+'</option>';
	}
	html += '	</select>';
	html += '</div>';
	html += '<div class="col-sm-2 search-form-cell companyPositionForm">';
	html += '	<select class="form-control full-width" name="roomTypeForm" id="roomTypeForm">';
	html += '		<option value="0">'+_MULTILANG.roomRCode+'</option>';
	for(var i in data.roomTypeList){
		html += '<option value="'+data.roomTypeList[i].roomTypeId+'">'+data.roomTypeList[i].roomTypeName+'</option>';
	}
	html += '	</select>';
	html += '</div>';
	$("#companyPositionInfoWrap").append(html);
}

function setRoomSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	$("input[name=isGroupSearch]").val($("input[name=isGroupSearchForm]").prop("checked") ? "Y" : "N");
	$("input[name=roomBuildingTypeId]").val($("#roomBuildingTypeForm").val());
	$("input[name=roomFloorTypeId]").val($("#roomFloorTypeForm").val());
	$("input[name=roomTypeId]").val($("#roomTypeForm").val());

	searchFormSubmit("frm");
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

function getCookie(name) {
	  var value = document.cookie.match('(^|;) ?' + name + '=([^;]*)(;|$)');
	  return value? value[2] : null;
	}


function removeRoomList(){

	defaultConfirm(
	"객실 정보 삭제시 관련된 모든 데이터 (디스플레이, 디바이스)가 삭제 됩니다. 정말 삭제 하시겟습니까?"
	//확인
	,function(){
		var paramArray = [];
		$("input[name=room_checkbox]").each(function(){
			if($(this).is(":checked")){
				var room = {
					"roomId"			: $(this).attr("room-id")
				}
				paramArray.push(room);
			}
		});
		if(paramArray.length == 0){
			defaultAlert(_MULTILANG.roomNoSelected,null,null,null);
			return;
		}

		$.ajax({
			type	: "DELETE",
		  	url		: "/rooms",
		  	data  : JSON.stringify(paramArray),
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(data, status, xhr){
		  		defaultAlert(data.msg,null,function(){
		  			location.reload();
				},null);

		  	}
		});
	}
	//취소
	,function(){
		return;
	},null);
}

function getSampleFile(){
	var param = {
		"companyId" : 0
	}
	$.ajax({
		type	: "POST",
		url		: "/excel/checkRoomDefendancy",
		data  : JSON.stringify(param),
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			if(data.result === XHR_REQUEST_SUCCESS){
				excelSampleDownLoad('/excel/roomSampleDownload');
			}else{
				defaultAlert(data.msg,null,null,null);
			}
		}
	});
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