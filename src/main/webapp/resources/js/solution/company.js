/**
 *
 */

/**
 * @author 김태경
 * @returns
 * @desc tree 캡슐화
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

	//커스텀 스크롤
	$(".organization-body").mCustomScrollbar({
		theme : "dark-thin", // 테마 적용
		mouseWheelPixels : 300, // 마우스휠 속도
		scrollInertia : 400 // 부드러운 스크롤 효과 적용
	});

	getCompanyList();

});

/**
 * @author 김태경
 * @param reloadFalg
 * @returns
 * @desc 조직도에 회사 트리 리스트를 렌더링 reloadFalg 가 없으면 새로 초기화 있으면 리렌더링
 */
function getCompanyList(){
	$.ajax({
		type : "GET"
		,url : "/companys/tree"
		,data : null
		,dataType : "json"
		,success : function(data, status, xhr) {
			if(data.result === XHR_REQUEST_SUCCESS){
				updateParentSelectOption(data);
				initTree(data);
			}
		}
	});
}
/**
 * @author 김태경
 * @param data
 * @returns
 * @desc 그룹 셀렉트 박스 옵션을 업데이트 한다.
 */
function updateParentSelectOption(data){
	if(data.companyList){
		var target = $("select#parentId");
		$(target).empty();
		var options = '<option value="0">'+_MULTILANG.companyRightRootGroup+'</option>';
		for(var i in data.companyList){
			options += '<option value="'+data.companyList[i].companyId+'">'+data.companyList[i].companyName+'</option>';
		}
		$(target).append(options);
	}
}
/**
 * @author 김태경
 * @param data
 * @returns
 * @desc 트리를 리스트를 업데이트 한다.
 */
function updateTree(data){
	if(treeContext.getTree()){
		treeContext.getTree().render(data.companyTreeList);
	}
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
	        ,dragAndDrop: true
		});
		tree.on('nodeDrop', function (e, companyId, parentId, companyOrder) {
			//var company = tree.getDataById(companyId);
			moveCompany(companyId,parentId,companyOrder);
		});

		tree.on('checkboxChange', function (e, $node, record, state) {
//			console.log("checkboxChange");
//			console.log(e);
//			console.log($node);
//			console.log(record);
//			console.log(state);
		});

		tree.on('select', function (e, node, id) {
			var company = tree.getDataById(id);
			treeContext.setSelectedCompany(company);
			renderCompanyInfoBody(company);

	    });

		tree.on('unselect', function (e, node, id) {
			treeContext.setSelectedCompany(null);
			emptyCompanyInfoBody();
	    });
		treeContext.setTree(tree);
		expendAll();
	}
}

function expendAll(){
	if(treeContext.getTree()){
		treeContext.getTree().expandAll();
	}
}
/**
 * @author 김태경
 * @returns
 * @desc 회사 객체를 받아서 input 에 렌더링 한다.
 */
function renderCompanyInfoBody(company){

	console.log(company);

	if(company){
		$(".companyInfo-body").find("#noData").hide();
		$("#companyInfo").find("input[name=companyId]").val(company.companyId);
		$("#companyInfo").find("input[name=groupOrder]").val(company.groupOrder);
		$("#companyInfo").find("input[name=companyOrder]").val(company.companyOrder);
		$("#companyInfo").find("input[name=companyDept]").val(company.companyDept);
		$("#companyInfo").find("input[name=companyName]").val(company.companyName);
		$("#companyInfo").find("input[name=companyCeoName]").val(company.companyCeoName);
		$("#companyInfo").find("input[name=companyTel]").val(company.companyTel);
		$("#companyInfo").find("input[name=companyZipCode]").val(company.companyZipCode);
		$("#companyInfo").find("input[name=companyAddress]").val(company.companyAddress);
		$("#companyInfo").find("input[name=companyAddressDetail]").val(company.companyAddressDetail);
		$("#companyInfo").find("input[name=companyBizNo]").val(company.companyBizNo);
		$("#companyInfo").find("input[name=companyFax]").val(company.companyFax);
		$("#companyInfo").find("input[name=companyUserName]").val(company.companyUserName);
		$("#companyInfo").find("input[name=companyUserPhone]").val(company.companyUserPhone);
		$("#companyInfo").find("input[name=companyUserEmail]").val(company.companyUserEmail);
		$("#companyInfo").find("select[name=iotUseYn]").val(company.iotUseYn).prop("selected", true);
		$("#companyInfo").find("select[name=parentId]").val(company.parentId).prop("selected", true);

		var contractDate = numberToDateYYYYMMDD(company.contractDate);
		var contractEndDate = numberToDateYYYYMMDD(company.contractEndDate);
		var registerDate = numberToDateYYYYMMDD(company.registerDate);
		var updateDate = numberToDateYYYYMMDD(company.updateDate);

		$("#companyInfo").find("input[name=contractDate]").val(contractDate);
		$("#companyInfo").find("input[name=contractEndDate]").val(contractEndDate);
		$("#companyInfo").find("select[name=companyStatus]").val(company.companyStatus).prop("selected", true);
		$("#companyInfo").find("input[name=registerDate]").val(registerDate);
		$("#companyInfo").find("input[name=updateDate]").val(updateDate);

		$(".companyInfo-header").find("span.title").text(_MULTILANG.companyRightHeader2);
		$("#companyInfo").find("button#updateCompanyButton").show();
		$("#companyInfo").find("button#addCompanyButton").hide();

		$(".companyInfo-body").find("#companyInfo").show();
	}
}

/**
 * @author 김태경
 * @returns
 * @desc input 값을 초기화 한다 ( 신규등록 )
 */
function emptyCompanyInfoBody(){

	$(".companyInfo-header").find("span.title").text(_MULTILANG.companyRightHeader1);
	$("#companyInfo").find("button#updateCompanyButton").hide();
	$("#companyInfo").find("button#addCompanyButton").show();
	$(".companyInfo-body").find("#companyInfo").hide();
	$(".companyInfo-body").find("#noData").show();
	$("#companyInfo").find("input[name=companyId]").val("0");
	$("#companyInfo").find("input[name=groupOrder]").val("0");
	$("#companyInfo").find("input[name=companyOrder]").val("0");
	$("#companyInfo").find("input[name=companyDept]").val("0");
	$("#companyInfo").find("input[name=companyName]").val("");
	$("#companyInfo").find("input[name=companyCeoName]").val("");
	$("#companyInfo").find("input[name=companyTel]").val("");
	$("#companyInfo").find("input[name=companyZipCode]").val("");
	$("#companyInfo").find("input[name=companyAddress]").val("");
	$("#companyInfo").find("input[name=companyAddressDetail]").val("");
	$("#companyInfo").find("input[name=companyBizNo]").val("");
	$("#companyInfo").find("input[name=companyFax]").val("");
	$("#companyInfo").find("input[name=companyUserName]").val("");
	$("#companyInfo").find("input[name=companyUserPhone]").val("");
	$("#companyInfo").find("input[name=companyUserEmail]").val("");
	$("#companyInfo").find("select[name=iotUseYn]").find("option:eq(0)").prop("selected", true);
	$("#companyInfo").find("select[name=parentId]").find("option:eq(0)").prop("selected", true);
	$("#companyInfo").find("input[name=contractDate]").val("");
	$("#companyInfo").find("input[name=contractEndDate]").val("");
	$("#companyInfo").find("select[name=companyStatus]").find("option:eq(0)").prop("selected", true);
	$("#companyInfo").find("input[name=registerDate]").val("");
	$("#companyInfo").find("input[name=updateDate]").val("");
}

/**
 * @author 김태경
 * @returns
 * @desc 신규등록시 선택된 회사를 해제 하고 input 박스를 비운다.
 */
function openNewAddCompanyLayer(){
	if(treeContext.getTree()){
		treeContext.getTree().unselectAll();
	}
	emptyCompanyInfoBody();

	$(".companyInfo-body").find("#noData").hide();
	$(".companyInfo-body").find("#companyInfo").show();
}

/**
 * @author 김태경
 * @returns
 * @desc 선택된 회사 정보를 가져와서 그룹셀렉트 박스에 값을 셋팅 해준다( 편의 기능 )
 */
function removeCompany(){

	var company = treeContext.getSelectedCompany();
	if(!company){
		defaultAlert(_MULTILANG.companyNoCompany,null,null,null);
	}else{
		defaultConfirm(
		_MULTILANG.companyDeleteConfirm
		//확인
		,function(){

			var param = {
				"companyId" : company.companyId
			}

			$.ajax({
				type	: "DELETE",
				url		: "/companys",
				data  : JSON.stringify(param),
				contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
				dataType	: "json",
				success	: function(data, status, xhr){
					if(data.result === XHR_REQUEST_SUCCESS){
						if(treeContext.getTree()){
							updateParentSelectOption(data);
							updateTree(data);
							treeContext.getTree().unselectAll();
							emptyCompanyInfoBody();
							treeContext.setSelectedCompany(null);
							expendAll();
							defaultNotice(_MULTILANG.companyDelete, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
						}
					}else{
						defaultAlert(data.msg,null,function(){
							location.reload();
						});
					}
				}
			});
		}
		//취소
		,function(){
			return;
		},null);
	}
}
/**
 * @author 김태경
 * @returns
 * @desc 회사 정보를 신규 등록 또는 그룹 등록
 */
function addCompany(){
	defaultConfirm(
		_MULTILANG.companyAddConfirm
		//확인
		,function(){
			var result = companyValidationCheck();
			if(result){
				var companyName = $("input[name=companyName]").val();
				var companyCeoName = $("input[name=companyCeoName]").val();
				var companyTel = $("input[name=companyTel]").val();
				var companyZipCode = $("input[name=companyZipCode]").val();
				var companyAddress = $("input[name=companyAddress]").val();
				var companyAddressDetail = $("input[name=companyAddressDetail]").val();
				var companyBizNo = $("input[name=companyBizNo]").val();
				var companyFax = $("input[name=companyFax]").val();
				var companyUserEmail = $("input[name=companyUserEmail]").val();
				var companyUserName = $("input[name=companyUserName]").val();
				var companyUserPhone = $("input[name=companyUserPhone]").val();
				var iotUseYn = $("select[name=iotUseYn]").val();
				var parentId = $("select[name=parentId]").val();
				var contractDate = $("input[name=contractDate]").val();
				var contractEndDate = $("input[name=contractEndDate]").val();
				var companyStatus = $("select[name=companyStatus]").val();

				var param = {
						"companyName" : companyName
						,"companyCeoName" : companyCeoName
						,"companyTel" : companyTel
						,"companyZipCode" : companyZipCode
						,"companyAddress" : companyAddress
						,"companyAddressDetail" : companyAddressDetail
						,"companyBizNo" : companyBizNo
						,"companyFax" : companyFax
						,"companyUserEmail" : companyUserEmail
						,"companyUserName" : companyUserName
						,"companyUserPhone" : companyUserPhone
						,"iotUseYn" : iotUseYn
						,"parentId" : parentId
						,"contractDate" : contractDate
						,"contractEndDate" : contractEndDate
						,"companyStatus" : companyStatus
				}

				$.ajax({
					type	: "POST",
					url		: "/companys",
					data  : JSON.stringify(param),
					contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
					dataType	: "json",
					success	: function(data, status, xhr){
						if(data.result === XHR_REQUEST_SUCCESS){
							if(treeContext.getTree()){
								updateParentSelectOption(data);
								updateTree(data);
								treeContext.getTree().unselectAll();
								emptyCompanyInfoBody();
								treeContext.setSelectedCompany(null);
								expendAll();
								defaultNotice(_MULTILANG.companyAdded, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
							}
						}else{
							defaultAlert(data.msg,null,function(){
								location.reload();
							});
						}
					}
				});
			}
		}
		//취소
		,function(){
			return;
		},null);
}


function moveCompany(companyId,parentId,companyOrder){

	var param = {
		"companyId" : companyId
		,"parentId" : isNull(parentId) ? 0 : parentId // 0은 루트
		,"companyOrder" :  companyOrder //순서
	}

	$.ajax({
		type	: "PUT",
		url		: "/companys/group",
		data  : JSON.stringify(param),
		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		dataType	: "json",
		success	: function(data, status, xhr){
			if(data.result === XHR_REQUEST_SUCCESS){
				if(treeContext.getTree()){
					updateParentSelectOption(data);
					updateTree(data);
					treeContext.getTree().unselectAll();
					emptyCompanyInfoBody();
					treeContext.setSelectedCompany(null);
					expendAll();
					defaultNotice(_MULTILANG.companyUpdated, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
				}
			}else{
				defaultAlert(data.msg,null,function(){
					location.reload();
				});
			}
		}
	});
}
/**
 * 내일 개발
 * @returns
 */
function updateCompany(){
	defaultConfirm(
	_MULTILANG.companyUpdateConfirm
	//확인
	,function(){
		var result = companyValidationCheck();
		if(result){

			var companyId = $("input[name=companyId]").val();
			var groupOrder = $("input[name=groupOrder]").val();
			var companyOrder = $("input[name=companyOrder]").val();
			var companyDept = $("input[name=companyDept]").val();

			if(!companyId){
				return;
			}
			if(!groupOrder){
				return;
			}
			if(!companyOrder){
				return;
			}
			if(!companyDept){
				return;
			}

			var companyName = $("input[name=companyName]").val();
			var companyCeoName = $("input[name=companyCeoName]").val();
			var companyTel = $("input[name=companyTel]").val();
			var companyZipCode = $("input[name=companyZipCode]").val();
			var companyAddress = $("input[name=companyAddress]").val();
			var companyAddressDetail = $("input[name=companyAddressDetail]").val();
			var companyBizNo = $("input[name=companyBizNo]").val();
			var companyFax = $("input[name=companyFax]").val();
			var companyUserEmail = $("input[name=companyUserEmail]").val();
			var companyUserName = $("input[name=companyUserName]").val();
			var companyUserPhone = $("input[name=companyUserPhone]").val();
			var iotUseYn = $("select[name=iotUseYn]").val();
			var parentId = $("select[name=parentId]").val();
			var contractDate = $("input[name=contractDate]").val();
			var contractEndDate = $("input[name=contractEndDate]").val();
			var companyStatus = $("select[name=companyStatus]").val();

			var param = {
					"companyId" : companyId
					,"groupOrder" : groupOrder
					,"companyOrder" : companyOrder
					,"companyDept" : companyDept
					,"companyName" : companyName
					,"companyCeoName" : companyCeoName
					,"companyTel" : companyTel
					,"companyZipCode" : companyZipCode
					,"companyAddress" : companyAddress
					,"companyAddressDetail" : companyAddressDetail
					,"companyBizNo" : companyBizNo
					,"companyFax" : companyFax
					,"companyUserEmail" : companyUserEmail
					,"companyUserName" : companyUserName
					,"companyUserPhone" : companyUserPhone
					,"iotUseYn" : iotUseYn
					,"parentId" : parentId
					,"contractDate" : contractDate
					,"contractEndDate" : contractEndDate
					,"companyStatus" : companyStatus
			}
			$.ajax({
				type	: "PUT",
				url		: "/companys",
				data  : JSON.stringify(param),
				contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
				dataType	: "json",
				success	: function(data, status, xhr){
					if(data.result === XHR_REQUEST_SUCCESS){
						if(treeContext.getTree()){
							updateParentSelectOption(data);
							updateTree(data);
							treeContext.getTree().unselectAll();
							emptyCompanyInfoBody();
							treeContext.setSelectedCompany(null);
							expendAll();
							defaultNotice(_MULTILANG.companyUpdated, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
						}
					}else{
						defaultAlert(data.msg,null,function(){});
					}
				}
			});
		}
	}
	//취소
	,function(){
		return;
	},null);
}

/**
 * @author 김태경
 * @returns
 * @desc 회사 등록폼 유효성 체크
 */
function companyValidationCheck(){

	var companyName = $("input[name=companyName]").val();
	var companyCeoName = $("input[name=companyCeoName]").val();
	var companyTel = $("input[name=companyTel]").val();
	var companyZipCode = $("input[name=companyZipCode]").val();
	var companyAddress = $("input[name=companyAddress]").val();
	var companyAddressDetail = $("input[name=companyAddressDetail]").val();
	var companyBizNo = $("input[name=companyBizNo]").val();
	var companyFax = $("input[name=companyFax]").val();
	var companyUserName = $("input[name=companyUserName]").val();
	var companyUserPhone = $("input[name=companyUserPhone]").val();
	var companyUserEmail = $("input[name=companyUserEmail]").val();
	var parentId = $("select[name=parentId]").val();
	var contractDate = $("input[name=contractDate]").val();
	var contractEndDate = $("input[name=contractEndDate]").val();
	var companyStatus = $("select[name=companyStatus]").val();

	if(isNull(companyName)){
		defaultAlert(_MULTILANG.companyCompanyWrong,null,function(){
			$("input[name=companyName]").focus();
		},null);
		return false;
	}

	if(isNull(companyCeoName)){
		defaultAlert(_MULTILANG.companyCeoWrong,null,function(){
			$("input[name=companyCeoName]").focus();
		},null);
		return false;
	}

	if(isNull(companyTel)){
		defaultAlert(_MULTILANG.companyTelWrong,null,function(){
			$("input[name=companyTel]").focus();
		},null);
		return false;
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,companyTel)){
		defaultAlert(_MULTILANG.companyTelWrong,null,function(){
			$("input[name=companyTel]").focus();
		},null);
		return false;
	}

	if(isNull(companyZipCode)){
		defaultAlert(_MULTILANG.companyZipWrong,null,function(){
			$("input[name=companyZipCode]").focus();
		},null);
		return false;
	}

	if(isNull(companyAddress)){
		defaultAlert(_MULTILANG.companyAddrWrong,null,function(){
			$("input[name=companyAddress]").focus();
		},null);
		return false;
	}

	if(isNull(companyAddressDetail)){
		defaultAlert(_MULTILANG.companyAddrdWrong,null,function(){
			$("input[name=companyAddressDetail]").focus();
		},null);
		return false;
	}

	if(isNull(companyBizNo)){
		defaultAlert(_MULTILANG.companyBiznoWrong,null,function(){
			$("input[name=companyBizNo]").focus();
		},null);
		return false;
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,companyBizNo)){
		defaultAlert(_MULTILANG.companyBiznoWrong,null,function(){
			$("input[name=companyBizNo]").focus();
		},null);
		return false;
	}

	if(isNull(companyFax)){
		defaultAlert(_MULTILANG.companyFaxWrong,null,function(){
			$("input[name=companyFax]").focus();
		},null);
		return false;
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,companyFax)){
		defaultAlert(_MULTILANG.companyFaxWrong,null,function(){
			$("input[name=companyFax]").focus();
		},null);
		return false;
	}

	if(isNull(companyUserName)){
		defaultAlert(_MULTILANG.companyManagerWrong,null,function(){
			$("input[name=companyUserName]").focus();
		},null);
		return false;
	}

	if(isNull(companyUserPhone)){
		defaultAlert(_MULTILANG.companyHpWrong,null,function(){
			$("input[name=companyUserPhone]").focus();
		},null);
		return false;
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,companyUserPhone)){
		defaultAlert(_MULTILANG.companyHpWrong,null,function(){
			$("input[name=companyUserPhone]").focus();
		},null);
		return false;
	}

	if(isNull(companyUserEmail)){
		defaultAlert(_MULTILANG.companyEmailWrong,null,function(){
			$("input[name=companyUserEmail]").focus();
		},null);
		return false;
	}

	if(!getRegExpResult(EMAIL_REGULAR_EXPRESSTION,companyUserEmail)){
		defaultAlert(_MULTILANG.companyEmailWrong,null,function(){
			$("input[name=companyUserEmail]").focus();
		},null);
		return false;
	}

	if(isNull(contractDate)){
		defaultAlert(_MULTILANG.companySdateWrong,null,function(){
			$("input[name=contractDate]").focus();
		},null);
		return false;
	}

	if(!getRegExpResult(DATE_EXPRESSION,contractDate)){
		defaultAlert(_MULTILANG.companySdateWrong,null,function(){
			$("input[name=contractDate]").focus();
		},null);
		return false;
	}


	if(isNull(contractEndDate)){
		defaultAlert(_MULTILANG.companyEdateWrong,null,function(){
			$("input[name=contractEndDate]").focus();
		},null);
		return false;
	}



	if(!getRegExpResult(DATE_EXPRESSION,contractEndDate)){
		defaultAlert(_MULTILANG.companyEdateWrong,null,function(){
			$("input[name=contractEndDate]").focus();
		},null);
		return false;
	}

	return true;
}

function moveRoomListPage(){
	if(isNull(treeContext.getSelectedCompany())){
		defaultAlert(_MULTILANG.companyNoCompany,null,null,null);
		return;
	}
	var compnayId = treeContext.getSelectedCompany().id;
	location.href="/rooms?companyId=" + compnayId;
}

function moveAccountListPage(){
	if(isNull(treeContext.getSelectedCompany())){
		defaultAlert(_MULTILANG.companyNoCompany,null,null,null);
		return;
	}
	var compnayId = treeContext.getSelectedCompany().id;
	location.href="/accounts?accountTypeId=2&companyId=" + compnayId;
}