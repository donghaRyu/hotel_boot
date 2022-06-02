function getRoomList(obj){
	$("#roomListWrap").remove();
	$("div#groupListWrap").remove();
	$("div#groupWrap").remove();
	$("div#controllerListWrap").remove();
	$("div#receiverListWrap").remove();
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
	html += '	<select class="form-control" name="roomId" id="roomId" onchange="javascript:getIotInfoList('+data.companyId+',this);">';
	html += '		<option value="0">'+_MULTILANG.iotRoomChoice+'</option>';
	for(var i in data.roomList){
		html += '		<option value="'+data.roomList[i].roomId+'">'+data.roomList[i].roomName+'</option>';
	}
	html += '	</select>';
	html += '</div>';
	$("div#companyIdWrap").append(html);
}

function getIotInfoList(companyId,obj) {
	var roomId = $(obj).val();
	$("div#groupListWrap").remove();
	$("div#groupWrap").remove();
	$("div#controllerListWrap").remove();
	$("div#receiverListWrap").remove();

	//선택값이 없을경우 리턴
	if($(obj).val()==0){
		return;
	}

	$.ajax({
		type	: "GET",
		url		: "/iot/"+companyId+"/"+roomId,
		data  : null,
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			if(data.result === XHR_REQUEST_SUCCESS){
				setIotInfoList(data);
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

function setIotInfoList(data){
	var html = '';
	html += '<div class="col-md-2 mb-2" id="groupListWrap" >';
	html += '	<label for="iotGroupId">'+_MULTILANG.iotGroupName+'</label>';
	html += '	<select class="form-control" name="iotGroupId" id="iotGroupId" onchange="javascript:selectGroup(this);">';
	html += '		<option value="0">'+_MULTILANG.iotGroupSelect+'</option>';

	if(data.groupList.length!=0){
		for(var i in data.groupList){
			html += '		<option value="'+data.groupList[i].iotGroupId+'">'+data.groupList[i].iotGroupName+'</option>';
		}
	}
	html += '	</select>';
	html += '</div>';

	html += '<div class="col-md-2 mb-2" id="controllerListWrap" >';
	html += '	<label for="iotControllerId">'+_MULTILANG.iotControllerName+'</label>';
	html += '	<select class="form-control" name="iotControllerId" id="iotControllerId">';
	html += '		<option value="0">'+_MULTILANG.iotControllerSelect+'</option>';

	if(data.controllerList.length!=0){
		for(var i in data.controllerList){
			html += '		<option value="'+data.controllerList[i].iotControllerId+'">'+data.controllerList[i].controllerAlias+'</option>';
		}
	}
	html += '	</select>';
	html += '</div>';

	html += '<div class="col-md-2 mb-2" id="receiverListWrap" >';
	html += '	<label for="iotReceiverId">'+_MULTILANG.iotReceiverName+'</label>';
	html += '	<select class="form-control" name="iotReceiverId" id="iotReceiverId">';
	html += '		<option value="0">'+_MULTILANG.iotReceiverSelect+'</option>';

	if(data.receiverList.length!=0){
		for(var i in data.receiverList){
			html += '		<option value="'+data.receiverList[i].iotReceiverId+'">'+data.receiverList[i].receiverAlias+'</option>';
		}
	}
	html += '	</select>';
	html += '</div>';
	$("div#iotInfoWrap").append(html);
}

function selectType(obj) {
	var typeId = $(obj).val();
	$("input[name=defaultValue]").val("");

	$.ajax({
		type	: "GET",
		url		: "/iot/type/"+typeId,
		data  : null,
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){

			if(data.result === XHR_REQUEST_SUCCESS){
				$("input[name=iotStatus]").val(data.attrInfo.defaultValue);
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

function selectGroup(obj) {
	var groupId = $(obj).val();
	$("#groupWrap").remove();
	$.ajax({
		type	: "GET",
		url		: "/iot/groupId/"+groupId,
		data  : null,
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){

			if(data.result === XHR_REQUEST_SUCCESS){
				if(data.iotGroup!=null){
					var html='';
					html +='<div class="col-md-2 mb-2" id="groupWrap" >';
					html +='	<label for="iotGroupCount">'+_MULTILANG.iotGroupAllowCount+'</label>';
					html +='	<input maxlength="20" name="iotGroupCount" id="iotGroupCount" type="text" class="form-control" value="'+data.iotGroup.iotGroupCount+'" placeholder="'+_MULTILANG.iotAllowCount+'" readonly>';
					html +='</div>';
					$("#iotGroupWrap").append(html);
				}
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

function updateIot(){
	if($("select[name=companyId]").val() == 0){
		defaultAlert(_MULTILANG.iotCompanyChoiceMsg, null, function(){
			$("select[name=companyId]").focus();
		}, null);
		return;
	}

	if($("select[name=roomId]").val() == 0){
		defaultAlert(_MULTILANG.iotRoomChoiceMsg, null, function(){
			$("select[name=roomId]").focus();
		}, null);
		return;
	}

	if($("select[name=iotTypeId]").val() == 0){
		defaultAlert(_MULTILANG.iotTypeChoiceMsg, null, function(){
			$("select[name=iotTypeId]").focus();
		}, null);
		return;
	}

	if($("select[name=iotGroupId]").val() == 0){
		defaultAlert(_MULTILANG.iotGroupChoiceMsg, null, function(){
			$("select[name=iotGroupId]").focus();
		}, null);
		return;
	}

	if($("select[name=iotControllerId]").val() == 0){
		defaultAlert(_MULTILANG.iotControllerChoiceMsg, null, function(){
			$("select[name=iotControllerId]").focus();
		}, null);
		return;
	}

	if($("select[name=iotReceiverId]").val() == 0){
		defaultAlert(_MULTILANG.iotReceiverChoiceMsg, null, function(){
			$("select[name=iotReceiverId]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=iotNameDefault]").val())){
		defaultAlert(_MULTILANG.iotInsertNameDefaultMsg, null, function(){
			$("input[name=iotNameDefault]").focus();
		}, null);
		return;
	}
	if(isNull($("input[name=iotNameKo]").val())){
		defaultAlert(_MULTILANG.iotInsertNameKoMsg, null, function(){
			$("input[name=iotNameKo]").focus();
		}, null);
		return;
	}
	if(isNull($("input[name=iotNameUs]").val())){
		defaultAlert(_MULTILANG.iotInsertNameUsMsg, null, function(){
			$("input[name=iotNameUs]").focus();
		}, null);
		return;
	}
	if(isNull($("input[name=iotNameCn]").val())){
		defaultAlert(_MULTILANG.iotInsertNameCnMsg, null, function(){
			$("input[name=iotNameCn]").focus();
		}, null);
		return;
	}
	if(isNull($("input[name=iotNameJp]").val())){
		defaultAlert(_MULTILANG.iotInsertNameJpMsg, null, function(){
			$("input[name=iotNameJp]").focus();
		}, null);
		return;
	}


	var ajaxType = "PUT";
	if(isNull($("input[name=iotId]").val())){
		ajaxType = "POST";
	}

	var param = {
		"companyId"						: $("select[name=companyId").val()
		,"iotId"						: $("input[name=iotId]").val()
		,"roomId"						: $("select[name=roomId").val()
		,"iotTypeId"					: $("select[name=iotTypeId").val()
		,"iotGroupId"					: $("select[name=iotGroupId").val()
		,"iotControllerId"				: $("select[name=iotControllerId").val()
		,"iotReceiverId"				: $("select[name=iotReceiverId").val()
		,"iotStatus"					: $("input[name=iotStatus]").val()
		,"iotGroupCount"				: $("input[name=iotGroupCount").val()
		,"iotNameDefault"				: $("input[name=iotNameDefault]").val()
		,"iotNameKo"					: $("input[name=iotNameKo]").val()
		,"iotNameUs"					: $("input[name=iotNameUs]").val()
		,"iotNameCn"					: $("input[name=iotNameCn]").val()
		,"iotNameJp"					: $("input[name=iotNameJp]").val()
		,"useYn" 						: $("select[name=useYn]").val()
		//현재 상태값 변경은 타입이 변경됬을때 빼고는 없다? => 현재 상태값 입력창 만들자.그냥
	}

	$.ajax({
		type	: ajaxType,
		url		: "/iot",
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