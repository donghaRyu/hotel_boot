/**
 * @author 김태경
 * @returns
 * @desc 기기 정보 수정 POST : 신규 등록 , PUT : 변경
 */
function updateRoom(){
	if(isNull($("input[name=roomName]").val())){
		defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
			$("input[name=roomName]").focus();
		}, null);
		return;
	}

	if($("select[name=companyId]").val() == 0){
		defaultAlert(_MULTILANG.roomModifyNocompany, null, function(){
			$("select[name=companyId]").focus();
		}, null);
		return;
	}

	if(isNull($("select[name=roomBuildingTypeId]").val())){
		defaultAlert(_MULTILANG.roomModifyNoposition, null, function(){
			location.href="/positions";
		}, null);
		return;
	}

	if(isNull($("select[name=roomFloorTypeId]").val())){
		defaultAlert(_MULTILANG.roomModifyNoposition, null, function(){
			location.href="/positions";
		}, null);
		return;
	}

	if(isNull($("select[name=roomTypeId]").val())){
		defaultAlert(_MULTILANG.roomModifyNoposition, null, function(){
			location.href="/positions";
		}, null);
		return;
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,$("input[name=roomName]").val())){
		defaultAlert(_MULTILANG.roomModifySpaceRoom, null, function(){
			$("input[name=roomName]").focus();
		}, null);
		return;
	}

	var ajaxType = "PUT";
	if(isNull($("input[name=roomId]").val())){
		ajaxType = "POST";
	}

	var param = {
		"companyId"						: $("select[name=companyId").val()
		,"roomId"						: $("input[name=roomId]").val()
		,"roomBuildingTypeId" 		: $("select[name=roomBuildingTypeId]").val()
		,"roomFloorTypeId" 			: $("select[name=roomFloorTypeId]").val()
		,"roomTypeId"				: $("select[name=roomTypeId]").val()
		,"roomName" 					: $("input[name=roomName]").val()
		,"useYn" 						: $("select[name=useYn]").val()
	}

	$.ajax({
		type	: ajaxType,
		url		: "/room",
		data  : JSON.stringify(param),
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){

			if(data.result === XHR_REQUEST_SUCCESS){
				defaultAlert(data.msg,null,function(){
					moveToReutrnUrl();
				},null);
			}else{
				defaultAlert(data.msg,null,null,null);
			}
		}
	});

}

function getRoomPositionInfo(companyId){
	$("#roomPositionInfoWrap .roomPosition").remove();

	if($(companyId).val() != 0){
		var param = {
			"companyId" : $(companyId).val()
		}

		$.ajax({
			type	: "POST",
			url		: "/room/position",
			data  : JSON.stringify(param),
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				if(data.result === XHR_REQUEST_SUCCESS){
					setRoomPositionInfo(data);
				}else{
					defaultAlert(data.msg,null,null,null);
				}
			}
		});
	}
}

function setRoomPositionInfo(data){
	var html = '';

	html += '<div class="col-md-2 mb-2 roomPosition">';
	html += '	<label for="roomBuildingTypeId">'+_MULTILANG.roomModifyBcode+'</label>';
	html += '	<select class="form-control" name="roomBuildingTypeId" id="roomBuildingTypeId">';
	for(var i in data.roomBuildingTypeList){
		html +='	<option value="'+data.roomBuildingTypeList[i].roomBuildingTypeId+'">'+data.roomBuildingTypeList[i].roomBuildingTypeName+'</option>'
	}
	html += '	</select>';
	html += '</div>';
	html += '<div class="col-md-2 mb-2 roomPosition">';
	html += '	<label for="roomFloorTypeId">'+_MULTILANG.roomModifyFcode+'</label>';
	html += '	<select class="form-control" name="roomFloorTypeId" id="roomFloorTypeId">';
	for(var i in data.roomFloorTypeList){
		html +='	<option value="'+data.roomFloorTypeList[i].roomFloorTypeId+'">'+data.roomFloorTypeList[i].roomFloorTypeName+'</option>'
	}

	html += '	</select>';
	html += '</div>';
	html += '<div class="col-md-2 mb-2 roomPosition">';
	html += '	<label for="roomTypeId">'+_MULTILANG.roomModifyRcode+'</label>';
	html += '	<select class="form-control" name="roomTypeId" id="roomTypeId">';
	for(var i in data.roomTypeList){
		html +='	<option value="'+data.roomTypeList[i].roomTypeId+'">'+data.roomTypeList[i].roomTypeName+'</option>'
	}
	html += '	</select>';
	html += '</div>';

	$("#roomPositionInfoWrap").append(html);
}