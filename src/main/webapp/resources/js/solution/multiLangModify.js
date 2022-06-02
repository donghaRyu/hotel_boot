/**
 * @author 김태경
 * @desc 다국어 등록/변경 하기
 * @returns
 */
function updateMultiLang(){
	var type = isNull($("input[name=multiLangId").val()) ? 'POST' : 'PUT';

	if(isNull($("input[name=multiLangCode]").val())){
		defaultAlert(_MULTILANG.multiLangModifyNoCode, null, function(){
			$("input[name=multiLangCode]").focus();
		}, null);
		return;
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,$("input[name=multiLangCode]").val())){
		defaultAlert(_MULTILANG.multiLangModifyNoCodeSpace, null, function(){
			$("input[name=multiLangCode]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=multiLangDefault]").val())){
		defaultAlert(_MULTILANG.multiLangModifyNoDefault, null, function(){
			$("input[name=multiLangDefault]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=multiLangKo]").val())){
		defaultAlert(_MULTILANG.multiLangModifyNoKo, null, function(){
			$("input[name=multiLangKo]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=multiLangUs]").val())){
		defaultAlert(_MULTILANG.multiLangModifyNoUs, null, function(){
			$("input[name=multiLangUs]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=multiLangCn]").val())){
		defaultAlert(_MULTILANG.multiLangModifyNoCn, null, function(){
			$("input[name=multiLangCn]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=multiLangJp]").val())){
		defaultAlert(_MULTILANG.multiLangModifyNoJp, null, function(){
			$("input[name=multiLangJp]").focus();
		}, null);
		return;
	}

//	if(isNull($("select[name=useYn]").val())){
//		defaultAlert("입력되지 않은 값이 있습니다.", null, function(){
//			$("select[name=useYn]").focus();
//		}, null);
//		return;
//	}
//
//	if(isNull($("select[name=multiLangType]").val())){
//		defaultAlert("입력되지 않은 값이 있습니다.", null, function(){
//			$("select[name=multiLangType]").focus();
//		}, null);
//		return;
//	}

	var param = {
		"multiLangId" : $("input[name=multiLangId]").val()
		,"multiLangCode" : $("input[name=multiLangCode]").val().trim()
		,"multiLangDefault" : $("input[name=multiLangDefault]").val()
		,"multiLangKo" : $("input[name=multiLangKo]").val()
		,"multiLangUs" : $("input[name=multiLangUs]").val()
		,"multiLangCn" : $("input[name=multiLangCn]").val()
		,"multiLangJp" : $("input[name=multiLangJp]").val()
		,"useYn" : $("select[name=useYn]").val()
		,"multiLangType" : $("select[name=multiLangType]").val()
	}
	$.ajax({
		type	: type,
	  	url		: "/multiLang",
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
