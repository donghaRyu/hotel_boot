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
//	$("select#select_pageRow").change(function(e){
//		$("input[name=pageRow]").val(e.target.value);
//		searchFormSubmit("frm");
//	});
//	$("select#select_typeCode").change(function(e){
//		$("input[name=typeCode]").val(e.target.value);
//		searchFormSubmit("frm");
//	});
//	$("select#select_useYn").change(function (e) {
//		$("input[name=useYn]").val(e.target.value);
//		searchFormSubmit("frm");
//	});
//	$("input#input_searchText").keypress(function (e) {
//		if (e.which == 13){
//			$("input[name=searchText]").val(e.target.value);
//			searchFormSubmit("frm");
//		}
//	});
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

	$(document).keyup(function(e) {
	     if (e.keyCode == 27) { // escape key maps to keycode `27`

	    	 if($("#companyIdModal").css("display") === "block"){
	    		 hideCompanyListModal();
	    		 return false;
	    	 }
	     }
	});
});
function setThemeSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	$("input[name=companyId]").val($("#companyIdForm").val());
	searchFormSubmit("frm");
}



/**
 * @author 김태경
 * @param id - 이벤트가 일어난 해당 checkbox
 * @param companyTypeIdList - 이벤트가 일어난 해당 checkbox 의 허용 회사타입 리스트  ( 1,2,3 형태의 문자열 )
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

function moveToThemeAddPage(){
	if(treeContext){
		var company = treeContext.getSelectedCompany();
		//location.href="/theme?companyId=" + company.companyId;
		moveToPageWithReturnUrl("/theme?companyId=" + company.companyId);
	}
}

function removeTheme(themeId){
	if(isNull(themeId)) return;
	var param = {
		"themeId" : themeId
	}
	$.ajax({
 		type	: "DELETE",
 		url		: "/theme",
 		data  : JSON.stringify(param),
 		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
 		dataType	: "json",
 		success	: function(data, status, xhr){
 			if(data.result === XHR_REQUEST_SUCCESS){
 				defaultAlert(data.msg,null,function(){
 					moveToPageWithReturnUrl("/themes");
 				},null)
 			}else{
 				defaultAlert(data.msg,null,function(){
 					moveToPageWithReturnUrl("/themes");
 				},null);
 			}
 		}
 	});

}