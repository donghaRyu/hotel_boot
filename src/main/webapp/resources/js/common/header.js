/**
 *
 */
$(document).ready(function(){
	setMultiLangBox();
	$("select#lang").on("change",function(){
		location.href = addParameter(location.href,"lang",$(this).val());
	});
});

/**
 * @author 김태경
 * @returns
 * @description 로그인 프로세스
 */
function logout(){
	$.ajax({
		type : "GET"
		,url : "/api/account/logout"
		,data : null
		,dataType : "json"
		,success : function(result, status, xhr) {
			if(result.result === XHR_REQUEST_SUCCESS){
				location.href="/";
			}else{
				defaultAlert(result.msg,null,null,null);
			}
		}
	});
}

function getRoomNotiBeingProcessedListCount(){
	$.ajax({
		type : "GET"
		,url : "/manage/notice/count"
		,data : null
		,dataType : "json"
		,success : function(result, status, xhr) {
			$("span#roomCount").text("");
			if(Number(result.roomNotiBeingProcessedListCount) != 0){
				if(Number(result.roomNotiBeingProcessedListCount) > 9){
					$("span#roomCount").text("9+");
				}else{
					$("span#roomCount").text(result.roomNotiBeingProcessedListCount);
				}
			}
		}
	});
}

function setMultiLangBox(){
	var lang = getCookie("lang");
	$("#lang").val(lang);
}