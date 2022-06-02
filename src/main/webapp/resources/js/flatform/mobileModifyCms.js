/**
 *
 */
$(document).ready(function(){
    $("#sortable").sortable({
		cursor : 'move'
		,opacity : 0.5
    	,update: function(e, ui){
    		reSortResourceList();
    	}
    });
});

function addMobileResourceRow(){
	var index = 0;
	if($("tbody#sortable tr")){
		index = $("tbody#sortable tr").length;
	}
	var html = '';
	html +='<tr id="row-rd-'+index+'">';
	html +='	<td class="preview-td thumbnail-td">';
	html +='		<label class="label">';
	html +='			<img id="resource-preview-image-'+index+'" src="" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\'" alt="'+_MULTILANG["mobileFileNone"]+'"/>';
	html +='			<input type="file" existst="false" name="mobileResourceVoList['+index+'].file" image-view="resource-preview-image-'+index+'" text-view="resource-preview-text-'+index+'" onchange="javascript:preview(this); return false;">';
	html +='		</label>';
	html +='	</td>';
	html +='	<td class="name-td">';
	html +='		<input type="hidden" name="mobileResourceVoList['+index+'].mobileResourceId" value="0">';
	html +='		<input type="hidden" name="mobileResourceVoList['+index+'].mobileResourceOrder" value="'+index+'">';
	html +='		<span id="resource-preview-text-'+index+'"></span>';
	html +='	</td>';
	html +='	<td class="ko-td">';
	html +='		<input type="text" class="form-control" name="mobileResourceVoList['+index+'].mobileTitleKo"><br>';
	html +='		<textarea class="form-control" name="mobileResourceVoList['+index+'].mobileDescriptionKo" rows="3"></textarea>';
	html +='	</td>';
	html +='	<td class="us-td">';
	html +='		<input type="text" class="form-control" name="mobileResourceVoList['+index+'].mobileTitleUs"><br>';
	html +='		<textarea class="form-control" name="mobileResourceVoList['+index+'].mobileDescriptionUs" rows="3"></textarea>';
	html +='	</td>';
	html +='	<td class="cn-td">';
	html +='		<input type="text" class="form-control" name="mobileResourceVoList['+index+'].mobileTitleCn"><br>';
	html +='		<textarea class="form-control" name="mobileResourceVoList['+index+'].mobileDescriptionCn" rows="3"></textarea>';
	html +='	</td>';
	html +='	<td class="jp-td">';
	html +='		<input type="text" class="form-control" name="mobileResourceVoList['+index+'].mobileTitleJp"><br>';
	html +='		<textarea class="form-control" name="mobileResourceVoList['+index+'].mobileDescriptionJp" rows="3"></textarea>';
	html +='	</td>';
	html +='	<td class="order-td">';
	html +='		<button class="btn btn-warning" type="button" target="row-rd-'+index+'" onclick="javascript:removeMobileResourceRow(this); return false;">'+_MULTILANG["commonBtnDelete"]+'<img src="/resources/images/icon/icon_delete_black.png"/></button>';
	html +='	</td>';
	html +='</tr>';
	$("tbody#sortable").append(html);
}

//컨텐츠 영역에서 해당 영역을 제거한다.
function removeMobileResourceRow(obj){
	$("tbody#sortable tr#" + $(obj).attr("target")).hide("slow",function(){
		$(this).remove();
		reSortResourceList();
	});
}

function reSortResourceList(){
	$("tbody#sortable tr").each(function(index){
		$(this).attr("id","row-rd-"+index);
		$(this).find("td.preview-td img[id^=resource-preview-image-]").attr("id","resource-preview-image-" + index);
		$(this).find("td.preview-td input[name^=mobileResourceVoList]")
			.attr("name","mobileResourceVoList["+index+"].file")
			.attr("image-view","resource-preview-image-" + index)
			.attr("text-view","resource-preview-text-" + index);

		$(this).find("td.name-td input[name$=mobileResourceId]").attr("name","mobileResourceVoList["+index+"].mobileResourceId");
		$(this).find("td.name-td input[name$=mobileResourceOrder]").attr("name","mobileResourceVoList["+index+"].mobileResourceOrder").val(index);
		$(this).find("td.name-td span[id^=resource-preview-text-]").attr("id","resource-preview-text-" + index);

		$(this).find("td.ko-td input[name$=mobileTitleKo]").attr("name","mobileResourceVoList["+index+"].mobileTitleKo");
		$(this).find("td.us-td input[name$=mobileTitleUs]").attr("name","mobileResourceVoList["+index+"].mobileTitleUs");
		$(this).find("td.cn-td input[name$=mobileTitleCn]").attr("name","mobileResourceVoList["+index+"].mobileTitleCn");
		$(this).find("td.jp-td input[name$=mobileTitleJp]").attr("name","mobileResourceVoList["+index+"].mobileTitleJp");

		$(this).find("td.ko-td textarea[name$=mobileDescriptionKo]").attr("name","mobileResourceVoList["+index+"].mobileDescriptionKo");
		$(this).find("td.us-td textarea[name$=mobileDescriptionUs]").attr("name","mobileResourceVoList["+index+"].mobileDescriptionUs");
		$(this).find("td.cn-td textarea[name$=mobileDescriptionCn]").attr("name","mobileResourceVoList["+index+"].mobileDescriptionCn");
		$(this).find("td.jp-td textarea[name$=mobileDescriptionJp]").attr("name","mobileResourceVoList["+index+"].mobileDescriptionJp");
		$(this).find("td.order-td button").attr("target","row-rd-" + index);
	});
}


function preview(obj){
	$(obj).attr("existst","true");
	var imageViewId = $(obj).attr("image-view");
	var filePathId = $(obj).attr("text-view");
	var imageView = $("#" + imageViewId);
	var pathTarget = $("#" + filePathId);
	var val = $(obj).val();
	var fileValue = val.split("\\");
	var fileName = fileValue[fileValue.length-1];
	var thisDom = $(obj)[0];
	if (thisDom.files && thisDom.files[0]) {
		//이미지 파일일 경우
		if(thisDom.files[0].type.indexOf("image") != -1 ){
			var reader = new FileReader();
			reader.onload = function(e) {
				$(imageView).attr('src', e.target.result);
				$(pathTarget).text(fileName);
			}
			reader.readAsDataURL(thisDom.files[0]);
		}else{
			defaultAlert(_MULTILANG["mobileContentOnlyImage"],null,null,null);
		}
	}
}

function updateResource(){
	if(!$("input[name=mobileMenuNameDefault]").val()){
		defaultAlert(_MULTILANG["mobileNameDefaultNone"],null,function(){
			$("input[name=mobileMenuNameDefault]").focus();
		},null);
		return;
	}

	if(!$("input[name=mobileMenuNameKo]").val()){
		defaultAlert(_MULTILANG["mobileNameKoNone"],null,function(){
			$("input[name=mobileMenuNameKo]").focus();
		},null);
		return;
	}

	if(!$("input[name=mobileMenuNameUs]").val()){
		defaultAlert(_MULTILANG["mobileNameUsNone"],null,function(){
			$("input[name=mobileMenuNameUs]").focus();
		},null);
		return;
	}

	if(!$("input[name=mobileMenuNameCn]").val()){
		defaultAlert(_MULTILANG["mobileNameCnNone"],null,function(){
			$("input[name=mobileMenuNameCn]").focus();
		},null);
		return;
	}

	if(!$("input[name=mobileMenuNameJp]").val()){
		defaultAlert(_MULTILANG["mobileNameJpNone"],null,function(){
			$("input[name=mobileMenuNameJp]").focus();
		},null);
		return;
	}

	if(!$("input[name=mobileMenuOrder]").val()){
		defaultAlert(_MULTILANG["mobileMenuOrderWrong"],null,function(){
			$("input[name=mobileMenuOrder]").focus();
		},null);
		return;
	}

	if(!getRegExpResult(NUMBER_EXPRESSION,$("input[name=mobileMenuOrder]").val())){
		defaultAlert(_MULTILANG["mobileMenuOrderWrong"],null,function(){
			$("input[name=mobileMenuOrder]").focus();
		},null);
		return;
	}

	if($("tbody#sortable tr").length === 0){
		defaultAlert(_MULTILANG["mobileMenuContentNone"],null,null,null);
		return;
	}

	var imageEmpty = false;
	$("tbody#sortable input[type=file]").each(function(){
		if($(this).attr("existst") != "true"){
			imageEmpty = true;
			return false;
		}
	});

	if(imageEmpty){
		defaultAlert(_MULTILANG["mobileMenuContentFileNone"],null,null,null);
		return;
	}

	var multiLangEmpty = false;

	$("tbody#sortable .us-td textarea").each(function(){
		if($(this).val().trim().length === 0){
			multiLangEmpty = true;
			return false;
		}
	});

	$("tbody#sortable .us-td input").each(function(){
		if($(this).val().trim().length === 0){
			multiLangEmpty = true;
			return false;
		}
	});


	if(multiLangEmpty){
		defaultAlert(_MULTILANG["mobileMenuContentMultilangNone"],null,null,null);
		return;
	}

	var form = $("#resourceUpdateForm")[0];
	var data = new FormData(form);
	$.ajax({
		type : "POST",
		enctype : 'multipart/form-data',
		url : "/mobile/write",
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


