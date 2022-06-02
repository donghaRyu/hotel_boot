/**
 *
 */
function getRoomList(obj){
	$("#roomListWrap").remove();
	$("#themeListWrap").remove();

	if($(obj).val() != 0){
		$.ajax({
			type	: "GET",
			url		: "/display/roomAndThemeInfo/" + $(obj).val(),
			data  : null,
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				if(data.result === XHR_REQUEST_SUCCESS){
					setRoomAndThemeList(data);
				}else{
					defaultAlert(data.msg,null,null,null);
				}
			}
		});
	}

}

function setRoomAndThemeList(data){
	var html = '';
	html += '<div class="col-md-2 mb-2" id="roomListWrap" >';
	html += '	<label for="roomId">'+_MULTILANG.displayModifyRoomName+'</label>';
	html += '	<select class="form-control" name="roomId" id="roomId">';
	html += '		<option value="0">'+_MULTILANG.displayModifySelectRoom+'</option>';
	for(var i in data.roomList){
		html += '		<option value="'+data.roomList[i].roomId+'">'+data.roomList[i].roomName+'</option>';
	}
	html += '	</select>';
	html += '</div>';
	html += '<div class="col-md-2 mb-2" id="themeListWrap">';
	html += '	<label for="themeId">'+_MULTILANG.displayModifyTheme+'</label>';
	html += '	<select class="form-control" name="themeId" id="themeId">';
	html += '		<option value="0">'+_MULTILANG.displayModifySelectTheme+'</option>';

	for(var i in data.themeList){
		html += '		<option value="'+data.themeList[i].themeId+'">'+data.themeList[i].themeName+'</option>';
	}
	html += '	</select>';
	html += '</div>';

	$("div#companyIdWrap").after(html);
}

function updateDisplay(){
	var ajaxType = "PUT";
	if(isNull($("input[name=displayId]").val())){
		ajaxType = "POST";
	}

	if($("select[name=companyId]").val() == 0){
		defaultAlert(_MULTILANG.displayModifyNoCompanyMsg,null,function(){
			$("select[name=companyId]").focus();
		},null);
		return;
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
		,"companyId"			: $("select[name=companyId").val()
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

