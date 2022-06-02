/**
 *
 */
$(document).ready(function(){

});

//변경 폼의 validation check
/**
 * @author 김태경
 * @param target
 * @param callback
 * @returns
 * @desc target 엘리먼트에서 input select 중 adept-param 값이 true 인 요소의 값들을 추출하여
 * black-check 어트리뷰트 값에 따라 공백입력 방지 체크 를 하고 빈값 입력 방지 체크를 한다.
 * 벨리데이션 체크후 해당 인풋 이름:값 returnParam 을 만들어 콜백함수의 파라미터로 전달한다.
 */
function inputCheckValidation(target,callback){
	var check = true;
	var returnParam = {}
	$(target).find("input[adept-param=true],select[adept-param=true]").each(function(){
		var that = $(this);

		//공백입력 방지 validation check : 공백입력 방지
		if($(that).attr("black-check") === "true"){
			if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,$(that).val())){
				check = false;
				defaultAlert(_MULTILANG.codeTypeNameSpaceWrong, null, function(){
					$(that).focus();
				}, null);
				return false;
			}
		}

		//미입력 방지 validation check : 빈문자열 또는 공백입력
		if(isNull($(that).val().replace(/ /gi, ""))){
			check = false;
			defaultAlert(_MULTILANG.codeTypeNameWrong,null,function(){
				$(that).focus();
			},null);
			return false;
		}

		returnParam[$(that).attr("name")] = $(that).val();
	});
	if(check){
		callback(returnParam);
	}
}

//관리자 계정 타입
function updateType(target,id,url){
	inputCheckValidation($("#" + target).find("#" + id),function(result){
		$.ajax({
			type	: "PUT",
		  	url		: url,
		  	data  : JSON.stringify(result),
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(data, status, xhr){
		  		defaultAlert(data.msg,null,function(){
		  			location.reload();
				},null);
		  	}
		});
	});
}

function removeType(name,id,url){
	var param = {};
	param[name] = id;
	$.ajax({
		type	: "DELETE",
	  	url		: url,
	  	data  : JSON.stringify(param),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		defaultAlert(data.msg,null,function(){
	  			location.reload();
			},null);

	  	}
	});
}

function addType(target,url){
	inputCheckValidation($("#" + target),function(result){
		$.ajax({
			type	: "POST",
			url		: url,
		  	data  : JSON.stringify(result),
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(data, status, xhr){
		  		defaultAlert(data.msg,null,function(){
		  			location.reload();
				},null);

		  	}
		});
	});
}
