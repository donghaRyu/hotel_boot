/**
 *
 */
$(document).ready(function(){
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
});

function setDisplaySearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());

	if($("#companyIdForm").val() != 0 && !$("input#isGroupSearchForm").prop("checked")){
		$("input[name=roomId]").val($("#roomIdForm").val());
	}

	$("input[name=displayTypeId]").val($("#displayTypeIdForm").val());
	searchFormSubmit("frm");
}

function initRoomInfo(){
	if(!$("input#isGroupSearchForm").prop("checked") ){
		$.ajax({
			type	: "GET",
			url		: "/room/company",
		  	data  : null,
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(data, status, xhr){
		  		if(data.result === XHR_REQUEST_SUCCESS){
		  			$(".room-id-form").remove();

		  			var target = $("div#isGroupSearchFormWrap");
		  			var html = '';

		  			html += '<label for="roomIdForm" class="col-sm-1 control-label search-form-cell room-id-form">'+_MULTILANG.displayRoomName+'</label>';
					html += '<div class="col-sm-2 search-form-cell room-id-form">';
					html += '	<select class="form-control full-width" id="roomIdForm">';
					html += '		<option value="0">'+_MULTILANG.commonAll+'</option>';
					for(var i in data.roomList){
						var room = data.roomList[i];
						html += '			<option value="'+room.roomId+'">'+room.roomName+'</option>';
					}
					html += '	</select>';
					html += '</div>';
					(target).after(html);
		  		}
		  	}
		});
	}else{
		$("div#companyRoomInfoWrap").find(".room-id-form").remove();
		$("input[name=roomId]").val(0);
	}
}

function getSampleFile(){
	var param = {
		"companyId" : 0
	}
	$.ajax({
		type	: "POST",
		url		: "/excel/checkDisplayDefendancy",
		data  : JSON.stringify(param),
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			if(data.result === XHR_REQUEST_SUCCESS){
				excelSampleDownLoad('/excel/displaySampleDownload');
			}else{
				defaultAlert(data.msg,null,null,null);
			}
		}
	});
}


function removeDisplayList(){
	var paramArray = [];
	$("input[name=display_checkbox]").each(function(){
		if($(this).is(":checked")){
			var display = {
				"roomId"			: $(this).attr("room-id")
				,"displayId"		: $(this).attr("display-id")
			}
			paramArray.push(display);
		}
	});

	if(paramArray.length == 0){
		defaultAlert(_MULTILANG.displayNoSelected,null,null,null);
		return;
	}

	$.ajax({
		type	: "DELETE",
	  	url		: "/displays",
	  	data  : JSON.stringify(paramArray),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		defaultAlert(data.msg,null,function(){
	  			location.reload();
			},null);
	  	}
	});
}

function removeDisplay(roomId,displayId){

	var param = {
		"roomId" : roomId
		,"displayId" : displayId
	}

	$.ajax({
		type	: "DELETE",
	  	url		: "/display",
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


function sendMessageToDisplayListReset(){
	var displayList = new Array();
	$("input[name=display_checkbox]").each(function(){
		if($(this).is(":checked")){
			if($(this).attr("display-type-id") != 1 && $(this).attr("display-type-id") != 2){
				defaultAlert(_MULTILANG.displayOnlyMsg,null,null,null);
			}
			var display ={
					"displayId" : $(this).attr("display-id")
			}
			displayList.push(display);
		}
	});

	if(displayList.length == 0){
		defaultAlert(_MULTILANG.displayNoneDevice,null,null,null);
		return;
	}

	var message = {
		"header" : {
			"topic" : TOPIC_RESET
			,"lang" : getCookie("lang")
			,"accessToken" : getCookie("accessToken")
		},
		"body"	:  {
			"companyId"		: 0	//ManageSocketHandler에서 companyId가 필수로 코딩되어있어 임시 0으로 제공(사용x)
			,"displayList" 	: displayList
		}
	}

	$.ajax({
		type	: "POST",
		url		: "/display/reset",
		data  : JSON.stringify(message),
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			if(data.result === XHR_REQUEST_SUCCESS){
				defaultAlert(data.msg,null,function(){
				},null);
			}else{
				defaultAlert(data.msg,null,null,null);
			}
		}
	});
}
