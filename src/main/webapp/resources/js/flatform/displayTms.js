/**
 *
 */
function TreeContext(){
	this.setTree = function(tree){
		this.tree = tree;
	};
	this.getTree = function(){
		return this.tree;
	};
	this.setSelectedCompany = function(company){
		this.company = company;
	}
	this.getSelectedCompany = function(){
		return this.company;
	}
}
var treeContext = new TreeContext();



$(document).ready(function(){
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

function setDisplaySearchForm(){

	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	$("input[name=companyId]").val($("#companyIdForm").val());
	$("input[name=displayTypeId]").val($("#displayTypeIdForm").val());

	if($("input[name=companyId]").val() != 0){
		$("input[name=roomId]").val($("#roomIdForm").val());
	}else{
		$("input[name=roomId]").val(0);
	}

	searchFormSubmit("frm");
}

function initRoomInfo(){

	var companyId = $("select#companyIdForm").val();
	if( companyId != 0 ){
		$.ajax({
			type	: "GET",
			url		: "/room/company/" + companyId,
		  	data  : null,
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(data, status, xhr){
		  		if(data.result === XHR_REQUEST_SUCCESS){
		  			$(".room-id-form").remove();

		  			var target = $("div#companyIdWrap");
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

function hideCompanyListModal(){
	if(treeContext){
		treeContext.getTree().unselectAll();
		treeContext.getSelectedCompany(null);
	}
	$("div#companyIdModal").modal('hide');
}

/**
 * @desc 자기 자신을 포함한 하위 그룹 가맹점 리스트 가져오기
 * @returns
 */
function openCompanyIdSelectLayer(){
	//사용 가능한 회사 리스트 가져오기
	if(treeContext.getTree()){
		$("div#companyIdModal").modal(
			{
				keyboard: false
				,backdrop : 'static'
			});
		return;
	}

	$.ajax({
		type	: "GET",
		url		: "/companys/tree",
		data  : null,
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			initTree(data)
			$("div#companyIdModal").modal(
				{
					keyboard: false
					,backdrop : 'static'
				});
		}
	});
}


/**
 * @author 김태경
 * @param data
 * @returns
 * @desc 트리를 초기화 한다.
 */
function initTree(data){
	if(data.companyTreeList){
		var	tree = $('#tree').tree({
			dataSource: data.companyTreeList
			,primaryKey: 'id'
			,cascadeSelection: false
			,icons: {
				expand: '<i class="material-icons">add</i>',
				collapse: '<i class="material-icons">remove</i>'
			}
	        ,uiLibrary: 'materialdesign'
	        ,selectionType: 'single' //single,multiple
		}).expandAll();

		tree.on('select', function (e, node, id) {
			var company = tree.getDataById(id);
			if(treeContext){
				treeContext.setSelectedCompany(company);
			}
	    });
		treeContext.setTree(tree);
	}
}


function getSampleFile(){
	if(treeContext){
		var company = treeContext.getSelectedCompany();

		var param = {
			"companyId" : company.companyId
		}

		$.ajax({
			type	: "POST",
			url		: "/excel/checkDisplayDefendancy",
			data  : JSON.stringify(param),
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				if(data.result === XHR_REQUEST_SUCCESS){
					excelSampleDownLoad(company,'/excel/displaySampleDownload',function(){
						hideCompanyListModal();
					});
				}else{
					defaultAlert(data.msg,null,null,null);
				}
			}
		});
	}

}

function removeDisplayList(){
	var paramArray = [];

	$("input[name=display_checkbox]").each(function(){
		if($(this).is(":checked")){
			var display = {
				"companyId"			: $(this).attr("company-id")
				,"roomId"			: $(this).attr("room-id")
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

function removeDisplay(companyId,roomId,displayId){

	var param = {
		"companyId" : companyId
		,"roomId" : roomId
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