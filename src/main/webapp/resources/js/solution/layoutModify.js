/**
 * @author 김태경
 * @returns
 * @desc 레이아웃 템플리 정보 수정 POST : 신규 등록 , PUT : 변경
 */
function updateLayout(){
	if(isNull($("input[name=layoutTemplateNameDefault]").val())){
		defaultAlert(_MULTILANG.layoutModifTemplateNameWrong, null, function(){
			$("input[name=layoutTemplateNameDefault]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=layoutTemplateNameKo]").val())){
		defaultAlert(_MULTILANG.layoutModifTemplateNameWrong, null, function(){
			$("input[name=layoutTemplateNameKo]").focus();
		}, null);
		return;
	}


	if(isNull($("input[name=layoutTemplateNameUs]").val())){
		defaultAlert(_MULTILANG.layoutModifTemplateNameWrong, null, function(){
			$("input[name=layoutTemplateNameUs]").focus();
		}, null);
		return;
	}


	if(isNull($("input[name=layoutTemplateNameCn]").val())){
		defaultAlert(_MULTILANG.layoutModifTemplateNameWrong, null, function(){
			$("input[name=layoutTemplateNameCn]").focus();
		}, null);
		return;
	}



	if(isNull($("input[name=layoutTemplateNameJp]").val())){
		defaultAlert(_MULTILANG.layoutModifTemplateNameWrong, null, function(){
			$("input[name=layoutTemplateNameJp]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=layoutTemplateCode]").val())){
		defaultAlert(_MULTILANG.layoutModifyTemplateCodeWrong, null, function(){
			$("input[name=layoutTemplateCode]").focus();
		}, null);
		return;
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,$("input[name=layoutTemplateCode]").val())){
		defaultAlert(_MULTILANG.layoutModifyTemplateCodeSpaceWrong, null, function(){
			$("input[name=layoutTemplateCode]").focus();
		}, null);
		return;
	}

	if(isNull($("textarea[name=layoutTemplateData]").val())){
		defaultAlert(_MULTILANG.layoutModifyTemplateDataWrong, null, function(){
			$("textarea[name=layoutTemplateData]").focus();
		}, null);
		return;
	}

	var ajaxType = "PUT";
	if(isNull($("input[name=layoutTemplateId]").val())){
		ajaxType = "POST";
	}

	var param = {
		"layoutTemplateId" : $("input[name=layoutTemplateId]").val()
		,"layoutTemplateNameDefault" : $("input[name=layoutTemplateNameDefault]").val()
		,"layoutTemplateNameKo" : $("input[name=layoutTemplateNameKo]").val()
		,"layoutTemplateNameUs" : $("input[name=layoutTemplateNameUs]").val()
		,"layoutTemplateNameCn" : $("input[name=layoutTemplateNameCn]").val()
		,"layoutTemplateNameJp" : $("input[name=layoutTemplateNameJp]").val()
		,"layoutTemplateCode" : $("input[name=layoutTemplateCode]").val()
		,"layoutTemplateData" : $("textarea[name=layoutTemplateData]").val()
		,"layoutTemplatePageType" : $("select[name=layoutTemplatePageType]").val()
		,"useYn" : $("select[name=useYn]").val()
	}
	$.ajax({
		type	: ajaxType,
		url		: "/layout",
		data  : JSON.stringify(param),
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			defaultAlert(data.msg,null,function(){
				moveToReutrnUrl();
			},null);
		}
	});

}