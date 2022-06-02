/**
 *
 */
function updateDisplay(){
	var ajaxType = "PUT";
	if(isNull($("input[name=displayId]").val())){
		ajaxType = "POST";
	}

	if($("select[name=roomId]").val() == 0){
		defaultAlert(_MULTILANG.displayModifyNoRoomMsg,null,function(){
			$("select[name=roomId]").focus();
		},null);
		return;
	}

	if($("select[name=displayTypeId]").val() == 0){
		defaultAlert(_MULTILANG.displayModifyNoTypeMsg,null,function(){
			$("select[name=displayTypeId]").focus();
		},null);
		return;
	}

	if(isNull($("input[name=model]").val())){
		defaultAlert(_MULTILANG.displayModifyNoModelNameMsg,null,function(){
			$("input[name=model]").focus();
		},null);
		return;
	}

	if(isNull($("input[name=osVer]").val())){
		defaultAlert(_MULTILANG.displayModifyNoOsMsg,null,function(){
			$("input[name=osVer]").focus();
		},null);
		return;
	}

	if(isNull($("input[name=appKey]").val())){
		defaultAlert(_MULTILANG.displayModifyNoAppKeyMsg,null,function(){
			$("input[name=appKey]").focus();
		},null);
		return;
	}

	var param = {
		"displayId" 			: $("input[name=displayId]").val()
		,"roomId"				: $("select[name=roomId]").val()
		,"themeId"				: $("select[name=themeId]").val()
		,"displayTypeId" 		: $("select[name=displayTypeId]").val()
		,"model" 				: $("input[name=model]").val()
		,"osVer"				: $("input[name=osVer]").val()
		,"appKey" 				: $("input[name=appKey]").val()
		,"useYn"				: $("select[name=useYn]").val()
	}

	$.ajax({
		type	: ajaxType,
		url		: "/display",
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

