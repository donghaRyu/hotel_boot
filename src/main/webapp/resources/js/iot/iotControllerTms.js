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
			url		: "/excel/checkIotControllerDefendency",
			data  : JSON.stringify(param),
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				if(data.result === XHR_REQUEST_SUCCESS){
					excelSampleDownLoad(company,'/excel/iotControllerSampleDownload',function(){
						hideCompanyListModal();
					});
				}else{
					defaultAlert(data.msg,null,null,null);
				}
			}
		});
	}

}

function setIotControllerSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=searchText]").val($("#searchTextForm").val());
	$("input[name=companyId]").val($("#companyIdForm").val());

	searchFormSubmit("frm");
}

// 단일 삭제
function removeIotController(target){

	var param = {
		"companyId" : $(target).attr("company-id")
		,"roomId"	: $(target).attr("room-id")
		,"iotControllerId" : $(target).attr("iotController-id")
	}

	$.ajax({
		type	: "DELETE",
	  	url		: "/iot/controller",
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
function removeIotControllerList(){
	var paramArray = [];

	$("input[name=iot_checkbox]").each(function(){
		if($(this).is(":checked")){
			var iotController = {
				"companyId"			: $(this).attr("company-id")
				,"roomId"			: $(this).attr("room-id")
				,"iotControllerId"	: $(this).attr("iotController-id")
			}
			paramArray.push(iotController);
		}
	});

	if(paramArray.length == 0){
		defaultAlert(_MULTILANG.iotNoDelete,null,null,null);
		return;
	}
	$.ajax({
		type	: "DELETE",
	  	url		: "/iot/controllers",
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