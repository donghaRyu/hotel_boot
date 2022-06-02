/**
 *
 */
$(document).ready(function(){
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
});

function setAccountSearchForm(){
	$("input[name=accountTypeId]").val($("#accountTypeIdForm").val());
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	$("input[name=companyId]").val($("#companyIdForm").val());
	searchFormSubmit("frm");
}
function showHideCompanyAccountType(){
	if($("select[name=accountTypeIdForm]").val() == 2){
		$(".company-account-type").show();
	}else{
		$("select[name=companyIdForm]").find("option:eq(0)").prop("selected", true);
		$(".company-account-type").hide();
	}
}