/**
 *
 */
$(document).ready(function(){
	loginCheck();
	$.backstretch("/resources/images/kor-bg.png", {speed: 2000});
	$("#account,#accountPassword_tmp").keypress(function (e) {
        if (e.which == 13){
        	login();
        }
    });
	checkSaveId();
	setMultiLangBox();
});
function loginCheck(){
	if(isNull(getCookie("accessToken"))) return;
	$.ajax({
		type : "GET"
		,url : "/loginCheck"
		,data : null
		,dataType : "json"
		,success : function(result, status, xhr) {
			if(result.isLogined){
				defaultAlert(result.msg,null,function(){
					location.href = "/account/"+result.accountId;
				});
			}
		}
	});
}


/**
 * @author 김태경
 * @desc 로컬스토리지 정보를 체크 하여 아이디를 자동 입력 처리 해준다.
 */
function checkSaveId(){
	var user = JSON.parse(localStorage.getItem("user"));
	if(user){
		if(user.isChecked){
			$("input[name=saveId]").prop("checked",true);
			$("input[name=account").val(user.account);
			$("input[name=accountPassword_tmp").val(user.accountPassword_tmp);
		}else{
			$("input[name=saveId]").prop("checked",false);
		}
	}else{
		$("input[name=saveId]").prop("checked",false);
	}
}
/**
 * @author 김태경
 * @returns
 * @description 로그인 폼 검증
 */
function loginFormValidationCheck(){
	if(isNull($("input[name=account]").val())){
		defaultAlert(_MULTILANG.loginNoId,null,null,null);
		return false;
	}else{
		if(!getRegExpResult(ID_REGULAR_EXPRESSTION,$("input[name=account]").val())){
			defaultAlert(_MULTILANG.loginWrongId,null,null,null);
			return false;
		}
	}
	if(isNull($("input[name=accountPassword_tmp]").val())){
		defaultAlert(_MULTILANG.loginNoPw,null,null,null);
		return false;
	}else{
		if(!getRegExpResult(PW_REGULAR_EXPRESSTION,$("input#accountPassword_tmp").val())){
			defaultAlert(_MULTILANG.loginWrongPw,null,null,null);
			return false;
		}
	}
	return true;
}

/**
 * @author 김태경
 * @returns
 * @description 로그인 프로세스
 */
function login(){
	if(loginFormValidationCheck()){
		$.ajax({
			type : "GET"
			,url : "/api/auth/rsa"
			,data : null
			,dataType : "json"
			,success : function(result, status, xhr) {
				if(result.result === XHR_REQUEST_SUCCESS){
					var crypt = new JSEncrypt();
					crypt.setPrivateKey(result.data.publickey);
					$("input[name=accountPassword]").val(crypt.encrypt($("input[name=accountPassword_tmp]").val()));
					var param = {
						"id" : crypt.encrypt($("input[name=account]").val())
						,"pw" : $("input[name=accountPassword]").val()
					}
					$.ajax({
						type	: "POST",
					  	url		: "/api/account/login",
					  	data  : JSON.stringify(param),
					  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
					  	dataType	: "json",
					  	success	: function(result, status, xhr){
					  		//자동 로그인 체크시 로컬 스토리지 저장
					  		if($("input[name=saveId]").is(":checked")){
					  			var user = {
				  					"account" : $("input[name=account]").val()
				  					,"accountPassword_tmp" : $("input[name=accountPassword_tmp]").val()
				  					,"isChecked" : true
					  			}
					  			setLocalStorage("user", JSON.stringify(user));
					  		}else{
					  			removeLocalStorage("user");
					  		}

					  		if(result.result === XHR_REQUEST_SUCCESS){
								location.href = "/account/"+result.data.accountId;
					  			//location.href = "/rooms?lang=" + $("#lang").val();
					  		}else{
					  			defaultAlert(result.msg);
					  		}

					  	}
					});

				}else{
					$("input[name=accountPassword_tmp]").val("");
					$("input[name=accountPassword]").val("");
				}
			}
		});
	}
}

function setMultiLangBox(){
	var lang = getCookie("lang");
	$("#lang").val(lang);
}

//function changeMultiLang(obj){
//	console.log($(obj).val());
//	$.ajax({
//		type : "GET"
//		,url : "/changeMultilang"
//		,data : null
//		,dataType : "json"
//		,beforeSend  : function(xhr){
//			xhr.setRequestHeader("accept-language",$(obj).val());
//	  	}
//		,success : function(result, status, xhr) {
//
//		}
//	});
//}


