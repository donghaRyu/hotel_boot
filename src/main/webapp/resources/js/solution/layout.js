/**
 *
 */
$(document).ready(function(){
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
//	$("input#input_searchText").keypress(function (e) {
//		if (e.which == 13){
//			$("input[name=searchText]").val(e.target.value);
//			searchFormSubmit("frm");
//		}
//	});
});

function setLayoutSearchForm(){
	$("input[name=searchText]").val($("input#searchTextForm").val());
//	$("input[name=companyTypeId]").val($("select#companyTypeIdForm").val());
	$("input[name=useYn]").val($("select#useYnForm").val())
	searchFormSubmit("frm");
}