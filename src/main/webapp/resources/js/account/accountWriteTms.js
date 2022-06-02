/**
 *
 */
$(document).ready(function(){



});
/**
 * @author 이형식
 * @returns
 * @desc 관리자 정보 변경
 */
function addAccount(){
	var accountTypeId = $("select[name=accountTypeId]").val();
	var companyId = $("select[name=companyId]").val();
	var account = $("input[name=account]").val();
	var accountName = $("input[name=accountName]").val();
	var accountTel = $("input[name=accountTel]").val();
	var newPassword = $("input[name=newPassword]").val();
	var newPasswordCheck = $("input[name=newPasswordCheck]").val();
	var useYn = $("select[name=useYn]").val();
	var mail1 = $("input#mail1").val();
	var mail2 = $("input#mail2").val();
	var accountEmail;


	if($("select[name=companyId]").is(':visible') == false){
		companyId = 0;
	}

	if(isNull(accountName)){
		defaultAlert(_MULTILANG.accountWriteNoName,null,function(){
			$("input[name=accountName]").focus();
		},null);
		return;
	};

	if(isNull(accountTel)){
		defaultAlert(_MULTILANG.accountWriteNoTel,null,function(){
			$("input[name=accountTel]").focus();
		},null);
		return;
	};

	if(isNull(mail1)){
		defaultAlert(_MULTILANG.accountWriteNoEmail,null,function(){
			$("input#mail1").focus();
		},null);
		return;
	}

	if(isNull(mail2)){
		defaultAlert(_MULTILANG.accountWriteNoEmail,null,function(){
			$("input#mail2").focus();
		},null);
		return;
	}

	if(isNull(account)){
		defaultAlert(_MULTILANG.accountWriteNoId,null,function(){
			$("input[name=account]").focus();
		},null);
		return;
	};

	if(!getRegExpResult(ID_REGULAR_EXPRESSTION,account)){
		defaultAlert(_MULTILANG.accountWriteNoId,null,function(){
			$("input[name=account]").focus();
		},null);
		return;
	}

	if(isNull(newPassword)){
		defaultAlert(_MULTILANG.accountWriteNoPw,null,function(){
			$("input[name=newPassword]").focus();
		},null);
	}

	if(!getRegExpResult(PW_REGULAR_EXPRESSTION,newPassword)){
		defaultAlert(_MULTILANG.accountWriteNoPw,null,function(){
			$("input[name=newPassword]").focus();
		},null);
		return;
	};

	if(isNull(newPasswordCheck)){
		defaultAlert(_MULTILANG.accountWriteNoPw,null,function(){
			$("input[name=newPasswordCheck]").focus();
		},null);
	}

	if(!getRegExpResult(PW_REGULAR_EXPRESSTION,newPasswordCheck)){
		defaultAlert(_MULTILANG.accountWriteNoPw,null,function(){
			$("input[name=newPasswordCheck]").focus();
		},null);
		return;
	};

	if(newPassword != newPasswordCheck){
		defaultAlert(_MULTILANG.accountWriteNoPw2,null,function(){
			$("input[name=newPasswordCheck]").val("").focus();
		},null);
		return;
	};

	var mail1 = $("input#mail1").val();
	var mail2 = $("input#mail2").val();

	accountEmail = (mail1 + "@" + mail2).trim();

	$.ajax({
		type : "GET"
		,url : "/api/auth/rsa"
		,data : null
		,dataType : "json"
		,success : function(result, status, xhr) {
			// rsaKey요청 성공 시
			if(result.result === XHR_REQUEST_SUCCESS){
				var crypt = new JSEncrypt();
				crypt.setPrivateKey(result.data.publickey);
				account = crypt.encrypt(account);
				if(!isNull(newPassword) || !isNull(newPasswordCheck)){
					newPassword = crypt.encrypt(newPassword);
					newPasswordCheck = crypt.encrypt(newPasswordCheck);
				}

				var param = {
					"accountTypeId" : accountTypeId
					,"companyId" : companyId
					,"account" : account
					,"accountName" : accountName
					,"accountTel" : accountTel
					,"useYn" : useYn
					,"newPassword" : newPassword
					,"newPasswordCheck" : newPasswordCheck
					,"accountEmail" : accountEmail
				};

				$.ajax({
					type	: "POST",
					url		: "/account",
					data  : JSON.stringify(param),
					contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
					dataType	: "json",
					success	: function(data, status, xhr){

						if(data.result === XHR_REQUEST_FAIL){
							// 요청 실패


							defaultAlert(data.msg,null,function(){
								if(data.code){
									switch (data.code) {
									// 비밀번호 상이
									case "ERROR001":
										$("input[name=account]").focus();
										break;
									default:
										break;
									}
								}else{
									moveToReutrnUrl();
								}

							});
						}else{
							// 요청 성공
							defaultAlert(data.msg,null,function(){
								moveToReutrnUrl();
							});
						}
					}
				});
			}else{
				// rsaKey요청 실패 시
				defaultAlert(XHR_REQUEST_FAIL,null,function(){
				},null);
				return;
			}
		}
	});
}

/**
 * @author 이형식
 * @returns
 * @desc 관리자 정보 변경
 */
function updateAccount(){

	var accountId = $("input[name=accountId]").val();
	var accountTypeId = $("select[name=accountTypeId]").val();
	var companyId = $("select[name=companyId]").val();
	var account = $("input[name=account]").val();
	var accountName = $("input[name=accountName]").val();
	var accountTel = $("input[name=accountTel]").val();
	var newPassword = $("input[name=newPassword]").val();
	var newPasswordCheck = $("input[name=newPasswordCheck]").val();
	var useYn = $("select[name=useYn]").val();
	var mail1 = $("input#mail1").val();
	var mail2 = $("input#mail2").val();
	var accountEmail;

	if($("select[name=companyId]").is(':visible') == false){
		companyId = 0;
	}


	if(isNull(accountName)){
		defaultAlert(_MULTILANG.accountWriteNoName,null,function(){
			$("input[name=accountName]").focus();
		},null);
		return;
	};

	if(isNull(accountTel)){
		defaultAlert(_MULTILANG.accountWriteNoTel,null,function(){
			$("input[name=accountTel]").focus();
		},null);
		return;
	};

	if(isNull(mail1)){
		defaultAlert(_MULTILANG.accountWriteNoEmail,null,function(){
			$("input#mail1").focus();
		},null);
		return;
	}

	if(isNull(mail2)){
		defaultAlert(_MULTILANG.accountWriteNoEmail,null,function(){
			$("input#mail2").focus();
		},null);
		return;
	}

	if(isNull(account)){
		defaultAlert(_MULTILANG.accountWriteNoId,null,function(){
			$("input[name=account]").focus();
		},null);
		return;
	};

	if(!getRegExpResult(ID_REGULAR_EXPRESSTION,account)){
		defaultAlert(_MULTILANG.accountWriteNoId,null,function(){
			$("input[name=account]").focus();
		},null);
		return;
	}

	//비밀번호가 입력되어 있는경우만 체크
	if(!isNull(newPassword)){
		if(!getRegExpResult(PW_REGULAR_EXPRESSTION,newPassword)){
			defaultAlert(_MULTILANG.accountWriteNoPw,null,function(){
				$("input[name=newPassword]").focus();
			},null);
			return;
		};
	}

	//비밀번호 확인 이 입력되어 있는경우만 체크
	if(!isNull(newPasswordCheck)){
		if(!getRegExpResult(PW_REGULAR_EXPRESSTION,newPasswordCheck)){
			defaultAlert(_MULTILANG.accountWriteNoPw,null,function(){
				$("input[name=newPasswordCheck]").focus();
			},null);
			return;
		};
	}

	//비밀번호화 비밀번호 확인이 모두 입력되어 있는 경우만 체크
	if(!isNull(newPassword) || !isNull(newPasswordCheck)){
		if(newPassword != newPasswordCheck){
			defaultAlert(_MULTILANG.accountWriteNoPw2,null,function(){
				$("input[name=newPasswordCheck]").val("").focus();
			},null);
			return;
		};
	}

	var mail1 = $("input#mail1").val();
	var mail2 = $("input#mail2").val();


	accountEmail = (mail1 + "@" + mail2).trim();



	$.ajax({
		type : "GET"
		,url : "/api/auth/rsa"
		,data : null
		,dataType : "json"
		,success : function(result, status, xhr) {
			// rsaKey요청 성공 시
			if(result.result === XHR_REQUEST_SUCCESS){
				var crypt = new JSEncrypt();
				crypt.setPrivateKey(result.data.publickey);
				account = crypt.encrypt(account);
				if(!isNull(newPassword) || !isNull(newPasswordCheck)){
					newPassword = crypt.encrypt(newPassword);
					newPasswordCheck = crypt.encrypt(newPasswordCheck);
				}

				var param = {
					"accountId" : accountId
					,"accountTypeId" : accountTypeId
					,"companyId" : companyId
					,"account" : account
					,"accountName" : accountName
					,"accountTel" : accountTel
					,"useYn" : useYn
					,"newPassword" : newPassword
					,"newPasswordCheck" : newPasswordCheck
					,"accountEmail" : accountEmail
				};
				$.ajax({
					type	: "PUT",
					url		: "/account",
					data  : JSON.stringify(param),
					contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
					dataType	: "json",
					success	: function(data, status, xhr){
						console.log(data);
						if(data.result === XHR_REQUEST_FAIL){
							// 요청 실패


							defaultAlert(data.msg,null,function(){
								if(data.code){
									switch (data.code) {
									// 비밀번호 상이
									case "ERROR001":
										$("input[name=account]").focus();
										break;
									default:
										break;
									}
								}else{
									moveToReutrnUrl();
								}
							});
						}else{
							// 요청 성공
							defaultAlert(data.msg,null,function(){
								moveToReutrnUrl();
							});
						}
					}
				});
			}else{
				// rsaKey요청 실패 시
				defaultAlert(XHR_REQUEST_FAIL,null,function(){
				},null);
				return;
			}
		}
	});
}

function setMailForm(obj){
	$("input#mail2").val($(obj).val());
}

function showHideCompanyAccountType(){
	if($("select[name=accountTypeId]").val() == 2){
		$(".company-account-type").show();
	}else{
		$(".company-account-type").hide();
	}
}
