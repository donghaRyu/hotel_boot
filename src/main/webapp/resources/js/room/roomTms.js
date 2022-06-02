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

/**
 * @author 김태경
 * @returns
 * @desc 객실정보 리스트 삭제
 */
function removeRoomList(){

	defaultConfirm(
	"객실 정보 삭제시 관련된 모든 데이터 (디스플레이, 디바이스)가 삭제 됩니다. 정말 삭제 하시겟습니까?"
	//확인
	,function(){
		var paramArray = [];
		$("input[name=room_checkbox]").each(function(){
			if($(this).is(":checked")){
				var room = {
					"roomId"			: $(this).attr("room-id")
					,"companyId"		: $(this).attr("company-id")
				}
				paramArray.push(room);
			}
		});
		if(paramArray.length == 0){
			defaultAlert(_MULTILANG.roomNoSelected,null,null,null);
			return;
		}
		$.ajax({
			type	: "DELETE",
		  	url		: "/rooms",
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
	//취소
	,function(){
		return;
	},null);
}

/**
 * @author 김태경
 * @param roomId
 * @param companyId
 * @returns
 * @desc 객실정보 삭제
 */
function removeRoom(roomId,companyId){
	defaultConfirm(
	"객실 정보 삭제시 관련된 모든 데이터 (디스플레이, 디바이스)가 삭제 됩니다. 정말 삭제 하시겟습니까?"
	//확인
	,function(){
		var param = {
				"roomId" : roomId
				,"companyId" : companyId
			}

			$.ajax({
				type	: "DELETE",
			  	url		: "/room",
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
	//취소
	,function(){
		return;
	},null);
}

function getCompanyPositionInfo(obj){
	if($(obj).val() == 0){
		//공간정보 input form 삭제 및  전송 폼 값 초기화
		$("#companyPositionInfoWrap .companyPositionForm").remove();
		$("input[name=roomBuildingTypeId").val(0);
		$("input[name=roomFloorTypeId").val(0);
		$("input[name=roomTypeId").val(0);
	}else{
		//요기서 그룹 검색 체크후 렌더링 처리 분기 (그룹 체크시 공간정보 불러오지 않음)
		var param = {
			"companyId" : $(obj).val()
		}
		$.ajax({
			type	: "POST",
			url		: "/room/position",
			data  : JSON.stringify(param),
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				if(data.result === XHR_REQUEST_SUCCESS){
					setCompanyPositionInfo(data);
				}else{
					defaultAlert(data.msg,null,function(){
						location.reload();
					},null);
				}
			}
		});
	}
}

function setCompanyPositionInfo(data){
	$("#companyPositionInfoWrap .companyPositionForm").remove();
	var html = '';
	html += '<div class="col-sm-2 search-form-cell companyPositionForm">';
	html += '	<select class="form-control full-width companyPositionForm" name="roomBuildingTypeForm" id="roomBuildingTypeForm">';
	html += '		<option value="0">'+_MULTILANG.roomBCode+'</option>';
	for(var i in data.roomBuildingTypeList){
		html += '<option value="'+data.roomBuildingTypeList[i].roomBuildingTypeId+'">'+data.roomBuildingTypeList[i].roomBuildingTypeName+'</option>';
	}

	html += '	</select>';
	html += '</div>';
	html += '<div class="col-sm-2 search-form-cell companyPositionForm">';
	html += '	<select class="form-control full-width" name="roomFloorTypeForm" id="roomFloorTypeForm">';
	html += '		<option value="0">'+_MULTILANG.roomFCode+'</option>';
	for(var i in data.roomFloorTypeList){
		html += '<option value="'+data.roomFloorTypeList[i].roomFloorTypeId+'">'+data.roomFloorTypeList[i].roomFloorTypeName+'</option>';
	}
	html += '	</select>';
	html += '</div>';
	html += '<div class="col-sm-2 search-form-cell companyPositionForm">';
	html += '	<select class="form-control full-width" name="roomTypeForm" id="roomTypeForm">';
	html += '		<option value="0">'+_MULTILANG.roomRCode+'</option>';
	for(var i in data.roomTypeList){
		html += '<option value="'+data.roomTypeList[i].roomTypeId+'">'+data.roomTypeList[i].roomTypeName+'</option>';
	}
	html += '	</select>';
	html += '</div>';

	$("#companyPositionInfoWrap").append(html);
}

function setRoomSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	$("input[name=companyId]").val($("#companyIdForm").val());

	if($("#companyIdForm").val() == 0){
		$("input[name=roomBuildingTypeId]").val(0);
		$("input[name=roomFloorTypeId]").val(0);
		$("input[name=roomTypeId]").val(0);
	}else{
		$("input[name=roomBuildingTypeId]").val($("#roomBuildingTypeForm").val());
		$("input[name=roomFloorTypeId]").val($("#roomFloorTypeForm").val());
		$("input[name=roomTypeId]").val($("#roomTypeForm").val());
	}
	searchFormSubmit("frm");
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

function hideCompanyListModal(){
	if(treeContext){
		treeContext.getTree().unselectAll();
		treeContext.getSelectedCompany(null);
	}
	$("div#companyIdModal").modal('hide');
}

function getSampleFile(){
	if(treeContext){
		var company = treeContext.getSelectedCompany();
		var param = {
			"companyId" : company.companyId
		}

		$.ajax({
			type	: "POST",
			url		: "/excel/checkRoomDefendancy",
			data  : JSON.stringify(param),
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				if(data.result === XHR_REQUEST_SUCCESS){
					excelSampleDownLoad(company,'/excel/roomSampleDownload',function(){
						hideCompanyListModal();
					});
				}else{
					defaultAlert(data.msg,null,null,null);
				}
			}
		});

	}
}

function getCookie(name) {
	var value = document.cookie.match('(^|;) ?' + name + '=([^;]*)(;|$)');
	return value? value[2] : null;
}
