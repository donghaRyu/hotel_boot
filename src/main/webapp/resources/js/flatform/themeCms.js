
/**
 *
 */
$(document).ready(function(){

});
function setThemeSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	searchFormSubmit("frm");
}

function removeTheme(themeId){
	if(isNull(themeId)) return;
	var param = {
		"themeId" : themeId
	}
	$.ajax({
 		type	: "DELETE",
 		url		: "/theme",
 		data  : JSON.stringify(param),
 		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
 		dataType	: "json",
 		success	: function(data, status, xhr){
 			if(data.result === XHR_REQUEST_SUCCESS){
 				defaultAlert(data.msg,null,function(){
 					moveToPageWithReturnUrl("/themes");
 				},null)
 			}else{
 				defaultAlert(data.msg,null,function(){
 					moveToPageWithReturnUrl("/themes");
 				},null);
 			}
 		}
 	});

}