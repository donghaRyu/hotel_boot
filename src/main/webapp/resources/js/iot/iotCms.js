$(document).ready(function(){
	//init();
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});

	//커스텀 스크롤
	$(".organization-body").mCustomScrollbar({
		theme : "dark-thin", // 테마 적용
		mouseWheelPixels : 300, // 마우스휠 속도
		scrollInertia : 400 // 부드러운 스크롤 효과 적용
	});
});

function getSampleFile(){
	var param = {
		"companyId" : 0
	}
	$.ajax({
		type	: "POST",
		url		: "/excel/checkIotDefendency",
		data  : JSON.stringify(param),
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			if(data.result === XHR_REQUEST_SUCCESS){
				excelSampleDownLoad('/excel/iotSampleDownload');
			}else{
				defaultAlert(data.msg,null,null,null);
			}
		}
	});
}

function setIotSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());

	searchFormSubmit("frm");
}

// 단일 삭제
function removeIot(target){

	var param = {
		"iotId" : $(target).attr("iot-id")
		,"roomId" : $(target).attr("room-id")
	}

	$.ajax({
		type	: "DELETE",
	  	url		: "/iot",
	  	data  : JSON.stringify(param),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		defaultAlert(data.msg,null,function(){
	  			location.reload();
			},null);

	  	},
	  	error	: function(xhr, status, error){
	  		//console.log(xhr);
			//console.log(error);
	  	},
	  	complete : function(xhr, status){
	  		//console.log(xhr);
			//console.log(status);
	  	}
	});
}

//다건 삭제
function removeIotList(){
	var paramArray = [];

	$("input[name=iot_checkbox]").each(function(){
		if($(this).is(":checked")){
			var iot = {
				"iotId"	: $(this).attr("iot-id")
				,"roomId" : $(this).attr("room-id")
			}
			paramArray.push(iot);
		}
	});

	if(paramArray.length == 0){
		defaultAlert(_MULTILANG.iotNoDelete,null,null,null);
		return;
	}

	$.ajax({
		type	: "DELETE",
	  	url		: "/iots",
	  	data  : JSON.stringify(paramArray),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		defaultAlert(data.msg,null,function(){
	  			location.reload();
			},null);

	  	},
	  	error	: function(xhr, status, error){
	  		//console.log(xhr);
			//console.log(status);
			//console.log(error);
	  	},
	  	complete : function(xhr, status){
	  		//console.log(xhr);
			//console.log(status);
	  	}
	});
}