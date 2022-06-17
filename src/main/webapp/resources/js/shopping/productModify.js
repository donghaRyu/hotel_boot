function updateProduct(){

	if($("select[name=companyId]").val() == 0){
		defaultAlert(_MULTILANG.roomModifyNocompany, null, function(){
			$("select[name=companyId]").focus();
		}, null);
		return;
	}
	
	if($("select[name=productCode]").val() == 0){
		defaultAlert(_MULTILANG.roomModifyNocompany, null, function(){
			$("select[name=productCode]").focus();
		}, null);
		return;
	}
	
	if(isNull($("input[name=productNameDefault]").val())){
		defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
			$("input[name=productNameDefault]").focus();
		}, null);
		return;
	}
	
	if(isNull($("input[name=productNameKo]").val())){
		defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
			$("input[name=productNameKo]").focus();
		}, null);
		return;
	}
	
	if(isNull($("input[name=productNameUs]").val())){
		defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
			$("input[name=productNameUs]").focus();
		}, null);
		return;
	}
	
	if(isNull($("input[name=productNameCn]").val())){
		defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
			$("input[name=productNameCn]").focus();
		}, null);
		return;
	}
	
	if(isNull($("input[name=productNameJp]").val())){
		defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
			$("input[name=productNameJp]").focus();
		}, null);
		return;
	}
	if(isNull($("input[name=productPrice]").val())){
		defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
			$("input[name=productPrice]").focus();
		}, null);
		return;
	}

	/*if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,$("input[name=roomName]").val())){
		defaultAlert(_MULTILANG.roomModifySpaceRoom, null, function(){
			$("input[name=roomName]").focus();
		}, null);
		return;
	}*/

	var ajaxType = "PUT";
	if(isNull($("input[name=productId]").val())){
		ajaxType = "POST";
	}

	var param = {
		"companyId"						: $("select[name=companyId").val()
		,"categoryId"					: $("select[name=categoryId]").val()
		,"productId"					: $("input[name=productId]").val()
		,"productCode"					: $("input[name=productCode]").val()
		,"productNameDefault" 			: $("input[name=productNameDefault]").val()
		,"productNameKo" 				: $("input[name=productNameKo]").val()
		,"productNameUs"				: $("input[name=productNameUs]").val()
		,"productNameCn" 				: $("input[name=productNameCn]").val()
		,"productNameJp"				: $("input[name=productNameJp]").val()
		,"productDetailDefault" 		: $("textarea[name=productDetailDefault]").val()
		,"productDetailKo" 				: $("textarea[name=productDetailKo]").val()
		,"productDetailUs"				: $("textarea[name=productDetailUs]").val()
		,"productDetailCn" 				: $("textarea[name=productDetailCn]").val()
		,"productDetailJp"				: $("textarea[name=productDetailJp]").val()
		,"productPrice"					: $("input[name=productPrice]").val()
		,"productSoldOutYn"				: $("select[name=productSoldOutYn]").val()
		,"useYn" 						: $("select[name=useYn]").val()
	}
	console.log(JSON.stringify(param));
	$.ajax({
		type	: ajaxType,
		url		: "/shopping/product",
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