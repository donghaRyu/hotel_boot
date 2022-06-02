/**
 *
 */

$(document).ready(function(){
});

//파일선택시 확장자 체크
function setReleaseFileName(inputFile,uploadNameId){
	var filename;
	var info = $(inputFile);
	if(window.FileReader){
		filename = $(inputFile)[0].files[0].name;
	}else{
		filename = $(inputFile).val().split('/').pop().split('\\').pop();
	}
	//확장자 체크
	var fileFormat = filename.split(".")[1];
    if (fileFormat.indexOf("apk") > -1 || fileFormat.indexOf("ipa") > -1) {
    	var form = $("form#releaseUpdateForm");
    	$(inputFile).siblings('#' + uploadNameId).val($(inputFile)[0].value);
    	$(form).find("input[name=appReleaseFileName]").val(filename);
    	$(form).find("input[name=appReleaseFileSize]").val(byteCalculation(parseInt($(inputFile)[0].files[0].size)));
    } else {
    	$(inputFile).val("");
    	defaultAlert(_MULTILANG.commonWrongFile,null,function(){
    		//$(inputFile).siblings('.uploadName').val(filename);
    	},null);
    }
}


/**
 * @author 김태경
 * @desc 리소스 등록/변경 하기
 * @returns
 */
function updateRelease(){
	var url = "";
	//신규 등록
	if($("input[name=appReleaseId]").prop("disabled")){
		url = "/release/write";
	//내용 변경
	}else{
		url = "/release/modify";
	}
	//수정일 경우
	if($("input[name=appReleaseId]").prop("disabled")){
		if($("input#appReleaseFile")[0].files.length === 0){
			defaultAlert(_MULTILANG.releaseNoFile, null, function(){
				$("input[name=appReleaseFile]").focus();
			}, null);
			return;
		}
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,$("select[name=appTypeId]").val())){
		defaultAlert(_MULTILANG.releaseWriteSpaceWrongVersion, null, function(){
			$("select[name=appTypeId]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=appReleaseVersion]").val())){
		defaultAlert(_MULTILANG.releaseWriteWrongVersion, null, function(){
			$("input[name=appReleaseVersion]").focus();
		}, null);
		return;
	}

	if(isNull($("input[name=appReleaseVersion]").val())){
		defaultAlert(_MULTILANG.releaseWriteWrongVersion, null, function(){
			$("input[name=appReleaseVersion]").focus();
		}, null);
		return;
	}

	if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,$("input[name=appReleaseVersion]").val())){
		defaultAlert(_MULTILANG.releaseWriteSpaceWrongVersion, null, function(){
			$("input[name=appReleaseVersion]").focus();
		}, null);
		return;
	}

	var form = $("#releaseUpdateForm")[0];
	var data = new FormData(form);

	$.ajax({
		type : "POST",
		enctype : 'multipart/form-data',
		url : url,
		data : data,
		processData: false,
        contentType: false,
	  	success	: function(data, status, xhr){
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
