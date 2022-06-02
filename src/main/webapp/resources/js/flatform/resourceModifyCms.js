
$(document).ready(function(){

});

/**
 * @author 김태경
 * @desc 리소스 파일 변경 미리 보기
 * @param obj
 * @returns
 */
function preview(obj){
	if(obj.files[0].size > 1000000000){
		defaultAlert(_MULTILANG.resourceWriteSizeOver,null,null,null);
		$(obj).val('');
		return;
	}
	//onchange 이벤트가 일어난 input file 로 부터 화면을 뿌릴 속성값들을 추출한다.
	var imageViewId = $(obj).attr("image-view");
	var videoViewId = $(obj).attr("video-view");
	var filePathId = $(obj).attr("file-path");

	//추출한 속성값으로 미리보기 및 파일 명을 렌더링할 엘리먼트를 변수로 선언
	var imageView = $("#" + imageViewId);
	var videoView = $("#" + videoViewId);
	var pathTarget = $("#" + filePathId);

	//파일명을(경로) 를 추출
	var val = $(obj).val();
	//input file 객체
	var thisDom = $(obj)[0];

	//파일명을(경로) 넣어줌
	$(pathTarget).text(val);

	//input 파일에 파일이 있는경우만
	if (thisDom.files && thisDom.files[0]) {

		//이미지 파일일 경우
		if(thisDom.files[0].type.indexOf("image") != -1 ){

			var reader = new FileReader();
			reader.onload = function(e) {
				$(imageView).attr('src', e.target.result);
				$(imageView).css("display","inline");
				$(videoView).css("display", "none");
			}
			reader.readAsDataURL(thisDom.files[0]);
		//동영상 파일일 경우
		}else if(thisDom.files[0].type.indexOf("video") != -1){
			$(videoView).attr('src',URL.createObjectURL($("#file-to-upload")[0].files[0]));
			$(videoView)[0].load();
			$(imageView).css("display","none");
			$(videoView).css("display", "inline");
		}
	}
}

/**
 * @author 김태경
 * @desc 리소스 변경 하기
 * @returns
 */
function updateResource(){
	var form = $("#resourceUpdateForm")[0];
	var data = new FormData(form);
	$.ajax({
		type : "POST",
		enctype : 'multipart/form-data',
		url : "/resource/modify",
		data : data,
		processData: false,
        contentType: false,
        beforeSend  : function(){
        	$('#upload-progressbar-div').show();
	  	},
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
	  	},
	  	xhr: function() {
	  		var myXhr = $.ajaxSettings.xhr();
	  		if(myXhr.upload){
	  			myXhr.upload.addEventListener('progress',progress, false);
	  		}
	  		return myXhr;
	  	}
	});
}
function progress(e){
	if(e.lengthComputable){
		var max = e.total;
		var current = e.loaded;
		var Percentage = (current * 100)/max;
		var progress = Percentage.toFixed(0);
		$("#upload-progressbar-div .progress-bar").css("width",progress + "%");
		if(Percentage >= 100){

		}
	}
}




