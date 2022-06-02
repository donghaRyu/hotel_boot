/**arentI
 *
 */
$(document).ready(function(){
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
});

function setMenuSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	searchFormSubmit("frm");
}

function removeMenuConfirm(menuId){
	$.ajax({
		type	: "GET",
	  	url		: "/menu/children/" + menuId,
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		if(data.result === XHR_REQUEST_SUCCESS){
	  			//하위메뉴가 존재할 경우
	  			if(data.subMenuList.length > 0){
	  		  		defaultConfirm(
	  				"해당 메뉴의 하위 메뉴가 존재 합니다. 모두 삭제 하시겟습니까?"
	  				//확인
	  				,function(){
	  					removeMenu(menuId);
	  				}
	  				//취소
	  				,function(){
	  					return;
	  				},null);
	  			}else{
	  				removeMenu(menuId);
	  			}
	  		}
	  	}
	});
}

function removeMenu(menuId){
	$.ajax({
		type	: "DELETE",
	  	url		: "/menu/" + menuId,
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		if(data.result === XHR_REQUEST_SUCCESS){
				defaultAlert(data.msg,null,function(){
					location.reload(true);
				},null);
			}else{
				defaultAlert(data.msg,null,null,null);
			}
	  	}
	});
}