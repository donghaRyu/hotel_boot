function updateGroup(){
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

	if(isNull($("input[name=iotGroupCode]").val())){
		defaultAlert(_MULTILANG.iotGroupInsertCode, null, function(){
			$("input[name=iotGroupCode]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=iotGroupCount]").val())){
		defaultAlert(_MULTILANG.iotGroupInsertCount, null, function(){
			$("input[name=iotGroupCount]").focus();
		}, null);
		return;
	}

	if(!$.isNumeric($("input[name=iotGroupCount]").val())){
		defaultAlert(_MULTILANG.iotNumberOnly, null, function(){
			$("input[name=iotGroupCount]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=iotGroupNameDefault]").val())){
		defaultAlert(_MULTILANG.iotGroupInsertNameDefault, null, function(){
			$("input[name=iotGroupNameDefault]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=iotGroupNameKo]").val())){
		defaultAlert(_MULTILANG.iotGroupInsertNameKo, null, function(){
			$("input[name=iotGroupNameKo]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=iotGroupNameUs]").val())){
		defaultAlert(_MULTILANG.iotGroupInsertNameUs, null, function(){
			$("input[name=iotGroupNameUs]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=iotGroupNameCn]").val())){
		defaultAlert(_MULTILANG.iotGroupInsertNameCn, null, function(){
			$("input[name=iotGroupNameCn]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=iotGroupNameJp]").val())){
		defaultAlert(_MULTILANG.iotGroupInsertNameJp, null, function(){
			$("input[name=iotGroupNameJp]").focus();
		}, null);
		return;
	}


	var ajaxType = "PUT";
	if(isNull($("input[name=iotGroupId]").val())){
		ajaxType = "POST";
	}

	var param = {
		"companyId"						: $("select[name=companyId").val()
		,"iotGroupId"					: $("input[name=iotGroupId]").val()
		,"iotGroupCode" 				: $("input[name=iotGroupCode]").val()
		,"iotGroupCount" 				: $("input[name=iotGroupCount]").val()
		,"iotGroupNameDefault" 			: $("input[name=iotGroupNameDefault]").val()
		,"iotGroupNameKo" 				: $("input[name=iotGroupNameKo]").val()
		,"iotGroupNameUs" 				: $("input[name=iotGroupNameUs]").val()
		,"iotGroupNameCn" 				: $("input[name=iotGroupNameCn]").val()
		,"iotGroupNameJp" 				: $("input[name=iotGroupNameJp]").val()
		,"useYn" 						: $("select[name=useYn]").val()
	}

	$.ajax({
		type	: ajaxType,
		url		: "/iot/group",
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