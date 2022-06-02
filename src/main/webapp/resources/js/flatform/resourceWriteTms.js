$(document).ready(function(){

});

/**
 * @author 김태경
 * @returns
 * @desc 제이쿼리fileupload 라이브러리 fileupload input에 바인딩 한다. 바인딩된 옵션과 콜백 함수를 제외한 나머지 프로세스들은 jquery.fileupload-ui.js 에 정의돈 옵션과 함수들로 실행된다.
 */
$(function() {
	$('#fileupload').fileupload({
		url : "/resource/write"
		,singleFileUploads: false
		,multipart: true
		,limitMultiFileUploadSize : 1000000000
		,acceptFileTypes: /(\.|\/)(gif|jpe?g|png|mp4)$/i
	})
	.bind('fileuploadadd', function (e, data) {
		var $this = $(this);
		var that = $this.data('blueimp-fileupload') || $this.data('fileupload');
		var options = that.options;

		if(data.files[0].size > options.limitMultiFileUploadSize){
			defaultAlert(_MULTILANG.resourceWriteSizeOver,null,null,null);
			return false;
		}

		var totalSize = 0;
		for(var i in data.originalFiles){
			totalSize += data.originalFiles[i].size;
		}

		if(totalSize > options.limitMultiFileUploadSize){
			defaultAlert(_MULTILANG.resourceWriteSizeOver,null,null,null);
			return false;
		}

		var uploadedFileNameList = new Array();

		$("tbody.files").find("tr").each(function(){
			var _id = $(this).attr("id");
			if(!isNull(_id)){
				uploadedFileNameList.push(_id);
			}
		});

		for(var i in data.files){
			var _fileName = data.files[i].name;

			for(var i in uploadedFileNameList){
				if(_fileName === uploadedFileNameList[i]){
					defaultAlert(_MULTILANG.resourceWriteExistsFileName,null,null,null);
					return false;
				}
			}
		}

		defaultNotice(_MULTILANG.resourceWriteFilesAdded, "blue", "right", 5000, null, {x: 'right', y: 'top'} , null);
		//$("div.dragImageWrap").hide();

	})
	.bind('fileuploadsubmit', function (e, data) {

		console.log(data);

		//input 값을 체크하여 required 일 경우 값이 없으면 업로드를 하지 않는다.
	    var inputs = data.context.find(':input');

	    //파일 이름 미입력 체크
	    if (inputs.filter(function () {
	            return !this.value && $(this).prop('required');
	        }).first().focus().length) {
	        data.context.find('button').prop('disabled', false);
	        defaultNotice(_MULTILANG.resourceWriteInputFileName, "red", "right", 5000, null, {x: 'right', y: 'top'} , null);
	        //$.toaster({ message : _MULTILANG.resourceWriteNoFileName, title : _MULTILANG.resourceWriteInputFileName, priority : 'danger', timeout : 100000 });
	        return false;
	    }

	    var resourceTypeIdArr = [];
	    for(var i in inputs){
	    	if(inputs[i].name === "resourceTypeId"){
	    		resourceTypeIdArr.push(inputs[i].value);
	    	}
	    }

	    //동영상 파일일 경우 센터 타입으로 제한. V009
//	    for(var i in data.files){
//	    	if(data.files[i].type === "video/mp4" && resourceTypeIdArr[i] != 9){
//	    		data.context.find('button').prop('disabled', false);
//	    		$.toaster({ message : '동영상 파일은 센터 타입으로 업로드 가능 합니다.', title : '파일업로드 실패', priority : 'danger', timeout : 300000 });
//	 	        return false;
//	    	}
//	    }

	   	var paramArray = {};

	    data.files.forEach(function(file) {
	    	var companyId = $('[id="'+file.name+'"]').find("select[name=companyId]").val();
	    	var resourceTypeId = $('[id="'+file.name+'"]').find("select[name=resourceTypeId]").val();
			var resourceNameOrigin = file.name;
			var resourceAlias = $('[id="'+file.name+'"]').find("input[name=resourceAlias]").val();
			var typeCode = $('[id="'+file.name+'"]').find("input[name=typeCode]").val();
			var resourceLangType = $('[id="'+file.name+'"]').find("select[name=resourceLangType]").val();


			var param = {
				"companyId" : companyId
				,"resourceTypeId" : resourceTypeId
				,"resourceNameOrigin" : resourceNameOrigin
				,"resourceAlias" : resourceAlias
				,"typeCode" : typeCode
				,"resourceLangType" : resourceLangType
			}
			paramArray[file.name] = param;
	    });
	    data.formData = {
	    	"formData" : JSON.stringify(paramArray)
	    };
	});

});

/**
 * @author 김태경
 * @returns
 * @desc 리소스 등록 시 체크박스 선택된 리소스 일괄 회사 적용
 */
function companyIdSelectCheckedItem(){
	$("tr.resourceList").each(function(){
		if($(this).find("input[name=resource_checkbox]").is(":checked")){
			var val = $("select[name=companyIdForCheckBox]").val();
			$(this).find("select[name=companyId]").val(val).prop("selected", true);
		}
	});
}
/**
 * @author 김태경
 * @returns
 * @desc 리소스 등록 시 체크박스 선택된 리소스 일괄 뷰타입 적용
 */
function resourceTypeIdSelectCheckedItem(){
	$("tr.resourceList").each(function(){
		if($(this).find("input[name=resource_checkbox]").is(":checked")){
			var val = $("select[name=resourceTypeIdForCheckBox]").val();
			$(this).find("select[name=resourceTypeId]").val(val).prop("selected", true);
			$(this).find("input[name=typeCode]").val($(this).find("select[name=resourceTypeId] option:selected").attr("type-code"));
		}
	});
}
/**
 * @author 김태경
 * @returns
 * @desc 리소스 등록 시 체크박스 선택된 리소스 일괄 다국어플래그 적용
 */
function resourceLangTypeSelectCheckedItem(){
	$("tr.resourceList").each(function(){
		if($(this).find("input[name=resource_checkbox]").is(":checked")){
			var val = $("select[name=resourceLangTypeForCheckBox]").val();
			$(this).find("select[name=resourceLangType]").val(val).prop("selected", true);
		}
	});
}
/**
 * @author 김태경
 * @returns
 * @desc 리소스 등록 시 체크박스 선택된 리소스 일괄 alias 적용
 */
function setAliasFileOriginNameSelectCheckedItem(){
	$("tr.resourceList").each(function(){
		var val = $(this).find("input[name=oname]").val();
		if($(this).find("input[name=resource_checkbox]").is(":checked")){
			$(this).find("input[name=resourceAlias]").val(val);
		}
	});
}

function changeTypeCode(obj){
	$(obj).next().val($(obj).find("option:selected").attr("type-code"));
}


