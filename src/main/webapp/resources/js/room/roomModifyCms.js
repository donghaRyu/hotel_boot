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
		"roomId"					: $("input[name=roomId]").val()
		,"roomBuildingTypeId" 		: $("select[name=roomBuildingTypeId]").val()
		,"roomFloorTypeId" 			: $("select[name=roomFloorTypeId]").val()
		,"roomTypeId"				: $("select[name=roomTypeId]").val()
		,"roomName" 				: $("input[name=roomName]").val()
		,"useYn" 					: $("select[name=useYn]").val()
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
