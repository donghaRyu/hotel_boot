/**
 *
 */
$(document).ready(function(){
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
});


function resourceUpdate(resourceId){
	location.href="/resource/update/" + resourceId;
}

function resourceWrite(){
	location.href="/resource/write";
}

//미사용
function removeResource(resourceId,companyId,resourceUrl){
	var param = {
		"resourceId" : resourceId
		,"companyId" : companyId
		,"resourceUrl" : resourceUrl
	}

	console.log(param);

	$.ajax({
		type	: "DELETE",
	  	url		: "/resource",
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

function setReouseceSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	$("input[name=companyId]").val($("#companyIdForm").val());
	$("input[name=resourceLangType]").val($("#resourceLangTypeForm").val());
	$("input[name=resourceTypeId]").val($("#reousrceTypeIdForm").val());
	searchFormSubmit("frm");
}
