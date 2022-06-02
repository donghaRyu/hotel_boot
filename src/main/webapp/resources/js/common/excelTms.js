/**
 * @author 김태경
 * @param inputFile - 선택된 파일
 * @param uploadNameId -
 * @returns
 * @desc 파일 변경시 선택된 파일로 셋팅한다
 */
function setExecFileName(inputFile,uploadNameId){
	var filename;
	if(window.FileReader){
		filename = $(inputFile)[0].files[0].name;
	}else{
		filename = $(inputFile).val().split('/').pop().split('\\').pop();
	}
	//엑셀 파일 체크
	var fileFormat = filename.split(".");
    if (fileFormat.indexOf("xlsx") > -1 || fileFormat.indexOf("xls") > -1) {
    	$(inputFile).siblings('#' + uploadNameId).val(filename);
    } else {
    	defaultAlert(_MULTILANG.commonWrongFile,null,function(){
    		//$(inputFile).siblings('.uploadName').val(filename);
    	},null);
    }

}

/**
 * @author 김태경
 * @param excelFileName
 * @param formId
 * @param targetUrl
 * @returns
 * @desc 엑셀 업로드
 */
function excelUpload(excelFileName , formId, targetUrl){
	if(!$("input[name="+excelFileName+"]").val()){
		defaultAlert(_MULTILANG.roomNoExcel,null,function(){
			return;
    	},null);

	}else{
		var fileFormat = $("input[name="+excelFileName+"]").val().split(".");
		if (fileFormat.indexOf("xlsx") > -1 || fileFormat.indexOf("xls") > -1) {
			var excelFile = new FormData(document.getElementById(formId));
			$.ajax({
		        url: targetUrl,
		        data: excelFile,
		        processData: false,
		        contentType: false,
		        type: "POST",
		        success: function(data){
		        	defaultAlert(data.msg,null,function(){
	        			location.reload(true);
	        		},null);
		        }
		    });
	    } else {
	    	defaultAlert(_MULTILANG.commonWrongFile,null,function(){
	    		//$(inputFile).siblings('.uploadName').val(filename);
	    	},null);
	    }

	}
}
/**
 * @author 김태경
 * @returns
 * @desc 테이블 테이터 엑셀도 다운로드
 */
/*function excelDownLoad(){
	var orderName = $("#excelHeaderInfo").attr("orderName");
	var searchFormId = $("#excelHeaderInfo").attr("searchFormId");
	var saveFileName = $("#excelHeaderInfo").attr("saveFileName");

	var searchInfoObjectList = $("form[name=" + searchFormId + "]").serializeArray();
	var headerInfoObjectList = new Array();
	var searchInfoObject = {};

	if(searchInfoObjectList){
		$(searchInfoObjectList).each(function() {
			searchInfoObject[this.name] = this.value;
		});
	}

	$("#excelHeaderInfo").children(".excel-cell").each(function(index){
		var keyParam = $(this).attr("keyParam");
		var valueParam = $(this).attr("valueParam");

		var obj = {
			"index"	: index + ""
			,"keyParam" : keyParam
			,"valueParam" : valueParam
		}
		headerInfoObjectList.push(obj);
	});

	var param = {
		"orderName" : orderName
		,"searchInfoObject" : JSON.stringify(searchInfoObject)
		,"headerInfoObjectList" : JSON.stringify(headerInfoObjectList)
		,"saveFileName" : saveFileName
	}

    $.fileDownload(
    	"/excel/excelDownload"
    	,{
    		successCallback: function (url) {}
    	,httpMethod: 'POST'
        //,dataType:"json"
    	,data: param
    	,failCallback: function (responseHtml, url) {}
    	}
    );
}*/

function excelDownLoad(){
	$("#_excelForm").remove();
	var orderName = $("#excelHeaderInfo").attr("orderName");
	var searchFormId = $("#excelHeaderInfo").attr("searchFormId");
	var saveFileName = $("#excelHeaderInfo").attr("saveFileName");

	var searchInfoObjectList = $("form[name=" + searchFormId + "]").serializeArray();
	var headerInfoObjectList = new Array();
	var searchInfoObject = {};

	if(searchInfoObjectList){
		$(searchInfoObjectList).each(function() {
			searchInfoObject[this.name] = this.value;
		});
	}

	$("#excelHeaderInfo").children(".excel-cell").each(function(index){
		var keyParam = $(this).attr("keyParam");
		var valueParam = $(this).attr("valueParam");

		var obj = {
			"index"	: index + ""
			,"keyParam" : keyParam
			,"valueParam" : valueParam
		}
		headerInfoObjectList.push(obj);
	});

	var param = {
		"orderName" : orderName
		,"searchInfoObject" : JSON.stringify(searchInfoObject)
		,"headerInfoObjectList" : JSON.stringify(headerInfoObjectList)
		,"saveFileName" : saveFileName
	}
	html = '';
	html +='<form id="_excelForm" method="POST" action="/excel/excelDownload">';
	html +='	<input type="hidden" name="orderName" value='+param.orderName+'>';
	html +='	<input type="hidden" name="searchInfoObject" value=\''+param.searchInfoObject+'\'>';
	html +='	<input type="hidden" name="headerInfoObjectList" value=\''+param.headerInfoObjectList+'\'>';
	html +='	<input type="hidden" name="saveFileName" value='+param.saveFileName+'>';
	html +='</form>';
	$("body").append(html);
	$("#_excelForm").submit();
	if(typeof callback === "function"){
		callback();
	}
}

function excelSampleDownLoad(company,action,callback){
	$("#_excelForm").remove();

	var saveFileName = $("#excelSampleHeaderInfo").attr("saveFileName");
	var headerInfoObjectList = new Array();

	$("#excelSampleHeaderInfo").children(".excel-cell").each(function(index){
		var keyParam = $(this).attr("keyParam");
		var valueParam = $(this).attr("valueParam");
		var obj = {
			"keyParam" : keyParam
			,"valueParam" : valueParam
		}
		headerInfoObjectList.push(obj);
	});

	var param = {
		"headerInfoObjectList" : JSON.stringify(headerInfoObjectList)
		,"saveFileName" : saveFileName
		,"companyId"  : company.companyId
		,"companyName" : company.companyName
	}

	html = '';
	html +='<form id="_excelForm" method="POST" action="'+action+'">';
	html +='	<input type="hidden" name="headerInfoObjectList" value=\''+param.headerInfoObjectList+'\'>';
	html +='	<input type="hidden" name="saveFileName" value='+param.saveFileName+'>';
	html +='	<input type="hidden" name="companyId" value='+param.companyId+'>';
	html +='	<input type="hidden" name="companyName" value='+param.companyName+'>';
	html +='</form>';
	$("body").append(html);
	$("#_excelForm").submit();
	if(typeof callback === "function"){
		callback();
	}
}






