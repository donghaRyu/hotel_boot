function getRoomList(obj){
	$("#roomListWrap").remove();

	if($(obj).val() != 0){
		$.ajax({
			type	: "GET",
			url		: "/iot/roomAndThemeInfo/" + $(obj).val(),
			data  : null,
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				if(data.result === XHR_REQUEST_SUCCESS){
					setRoomList(data);
				}else{
					defaultAlert(data.msg,null,null,null);
				}
			},
			error	: function(xhr, status, error){
				//console.log(status);
				//console.log(error);
			},
			complete : function(xhr, status){
				//console.log(xhr);
				//console.log(status);
			}
		});
	}

}

function setRoomList(data){
	var html = '';
	html += '<div class="col-md-2 mb-2" id="roomListWrap" >';
	html += '	<label for="roomId">'+_MULTILANG.iotRoomName+'</label>';
	html += '	<select class="form-control" name="roomId" id="roomId">';
	html += '		<option value="0">'+_MULTILANG.iotRoomChoice+'</option>';
	for(var i in data.roomList){
		html += '		<option value="'+data.roomList[i].roomId+'">'+data.roomList[i].roomName+'</option>';
	}
	html += '	</select>';
	html += '</div>';
	$("div#companyIdWrap").append(html);
}




function updateReceiver(){
	if($("select[name=companyId]").val() == 0){
		defaultAlert(_MULTILANG.iotCompanyChoiceMsg, null, function(){
			$("select[name=companyId]").focus();
		}, null);
		return;
	}

	if($("select[name=roomId]").val() ==0){
		defaultAlert(_MULTILANG.iotRoomChoiceMsg, null, function(){
			$("select[name=roomId]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=receiverMacAddress]").val())){
		defaultAlert(_MULTILANG.iotInsertMac, null, function(){
			$("input[name=receiverMacAddress]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=receiverAlias]").val())){
		defaultAlert(_MULTILANG.iotInsertAlias, null, function(){
			$("input[name=receiverAlias]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=receiverPosition]").val())){
		defaultAlert(_MULTILANG.iotInsertPosition, null, function(){
			$("input[name=receiverAlias]").focus();
		}, null);
		return;
	}

	var ajaxType = "PUT";
	if(isNull($("input[name=iotReceiverId]").val())){
		ajaxType = "POST";
	}

	if(ajaxType =="PUT"){
		if($("#roomIdCache").val() != $("select[name=roomId]").val() && $("#beforeMacAddress").val() == $("input[name=receiverMacAddress]").val()){
			var result = defaultConfirm(_MULTILANG.iotReceiverAllReceiverMove,
					function(){updateAjax(ajaxType)},function(){},null);
		}else{
			updateAjax(ajaxType);
		}
	}else{
		updateAjax(ajaxType);
	}
}

function updateAjax(ajaxType) {

	var param = {
			"companyId"						: $("select[name=companyId").val()
			,"iotReceiverId"				: $("input[name=iotReceiverId]").val()
			,"roomId"						: $("select[name=roomId]").val()
			,"receiverMacAddress" 			: $("input[name=receiverMacAddress]").val()
			,"receiverAlias" 				: $("input[name=receiverAlias]").val()
			,"receiverPosition" 			: $("input[name=receiverPosition]").val()
			,"useYn" 						: $("select[name=useYn]").val()
		}

	$.ajax({
		type	: ajaxType,
		url		: "/iot/receiver",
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
		},
		error	: function(xhr, status, error){
			//console.log(status);
			//console.log(error);
		},
		complete : function(xhr, status){
			//console.log(xhr);
			//console.log(status);
		}
	});
}