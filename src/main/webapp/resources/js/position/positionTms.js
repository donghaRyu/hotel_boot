/**
 *
 */
$(document).ready(function(){



});
/**
 * @author 김태경
 * @param company
 * @returns
 * @desc 특정 companyId 로 등록된 공간정보를 가져와서 화면에 렌더링 한다.
 */
function getCompanyPositionInfoByCompanyId(company){
	if($(company).val() == ""){
		$("#roomBuildingTypeList").empty();
		$("#roomFloorTypeList").empty();
		$("#roomTypeList").empty();
		var html = '';
		html += '<tr>';
		html += '	<td colspan="5">'+_MULTILANG.positionsSelectCompany+'</td>';
		html += '</tr>';

		$("#roomBuildingTypeList").append(html);
		$("#roomFloorTypeList").append(html);
		$("#roomTypeList").append(html);
		return;
	}
	var companyId = $(company).val();

	var param = {
		"companyId" : companyId
	}
	$.ajax({
		type	: "POST",
	  	url		: "/position/info",
	  	data  : JSON.stringify(param),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		if(data.result === XHR_REQUEST_SUCCESS){
	  			renderCodes(data);
	  		}else{
	  			defaultAlert(data.msg,null,function(){
	  				//location.reload();
	  			},null);
	  		}
	  	}
	});
}

function renderCodes(obj){
	setRoomBuildingTypeList(obj.roomBuildingTypeList);
	setRoomFloorTypeList(obj.roomFloorTypeList);
	setRoomTypeList(obj.roomTypeList);
}

function setRoomBuildingTypeList(list){
	var target = $("#roomBuildingTypeList");
	$(target).empty();

	if(list && list.length > 0){
		var html = '';
		for(var i in list){
			html +='<tr id="'+list[i].roomBuildingTypeId+'">';
			html +='	<td class="code-input-td">';
			html +=' 		<input maxlength="10" name="typeCode" type="text" class="form-control" value="'+list[i].roomBuildingTypeCode+'" readonly>';
			html +='	</td>';
			html +=' 	<td class="code-input-td">';
			html +=' 		<input maxlength="10" name="typeName" type="text" class="form-control" value="'+list[i].roomBuildingTypeName+'">';
			html +='	</td>';
			html +=' 	<td class="code-date-td">'+numberToDateYYYYMMDD(list[i].registerDate)+'</td>';
			html +=' 	<td class="code-select-td">';
			html +=' 		<select name="useYn" aria-controls="dataTable" class="form-control">';
			html +=' 			<option '+(list[i].useYn === 'Y' ? 'selected' : '')+' value="Y">Y</option>';
			html +=' 			<option '+(list[i].useYn === 'N' ? 'selected' : '')+' value="N">N</option>';
			html +=' 		</select>';
			html +=' 	</td>';
			html +=' 	<td class="code-button-td">';
			html +=' 		<button class="btn btn-primary" onclick="javascript:updateCode(\'roomBuildingTypeList\','+list[i].roomBuildingTypeId+');">'+_MULTILANG.commonBtnUpdate+'<img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>';
			html +=' 		<button class="btn btn-warning" onclick="javascript:deleteCode(\'roomBuildingTypeList\','+list[i].roomBuildingTypeId+');">'+_MULTILANG.commonBtnDelete+'<img class="image_icon" src="/resources/images/icon/icon_delete_black.png"/></button>';
			html +=' 	</td>';
			html +='</tr>';
		}
	}else{
		var html = '';
		html += '<tr>';
		html += '	<td colspan="5">'+_MULTILANG.positionsNocode+'</td>';
		html += '</tr>';

	}
	$(target).append(html);
}


function setRoomFloorTypeList(list){
	var target = $("#roomFloorTypeList");
	$(target).empty();

	if(list && list.length > 0){
		var html = '';
		for(var i in list){
			html +='<tr id="'+list[i].roomFloorTypeId+'">';
			html +='	<td class="code-input-td">';
			html +=' 		<input maxlength="10" name="typeCode" type="text" class="form-control" value="'+list[i].roomFloorTypeCode+'" readonly>';
			html +='	</td>';
			html +=' 	<td class="code-input-td">';
			html +=' 		<input maxlength="10" name="typeName" type="text" class="form-control" value="'+list[i].roomFloorTypeName+'">';
			html +='	</td>';
			html +=' 	<td class="code-date-td">'+numberToDateYYYYMMDD(list[i].registerDate)+'</td>';
			html +=' 	<td class="code-select-td">';
			html +=' 		<select name="useYn" aria-controls="dataTable" class="form-control">';
			html +=' 			<option '+(list[i].useYn === 'Y' ? 'selected' : '')+' value="Y">Y</option>';
			html +=' 			<option '+(list[i].useYn === 'N' ? 'selected' : '')+' value="N">N</option>';
			html +=' 		</select>';
			html +=' 	</td>';
			html +=' 	<td class="code-button-td">';
			html +=' 		<button class="btn btn-primary" onclick="javascript:updateCode(\'roomFloorTypeList\','+list[i].roomFloorTypeId+');">'+_MULTILANG.commonBtnUpdate+'<img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>';
			html +=' 		<button class="btn btn-warning" onclick="javascript:deleteCode(\'roomFloorTypeList\','+list[i].roomFloorTypeId+');">'+_MULTILANG.commonBtnDelete+'<img class="image_icon" src="/resources/images/icon/icon_delete_black.png"/></button>';
			html +=' 	</td>';
			html +='</tr>';
		}
	}else{
		var html = '';
		html += '<tr>';
		html += '	<td colspan="5">'+_MULTILANG.positionsNocode+'</td>';
		html += '</tr>';

	}
	$(target).append(html);
}


function setRoomTypeList(list){
	var target = $("#roomTypeList");
	$(target).empty();

	if(list && list.length > 0){
		var html = '';
		for(var i in list){
			html +='<tr id="'+list[i].roomTypeId+'">';
			html +='	<td class="code-input-td">';
			html +=' 		<input maxlength="10" name="typeCode" type="text" class="form-control" value="'+list[i].roomTypeCode+'" readonly>';
			html +='	</td>';
			html +=' 	<td class="code-input-td">';
			html +=' 		<input maxlength="10" name="typeName" type="text" class="form-control" value="'+list[i].roomTypeName+'">';
			html +='	</td>';
			html +=' 	<td class="code-date-td">'+numberToDateYYYYMMDD(list[i].registerDate)+'</td>';
			html +=' 	<td class="code-select-td">';
			html +=' 		<select name="useYn" aria-controls="dataTable" class="form-control">';
			html +=' 			<option '+(list[i].useYn === 'Y' ? 'selected' : '')+' value="Y">Y</option>';
			html +=' 			<option '+(list[i].useYn === 'N' ? 'selected' : '')+' value="N">N</option>';
			html +=' 		</select>';
			html +=' 	</td>';
			html +=' 	<td class="code-button-td">';
			html +=' 		<button class="btn btn-primary" onclick="javascript:updateCode(\'roomTypeList\','+list[i].roomTypeId+');">'+_MULTILANG.commonBtnUpdate+'<img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>';
			html +=' 		<button class="btn btn-warning" onclick="javascript:deleteCode(\'roomTypeList\','+list[i].roomTypeId+');">'+_MULTILANG.commonBtnDelete+'<img class="image_icon" src="/resources/images/icon/icon_delete_black.png"/></button>';
			html +=' 	</td>';
			html +='</tr>';
		}
	}else{
		var html = '';
		html += '<tr>';
		html += '	<td colspan="5">'+_MULTILANG.positionsNocode+'</td>';
		html += '</tr>';

	}
	$(target).append(html);
}


/**
 * @author 김태경
 * @desc 코드의 이름과 사용 여부를 변경한다. 코드값을 변경 불가 하다.
 * @param id - 코드 플래그
 * @param codeId - 해당 코드의 시퀀스
 * @returns
 */
function updateCode(id,codeId){
	var companyId = $("select[name=companyId]").val();
	if(companyId == ""){
		defaultAlert(_MULTILANG.positionsSelectCompany,null,function(){
			$("select[name=companyId]").focus();
		},null);
		return;
	}

	var typeCode = $("#" + id).find("#" + codeId).find("input[name=typeCode]").val();
	var typeName = $("#" + id).find("#" + codeId).find("input[name=typeName]").val();
	var useYn = $("#" + id).find("#" + codeId).find("select[name=useYn]").val();



	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,typeCode)){
		defaultAlert(_MULTILANG.positionsNospaceC, null, function(){
			$("#" + id).find("#" + codeId).find("input[name=typeCode]").focus();
		}, null);
		return;
	}

	if(isNull(typeCode)){
		defaultAlert(_MULTILANG.positionsNotypecode, null, function(){
			$("#" + id).find("#" + codeId).find("input[name=typeCode]").focus();
		}, null);
		return;
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,typeName)){
		defaultAlert(_MULTILANG.positionsNospaceN, null, function(){
			$("#" + id).find("#" + codeId).find("input[name=typeName]").focus();
		}, null);
		return;
	}

	if(isNull(typeName)){
		defaultAlert(_MULTILANG.positionsNotypename, null, function(){
			$("#" + id).find("#" + codeId).find("input[name=typeName]").focus();
		}, null);
		return;
	}

	var url = "/position/";
	var param;

	switch (id) {
	case 'roomBuildingTypeList':
		url += 'roomBuildingTypeList';
		param = {
			"companyId" : companyId
			,"roomBuildingTypeName" : typeName
			,"useYn" : useYn
			,"roomBuildingTypeId" : codeId
		}
		break;
	case 'roomFloorTypeList':
		url += 'roomFloorTypeList';
		param = {
			"companyId" : companyId
			,"roomFloorTypeName" : typeName
			,"useYn" : useYn
			,"roomFloorTypeId" : codeId
		}
		break;
	case 'roomTypeList':
		url += 'roomTypeList';
		param = {
			"companyId" : companyId
			,"roomTypeName" : typeName
			,"useYn" : useYn
			,"roomTypeId" : codeId
		}
		break;
	default:
		break;
	}

	console.log(param);

	$.ajax({
		type	: "PUT",
	  	url		: url,
	  	data  : JSON.stringify(param),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		if(data.result === XHR_REQUEST_SUCCESS){
	  			defaultAlert(data.msg,null,function(){
	  				renderCodes(data);
	  			},null);
	  		}else{
	  			defaultAlert(data.msg,null,function(){
	  				//location.reload();
	  			},null);
	  		}
	  	}
	});
}

/**
 * @author 김태경
 * @desc 코드를 삭제한다. 참조되고있는 로우는 삭제불가능.
 * @param id - 코드 플래그
 * @param codeId - 해당 코드의 시퀀스
 * @returns
 */
function deleteCode(id,codeId){
	defaultConfirm(
	"해당 공간정보를 사용중인 객실정보도 삭제 됩니다. 정말 삭제 하시겟습니까?"
	//확인
	,function(){
		var companyId = $("select[name=companyId]").val();
		if(companyId == ""){
			defaultAlert(_MULTILANG.positionsSelectCompany,null,function(){
				$("select[name=companyId]").focus();
			},null);
			return;
		}

		var url = "/position/";
		var param;

		switch (id) {
		case 'roomBuildingTypeList':
			url += 'roomBuildingTypeList';
			param = {
				"roomBuildingTypeId" : codeId
				,"companyId" : companyId
			}
			break;
		case 'roomFloorTypeList':
			url += 'roomFloorTypeList';
			param = {
				"roomFloorTypeId" : codeId
				,"companyId" : companyId
			}

			break;
		case 'roomTypeList':
			url += 'roomTypeList';
			param = {
				"roomTypeId" : codeId,
				"companyId" : companyId
			}
			break;
		default:
			break;
		}

		$.ajax({
			type	: "DELETE",
		  	url		: url,
		  	data  : JSON.stringify(param),
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(data, status, xhr){
		  		if(data.result === XHR_REQUEST_SUCCESS){
		  			defaultAlert(data.msg,null,function(){
		  				renderCodes(data);
		  			},null);
		  		}else{
		  			defaultAlert(data.msg,null,function(){
		  				//location.reload();
		  			},null);
		  		}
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
 * @desc 코드를 추가한다. 중복 코드는 추가 불가.
 * @param id - 추가하고자하는 코드 플래그 값
 * @returns
 */
function addCode(id){
	var companyId = $("select[name=companyId]").val();
	if(companyId == ""){
		defaultAlert(_MULTILANG.positionsSelectCompany,null,function(){
			$("select[name=companyId]").focus();
		},null);
		return;
	}
	var typeCode = $("#" + id + "Wrap").find("input[name=addTypeCode]").val();
	var typeName = $("#" + id + "Wrap").find("input[name=addTypeName]").val();

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,typeCode)){
		defaultAlert(_MULTILANG.positionsNospaceC, null, function(){
			$("#" + id + "Wrap").find("input[name=addTypeCode]").focus();
		}, null);
		return;
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,typeName)){
		defaultAlert(_MULTILANG.positionsNospaceN, null, function(){
			$("#" + id + "Wrap").find("input[name=addTypeName]").focus();
		}, null);
		return;
	}

	if(isNull(typeCode)){
		defaultAlert(_MULTILANG.positionsNotypecode,null,function(){
			$("#" + id).find("input[name=addTypeCode]").focus();
		},null);
		return;
	}

	if(isNull(typeName)){
		defaultAlert(_MULTILANG.positionsNotypename,null,function(){
			$("#" + id).find("input[name=addTypeName]").focus();
		},null);
		return;
	}

	var url = "/position/";
	var param;

	switch (id) {
	case 'roomBuildingTypeList':
		url += 'roomBuildingTypeList';
		param = {
			"companyId": companyId
			,"roomBuildingTypeCode" : typeCode
			,"roomBuildingTypeName" : typeName
		}
		break;
	case 'roomFloorTypeList':
		url += 'roomFloorTypeList';
		param = {
			"companyId": companyId
			,"roomFloorTypeCode" : typeCode
			,"roomFloorTypeName" : typeName
		}
		break;
	case 'roomTypeList':
		url += 'roomTypeList';
		param = {
			"companyId": companyId
			,"roomTypeCode" : typeCode
			,"roomTypeName" : typeName
		}
		break;
	default:
		break;
	}

	$.ajax({
		type	: "POST",
	  	url		: url,
	  	data  : JSON.stringify(param),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		if(data.result === XHR_REQUEST_SUCCESS){
	  			defaultAlert(data.msg,null,function(){
	  				$("#" + id + "Wrap").find("input[name=addTypeCode]").val("");
	  				$("#" + id + "Wrap").find("input[name=addTypeName]").val("");
	  				renderCodes(data);
	  			},null);
	  		}else{
	  			defaultAlert(data.msg,null,function(){
	  				//location.reload();
	  			},null);
	  		}
	  	}
	});

}