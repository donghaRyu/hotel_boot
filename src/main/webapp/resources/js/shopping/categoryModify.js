function updateCategory(){
	defaultConfirm(
	"가맹점 변경시 해당 카테고리내 모든 상품들의 가맹점 정보도 변경 됩니다. 변경 하시겟습니까?"
	//확인
	,function(){
		if($("select[name=companyId]").val() == 0){
			defaultAlert(_MULTILANG.roomModifyNocompany, null, function(){
				$("select[name=companyId]").focus();
			}, null);
			return;
		}
		
		if($("select[name=categoryCode]").val() == 0){
			defaultAlert(_MULTILANG.roomModifyNocompany, null, function(){
				$("select[name=categoryCode]").focus();
			}, null);
			return;
		}
		
		if(isNull($("input[name=categoryNameKo]").val())){
			defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
				$("input[name=categoryNameKo]").focus();
			}, null);
			return;
		}
		
		if(isNull($("input[name=categoryNameUs]").val())){
			defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
				$("input[name=categoryNameUs]").focus();
			}, null);
			return;
		}
		
		if(isNull($("input[name=categoryNameCn]").val())){
			defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
				$("input[name=categoryNameCn]").focus();
			}, null);
			return;
		}
		
		if(isNull($("input[name=categoryNameJp]").val())){
			defaultAlert(_MULTILANG.roomModifyNoroom, null, function(){
				$("input[name=categoryNameJp]").focus();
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
		if(isNull($("input[name=categoryId]").val())){
			ajaxType = "POST";
		}
	
		/*
		default 값에 현재 선택된 언어로 데이터가 들어가게 하기 위한 변수 setting
		*/
		var lang = $("input[name=lang]").val();
		console.log(lang);
		var currentLang = lang.replace(/\b[a-z]/, letter => letter.toUpperCase());
	
		var param = {
			"categoryId"					: $("input[name=categoryId]").val()
			,"companyId"					: isNull($("select[name=companyId").val()) ? $("input[name=companyId]").val() : $("select[name=companyId").val()
			,"categoryCode"					: $("input[name=categoryCode]").val()
			,"categoryNameDefault" 			: $("input[name=categoryName"+ currentLang +"]").val()
			,"categoryNameKo" 				: $("input[name=categoryNameKo]").val()
			,"categoryNameUs"				: $("input[name=categoryNameUs]").val()
			,"categoryNameCn" 				: $("input[name=categoryNameCn]").val()
			,"categoryNameJp"				: $("input[name=categoryNameJp]").val()
			,"useYn" 						: $("select[name=useYn]").val()
		}
		console.log(JSON.stringify(param));
		$.ajax({
			type	: ajaxType,
			url		: "/shopping/category",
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
	//취소
	,function(){
		return;
	},null);
}