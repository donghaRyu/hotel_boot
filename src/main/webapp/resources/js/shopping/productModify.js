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
	
	/*
		default 값에 현재 선택된 언어로 데이터가 들어가게 하기 위한 변수 setting
	*/
	var lang = $("input[name=lang]").val();
	var currentLang = lang.replace(/\b[a-z]/, letter => letter.toUpperCase());

	var param = {
		"companyId"						: isNull($("select[name=companyId").val()) ? $("input[name=companyId]").val() : $("select[name=companyId").val()
		,"categoryId"					: $("select[name=categoryId]").val()
		,"productId"					: $("input[name=productId]").val()
		,"productCode"					: $("input[name=productCode]").val()
		,"productNameDefault" 			: $("input[name=productName"+ currentLang +"]").val()
		,"productNameKo" 				: $("input[name=productNameKo]").val()
		,"productNameUs"				: $("input[name=productNameUs]").val()
		,"productNameCn" 				: $("input[name=productNameCn]").val()
		,"productNameJp"				: $("input[name=productNameJp]").val()
		,"productDetailDefault" 		: $("textarea[name=productDetail"+ currentLang +"]").val()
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

function getCompanyPositionInfo(obj){
	if($(obj).val() == 0){
		//공간정보 input form 삭제 및  전송 폼 값 초기화
		$("#companyPositionInfoWrap .companyPositionForm").remove();
		$("input[name=categoryId").val(0);
	}else{
		//요기서 그룹 검색 체크후 렌더링 처리 분기 (그룹 체크시 공간정보 불러오지 않음)
		var param = {
			"companyId" : $(obj).val()
		}
		$.ajax({
			type	: "POST",
			url		: "/shopping/product/categorys",
			data  : JSON.stringify(param),
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				if(data.result === XHR_REQUEST_SUCCESS){
					setCompanyPositionInfo(data);
				}else{
					defaultAlert(data.msg,null,function(){
						location.reload();
					},null);
				}
			}
		});
	}
}

function setCompanyPositionInfo(data){
	$("#companyPositionInfoWrap .companyPositionForm").remove();
	var html = '';
	html += '<div class="col-sm-2 search-form-cell companyPositionForm">';
	html += '	<select class="form-control full-width" name="categoryIdForm" id="categoryIdForm">';
	html += '		<option value="0">'+_MULTILANG.categoryName+'</option>';
	for(var i in data.categoryList){
		html += '<option value="'+data.categoryList[i].categoryId+'">'+data.categoryList[i].categoryName+'</option>';
	}
	html += '	</select>';
	html += '</div>';

	$("#companyPositionInfoWrap").append(html);
}