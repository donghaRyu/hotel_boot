/**
 *
 */
$(document).ready(function(){
	$("ul#sortable").sortable({
		cancel: ".disable-sort-item"
		,cursor : 'move'
		,opacity : 0.5
    	,start: function(e, ui){

    	}
    	,stop: function(e, ui){

    	}
    	,update: function(e, ui){
    		console.log(ui.item.index() + 1);
    		$("input[name=menuOrderId]").val(ui.item.index() + 1);
    	}
    });
});


/**
 * @author 김태경
 * @param obj
 * @returns
 * @desc 메뉴 등록 페이지에서 사용
 */
function changeMenuType(obj){
	var type = $(obj).val();
	if(type === "main"){
		setMainType();
	}else{
		setSubType();
	}
}

//서브 메뉴 값 초기화
function setMainType(){
	$("div#menu-type-config-div div.sub-type").hide();
	$("input[name=menuLink]").attr("disabled",true);
	$("select[name=parentId]").attr("disabled",true);
	$("input[name=menuOrderId]").attr("disabled",true);
}

//서브 메뉴 값 셋팅
function setSubType(){
	$("div#menu-type-config-div div.sub-type").show();
	$("input[name=menuLink]").attr("disabled",false);
	$("select[name=parentId]").attr("disabled",false);
	$("input[name=menuOrderId]").attr("disabled",false);
	$("input[name=menuOrderId]").val($("ul#sortable li.active").index() + 1);
}

/**
 * @author 김태경
 * @param obj
 * @returns
 * @desc 서브 메뉴 수정에서 사용
 */
function changeParentMenu(obj){
	var menuId = $(obj).val();
	$.ajax({
		type	: "GET",
	  	url		: "/menu/children/" + menuId,
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		if(data.result === XHR_REQUEST_SUCCESS){
	  			setSubMenuList(data.subMenuList , menuId);
	  		}
	  	}
	});
}

function setSubMenuList(subMenuList , menuId){
	var html = '';
	for(var i in subMenuList){
		var cls = subMenuList[i].menuId != $("input[name=menuId]").val() ? 'disable-sort-item':'active';
		html += '<li class="list-group-item '+cls+'">'+subMenuList[i].name+'</li>'
	}

	$("ul#sortable li").remove();
	$("ul#sortable").append(html);
	if($("ul#sortable li.active").length === 0){
		$("ul#sortable").append('<li class="list-group-item active">메 뉴</li>');
	}

	$("ul#sortable").sortable({
		cancel: ".disable-sort-item"
		,cursor : 'move'
		,opacity : 0.5
    	,start: function(e, ui){

    	}
    	,stop: function(e, ui){

    	}
    	,update: function(e, ui){
    		console.log(ui.item.index() + 1);
    		$("input[name=menuOrderId]").val(ui.item.index() + 1);
    	}
    });
	setSubType();
}

function openCompanyIdSelectModal(){
	//사용 가능한 회사 리스트 가져오기
	$("div#companyIdModal").modal(
		{
			keyboard: false
			,backdrop : 'static'
		});
	return;
}

function hideCompanyListModal(){
	$("div#companyIdModal").modal('hide');
}

function checkedCompanyUser() {
	//가맹점 회원 check 시
	if($("div#accountTypeIdCheckBox input[id=2]:checkbox").is(":checked")){
		openCompanyIdSelectModal();
	}else{
		updateCheckList();
	}
}

function updateCheckList(){
	var accountTypeIdCheckList = [];
	var companyIdCheckList = [];
	$("div#accountTypeIdCheckBox input[type=checkbox]").each(function(){
		if($(this).prop("checked")){
			accountTypeIdCheckList.push($(this).attr("id"));
		}
		
	});
	//가맹점 회원 check 시
	if($("div#accountTypeIdCheckBox input[id=2]:checkbox").is(":checked")){
		$("div#companyIdCheckBox input[type=checkbox]").each(function(){
			if($(this).prop("checked")){
				companyIdCheckList.push($(this).attr("id"));
			}
		});
	}
	//통합관리자 check 시 companyId default 값인 0을 넣어줌
	if($("div#accountTypeIdCheckBox input[id=1]:checkbox").is(":checked")){
		companyIdCheckList.push("0");	
	}
	$("input[name=accountTypeIdList]").val(accountTypeIdCheckList.toString());
	$("input[name=companyIdList]").val(companyIdCheckList.toString());
}

function modifyMenu(){
	var form = $("#menuForm").serializeObject();
	var type = $("input[name=menuId]").val() != 0 ?  "PUT" : "POST";

	if(isNull(form.nameDefault)){
		defaultAlert("메뉴명 기본 입력이 바르지 않습니다.",null,function(){
			$("input[name=nameDefault]").focus();
		},null);
		return false;
	}

	if(isNull(form.nameKo)){
		defaultAlert("메뉴명 한국어 입력이 바르지 않습니다.",null,function(){
			$("input[name=nameKo]").focus();
		},null);
		return false;
	}

	if(isNull(form.nameUs)){
		defaultAlert("메뉴명 영어 입력이 바르지 않습니다.",null,function(){
			$("input[name=nameUs]").focus();
		},null);
		return false;
	}

	if(isNull(form.nameCn)){
		defaultAlert("메뉴명 중국어 입력이 바르지 않습니다.",null,function(){
			$("input[name=nameCn]").focus();
		},null);
		return false;
	}

	if(isNull(form.nameJp)){
		defaultAlert("메뉴명 일본어 입력이 바르지 않습니다.",null,function(){
			$("input[name=nameJp]").focus();
		},null);
		return false;
	}


	if($("input#menuLink").length && !$("input#menuLink").prop("disabled")){
		if(isNull(form.menuLink)){
			defaultAlert("링크 입력이 바르지 않습니다.",null,function(){
				$("input#menuLink").focus();
			},null);
			return false;
		}
	}

	$.ajax({
		type	: type,
	  	url		: "/menu",
	  	data  : JSON.stringify(form),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		console.log(data);
	  		if(data.result === XHR_REQUEST_SUCCESS){
	  			defaultAlert(data.msg,null,function(){
	  				moveToReutrnUrl();
	  			},null);
	  		}else{
	  			defaultAlert(data.msg,null,function(){
	  				moveToReutrnUrl();
	  			},null);
	  		}
	  	}
	});
}
