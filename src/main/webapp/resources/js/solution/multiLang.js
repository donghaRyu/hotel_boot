/**
 *
 */
$(document).ready(function(){
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
});
function setMultiLangSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	$("input[name=multiLangType]").val($("#multiLangTypeForm").val());
	searchFormSubmit("frm");
}
function removeMultiLang(multiLangId,multiLangCode){
	var param = {
		"multiLangId" : multiLangId
		,"multiLangCode" : multiLangCode
	}
	$.ajax({
		type	: "DELETE",
	  	url		: "/multiLang",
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