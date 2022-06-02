/**
 *
 */

function TreeContext(){
	this.setTreeData = function(tree){
		this.tree = tree;
	};
	this.getTreeData = function(){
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
	$(".organization-body").mCustomScrollbar({
		theme : "dark-thin", // 테마 적용
		mouseWheelPixels : 300, // 마우스휠 속도
		scrollInertia : 400 // 부드러운 스크롤 효과 적용
	});

	getCompanyList();
//	initTree();

	$('#open1').on('click', function() {
		$('#basic').data('simple-tree').openByID("1");
	});
	$('#close1').on('click', function() {
		$('#basic').data('simple-tree').closeByID("1");
	});
});

/**
 * @author 김태경
 * @param reloadFalg
 * @returns
 * @desc 조직도에 회사 트리 리스트를 렌더링 reloadFalg 가 없으면 새로 초기화 있으면 리렌더링
 */
function getCompanyList(reloadFalg){
	$.ajax({
		type : "GET"
		,url : "/companys"
		,data : null
		,dataType : "json"
		,success : function(result, status, xhr) {
			updateParentSelectOption(result);
			if(reloadFalg){
				updateTree(result);
			}else{
				initTree(result);
			}
		}
	});
}
/**
 * @author 김태경
 * @param data
 * @returns
 * @desc 그룹
 */
function updateParentSelectOption(data){
	if(data.companyList){
		var target = $("select#parentId");
		$(target).empty();
		var options = '<option value="0">미지정</option>';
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
	if(treeContext.getTreeData()){
		treeContext.getTreeData().render(data.companyTreeList);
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
		var tree = $('#tree').tree({
			dataSource: data.companyTreeList
//			dataSource: '/companyList'
//			,autoLoad: true
			,primaryKey: 'id'
			,cascadeSelection: false
			,icons: {
				expand: '<i class="material-icons">add</i>',
				collapse: '<i class="material-icons">remove</i>'
			}
//	        ,width: 500
	        ,uiLibrary: 'materialdesign'
//	        ,checkboxes: true
	        ,selectionType: 'single' //single,multiple
	        ,dragAndDrop: true
	        ,initialized: function (e) {
	            console.log('initialized is fired.');
	        }
	        ,dataBound: function (e){
	        	console.log('dataBound is fired.');
	        }
	        ,dataBinding: function (e) {
	        	console.log('dataBinding is fired.');
	        }
		});
		tree.on('nodeDrop', function (e, id, parentId, orderNumber) {
//			console.log("nodeDrop");
//			console.log(e);
//			console.log(id);
//			console.log(parentId);
//			console.log(orderNumber);
//			var company = tree.getDataById(id);
//			console.log(company);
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
			//stopClickEventBubbling(e);
			treeContext.setSelectedCompany(company);
			renderCompanyInfoBody();
	    });

		tree.on('unselect', function (e, node, id) {
			var company = tree.getDataById(id);
			treeContext.setSelectedCompany(null);
			emptyCompanyInfoBody();
	    });

		treeContext.setTreeData(tree);

	}
}

/**
 * @author 김태경
 * @returns
 * @desc
 */
function renderCompanyInfoBody(){
	var company = treeContext.getSelectedCompany();
	if(company){
		$(".companyInfo-body").find("#noData").hide();
		$("#companyInfo").find("input[name=companyId]").val(company.companyId);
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
		$("#companyInfo").find("select[name=typeCode]").val(company.typeCode).prop("selected", true);
		$("#companyInfo").find("select[name=parentId]").val(company.companyId).prop("selected", true);

		var contractDate = moment.unix(Number(company.contractDate)/1000).format("YYYY-MM-DD");
		var contractEndDate = moment.unix(Number(company.contractEndDate)/1000).format("YYYY-MM-DD");
		var registerDate = moment.unix(Number(company.registerDate)/1000).format("YYYY-MM-DD");
		var updateDate = moment.unix(Number(company.updateDate)/1000).format("YYYY-MM-DD");

		$("#companyInfo").find("input[name=contractDate]").val(contractDate);
		$("#companyInfo").find("input[name=contractEndDate]").val(contractEndDate);
		$("#companyInfo").find("select[name=companyStatus]").val(company.companyStatus).prop("selected", true);
		$("#companyInfo").find("input[name=registerDate]").val(registerDate);
		$("#companyInfo").find("input[name=updateDate]").val(updateDate);

		$(".companyInfo-header").find("span.title").text("가맹점 정보 수정");
		$("#companyInfo").find("button#updateCompanyButton").show();
		$("#companyInfo").find("button#addCompanyButton").hide();

		$(".companyInfo-body").find("#companyInfo").show();

	}
}

function emptyCompanyInfoBody(){
	$(".companyInfo-header").find("span.title").text("가맹점 정보 입력");
	$("#companyInfo").find("button#updateCompanyButton").hide();
	$("#companyInfo").find("button#addCompanyButton").show();

	$(".companyInfo-body").find("#companyInfo").hide();
	$(".companyInfo-body").find("#noData").show();
	$("#companyInfo").find("input[name=companyId]").val("0");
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
	$("#companyInfo").find("select[name=typeCode]").val("COM001").prop("selected", true);
	$("#companyInfo").find("select[name=parentId]").val("0").prop("selected", true);
	$("#companyInfo").find("input[name=contractDate]").val("");
	$("#companyInfo").find("input[name=contractEndDate]").val("");
	$("#companyInfo").find("select[name=companyStatus]").val("A").prop("selected", true);
	$("#companyInfo").find("input[name=registerDate]").val("");
	$("#companyInfo").find("input[name=updateDate]").val("");
}

function openNewAddCompanyLayer(){
	var tree = treeContext.getTreeData();
	tree.unselectAll();
	emptyCompanyInfoBody();
	$(".companyInfo-body").find("#noData").hide();
	$(".companyInfo-body").find("#companyInfo").show();
}

function openAddCompanyLayer(){
	var company = treeContext.getSelectedCompany();

	if(!company){
		defaultAlert("그룹이 선택되지 않았습니다.",null,null,null);
	}else{
		emptyCompanyInfoBody();
		$(".companyInfo-body").find("#noData").hide();
		$("#companyInfo").find("select[name=parentId]").val(company.companyId).prop("selected", true);
		$(".companyInfo-body").find("#companyInfo").show();
	}

}




/**
 * @author 김태경
 * @desc 메뉴 array 를 tree로 변환해서 리턴한다. (미사용)
 * @param arr
 * @returns
 */
function convertCompanyTree(arr) {
	var tree = [],
	mappedArr = {},
	arrElem,
	mappedElem;

	for(var i = 0, len = arr.length; i < len; i++) {
		arr[i]["text"] = arr[i].companyName;
		arr[i]["primaryKey"] = arr[i].companyId;
		arr[i]["checked"] = false;
		arr[i]["hasChildren"] = false;
		arr[i]["isGroup"] = false;
		arr[i]["imageCssClass"] = 'fas fa-building';
		arrElem = arr[i];
		mappedArr[arrElem.companyId] = arrElem;
		mappedArr[arrElem.companyId]['children'] = [];
	}

	for (var id in mappedArr) {
		if (mappedArr.hasOwnProperty(id)) {
			//children 객체
			mappedElem = mappedArr[id];
			if (mappedElem.parentId) {
				mappedArr[mappedElem['parentId']]["hasChildren"] = true;
				mappedArr[mappedElem['parentId']]["isGroup"] = true;
				mappedArr[mappedElem['parentId']]["imageCssClass"] = 'fas fa-sitemap';
				mappedArr[mappedElem['parentId']]['children'].push(mappedElem);
			}else {
				tree.push(mappedElem);
			}
		}
	}
	return tree;
}

/**
 * @author 김태경
 * @returns
 * @desc 회사정보를 등록 또는 수정한다.
 */
function addCompany(){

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
		var typeCode = $("select[name=typeCode]").val();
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
				,"typeCode" : typeCode
				,"parentId" : parentId
				,"contractDate" : contractDate
				,"contractEndDate" : contractEndDate
				,"companyStatus" : companyStatus
		}

		if(param){
			$.ajax({
				type	: "POST",
				url		: "/company",
				data  : JSON.stringify(param),
				contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
				dataType	: "json",
				success	: function(data, status, xhr){


					console.log(data);

					if(data.result === XHR_REQUEST_SUCCESS){

						var tree = treeContext.getTreeData();
						if(tree){

							//getCompanyList('reload');
							var parent = tree.getDataById(data.company.parentId);
							tree.addNode(data.company, parent, data.company.companyOrder);
							treeContext.setSelectedCompany(null);
							emptyCompanyInfoBody();
							defaultNotice("가맹점이 추가 되었습니다.", "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
							return;
						}
					}else{
						defaultAlert(data.msg,null,function(){
							location.reload();
						});
					}

//					defaultAlert(data.msg,null,function(){
//						location.reload();
//					});
				}
			});
		}
	}
}


function updateCompany(){
	companyValidationCheck();

	var result = companyValidationCheck();

	if(result){

		var companyId = $("input[name=companyId").val();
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
		var typeCode = $("select[name=typeCode]").val();
		var parentId = $("select[name=parentId]").val();
		var contractDate = $("input[name=contractDate]").val();
		var contractEndDate = $("input[name=contractEndDate]").val();
		var companyStatus = $("select[name=companyStatus]").val();

		var param = {
				"companyId" : companyId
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
				,"typeCode" : typeCode
				,"parentId" : parentId
				,"contractDate" : contractDate
				,"contractEndDate" : contractEndDate
				,"companyStatus" : companyStatus
		}

		$.ajax({
			type	: "PUT",
			url		: "/company",
			data  : JSON.stringify(param),
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				defaultAlert(data.msg,null,function(){
					location.reload();
				});
			}
		});
	}
}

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
	var typeCode = $("select[name=typeCode]").val();
	var parentId = $("select[name=parentId]").val();
	var contractDate = $("input[name=contractDate]").val();
	var contractEndDate = $("input[name=contractEndDate]").val();
	var companyStatus = $("select[name=companyStatus]").val();

	if(isNull(companyName)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyName]").focus();
		},null);
		return false;
	}

	if(isNull(companyCeoName)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyCeoName]").focus();
		},null);
		return false;
	}

	if(isNull(companyTel)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyTel]").focus();
		},null);
		return false;
	}

	if(isNull(companyZipCode)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyZipCode]").focus();
		},null);
		return false;
	}

	if(isNull(companyAddress)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyAddress]").focus();
		},null);
		return false;
	}

	if(isNull(companyAddressDetail)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyAddressDetail]").focus();
		},null);
		return;
	}

	if(isNull(companyBizNo)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyBizNo]").focus();
		},null);
		return false;
	}

	if(isNull(companyFax)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyFax]").focus();
		},null);
		return false;
	}

	if(isNull(companyUserName)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyUserName]").focus();
		},null);
		return false;
	}

	if(isNull(companyUserPhone)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyUserPhone]").focus();
		},null);
		return false;
	}

	if(isNull(companyUserEmail)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=companyUserEmail]").focus();
		},null);
		return false;
	}

	if(isNull(typeCode)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("select[name=typeCode]").focus();
		},null);
		return false;
	}

	if(isNull(parentId)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("select[name=parentId]").focus();
		},null);
		return false;
	}

	if(isNull(contractDate)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=contractDate]").focus();
		},null);
		return false;
	}

	if(isNull(contractEndDate)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("input[name=contractEndDate]").focus();
		},null);
		return false;
	}

	if(isNull(companyStatus)){
		defaultAlert(_PROPERTIE_pate_company_requiredField,null,function(){
			$("select[name=companyStatus]").focus();
		},null);
		return false;
	}

	return true;
}
