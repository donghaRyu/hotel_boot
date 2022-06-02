/**
 *
 */
$(document).ready(function(){
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
});
function setReleaseSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	$("input[name=companyId]").val($("#companyIdForm").val());
	$("input[name=appReleaseFileType]").val($("#appReleaseFileTypeForm").val());
	$("input[name=appReleaseForceFlag]").val($("#appReleaseForceFlagForm").val());
	$("input[name=appTypeId]").val($("#appTypeIdForm").val());
	searchFormSubmit("frm");
}
function removeRelease(appReleaseId){
	var param = {
		"appReleaseId" : appReleaseId
	}

	$.ajax({
		type	: "DELETE",
	  	url		: "/release",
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