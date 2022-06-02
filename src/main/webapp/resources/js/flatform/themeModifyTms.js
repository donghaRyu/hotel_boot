$(document).ready(function(){
	setDefaultLang();
	//테마 수정
	if(_mode == "MODIFY"){
		ThemeMaker.themeDataList = _theme;
		ThemeMaker.loadTheme(_theme);
		ThemeMaker.sendType = "PUT";
		ThemeMaker.themeId = _themeId;
		ThemeMaker.editMode = _mode;
		//ThemeMaker.themeResourceList = JSON.parse(_themeResourceList);
	//테마 등록
	}else{
		ThemeMaker.sendType = "POST";
		ThemeMaker.editMode = _mode;
	}
	window.onkeyup = function(e) {
		var key = e.keyCode ? e.keyCode : e.which;
		if(key == 27) {
			ThemeMaker.closeEditPopup();
		}
	}

	/**스크롤 따라다니는 박스- START**/
	 var $win = $(window);
	 var top = $(window).scrollTop(); // 현재 스크롤바의 위치값을 반환합니다.

	 /*사용자 설정 값 시작*/
	 var speed          = 100;     // 따라다닐 속도 : "slow", "normal", or "fast" or        numeric(단위:msec)
	 var easing         = 'linear'; // 따라다니는 방법 기본 두가지 linear, swing
	 var $layer         = $('.save-delete-btn-div'); // 레이어 셀렉팅
	 var layerTopOffset = 650;   // 레이어 높이 상한선, 단위:px
	 $layer.css('position', 'absolute');
	 $layer.css('top', '1500px'); //첫 시작 위치
	 /*사용자 설정 값 끝*/

	 // 스크롤 바를 내린 상태에서 리프레시 했을 경우를 위해
	 if (top > 0 )
	     $win.scrollTop(layerTopOffset+top);
	 else
	     $win.scrollTop(0);

	 //스크롤이벤트가 발생하면
	 $(window).scroll(function(){
	     yPosition = $win.scrollTop() + layerTopOffset;
	     if (yPosition < 0)
	     {
	         yPosition = 0;
	     }
	     $layer.animate({"top":yPosition }, {duration:speed, easing:easing, queue:false});
	 });
	 /**스크롤 따라다니는 박스- END**/

	 ThemeMaker.renderTemplateImage($("select[name=layoutTemplateCode]").val());

});
/**
 * drag and drop function => 이미지 업로드
 * **/
$(document).on("dragenter",".drop",function(e){
	stopClickEventBubbling(e);
	$(this).addClass('drag-over');
});

$(document).on("dragleave",".drop",function(e){
	stopClickEventBubbling(e);
	$(this).removeClass('drag-over');
	$(this).find("img").css("border","1px dashed black");
	$(this).find("img").css({'-webkit-transform':''});
	$(this).find("img").css({'-moz-transform':''});
	$(this).find("img").css({'-ms-transform':''});
	$(this).find("img").css({'-o-transform':''});
	$(this).find("img").css({'transform':''});
	$(this).find(".common-div").css("border","1px dashed black");
	$(this).find(".common-div").css({'-webkit-transform':''});
	$(this).find(".common-div").css({'-moz-transform':''});
	$(this).find(".common-div").css({'-ms-transform':''});
	$(this).find(".common-div").css({'-o-transform':''});
	$(this).find(".common-div").css({'transform':''});
});
$(document).on("dragover",".drop",function(e){
	stopClickEventBubbling(e);
	$(this).find("img").css("border","2px solid yellow");
	$(this).find("img").css({'-webkit-transform':'scale(1.2)'});
	$(this).find("img").css({'-moz-transform':'scale(1.2)'});
	$(this).find("img").css({'-ms-transform':'scale(1.2)'});
	$(this).find("img").css({'-o-transform':'scale(1.2)'});
	$(this).find("img").css({'transform':'scale(1.2)'});
	$(this).find(".common-div").css("border","2px solid yellow");
	$(this).find(".common-div").css({'-webkit-transform':'scale(1.2)'});
	$(this).find(".common-div").css({'-moz-transform':'scale(1.2)'});
	$(this).find(".common-div").css({'-ms-transform':'scale(1.2)'});
	$(this).find(".common-div").css({'-o-transform':'scale(1.2)'});
	$(this).find(".common-div").css({'transform':'scale(1.2)'});
});
$(document).on("drop",".drop",function(e){
	stopClickEventBubbling(e);
	$(this).find("img").css("border","1px dashed black");
	$(this).find("img").css({'-webkit-transform':''});
	$(this).find("img").css({'-moz-transform':''});
	$(this).find("img").css({'-ms-transform':''});
	$(this).find("img").css({'-o-transform':''});
	$(this).find("img").css({'transform':''});
	$(this).find(".common-div").css("border","1px dashed black");
	$(this).find(".common-div").css({'-webkit-transform':''});
	$(this).find(".common-div").css({'-moz-transform':''});
	$(this).find(".common-div").css({'-ms-transform':''});
	$(this).find(".common-div").css({'-o-transform':''});
	$(this).find(".common-div").css({'transform':''});

	var obj = $(this);
	var fileType = $(obj).find("img").attr("class");
	var pageId = $(obj).parents("ul[class=template-preview-ul]").attr("id");

	//일반 or Focus 선택 창 출력-START
	var resultChoose = '';
	var file = e.originalEvent.dataTransfer.files;

	//파일 한번에 업로드할 최대 갯수 1개
	if(file.length>1){
		defaultAlert(_MULTILANG.themeModifyUploadOne,null,null,null);
		return;
	}

	//파일 확장자명 Validation
	//이미지 or Video 파일만 받기
	if(!isImage(file[0].name) && !isVideo(file[0].name)){
		defaultAlert(_MULTILANG.themeModifyValidationImageVideo,null,null,null);
		return;
	}

	//focus가 있는아이와 없는아이 구분
	//페이지 아이디
	var pageId = $(obj).parents("ul[class=template-preview-ul]").attr("id");
	var multiLangFileTypes = ThemeMaker.themeDataMap[pageId].pageData[fileType].multiLangFileTypes;

	//MultiLangFile은 ko,us,cn,jp 기본 4가지로 구성
	// 추가로 focus를 사용할 수 있는 view는 ko-focus/us-focus 등 4가지가 더 추가되어 일단 이걸로 비교한다.
	if(multiLangFileTypes.length<=4){
		new jBox('Confirm', {
			content: _MULTILANG.themeModifyUploadAdept
		    ,confirmButton: _MULTILANG.themeModifyBtnAdept
		    ,cancelButton: _MULTILANG.commonBtnCancel
		    ,confirm: function(){
		    	resultChoose = "normal";
		    	ThemeMaker.imgUploadAjax(obj,file,resultChoose);
		    }
		    ,cancel: function(){
		    	//return;
		    }
		}).open();
	}else{
		new jBox('Confirm', {
			content: _MULTILANG.themeModifySelectImageType
		    ,confirmButton: _MULTILANG.themeModifyNormal
		    ,cancelButton: _MULTILANG.themeModifyFocus
		    ,confirm: function(){
		    	resultChoose = "normal";
		    	ThemeMaker.imgUploadAjax(obj,file,resultChoose);
		    }
		    ,cancel: function(){
		    	resultChoose = "focus";
		    	ThemeMaker.imgUploadAjax(obj,file,resultChoose);
		    }
		}).open();
	}
	$(this).find(".common-div").css("border","0px");
});

function getCookie(name) {
	  var value = document.cookie.match('(^|;) ?' + name + '=([^;]*)(;|$)');
	  return value? value[2] : null;
}

function setDefaultLang(){

	//페이지별 Default Lang을 다르게 설정하였기때문에 , sessionStorage에 있는 Default lang은 초기에 Ko로 한번만 사용하는것으로 변경

	//if(!isNull(getItemSessionStorage("defaultLang"))){
		//var defaultLang = getItemSessionStorage("defaultLang");
		//ThemeMaker.defaultLang = defaultLang;
		//$("#template-body-div").find("img#lang_"+defaultLang+"_image").addClass("selected");
	//}else{
	//	setSessionStorage("defaultLang","ko");

		//언어설정값 페이지를 제일 먼저 보여주기위해 쿠키에서 다국어값을 가져온다.
		ThemeMaker.defaultLang = getCookie("lang");

		//$("#template-body-div").find("img#lang_ko_image").addClass("selected");

	//}

	//페이지별 Lang을 설정 하기 위해 테마 Object에 lang Property 추가
	for ( var themeOne in _theme) {
		themeOne.pageLang = ThemeMaker.defaultLang;
	}
}

function getLayoutTemplateList(){
	var layoutTemplatePageType = $("select[name=layoutTemplatePageType]").val();
	var param = {
		"layoutTemplatePageType" : layoutTemplatePageType
	}

	$.ajax({
		type	: "POST",
	  	url		: "/theme/layout",
	  	data  : JSON.stringify(param),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(result, status, xhr){
	  		var target = $("select[name=layoutTemplateCode]");
	  		$(target).empty();
	  		var html = '';
	  		if(result && result.data && result.data.length > 0){
	  			for(var i in result.data){
	  				html += '<option value="'+result.data[i].layoutTemplateCode+'">'+result.data[i].layoutTemplateName+'</option>'
	  			}
	  			$(target).append(html);
	  		}else{
	  			html +='<option value="">'+_MULTILANG.themeModifyNoTemplate+'</option>';
	  			$(target).append(html);
	  		}
	  	}
	});
}
/**
 * 작성자 : 김태경
 * 기능
 * 1. 선택되어진 레이 아웃 정보 또는 이미 존재하는 레이아웃 정보에 따른 미리보기 html 렌더링. (다중 페이지 생성 및 생성된 페이지에 다중 view 생성 삭제 편집)
 * 2. 렌더링된 view(백그라운드,로고,타이틀,메뉴 등등등) 에 속성에 맞는 편집용 레이어 팝업을 제공. (사용여부,다국어텍스트,그래비티옵션,다국어파일 등등 설정)
 * 3. 편집용 레이어 팝업에서 편집된 정보를 바탕으로 테마정보를 등록 OR 수정 한다. (json Data 형식으로 DB 저장)
 */
var ThemeMaker = {
	//view 종류 별 코드
	typeCode : {
		"title" 		: "V001"
		,"background" 	: "V002"
		,"logo" 		: "V003"
		,"menu" 		: "V004"
		,"gallery" 		: "V005"
		,"video" 		: "V006"
		,"banner" 		: "V007"
		,"album" 		: "V008"
		,"center" 		: "V009"
	}
	//팝업에서 스크롤 이동시 참조되는 VIEW 인덱스 1부터 시작
	,viewIndex : 0
	//MODIFY 수정 모드 , ADD 등록 모드
	,editMode : null
	//삭제 목록 페이지 리스트
	,deletePageList : []
	//테마에 사용되는 전체 파일 리스트
	//,themeResourceList : []
	//테마가 저장후
	,themeId : null
	//미리보기에 세팅되는 이미지 기본 언어셋
	,defaultLang : null
	//다국어 설정 값을 바꾸고 화면을 리렌더링 한다.
	,reRenderByRegion : function(region, pageId){
		var that = this;
		//defaultConfirm(
	//	_MULTILANG.themeModifyLangChange
		//확인
		//,function(){
			that.changeLang(region,function(dataList){
				$("#template-body-div ul").remove();
				ThemeMaker.loadThemeByPage(region,pageId,dataList);
			});
		//}
		//취소
		//,function(){
		//	return;
		//},null);
	}
	//다국어 언어 설정을 변경한다.
	,changeLang(region,callback){
		this.defaultLang = region;
		setSessionStorage("defaultLang",region);

		//SessionStorage 값으로 기본 시작 Language 설정
		//$("#template-body-div").find("img.lang-icon-img").removeClass("selected");
		//$("#template-body-div").find("img#lang_"+region+"_image").addClass("selected");
		if(typeof callback === "function"){
  			callback(this.themeDataList);
  		}
	}
	//등록 : POST , 수정 : PUT
	,sendType : null
	//RDB에 최종적으로 저장될 json data의 컨버팅 전 데이터
	,themeDataMap : {}
	//순서가 보장되는 디비에서 themeDataList
	,themeDataList : []
	//팝업에서 수정된 view 데이터 정보
	,popupContext : null
	//테마가 저장되었을때 값이 설정됨
//	,themeName : null
	//페이지 타입에 따른 선택가능한 템플릿 콤보박스에 렌더링
	,appendlLayoutTemplateCode : function(){
		var layoutTemplatePageType = $("select[name=layoutTemplatePageType]").val();
		var param = {
			"layoutTemplatePageType" : layoutTemplatePageType
		}


		$.ajax({
			type	: "POST",
		  	url		: "/theme/layout",
		  	data  : JSON.stringify(param),
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(result, status, xhr){
		  		var target = $("select[name=layoutTemplateCode]");
		  		$(target).empty();
		  		if(result && result.data){
		  			var html = '';
		  			for(var i in result.data){
		  				html += '<option value="'+result.data[i].layoutTemplateCode+'">'+result.data[i].layoutTemplateName+'</option>'
		  			}
		  		}
		  		$(target).append(html);
		  	}
		});

	}
	//페이지 생성시 기존 themeDataMap 데이터에다가 새로 생성되는 페이지 아이디 를 키로 잡아서 디폴트 페이지 데이터를 셋팅한다.
	,putThemeData : function(data,pageAlias){
		var pageId = this.makePageId();
		data.pageId = pageId;
		data["pageAlias"] = pageAlias;
		this.themeDataMap[pageId] = data;
		return pageId;
	}
	//디비에서 가져온 테마 관련 배열 테이터를 전역에 themeDataMap 에 객체로 셋팅 해준다.
	,loadTheme : function(themeArray){
		var that = this;
		for(var i in themeArray){
			var pageId = themeArray[i].pageId;
			//기본 언어설정 변수를 추가한다. => 페이지별 언어설정을 다르게 사용하기 위해
			themeArray[i].pageLang = this.defaultLang;
			this.themeDataMap[pageId] = themeArray[i];
			this.renderPreview(pageId);
		}
	}
	//디비에서 가져온 테마 데이터를 페이지별 언어설정에 맞추어 셋팅하여 렌더링.
	,loadThemeByPage : function(region,pageId,themeArray){
		var that = this;
		for(var i in themeArray){
			if(themeArray[i].pageId==pageId){
				themeArray[i].pageLang=region;
			}
			this.themeDataMap[themeArray[i].pageId] = themeArray[i];
			if(!this.deletePageList.includes(themeArray[i].pageId)){
				this.renderPreview(themeArray[i].pageId);
			}
		}
		/**window.onload에 적용된 drag and drop을 Refresh해준다.**/

	}
	//themeDataMap 로부터 페이지 데이터 정보를 가져온다.
	,getThemeData : function(pageId){
		return this.themeDataMap[pageId];
	}
	//생성된 페이지 아이디 리스트를 스트링 배열로 리턴한다.
	,getThemePageIdList : function(){
		return Object.keys(this.themeDataMap);
	}
	,updatePageAlias : function(obj,pageId){
		var pageAlias = $(obj).prev().val();
		this.themeDataMap[pageId]["pageAlias"] = pageAlias;
		$(obj).parent(".select-page-div").find(".page-alias-label").text(pageAlias);
		defaultNotice(_MULTILANG.themeModifyPageNameChanged, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
	}
	//페이지 아이디를 받아서 전역에 themeDataMap 에서 1건의 페이지 데이터를 찾아서 미리 보기를 렌더링 한다. 다국어 관련은 현재 defaultLang 옵션 값만을 렌더링 하며 이외의 다국어 값은 미리보기에 렌더링 되지 않는다.
	,renderPreview : function(pageId,notice){

		var that = this;
		var theme = this.getThemeData(pageId);

		//페이지별 언어설정
		var pageLang = theme.pageLang;
		//현재 템플릿에 설정 가능한 뷰 리스트
		//theme.useViewList 는 레이아웃 등록시 사용할 view 값을 배열로 셋팅한다.
		//사용자 설정이 아닌 json 형태로 레이아웃 메뉴에서 관리 된다.
		var displayTitle 		= theme.pageData.title.use;
		var displayBackGround 	= theme.pageData.background.use;
		var displayLogo 		= theme.pageData.logo.use;
		var displayMenu 		= theme.pageData.menu.use;
		var displayGallery 		= theme.pageData.gallery.use;
		var displayVideo 		= theme.pageData.video.use;
		var displayBanner 		= theme.pageData.banner.use;
		var displayAlbum 		= theme.pageData.album.use;
		var displayCenter 		= theme.pageData.center.use;

		var target = $("#template-body-div");
		var html = '';
		html += '<ul id="'+theme.pageId+'" class="template-preview-ul">';
		html += '	<li>';
		html += '		<div class="select-page-div">';
		html += '			<input type="checkbox" class="page-select-input"/>';
		html += '			<label class="page-alias-label">'+theme.pageAlias+'</label>';
		html += '			<label class="page-id-label">'+_MULTILANG.themeModifyPageNo+' '+theme.pageId+'</label>';
		html += '			<input maxlength="20" type="text" class="form-control alias-input" value="'+theme.pageAlias+'">';
		html += '			<button type="button" class="btn btn-primary" onclick="ThemeMaker.updatePageAlias(this,\''+theme.pageId+'\');">'+_MULTILANG.themeModifyChangePageAlias+'</button><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></li>';
		html += '		</div>';
		html += '	</li>';
		html += '	<li>';
		html += '	<div class="form-row select-lang-div">';
		html += '		<button class="col-md-3 ko-div" onclick="javascript:ThemeMaker.reRenderByRegion(\'ko\',\''+theme.pageId+'\'); return false;">';
		html += '			'+_MULTILANG.themeModifyKorean+'<img class="lang-icon-img" id="lang_ko_image" src="'+_resource_path+'/images/icon/icon_flag_kr.png">';
		html += '		</button>';
		html += '		<button class="col-md-3 us-div" onclick="javascript:ThemeMaker.reRenderByRegion(\'us\',\''+theme.pageId+'\'); return false;">';
		html += '			'+_MULTILANG.themeModifyEnglish+'<img class="lang-icon-img" id="lang_us_image" src="'+_resource_path+'/images/icon/icon_flag_us.png">';
		html += '		</button>';
		html += '		<button class="col-md-3 cn-div" onclick="javascript:ThemeMaker.reRenderByRegion(\'cn\',\''+theme.pageId+'\'); return false;">';
		html += '			'+_MULTILANG.themeModifyChinese+'<img class="lang-icon-img" id="lang_cn_image" src="'+_resource_path+'/images/icon/icon_flag_cn.png">';
		html += '		</button>';
		html += '		<button class="col-md-3 jp-div" onclick="javascript:ThemeMaker.reRenderByRegion(\'jp\',\''+theme.pageId+'\'); return false;">';
		html += '			'+_MULTILANG.themeModifyJapanese+'<img class="lang-icon-img" id="lang_jp_image" src="'+_resource_path+'/images/icon/icon_flag_jp.png">';
		html += '		</button>';
		html += '	</div>';
		html += '	</li>';
		html += '	<li class="'+theme.templateType+' template-item-content">';

		//타이틀 을 사용할수있는 템플릿일 경우
		if(displayTitle){

			//view 추가 기능 설정 여부
			var addable = theme.pageData.title.addable;
			html += '		<div class="content-title view-wrap">';
			html += '			<ul class="preview-items">';

			for(var i in theme.pageData.title.data){

				var files  			= theme.pageData.title.data[i].files;
				var texts  			= theme.pageData.title.data[i].texts;
				var multiLangText 	= theme.pageData.title.multiLangText;
				var multiLangFile 	= theme.pageData.title.multiLangFile;

				html += '				<li class="preview-item">';
				// 추가/삭제 버튼 사용여부
				if(addable){
					//추가 버튼
					html += '		<div class="addView-div">';
					html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewItem(\'title\',\''+pageId+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
					html += '			</a>';
					html += '		</div>';
					//삭제 버튼
					html += '		<div class="removeView-div">';
					html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewItem(\'title\',\''+pageId+'\',\''+i+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
					html += '			</a>';
					html += '		</div>';
				}

				html += '					<a href="#" class="drop" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\'title\',\''+i+'\'); return false;">';

				if(multiLangFile){
					if(files[pageLang + "-thumb"]){
						html += '						<img class="title" name="'+this.typeCode["title"]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
						//html += '						<img class="title" name="'+this.typeCode["title"]+'" index="'+i+'" src="'+files[this.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
					}else{
						html += '						<img class="title" name="'+this.typeCode["title"]+'" index="'+i+'">';
						html += '						<div class="common-div title">';
						html += '							<div class="common-select-label-div">';
						html += '								<pre>'+_MULTILANG.themeModifyV001+'</pre>';
						html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
						html += '							</div>';
						html += '						</div>';
					}
				}

				if(multiLangText){
					var multiLangTextUseContentTypes = theme.pageData.title.multiLangTextUseContentTypes;
					//title, content
					for(var j in multiLangTextUseContentTypes){
						html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode["title"]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
					}
				}

				html += '					</a>';
				html += '				</li>';
			}

			html += '			</ul>';
			html += '		</div>';
		}

		//백그라운드 를 사용할수있는 템플릿일 경우
		if(displayBackGround){

			//view 추가 기능 설정 여부
			var addable = theme.pageData.background.addable;

			html += '		<div class="content-background view-wrap">';

			//view 추가 버튼
			if(addable){

			}

			html += '			<ul class="preview-items">';

			for(var i in theme.pageData.background.data){

				var files  			= theme.pageData.background.data[i].files;
				var texts  			= theme.pageData.background.data[i].texts;
				var multiLangText 	= theme.pageData.background.multiLangText;
				var multiLangFile 	= theme.pageData.background.multiLangFile;

				html += '				<li class="preview-item">';

				// 추가/삭제 버튼 사용여부
				if(addable){
					//추가 버튼
					html += '		<div class="addView-div">';
					html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewItem(\'background\',\''+pageId+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
					html += '			</a>';
					html += '		</div>';
					//삭제 버튼
					html += '		<div class="removeView-div">';
					html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewItem(\'menu\',\''+pageId+'\',\''+i+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
					html += '			</a>';
					html += '		</div>';
				}

				if(multiLangFile){
					if(files[pageLang + "-thumb"]){
						html += '					<img name="'+that.typeCode["background"]+'" index="'+i+'" class="background" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
					//html += '					<img name="'+that.typeCode["background"]+'" index="'+i+'" class="background" src="'+files[this.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
					}else{
						html += '					<img name="'+that.typeCode["background"]+'" index="'+i+'" class="background">';
						html += '					<div class="common-div background drop"></div>';
					}
				}

				if(multiLangText){
					var multiLangTextUseContentTypes = theme.pageData.background.multiLangTextUseContentTypes;
					//title, content
					for(var j in multiLangTextUseContentTypes){
						html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode["background"]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
					}
				}

				html += '				</li>';
			}
			html += '			</ul>';
			html += '		</div>';
			html += '		<div class="content-background-button view-wrap">';
			html += '			<button type="button" class="btn" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\'background\',\''+i+'\');"><span>'+_MULTILANG.themeModifyBtnBackground+'</span>&nbsp;&nbsp;<span class="select-img-span">'+_MULTILANG.themeModifySelectImage+'</span></button>';
			html += '		</div>';
		}

		//로고 를 사용할수있는 템플릿일 경우
		if(displayLogo){
			//view 추가 기능 설정 여부
			var addable = theme.pageData.logo.addable;
			html += '		<div class="content-logo view-wrap">';
			html += '			<ul class="preview-items">';

			for(var i in theme.pageData.logo.data){

				var files  			= theme.pageData.logo.data[i].files;
				var texts  			= theme.pageData.logo.data[i].texts;
				var multiLangText 	= theme.pageData.logo.multiLangText;
				var multiLangFile 	= theme.pageData.logo.multiLangFile;

				html += '				<li class="preview-item">';
				// 추가/삭제 버튼 사용여부
				if(addable){
					//추가 버튼
					html += '		<div class="addView-div">';
					html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewItem(\'logo\',\''+pageId+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
					html += '			</a>';
					html += '		</div>';
					//삭제 버튼
					html += '		<div class="removeView-div">';
					html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewItem(\'menu\',\''+pageId+'\',\''+i+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
					html += '			</a>';
					html += '		</div>';
				}

				html += '					<a href="#" class="drop" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\'logo\',\''+i+'\'); return false;">';
				if(multiLangFile){
					if(files[pageLang + "-thumb"]){
						html += '						<img class="logo" name="'+this.typeCode["logo"]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
						//html += '						<img class="logo" name="'+this.typeCode["logo"]+'" index="'+i+'" src="'+files[this.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
					}else{
						html += '						<img class="logo" name="'+this.typeCode["logo"]+'" index="'+i+'">';
						html += '						<div class="common-div logo">';
						html += '							<div class="common-select-label-div">';
						html += '								<pre>'+_MULTILANG.themeModifyV003+'</pre>';
						html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
						html += '							</div>';
						html += '						</div>';
					}
				}

				if(multiLangText){
					var multiLangTextUseContentTypes = theme.pageData.logo.multiLangTextUseContentTypes;
					//title, content
					for(var j in multiLangTextUseContentTypes){
						html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode["logo"]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
					}
				}

				html += '					</a>';
				html += '				</li>';

			}
			html += '			</ul>';
			html += '		</div>';
		}

		//메뉴 를 사용할수있는 템플릿일 경우
		if(displayMenu){

			//view 추가 기능 설정 여부
			var addable = theme.pageData.menu.addable;

			html += '		<div class="content-menu view-wrap">';
			html += '			<ul class="preview-items">';
			for(var i in theme.pageData.menu.data){
				var files  			= theme.pageData.menu.data[i].files;
				var texts  			= theme.pageData.menu.data[i].texts;
				var multiLangText 	= theme.pageData.menu.multiLangText;
				var multiLangFile 	= theme.pageData.menu.multiLangFile;


				html += '				<li class="preview-item">';

				// 추가/삭제 버튼 사용여부
				if(addable){
					//추가 버튼
					html += '		<div class="addView-div">';
					html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewItem(\'menu\',\''+pageId+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
					html += '			</a>';
					html += '		</div>';
					//삭제 버튼
					html += '		<div class="removeView-div">';
					html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewItem(\'menu\',\''+pageId+'\',\''+i+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
					html += '			</a>';
					html += '		</div>';
				}

				html += '					<a href="#" class="drop" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\'menu\',\''+i+'\'); return false;">';
				if(multiLangFile){
					if(files[pageLang + "-thumb"]){
						html += '						<img class="menu" name="'+this.typeCode["menu"]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
					}else{
						html += '						<img class="menu" name="'+this.typeCode["menu"]+'" index="'+i+'">';
						html += '						<div class="common-div menu">';
						html += '							<div class="common-select-label-div">';
						html += '								<pre>'+_MULTILANG.themeModifyV004+'</pre>';
						html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
						html += '							</div>';
						html += '						</div>';
					}
				}
				if(multiLangText){
					var multiLangTextUseContentTypes = theme.pageData.menu.multiLangTextUseContentTypes;
					//title, content

					for(var j in multiLangTextUseContentTypes){
						html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode["menu"]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
					}
				}

				html += '					</a>';
				html += '				</li>';
			}
			html += '			</ul>';
			html += '		</div>';
		}

		//배너 를 사용할수있는 템플릿일 경우
		if(displayBanner){

			//view 추가 기능 설정 여부
			var addable = theme.pageData.banner.addable;

			html += '		<div class="content-banner view-wrap">';
			html += '			<ul class="preview-items">';
			for(var i in theme.pageData.banner.data){

				var files  			= theme.pageData.banner.data[i].files;
				var texts  			= theme.pageData.banner.data[i].texts;
				var multiLangText 	= theme.pageData.banner.multiLangText;
				var multiLangFile 	= theme.pageData.banner.multiLangFile;
				html += '				<li class="preview-item">';

				// 추가/삭제 버튼 사용여부
				if(addable){
					//추가 버튼
					html += '		<div class="addView-div">';
					html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewItem(\'banner\',\''+pageId+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
					html += '			</a>';
					html += '		</div>';
					//삭제 버튼
					html += '		<div class="removeView-div">';
					html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewItem(\'banner\',\''+pageId+'\',\''+i+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
					html += '			</a>';
					html += '		</div>';
				}



				html += '					<a href="#" class="drop" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\'banner\',\''+i+'\'); return false;">';
				if(multiLangFile){
					if(files[pageLang + "-thumb"]){
						html += '						<img class="banner" name="'+this.typeCode["banner"]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
						//html += '						<img class="banner" name="'+this.typeCode["banner"]+'" index="'+i+'" src="'+files[this.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
					}else{
						html += '						<img class="banner" name="'+this.typeCode["banner"]+'" index="'+i+'">';
						html += '						<div class="common-div banner">';
						html += '							<div class="common-select-label-div">';
						html += '								<pre>'+_MULTILANG.themeModifyV007+'</pre>';
						html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
						html += '							</div>';
						html += '						</div>';
					}
				}
				if(multiLangText){
					var multiLangTextUseContentTypes = theme.pageData.banner.multiLangTextUseContentTypes;
					//title, content
					for(var j in multiLangTextUseContentTypes){
						html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode["banner"]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
					}
				}

				html += '					</a>';
				html += '				</li>';
			}
			html += '			</ul>';
			html += '		</div>';
		}

		//센터 를 사용할수있는 템플릿일 경우
		if(displayCenter){
			//view 추가 기능 설정 여부
			var addable = theme.pageData.center.addable;

			html += '		<div class="content-center view-wrap">';
			html += '			<ul class="preview-items">';
			for(var i in theme.pageData.center.data){

				var files  			= theme.pageData.center.data[i].files;
				var texts  			= theme.pageData.center.data[i].texts;
				var multiLangText 	= theme.pageData.center.multiLangText;
				var multiLangFile 	= theme.pageData.center.multiLangFile;

				html += '				<li class="preview-item">';

				// 추가/ 삭제 버튼 사용여부
				if(addable){
					//추가 버튼
					html += '		<div class="addView-div">';
					html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewItem(\'center\',\''+pageId+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
					html += '			</a>';
					html += '		</div>';
					//삭제 버튼
					html += '		<div class="removeView-div">';
					html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewItem(\'center\',\''+pageId+'\',\''+i+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
					html += '			</a>';
					html += '		</div>';
				}

				html += '					<a href="#" class="drop" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\'center\',\''+i+'\'); return false;">';
				if(multiLangFile){
					if(files[pageLang + "-thumb"]){
						html += '						<img class="center" name="'+this.typeCode["center"]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
						//html += '						<img class="center" name="'+this.typeCode["center"]+'" index="'+i+'" src="'+files[this.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
					}else{
						html += '						<img class="center" name="'+this.typeCode["center"]+'" index="'+i+'">';
						html += '						<div class="common-div center">';
						html += '							<div class="common-select-label-div">';
						html += '								<pre>'+_MULTILANG.themeModifyV009+'</pre>';
						html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
						html += '							</div>';
						html += '						</div>';
					}
				}

				if(multiLangText){
					var multiLangTextUseContentTypes = theme.pageData.center.multiLangTextUseContentTypes;
					//title, content
					for(var j in multiLangTextUseContentTypes){
						html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode["center"]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
					}
				}
				html += '					</a>';
				html += '				</li>';
			}
			html += '			</ul>';
			html += '		</div>';
		}

		//슬라이더 전용
		if(displayAlbum){

			//view 추가 기능 설정 여부
			var addable 		= theme.pageData.album.addable;
			var col 			= theme.pageData.album.col;
			var row 			= theme.pageData.album.row;
			var total 			= theme.pageData.album.col * theme.pageData.album.row;
			var slidePageCount 	= Math.ceil(theme.pageData.album.data.length / total);

			html += '		<div class="content-album view-wrap">';


			//슬라이드 구현 1페이지 이상일 경우 슬라이드 버튼 추가
			if(slidePageCount > 1){
				//왼버튼
				html += '<div class="slider-move-btn-left">';
				html += '	<a href="#" onclick="javascript:ThemeMaker.moveSlide(\'left\',\''+pageId+'\'); return false;">';
				html += '		<img src='+RESOURCE_PATH + "/images/icon/slide_left.png"+'>';
				html += '	</a>';
				html += '</div>';

				//오른 버튼
				html += '<div class="slider-move-btn-right">';
				html += '	<a href="#" onclick="javascript:ThemeMaker.moveSlide(\'right\',\''+pageId+'\'); return false;">';
				html += '		<img src='+RESOURCE_PATH + "/images/icon/slide_right.png"+'>';
				html += '	</a>';
				html += '</div>';
			}


			html += '			<div class="slider" style="width: '+(slidePageCount * 1000)+'px">';

			endPoint : for(var ii = 0; ii < slidePageCount; ii++){

				html += '			<ul class="preview-items" group="'+ii+'">';

				for(var i = (ii * total); i < (ii * total) + total ; i++){

					//데이터 갯수까지만 실행한다.
					if(i == theme.pageData.album.data.length) break endPoint;

					var files  			= theme.pageData.album.data[i].files;
					var texts  			= theme.pageData.album.data[i].texts;
					var multiLangText 	= theme.pageData.album.multiLangText;
					var multiLangFile 	= theme.pageData.album.multiLangFile;

					html += '				<li class="preview-item" style="width:calc(100% /'+col+'); height:calc(100% /'+row+');">';

					if(addable){
						//view 추가 버튼
						html += '		<div class="addView-div">';
						html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewSlideItem(\'album\',\''+pageId+'\',\''+ii+'\'); return false;">';
						html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
						html += '			</a>';
						html += '		</div>';
						//view 삭제 버튼
						html += '		<div class="removeView-div">';
						html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewSlideItem(\'album\',\''+pageId+'\',\''+i+'\',\''+ii+'\'); return false;">';
						html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
						html += '			</a>';
						html += '		</div>';
					}


					html += '					<a href="#" class="drop" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\'album\',\''+i+'\'); return false;">';

					if(multiLangFile){
						if(files[pageLang + "-thumb"]){
							html += '						<img class="album" name="'+this.typeCode["album"]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
							//html += '						<img class="album" name="'+this.typeCode["album"]+'" index="'+i+'" src="'+files[this.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
						}else{
							html += '						<img class="album" name="'+this.typeCode["album"]+'" index="'+i+'">';
							html += '						<div class="common-div album">';
							html += '							<div class="common-select-label-div">';
							html += '								<pre>'+_MULTILANG.themeModifyV008+'</pre>';
							html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
							html += '							</div>';
							html += '						</div>';
						}
					}

					if(multiLangText){
						var multiLangTextUseContentTypes = theme.pageData.album.multiLangTextUseContentTypes;
						for(var j in multiLangTextUseContentTypes){
							html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode["album"]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
						}
					}
					html += '					</a>';
					html += '				</li>';
				}
				html += '			</ul>';
			}
			html += '			</div>';
			html += '		</div>';
		}

		//비디오 를 사용할수있는 템플릿일 경우(아직 적용 안되어 있음)
		if(displayVideo){

			//view 추가 기능 설정 여부
			var addable 		= theme.pageData.album.addable;
			var col 			= theme.pageData.album.col;
			var row 			= theme.pageData.album.row;
			var total 			= theme.pageData.album.col * theme.pageData.album.row;
			var slidePageCount 	= Math.ceil(theme.pageData.album.data.length / total);

			html += '		<div class="content-album view-wrap">';


			//슬라이드 구현 1페이지 이상일 경우 슬라이드 버튼 추가
			if(slidePageCount > 1){
				//왼버튼
				html += '<div class="slider-move-btn-left">';
				html += '	<a href="#" onclick="javascript:ThemeMaker.moveSlide(\'left\',\''+pageId+'\'); return false;">';
				html += '		<img src='+RESOURCE_PATH + "/images/icon/slide_left.png"+'>';
				html += '	</a>';
				html += '</div>';

				//오른 버튼
				html += '<div class="slider-move-btn-right">';
				html += '	<a href="#" onclick="javascript:ThemeMaker.moveSlide(\'right\',\''+pageId+'\'); return false;">';
				html += '		<img src='+RESOURCE_PATH + "/images/icon/slide_right.png"+'>';
				html += '	</a>';
				html += '</div>';
			}


			html += '			<div class="slider" style="width: '+(slidePageCount * 1000)+'px">';

			endPoint : for(var ii = 0; ii < slidePageCount; ii++){

				html += '			<ul class="preview-items" group="'+ii+'">';

				for(var i = (ii * total); i < (ii * total) + total ; i++){

					//데이터 갯수까지만 실행한다.
					if(i == theme.pageData.album.data.length) break endPoint;

					var files  			= theme.pageData.album.data[i].files;
					var texts  			= theme.pageData.album.data[i].texts;
					var multiLangText 	= theme.pageData.album.multiLangText;
					var multiLangFile 	= theme.pageData.album.multiLangFile;

					html += '				<li class="preview-item" style="width:calc(100% /'+col+'); height:calc(100% /'+row+');">';
					//view 추가/삭제 버튼
					if(addable){
						//추가 버튼
						html += '		<div class="addView-div">';
						html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewSlideItem(\'video\',\''+pageId+'\',\''+ii+'\'); return false;">';
						html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
						html += '			</a>';
						html += '		</div>';
						//삭제 버튼
						html += '		<div class="removeView-div">';
						html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewSlideItem(\'album\',\''+pageId+'\',\''+i+'\',\''+ii+'\'); return false;">';
						html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
						html += '			</a>';
						html += '		</div>';
					}


					html += '					<a href="#" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\'album\',\''+i+'\'); return false;">';

					if(multiLangFile){
						if(files[pageLang + "-thumb"]){
							html += '						<img class="album" name="'+this.typeCode["album"]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
							//html += '						<img class="album" name="'+this.typeCode["album"]+'" index="'+i+'" src="'+files[this.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
						}else{
							html += '						<img class="album" name="'+this.typeCode["album"]+'" index="'+i+'">';
							html += '						<div class="common-div album">';
							html += '							<div class="common-select-label-div">';
							html += '								<pre>'+_MULTILANG.themeModifyV006+'</pre>';
							html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
							html += '							</div>';
							html += '						</div>';
						}
					}

					if(multiLangText){
						var multiLangTextUseContentTypes = theme.pageData.album.multiLangTextUseContentTypes;
						for(var j in multiLangTextUseContentTypes){
							html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode["album"]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
						}
					}
					html += '					</a>';
					html += '				</li>';
				}
				html += '			</ul>';
			}
			html += '			</div>';
			html += '		</div>';
		}

		//갤러리 를 사용할수있는 템플릿일 경우(아직 적용 안되어 있음)
		if(displayGallery){

			//view 추가 기능 설정 여부
			var addable 		= theme.pageData.gallery.addable;
			var col 			= theme.pageData.gallery.col;
			var row 			= theme.pageData.gallery.row;
			var total 			= theme.pageData.gallery.col * theme.pageData.gallery.row;
			var slidePageCount 	= Math.ceil(theme.pageData.gallery.data.length / total);

			html += '		<div class="content-gallery view-wrap">';


			//슬라이드 구현 1페이지 이상일 경우 슬라이드 버튼 추가
			if(slidePageCount > 1){
				//왼버튼
				html += '<div class="slider-move-btn-left">';
				html += '	<a href="#" onclick="javascript:ThemeMaker.moveSlide(\'left\',\''+pageId+'\'); return false;">';
				html += '		<img src='+RESOURCE_PATH + "/images/icon/slide_left.png"+'>';
				html += '	</a>';
				html += '</div>';

				//오른 버튼
				html += '<div class="slider-move-btn-right">';
				html += '	<a href="#" onclick="javascript:ThemeMaker.moveSlide(\'right\',\''+pageId+'\'); return false;">';
				html += '		<img src='+RESOURCE_PATH + "/images/icon/slide_right.png"+'>';
				html += '	</a>';
				html += '</div>';
			}


			html += '			<div class="slider" style="width: '+(slidePageCount * 1000)+'px">';

			endPoint : for(var ii = 0; ii < slidePageCount; ii++){

				html += '			<ul class="preview-items" group="'+ii+'">';

				for(var i = (ii * total); i < (ii * total) + total ; i++){

					//데이터 갯수까지만 실행한다.
					if(i == theme.pageData.gallery.data.length) break endPoint;

					var files  			= theme.pageData.gallery.data[i].files;
					var texts  			= theme.pageData.gallery.data[i].texts;
					var multiLangText 	= theme.pageData.gallery.multiLangText;
					var multiLangFile 	= theme.pageData.gallery.multiLangFile;

					html += '				<li class="preview-item" style="width:calc(100% /'+col+'); height:calc(100% /'+row+');">';
					//view 추가/삭제 버튼
					if(addable){
						//추가 버튼
						html += '		<div class="addView-div">';
						html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewSlideItem(\'gallery\',\''+pageId+'\',\''+ii+'\'); return false;">';
						html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
						html += '			</a>';
						html += '		</div>';
						//삭제 버튼
						html += '		<div class="removeView-div">';
						html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewSlideItem(\'gallery\',\''+pageId+'\',\''+i+'\',\''+ii+'\'); return false;">';
						html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
						html += '			</a>';
						html += '		</div>';
					}


					html += '					<a href="#" class="drop" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\'gallery\',\''+i+'\'); return false;">';

					if(multiLangFile){
						if(files[pageLang + "-thumb"]){
							html += '						<img class="gallery" name="'+this.typeCode["gallery"]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
							//html += '						<img class="gallery" name="'+this.typeCode["gallery"]+'" index="'+i+'" src="'+files[this.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
						}else{
							html += '						<img class="gallery" name="'+this.typeCode["gallery"]+'" index="'+i+'">';
							html += '						<div class="common-div gallery">';
							html += '							<div class="common-select-label-div">';
							html += '								<pre>'+_MULTILANG.themeModifyV005+'</pre>';
							html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
							html += '							</div>';
							html += '						</div>';
						}
					}

					if(multiLangText){
						var multiLangTextUseContentTypes = theme.pageData.gallery.multiLangTextUseContentTypes;
						for(var j in multiLangTextUseContentTypes){
							html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode["gallery"]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
						}
					}
					html += '					</a>';
					html += '				</li>';
				}
				html += '			</ul>';
			}
			html += '			</div>';
			html += '		</div>';
		}

		//화면 렌더링 끝

		html += '	</li>';
		/*html += '	<li class="template-item-footer">';
		html += '		<button class="btn btn-primary" onclick="javascript:ThemeMaker.addTheme();">'+_MULTILANG.themeModifyBtnSave+'</button>';
		html += '		<button class="btn btn-primary" onclick="javascript:ThemeMaker.removePage(\''+theme.pageId+'\');">'+_MULTILANG.commonBtnDelete+'</button>';
		//다국어
		html += '	</li>';*/
		html += '</ul>';
		if(notice){
			defaultNotice(pageId + "("+theme.pageAlias+") "+_MULTILANG.themeModifyPageAdded+"", "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
		}

		$(target).append(html);
		ThemeMaker.changePageByLang(pageLang,pageId);
	}
	,moveSlide : function(dicection,pageId){

		var that = this;
		if(this.movingSlide) return;

		var maxVal = $("#" + pageId + " div.slider").css("width").replace(/[^-\d\.]/g, '');
		var nowLeftVal = $("#" + pageId + " div.slider").css("left").replace(/[^-\d\.]/g, '');

		var size = 1000;
		if(dicection == "left"){
			if(nowLeftVal == 0) return;
			this.movingSlide = true;
			var pixel = Number(nowLeftVal) + Number(size);
			$("#" + pageId + " div.slider").animate({
				left: pixel + "px"
			},300,function(){
				that.movingSlide = false;
			});

		}else{
			if((nowLeftVal * -1) == maxVal - 1000) return;
			this.movingSlide = true;
			var pixel = nowLeftVal - size;
			$("#" + pageId + " div.slider").animate({
				left: pixel + "px"
			},300,function(){
				that.movingSlide = false;
			});
		}
	}
	,movingSlide : false
	//반투명 배경 레이어 활성
	,setOpacity : function(){
		$("div#template-layer-popup").css("background-color","rgba(8, 8, 8, 0.4)");
		$("div#template-layer-popup").height($(window).height());
	}
	//반투명 배경 레이어 비활성
	,clearOpacity : function(){
		$("div#template-layer-popup").css("background-color","");
		$("div#template-layer-popup").height(0);
	}
	//설정 팝업을 돔에서 삭제한다.
	,closeEditPopup : function(){
		this.clearOpacity();
		$("div#template-layer-popup").empty();
		//팝업 컨텍스트의 메모리도 초기화
		if(this.popupContext){
			this.popupContext = null;
		}
	}
	//현재 시간 값으로 페이지 아이디를 생성한다.
	,makePageId : function(){
		return "P_" + new Date().getTime();
	}
	//preview-target : 팝업에 렌더링 되어있는 미리 보기 영역 태그명, index : view 리스트 배열의 인덱스, lang : 다국어 속성, prop : 변경할 popupContext 속성, resourceFileType 디비에서 받아온 mimeType
	,selectedResource : function(obj,resourceFileType){

		var popup = $("div#template-layer-popup");
		var previewTarget = $(obj).attr("preview-target");
		var index = $(obj).attr("index");
		var lang = $(obj).attr("lang");
		var prop = $(obj).attr("prop");

		var selectResource = $(obj).val();
		//섬네일 추가
		var selectResourceThumb = $(obj).find("option:selected").attr("thumb");
		var beforeResource = $(popup).find("[name=" + previewTarget + "][index="+index+"][lang="+lang+"]").attr("src").replace(_FILE_SERVER_HOST,'');
		var beforeRealResource = $(popup).find("[name=" + previewTarget + "][index="+index+"][lang="+lang+"]").attr("real-src").replace(_FILE_SERVER_HOST,'');

		//이전 리소스 리스트에 있는거 삭제  (noImg 삭제 안됨) 현재 src 값은 섬네일
//		if(!isNull(beforeResource)){
//			var idx = this.themeResourceList.indexOf(beforeResource);
//			if (idx > -1) this.themeResourceList.splice(idx, 1);
//		}
//		//진짜 파일 경로 정보 삭제
//		if(!isNull(beforeRealResource)){
//			var idx = this.themeResourceList.indexOf(beforeRealResource);
//			if (idx > -1) this.themeResourceList.splice(idx, 1);
//		}
//		//리소스 리스트에 추가
//		if(!isNull(selectResource)){
//			this.themeResourceList.push(selectResource);
//		}
//		//리소스 리스트에 섬네일 추가
//		if(!isNull(selectResourceThumb)){
//			this.themeResourceList.push(selectResourceThumb);
//		}
		this.popupContext[index][prop][lang] = isNull(selectResource) ? '' : selectResource;
		//언어타입-thumb 프로퍼티에 섬네일 추가
		this.popupContext[index][prop][lang + "-thumb"] = isNull(selectResourceThumb) ? '' : selectResourceThumb;

		//콘텐츠 타입 셋팅
		var contentType = "";

		if(isNull(resourceFileType)){
			contentType = "";
		}else{
			if(resourceFileType.startsWith("image")){
				contentType = "image";
			}else if(resourceFileType.startsWith("video")){
				contentType = "video";
			}
		}
		//리소스 파일 타입
		this.popupContext[index].contentType = contentType;

		if(!isNull(selectResource)){
			//$(popup).find("[name=" + previewTarget + "][index="+index+"][lang="+lang+"]").attr("src",selectResource);
			//팝업에서 보여주는 부분 썸네일로 변경 src = 썸네일 real-src 실제 파일 경로
			$(popup).find("[name=" + previewTarget + "][index="+index+"][lang="+lang+"]").attr("src",_FILE_SERVER_HOST + selectResourceThumb);
			$(popup).find("[name=" + previewTarget + "][index="+index+"][lang="+lang+"]").attr("real-src",_FILE_SERVER_HOST + selectResource);
			//$(popup).find("[name=" + previewTarget + "][index="+index+"][lang="+lang+"]").attr("real-path",selectResource);
		}else{
			$(popup).find("[name=" + previewTarget + "][index="+index+"][lang="+lang+"]").attr("src",RESOURCE_PATH+"/images/noImg.png");
			$(popup).find("[name=" + previewTarget + "][index="+index+"][lang="+lang+"]").attr("real-src",RESOURCE_PATH+"/images/noImg.png");
			//$(popup).find("[name=" + previewTarget + "][index="+index+"][lang="+lang+"]").attr("real-path",RESOURCE_PATH+"/images/noImg.png");
		}

	}
	//팝업 설정 화면에서 액션 타입 셀렉트 박스 변경 이벤트 - 액션 타입에 따른 데이터 입력폼을 렌더링 한다.
	,selectedActionType : function(obj){

		var popup 			= $("div#template-layer-popup");
		var prop 			= $(obj).attr("prop");
		var index 			= $(obj).attr("index");
		var appendTarget 	= $(obj).attr("append-target");
		var viewType 		= $(obj).attr("viewType");
		var pageId			= $(obj).attr("pageId");

		//이미 액션 데이터 입력 폼이 있을 경우  삭제
		var target = $(popup).find("[name=" + appendTarget + "][index="+index+"]");
		if($(target).find("[name=actionDataForm][index="+index+"]")){
			$(target).find("[name=actionDataForm][index="+index+"]").remove();
		}

		var actionData = this.popupContext[index].actionData;

		//선택된 액션 값이 없을 경우.
		if(isNull($(obj).val())) return;

		//페이지 이동
		if($(obj).val() === "A001"){
			var html = '';
			html += '<div class="col-md-5" name="actionDataForm" index="'+index+'">'
			html += '	<select name="actionData" class="form-control" index="'+index+'">';

			var pageIdList = this.getThemePageIdList();

			for(var i in pageIdList){
				//이전 셋팅된 값 체크
				var selected = pageIdList[i] == actionData ? 'selected' : '';
				html += '	<option value="'+pageIdList[i]+'" '+ selected +'>'+pageIdList[i]+' ('+this.getThemeData(pageIdList[i]).pageAlias+')</option>';
			}
			html += '	</select >';
			html += '</div>'
			$(target).append(html);

		//다국어 변경
		}else if($(obj).val() === "A002"){

			var theme = this.getThemeData(pageId);
			var multiLangTextTypes = theme.pageData[viewType].multiLangTextTypes;

			var html = '';
			html += '<div class="col-md-5" name="actionDataForm" index="'+index+'">'
			html += '	<select name="actionData" class="form-control" index="'+index+'">';

			for(var i in multiLangTextTypes){
				//이전 셋팅된 값 체크
				var selected = multiLangTextTypes[i] == actionData ? 'selected' : '';
				html += '	<option value="'+multiLangTextTypes[i]+'" '+ selected +'>'+_MULTILANG["themeModifyActionLang-" + multiLangTextTypes[i]]+'</option>';
			}
			html += '	</select >';
			html += '</div>'
			$(target).append(html);

		//웹 링크
		}else if($(obj).val() === "A003"){
			var html = '';
			html += '<div class="col-md-5" name="actionDataForm" index="'+index+'">';
			html += '	<input name="actionData" type="text" class="form-control" index="'+index+'" value="'+actionData+'" placeholder="http://xxx.com">';
			html += '</div>';
			$(target).append(html);
		//프론트 콜
		}else if($(obj).val() === "A004"){

			var theme = this.getThemeData(pageId);
			var frontCallTypes = theme.pageData[viewType].frontCallTypes;

			var html = '';
			html += '<div class="col-md-5" name="actionDataForm" index="'+index+'">'
			html += '	<select name="actionData" class="form-control" index="'+index+'">';

			for(var i in frontCallTypes){
				//이전 셋팅된 값 체크
				var selected = frontCallTypes[i].value == actionData ? 'selected' : '';
				html += '	<option value="'+frontCallTypes[i].value+'" '+ selected +'>'+_MULTILANG["themeModifyActionFront-" + frontCallTypes[i].value]+'</option>';
			}

			html += '	</select >';
			html += '</div>'
			$(target).append(html);
		//네이티브 기능
		}else if($(obj).val() === "A005"){

			var theme = this.getThemeData(pageId);
			var nativeFunctionTypes = theme.pageData[viewType].nativeFunctionTypes;
			var iotUseYn = $("#iotUseYn").val();
			var html = '';
			html += '<div class="col-md-5" name="actionDataForm" index="'+index+'">'
			html += '	<select name="actionData" class="form-control" index="'+index+'">';

			for(var i in nativeFunctionTypes){
				//이전 셋팅된 값 체크
				var selected = nativeFunctionTypes[i].value == actionData ? 'selected' : '';
				if(iotUseYn=="N"){
					if(!nativeFunctionTypes[i].value.startsWith("iot")){
						html += '	<option value="'+nativeFunctionTypes[i].value+'" '+ selected +'>'+_MULTILANG["themeModifyActionNative-" + nativeFunctionTypes[i].value]+'</option>';
					}
				}else{
					html += '	<option value="'+nativeFunctionTypes[i].value+'" '+ selected +'>'+_MULTILANG["themeModifyActionNative-" + nativeFunctionTypes[i].value]+'</option>';
				}
			}

			html += '	</select >';
			html += '</div>'
			$(target).append(html);
		}
	}
	//편집하려는 페이지 아이디와 편집하려는 view 타입을 받아서 html 가공 하여 팝업 에디터 화면을 렌더링 한다.
	,editView : function(pageId, viewType, viewIndex){
		//viewType 은 background,menu.. 등등 의 정의 해둔 json 에 view 명칭
		//배경화면 타입코드
		var that = this;
		this.closeEditPopup();
		//반투명 레이어 효과
		var theme = this.getThemeData(pageId);
		//background 정보
		var data = theme.pageData[viewType].data;
		//다국어 파일 사용여부
		var multiLangFile = theme.pageData[viewType].multiLangFile;
		//다국어 텍스트 사용여부
		var multiLangText = theme.pageData[viewType].multiLangText;
		//사용, 사용안함  설정 여부
		var setIsVisible = theme.pageData[viewType].setIsVisible;
		//그래비티 옵션 설정 여부
		var setGravity = theme.pageData[viewType].setGravity;
		//뷰 추가 기능 여부
		var addable = theme.pageData[viewType].addable;
		//액션 설정 기능 여부
		var setActionType = theme.pageData[viewType].setActionType;
		//다국어 파일 설정 가능한 리스트
		var multiLangFileTypes = theme.pageData[viewType].multiLangFileTypes;
		//다국어 텍스트 설정 가능한 리스트
		var multiLangTextTypes = theme.pageData[viewType].multiLangTextTypes;
		//시퀀스 입력 설정 여부( 현재 미사용 )
		var setSequence = theme.pageData[viewType].setSequence;
		//텍스트 사용시 사용하는 타입 리스트 (재목, 내용)
		var multiLangTextUseContentTypes = theme.pageData[viewType].multiLangTextUseContentTypes;
		//네이티브 액션 설정 타입 리스트
		var nativeFunctionTypes = theme.pageData[viewType].nativeFunctionTypes;
		//프론트콜 액션 설정 타입 리스트
		var frontCallTypes = theme.pageData[viewType].frontCallTypes;
		//페이지별 다국어 값
		var pageLang = theme.pageLang;

		//포인터 참조를 하기떄문에 extend 사용 불가.
		//this.popupContext = $.extend([], data);
		this.popupContext = JSON.parse(JSON.stringify(data));

		var typeCode = this.typeCode[viewType];

		//view 타입별로 설정할수 있는 리소스를 가져온다.
		this.getResourceByTypeCode(typeCode,pageLang,function(result){

			var popup = $("div#template-layer-popup");
			var html = '';
			html += '<div class="card card-register mx-auto mt-5 custom-themeModify-card">';
			//카드 헤더 시작
			/*html += '	<div class="card-header">';*/
//			html += '		<b>'+viewType+' 화면 설정</b>';
			/*html += '		<b>'+_MULTILANG["themeModify" + typeCode]+' '+_MULTILANG.themeModifyUiSet+'</b>';*/

			/*html += '       <button class="btn btn-warning" style="float:right; margin:0 5px;" onclick="javascript:ThemeMaker.closeEditPopup();">'+_MULTILANG.themeModifyBtnClose+'</button>';
			html += '		<button class="btn btn-primary" style="float:right; margin:0 5px;" onclick="javascript:ThemeMaker.adeptToPage(\''+theme.pageId+'\',\''+viewType+'\');">'+_MULTILANG.themeModifyBtnAdept+'</button>';*/
			//view 의 개수가 2개 이상일때 스크롤 이동 버튼 생성
//			if(that.popupContext.length > 1){
//				html += '<div class="scrollButtonWrap">';
//				html += '	<a href="#" onclick="javascript:ThemeMaker.movePopupScrollByButton(\'up\'); return false;">';
//				html += '		<img src='+RESOURCE_PATH + "/images/icon/scrollUp.png"+'>';
//				html += '	</a>';
//				html += '	<a href="#" onclick="javascript:ThemeMaker.movePopupScrollByButton(\'down\'); return false;">';
//				html += '		<img src='+RESOURCE_PATH + "/images/icon/scrollDown.png"+'>';
//				html += '	</a>';
//				html += '</div>';
//			}
			/*html += '	</div>';*/
			//--카드 헤더 끝

			//카드 바디 시작
			html += '	<div class="card-body">';
			//뷰 리스트 루프
			html += '		<div class="view-items">';
			for(var j in that.popupContext){

				html += '		<div class="form-group view-item" name="'+typeCode+'">';

				//다국어 텍스트 입력 설정 가능시.
				if(multiLangFile){
					//다국어 이미지 입력 폼 시작
/*					html += '	<div class="form-group">';
					html += '		<div class="page-header">';
			        html += '    		<h3>'+_MULTILANG.themeModifySetMultilangImage+'</h3>';
			        html += '    		<h5>'+_MULTILANG.themeModifyMultilang+' '+_MULTILANG["themeModify" + typeCode]+' '+_MULTILANG.themeModifySelectFile+'</h5>';
			        html += '		</div>';
					html += '	</div>';*/


					//다국어 파일설정 루프
					$.each(that.popupContext[j].files,function(key,value) {

						//multiLangFileTypes 리스트에 설정것만 처리
						if(!multiLangFileTypes.includes(key)) return true;
						//defaultLang 으로 설정된거만 렌더링
						//클라이언트 에서 선택한 지역의 의 파일 또는 텍스트에대한 에디팅만 팝업으로 렌더링
						if(key === pageLang || key ===  pageLang + "-focus"){
							html += '<div class="form-row">';
							html += '	<div class="col-md-3">';
							if(key === pageLang){
								html += '   	<h5 class="h5-common">'+_MULTILANG.themeModifyDefaultImage+'</h5>';
							}else if(key ===  pageLang + "-focus"){
								html += '   	<h5 class="h5-common">'+_MULTILANG.themeModifyFocusImage+'</h5>';
							}
							html += '	</div>';
							html += '	<div class="col-md-4">';

							var src = isNull(that.popupContext[j].files[key + "-thumb"]) ? RESOURCE_PATH+'/images/noImg.png' : _FILE_SERVER_HOST + that.popupContext[j].files[key + "-thumb"];
							var realSrc = isNull(that.popupContext[j].files[key]) ? RESOURCE_PATH+'/images/noImg.png' : _FILE_SERVER_HOST + that.popupContext[j].files[key];
							//var src = isNull(that.popupContext[j].files[key]) ? RESOURCE_PATH+'/images/noImg.png' : that.popupContext[j].files[key];

							html += '		<img name="preview" lang="'+key+'" index="'+j+'"  class="custom-edit-preview" src="'+src+'" real-src='+realSrc+'>';
							html += '	</div>';
							html += '	<div class="col-md-5">';
							//preview
							html += '		<select class="form-control selectResource" onchange="javascript:ThemeMaker.selectedResource(this, this.options[this.selectedIndex].getAttribute(\'resourceFileType\'));" prop="files" preview-target="preview" index="'+j+'" lang="'+key+'">';
							html += '			<option value="">'+_MULTILANG["themeModifyLang-" + key]+' '+_MULTILANG["themeModify" + typeCode]+' '+_MULTILANG.themeModifySelectDesc+'</option>';

							for(var i in result.data){
								//리소스가 있으면 기존 리소스 선택 처리
								//console.log(result.data[i].resourceUrl);
								//console.log(src);
								//썸네일 값이 같은 경우 콤보박스 선택 처리
								if(_FILE_SERVER_HOST + result.data[i].resourceThumbUrl === src){
								//if(result.data[i].resourceUrl === src){
									html += '	<option selected resourceFileType="'+result.data[i].resourceFileType+'" thumb="'+result.data[i].resourceThumbUrl+'" value="'+result.data[i].resourceUrl+'">'+result.data[i].resourceAlias+'</option>';
								}else{
									html += '	<option resourceFileType="'+result.data[i].resourceFileType+'" thumb="'+result.data[i].resourceThumbUrl+'" value="'+result.data[i].resourceUrl+'">'+result.data[i].resourceAlias+'</option>';
								}

//								if(result.data[i].resourceUrl === src){
//									html += '	<option selected resourceFileType="'+result.data[i].resourceFileType+'" value="'+result.data[i].resourceUrl+'">'+result.data[i].resourceAlias+'</option>';
//								}else{
//									html += '	<option resourceFileType="'+result.data[i].resourceFileType+'" value="'+result.data[i].resourceUrl+'">'+result.data[i].resourceAlias+'</option>';
//								}
							}

							html += '		</select>';
							html += '	</div>';
							html += '</div>';
							html += '<hr/>';
						}
					});
					//--다국어 이미지 입력 폼 끝
				}

				if(multiLangText){
					//다국어 텍스트 입력 폼 시작
					//다국어 이미지 입력 폼 시작
					html += '		<br>';
					html += '		<div class="form-group">';
					html += '			<div class="page-header">';
			        html += '    			<h5 class="h5-common"> '+_MULTILANG.themeModifySetMultilangText+' </h5>';
			        /*html += '    			<h5> '+_MULTILANG.themeModifyMultilang+' '+_MULTILANG["themeModify" + typeCode]+' '+_MULTILANG.themeModifyInputText+' </h5>';*/
			        html += '			</div>';
					html += '		</div>';
					html += '		<div class="form-row">';
					//다국어 텍스트 설정 루프
					$.each(that.popupContext[j].texts,function(key,value) {
						//json 에 설정된 국가만 표시
						if(!multiLangTextTypes.includes(key)) return true;
						//pageLang 으로 설정된거만 렌더링
						if(key === pageLang){
							var textObject = that.popupContext[j].texts[key];
							$.each(textObject,function(textType,val){
								//설정한 타이틀 또는 콘텐츠만 표시
								if(!multiLangTextUseContentTypes.includes(textType)) return true;

								html += '	<div class="col-md-6">';
								html += '	<br>';
								html += '	<input type="text" value="'+val+'" name="textByLang" lang="'+key+'" textType="'+textType+'" index="'+j+'" class="form-control" placeholder=\''+(_MULTILANG["themeModifyLang-" + key] + " " + _MULTILANG["themeModify-" + textType] + " " + _MULTILANG.themeModifyInputDesc )+'\'">';
								html += '	</div>';
							});
						}
					});

					html += '		</div>';
					//--국어 텍스트 입력 폼 시작 끝
				}

				if(setGravity){
					html += '		<div class="form-row">';
					html += '			<div class="col-md-3">';
					html += '    			<h5 class="h5-common"> '+_MULTILANG.themeModifySetPosition+' </h5>';
					html += '			</div>';
					html += '			<div class="col-md-4">';
					html += '				<select name="gravity" class="form-control selectResource" index="'+j+'">';

					var gravity = that.popupContext[j].gravity;

					html += '					<option value="0"> '+_MULTILANG.themeModifySetPositionDefault+'</option>';

					for(var k in theme.pageData[viewType].gravityTypes){
						var selected = theme.pageData[viewType].gravityTypes[k].value == gravity ? 'selected' : '';
						html += '				<option value="'+theme.pageData[viewType].gravityTypes[k].value+'" '+ selected +'>'+_MULTILANG["themeModifySetPosition-" + theme.pageData[viewType].gravityTypes[k].text ]+'</option>';
					}

					html += '				</select>'
					html += '			</div>'
					html += '		</div>'
					html += '		<hr/>';
				}

				if(setActionType){
					html += '		<div class="form-row" name="actionForm" index="'+j+'">';
					html += '       	<div class="col-md-3">'
					html += '    			<h5 class="h5-common">'+_MULTILANG.themeModifySetAction+'</h5>';
					/*html += '    			<h5>'+_MULTILANG["themeModify" + typeCode]+' '+_MULTILANG.themeModifySetActionDesc+'</h5>';*/
					html += '			</div>';
					html += '       	<div class="col-md-4" name="actionTypeForm" index="'+j+'">'
					html += '				<select class="form-control" name="actionType" prop="actionType" viewType="'+viewType+'"  pageId="'+pageId+'" onchange="javascript:ThemeMaker.selectedActionType(this);" append-target="actionForm" index="'+j+'">';
					html += '					<option value=""> '+_MULTILANG.themeModifyNoAction+' </option>';

					//현재 설정된 액션
					var actionType = that.popupContext[j].actionType;
					var actionData = that.popupContext[j].actionData;

					//액션 리스트
					for(var k in theme.pageData[viewType].actionTypes ){
						var selected = theme.pageData[viewType].actionTypes[k].value == actionType ? 'selected' : '';
						html += '				<option value="'+theme.pageData[viewType].actionTypes[k].value+'" '+ selected +'>'+_MULTILANG["themeModifyAction" + theme.pageData[viewType].actionTypes[k].value]+'</option>';
					}
					html += '				</select>';
					html += '			</div>';

					//이미 설정된 action 이 잇다면 타입에 따른 콤보박스를 렌더링 하고 값을 유지 해준다.
					if(!isNull(actionType)){
						//페이지 이동
						if(actionType === "A001"){

							html += '<div class="col-md-5" name="actionDataForm" index="'+j+'">'
							html += '	<select name="actionData" class="form-control" index="'+j+'">';

							//생성된 페이지 리스트
							var pageIdList = that.getThemePageIdList();

							for(var i in pageIdList){
								var selected = pageIdList[i] == actionData ? 'selected' : '';
								html += '	<option value="'+pageIdList[i]+'" '+ selected +'>'+pageIdList[i]+' ('+that.getThemeData(pageIdList[i]).pageAlias+')</option>';
							}
							html += '	</select >';
							html += '</div>'

						//다국어 변경
						}else if(actionType === "A002"){
							html += '<div class="col-md-5" name="actionDataForm" index="'+j+'">'
							html += '	<select name="actionData" class="form-control" index="'+j+'">';

							for(var i in multiLangTextTypes){
								var selected = multiLangTextTypes[i] == actionData ? 'selected' : '';
								html += '	<option value="'+multiLangTextTypes[i]+'" '+ selected +'>'+_MULTILANG["themeModifyActionLang-" + multiLangTextTypes[i]]+'</option>';
							}
							html += '	</select >';
							html += '</div>'

						//웹 링크
						}else if(actionType === "A003"){
							html += '<div class="col-md-5" name="actionDataForm" index="'+j+'">';
							html += '	<input name="actionData" type="text" class="form-control" index="'+j+'" value="'+actionData+'" placeholder="http://xxx.com">';
							html += '</div>';
						//프론트 콜
						}else if(actionType === "A004"){
							html += '<div class="col-md-5" name="actionDataForm" index="'+j+'">'
							html += '	<select name="actionData" class="form-control" index="'+j+'">';

							for(var i in frontCallTypes){
								var selected = frontCallTypes[i].value == actionData ? 'selected' : '';
								html += '	<option value="'+frontCallTypes[i].value+'" '+ selected +'>'+_MULTILANG["themeModifyActionFront-" + frontCallTypes[i].value ]+'</option>';
							}
							html += '	</select >';
							html += '</div>'

						//네이티브 기능
						}else if(actionType === "A005"){
							html += '<div class="col-md-5" name="actionDataForm" index="'+j+'">'
							html += '	<select name="actionData" class="form-control" index="'+j+'">';


							for(var i in nativeFunctionTypes){
								//이전 셋팅된 값 체크
								var selected = nativeFunctionTypes[i].value == actionData ? 'selected' : '';
								if(iotUseYn=="N"){
									if(!nativeFunctionTypes[i].value.startsWith("iot")){
										html += '	<option value="'+nativeFunctionTypes[i].value+'" '+ selected +'>'+_MULTILANG["themeModifyActionNative-" + nativeFunctionTypes[i].value]+'</option>';
									}
								}else{
									html += '	<option value="'+nativeFunctionTypes[i].value+'" '+ selected +'>'+_MULTILANG["themeModifyActionNative-" + nativeFunctionTypes[i].value]+'</option>';
								}
							}
							html += '	</select >';
							html += '</div>'

						//웹 링크
						}
					}
					html += '		</div>';
					html += '		<hr/>';
				}


				if(setIsVisible){
					html += '		<div class="form-row">';
					html += '			<div class="col-md-3">';
					html += '    			<h5 class="h5-common">'+_MULTILANG.themeModifySetDisplay+' </h5>';
					html += '			</div>';
					html += '			<div class="custom-control custom-checkbox">';
					var checked = !that.popupContext[j].isVisible ? "checked" : "";
					html += '				<input id="jb-checkbox'+j+'" type="checkbox" name="displayNone" '+checked+' index="'+j+'" class="custom-control-input">';
					html += '				<label class="custom-control-label" for="jb-checkbox'+j+'"><h7> '+_MULTILANG["themeModify" + typeCode]+' '+_MULTILANG.themeModifyCheckNoDisplay+'</h7></label>';
					html += '			</div>';
					html += '		</div>';
					html += '		<hr/>';
				}

				html += '		</div>';
			}
			html += '		</div>';
			html += '		<div class="popup-btn-div">';
			html += '			<button class="btn btn-primary popup-save-btn" onclick="javascript:ThemeMaker.adeptToPage(\''+theme.pageId+'\',\''+viewType+'\');">'+_MULTILANG.themeModifyBtnAdept+'</button>';
			html += '			<button class="btn btn-warning popup-cancel-btn" onclick="javascript:ThemeMaker.closeEditPopup();">'+_MULTILANG.themeModifyBtnClose+'</button>';
			html += '		</div>';
			html += '	</div>';
			html += '</div>';
			$(popup).append(html);

			//view 가 2개 이상일 경우 클릭한 스크롤 위치로 이동시키기 사용안함
			if(that.popupContext.length > 1){
				if(viewIndex > 0){
					that.viewIndex = Number(viewIndex);
					//nth-child 선택자는 1부터시작이기때문에 1값 증가.
					that.movePopupScrollByItemIndex(that.viewIndex);
				}
			}else{
				that.viewIndex = 0;
			}

		});
		this.setOpacity();
	}
	//전달받은 순서의 view 수정 위치로 스크롤을 이동 시킨다. 간헐적 headerHeight cardBodyPadding 값이 계산이 안되는 경우가 있음.
	,movePopupScrollByItemIndex : function(index){
		//var itemIndex = Number(this.viewIndex) + 1;
		var offset = $("#template-layer-popup .view-item").eq(index).position();
		var bodyHeight = $("#template-layer-popup > div > div.card-body").outerHeight();
		var cardBodyPadding = parseInt($("#template-layer-popup > div > div.card-body").css("padding"),10);
        $('#template-layer-popup > div > div.card-body').animate({scrollTop : offset.top - (bodyHeight + cardBodyPadding-700)}, 500);
	}
	//현재 미사용
//	,movePopupScrollByButton : function(direction){
//		if(direction === "up"){
//			if(this.viewIndex == 0){
//				console.log("처음");
//				return;
//			}else{
//				this.viewIndex = this.viewIndex - 1;
//				this.movePopupScrollByItemIndex(this.viewIndex);
//			}
//		}else{
//			if(this.viewIndex + 1 == $("#template-layer-popup > div > div.card-body > div.view-items .view-item").length){
//				console.log("마지막");
//				return;
//			}else{
//				this.viewIndex = this.viewIndex + 1;
//				this.movePopupScrollByItemIndex(this.viewIndex);
//			}
//
//		}
//	}
	//에디팅 한 데이터를 popup 컨텍스트에 적재 후 theme.pageData[viewType].data 에 팝업 컨텍스트값을 넣어준다. popupContext 는 팝업 이 닫힐시 null 로 초기화 된다.
	,adeptToPage : function(pageId, viewType){
		var that = this;
		var target = $("#template-body-div #" + pageId);
		var popup = $("div#template-layer-popup");
		var theme = this.getThemeData(pageId);
		var typeCode = this.typeCode[viewType];
		var multiLangTextTypes = theme.pageData[viewType].multiLangTextTypes;
		var multiLangTextUseContentTypes = theme.pageData[viewType].multiLangTextUseContentTypes;
		var pageLang = theme.pageLang;

		for(var i in this.popupContext){

			//시퀀스 적용 일단은 편집화면이 없기 때문에 무조건 순서대로 넣어줌
			//if(theme.pageData[viewType].setSequence){
			//	this.popupContext[i].sequence = Number(i);
			//}

			//미리보기 적용
			//$(target).find("img[name=" + typeCode +"][index="+i+"]").attr("src",this.popupContext[i].files[this.defaultLang]).attr("resource",this.popupContext[i].files[this.defaultLang]);

			//파일 미리 보기 적용
			if(theme.pageData[viewType].multiLangFile){
				//섬네일로 변경
				if(!isNull(this.popupContext[i].files[pageLang + "-thumb"]) || !isNull(this.popupContext[i].files[pageLang + "-focus-thumb"])){
					$(target).find("img[name=" + typeCode +"][index="+i+"]").next(".common-div").remove();
					if(!isNull(this.popupContext[i].files[pageLang + "-thumb"])){
						$(target).find("img[name=" + typeCode +"][index="+i+"]").attr("src",_FILE_SERVER_HOST + this.popupContext[i].files[pageLang + "-thumb"]);
					}else{
						$(target).find("img[name=" + typeCode +"][index="+i+"]").attr("src",_FILE_SERVER_HOST + this.popupContext[i].files[pageLang + "-focus-thumb"]);
					}
				}else{
					$(target).find("img[name=" + typeCode +"][index="+i+"]").attr("src","");
					var html='';
					html += '						<div class="common-div '+viewType+'">';
					html += '							<div class="common-select-label-div">';
					switch (this.typeCode[viewType]) {
					case "V001":
						html += '								<pre>'+_MULTILANG.themeModifyV001+'</pre>';
						break;
					case "V002":
						html += '								<pre>'+_MULTILANG.themeModifyV002+'</pre>';
						break;
					case "V003":
						html += '								<pre>'+_MULTILANG.themeModifyV003+'</pre>';
						break;
					case "V004":
						html += '								<pre>'+_MULTILANG.themeModifyV004+'</pre>';
						break;
					case "V005":
						html += '								<pre>'+_MULTILANG.themeModifyV005+'</pre>';
						break;
					case "V006":
						html += '								<pre>'+_MULTILANG.themeModifyV006+'</pre>';
						break;
					case "V007":
						html += '								<pre>'+_MULTILANG.themeModifyV007+'</pre>';
						break;
					case "V008":
						html += '								<pre>'+_MULTILANG.themeModifyV008+'</pre>';
						break;
					case "V009":
						html += '								<pre>'+_MULTILANG.themeModifyV009+'</pre>';
						break;
					case "V010":
						html += '								<pre>'+_MULTILANG.themeModifyV010+'</pre>';
						break;
					default:
						break;
					}
					html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
					html += '							</div>';
					html += '						</div>';
					$(target).find("img[name=" + typeCode +"][index="+i+"]").parent(".drop").append(html);

				}
				//$(target).find("img[name=" + typeCode +"][index="+i+"]").attr("src",this.popupContext[i].files[this.defaultLang]);
			}

			//멀티 텍스트 입렵 설정 기능 사용여부 체크
			if(theme.pageData[viewType].multiLangText){
				//입력설정에 있는 타입만 저장한다. type =  ko,us,cn,jp
				multiLangTextTypes.forEach(function(type) {
					//컨텍스트에 텍스트 저장

					//현재 편집국가 페이지 데이터만
					if(type === pageLang){
						//subject, content 배열
						for(var j in multiLangTextUseContentTypes){

							var text = $(popup).find("[name=\"textByLang\"][index="+i+"][textType="+multiLangTextUseContentTypes[j]+"][lang="+type+"]").val();
							that.popupContext[i].texts[type][multiLangTextUseContentTypes[j]] = text;
							//미리보기로 설정된 언터의 파일만 미리보기에 적용
							if(type == pageLang){
								$(target).find("span."+multiLangTextUseContentTypes[j]+"[name=" + typeCode +"][index="+i+"]").text(text);
							}
						}
					}
				});
			}

			//사용 미사용 설정 기능 사용여부 체크
			if(theme.pageData[viewType].setIsVisible){
				//사용안함 체크시 true 로 저장
				var isVisible = !$(popup).find("[name=\"displayNone\"][index="+i+"]").is(":checked");
				this.popupContext[i].isVisible = isVisible;
			}

			//그래비티 설정 기능 사용여부 체크
			if(theme.pageData[viewType].setGravity){
				var gravity = $(popup).find("[name=\"gravity\"][index="+i+"]").val();
				this.popupContext[i].gravity = Number(gravity);
			}

			//액션 설정 기능 사용 여부 체크 undefined 의 경우는 "" 으로 저장
			if(theme.pageData[viewType].setActionType){
				var actionType = isNull($(popup).find("[name=\"actionType\"][index="+i+"]").val()) ? "" : $(popup).find("[name=\"actionType\"][index="+i+"]").val();
				var actionData = isNull($(popup).find("[name=\"actionData\"][index="+i+"]").val()) ? "" : $(popup).find("[name=\"actionData\"][index="+i+"]").val();
				this.popupContext[i].actionType = actionType;
				this.popupContext[i].actionData = actionData;
			}
		}

		//theme.pageData[viewType] 바로 하위에 있는 프로퍼티는 관리자에서 현재는 json 데이터를 직접 처리 해야한다. theme.pageData[viewType].data 만 관리자 화면에서 관장함.
		theme.pageData[viewType].data = this.popupContext;

		defaultNotice(pageId + " " + _MULTILANG.themeModifyPage + " " + _MULTILANG["themeModify" + typeCode] + " " + _MULTILANG.themeModifyAdeptdesc, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
		this.closeEditPopup();
	}
	//url 에서 파일명만 추출 해서 리턴.
	,getFileName : function(path){
		var arSplitUrl   = path.split("/");
		var arFileName         = arSplitUrl[path.split("/").length - 1];
		return arFileName;
	}
	//리소스 타입에 따른 등록 된 리스트를 가져온다. 데이터 가져온후 파라미터로 받은 콜백에 결과를 넣어서 실행한다.
	,getResourceByTypeCode : function(typeCode,resourceLangType,callback){
		var that = this;
		var param = {
			"companyId" : $("input[name=companyId]").val()
			,"typeCode" : typeCode
	  		,"resourceLangType" : resourceLangType
		}
		$.ajax({
			type	: "POST",
		  	url		: "/resource/type",
		  	data  : JSON.stringify(param),
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(result, status, xhr){
		  		if(result.result === XHR_REQUEST_SUCCESS){
		  			if(typeof callback === "function"){
			  			callback(result);
			  		}
		  		}else{
		  			defaultAlert(result.msg,null,function(){
		  				that.clearOpacity();
		  			},null);
		  		}
		  	}
		});
	}

	//디비에 테마정보를 저장한다.
	,addTheme : function(callback){
		var that = this;
		if(isNull($("input#theme-name").val())){
			this.openThemeNamePopup();
			return;
		}
		//themeDataMap >> themeData 배열로 변환한다.
		var themePageIdList = this.getThemePageIdList();
		var dataTmp = Object.values(this.themeDataMap);
		//삭제될 페이지 목록
		var deletePageList = this.deletePageList;

		//페이지 삭제 => 메모리에 저장되어있던 삭제 페이지를 저장전에 일괄 삭제한후 저장한다.
		for (var i = 0; i < deletePageList.length; i++) {
			//페이지 IDList에서 삭제목록 삭제
			if(themePageIdList.includes(deletePageList[i])){
				var idx = themePageIdList.indexOf(deletePageList[i]);
				themePageIdList.splice(idx,1);
			}
			//페이지 데이터에서 삭제목록 삭제
			if(Object.keys(this.themeDataMap).includes(deletePageList[i])){
				delete this.themeDataMap[deletePageList[i]];
			}
		}

		var themeData = JSON.stringify(Object.values(this.themeDataMap));
		var list = new Array();
		$.each(this.themeDataMap, function(pageId,page){
			//pageLang 삭제
			delete page.pageLang;
			$.each(page.pageData,function(viewType,views){
				views.data.forEach(function(view){
					$.each(view.files,function(k,v){
						//값이 없어나 썸네일 파일은 제외
						if(v && v.indexOf('THUMB_') === -1){
							list.push(v);
						}
					});
				});
			});
		});

		//중복 리소스는 제거한다.
		list = list.filter( (item, idx, array) => {
			return array.indexOf( item ) === idx ;
		});

		var param = {
			"companyId" : $("input[name=companyId").val()
			,"themeId" : this.themeId
			,"themeData" : themeData
			,"themeName" : $("input#theme-name").val()
			,"useYn" : "Y"
			,"themePageCount" : themePageIdList.length
			,"themePageIdList" : JSON.stringify(themePageIdList)
			//,"themeResourceList" : JSON.stringify(this.themeResourceList)
			,"themeResourceList" : JSON.stringify(list)
		}

		$.ajax({
	 		type	: this.sendType,//신규등록 POST, 기존내용변경 PUT
	 		url		: "/theme",
	 		data  : JSON.stringify(param),
	 		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	 		dataType	: "json",
	 		success	: function(data, status, xhr){
	 			if(data.result === XHR_REQUEST_SUCCESS){
	 				if(callback && typeof callback === "function"){
	 					callback();
	 				}

	 				defaultConfirm(
	 					data.msg
	 					//확인 - 계속 편집 ( 수정 페이지로 이동 시킴)
	 					,function(){
	 						location.href = "/theme/" + data.themeId + "?companyId=" + $("input[name=companyId]").val() + "&returnUrl=" + encodeURIComponent($("input[name=returnUrl]").val());
	 					}
	 					//취소 - 편집 끝내기
	 					,function(){
	 						moveToReutrnUrl();
	 					},null);
	 			}else{
	 				defaultAlert(data.msg,null,null,null);
	 				return;
	 			}
	 		}
	 	});
	}
	//새로 테마를 추가시 테마명을 설정 팝업을 띄운다.
	,openThemeNamePopup : function(){
		var popup = $("div#template-layer-popup");
		var html = '';
		html +='<div class="card card-register mx-auto mt-5 custom-themeModify-card">';
		html +='	<div class="card-header">'+_MULTILANG.themeModifySetThemeName+'</div>';
		html +='	<div class="card-body">';
		html +='		<div class="form-group">';
		html +='			<div class="form-row">';
		html +='				<div class="col-md-12">';
		html +='					<label for="companyAddress">'+_MULTILANG.themeModifyPhThemeName+'</label>';
		html +='					<input maxlength="20" id="themeName" type="text" class="form-control">';
		html +='				</div>';
		html +='			</div>';
		html +='		</div>';
		html +='		<button type="button" class="btn btn-primary" onclick="javascript:ThemeMaker.saveThemeName();">'+_MULTILANG.commonBtnOk+'</button>';
		html +='		<button class="btn btn-warning" onclick="javascript:ThemeMaker.closeEditPopup();">'+_MULTILANG.commonBtnCancel+'</button>';
		html +='	</div>';
		html +='</div>';
		$(popup).append(html);
	}
	,openThemePageAliasPopup : function(){

		if(isNull($("select[name=layoutTemplateCode").val())){
			defaultAlert(_MULTILANG.themeModifyNoSelectTemplate,null,null,null);
			return;
		}

		var popup = $("div#template-layer-popup");
		var html = '';
		html +='<div class="card card-register mx-auto mt-5 custom-themeModify-card">';
		html +='	<div class="card-header">'+_MULTILANG.themeModifySetPageName+'</div>';
		html +='	<div class="card-body">';
		html +='		<div class="form-group">';
		html +='			<div class="form-row">';
		html +='				<div class="col-md-12">';
		html +='					<label for="pageAlias">'+_MULTILANG.themeModifyPhSetPageName+'</label>';
		html +='					<input maxlength="20" id="pageAlias" type="text" class="form-control">';
		html +='				</div>';
		html +='			</div>';
		html +='		</div>';
		html +='		<button type="button" class="btn btn-primary" onclick="javascript:ThemeMaker.addLayoutPage();">'+_MULTILANG.commonBtnOk+'</button>';
		html +='		<button class="btn btn-warning" onclick="javascript:ThemeMaker.closeEditPopup();">'+_MULTILANG.commonBtnCancel+'</button>';
		html +='	</div>';
		html +='</div>';
		$(popup).append(html);
	}
	//themeDataMap 에 테마명을 갱신하고 팝업을 돔에서 삭제한다.
	,saveThemeName : function(){
		var popup = $("div#template-layer-popup");
		if($(popup).find("input#themeName").val().trim().length > 0){
			this.themeName = $(popup).find("input#themeName").val();
			$("input#theme-name").val($(popup).find("input#themeName").val());
			this.closeEditPopup();
			defaultNotice(_MULTILANG.themeModifySavedThemeName, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
			//$.toaster({ priority : "success", title : "알림", message : "테마 이름 이 설정 되었습니다.", timeout : 10000 });
		}else{
			defaultAlert(_MULTILANG.themeModifyWrongThemeName,null,function(){
				$(popup).find("input#themeName").focus();
			},null);
			return;
		}
	}
	//RDB 에서 테마를 삭제한다. (실제 물리 삭제 : 굳이 빈데이터를 저장할 필요가 없기 때문에)
	,removeTheme(){
		if(isNull(this.themeId)) return;
		var param = {
			"themeId" : this.themeId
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
	 					moveToReutrnUrl();
	 				},null)
	 			}else{
	 				defaultAlert(data.msg,null,function(){
	 					moveToReutrnUrl();
	 				},null);
	 			}
	 		}
	 	});

	}
	//현재의 페이지를 삭제 후 저장한다.
	,removePage : function(){
		var that = this;

		var deletePageIdList = [];
		$(".template-preview-ul").each(function() {
			if($(this).find(".page-select-input").prop("checked")){
				var callbackParamTmp = {
					"pageId" : $(this).attr("id")
					/*,"mode"	 : that.editMode*/
				}
				deletePageIdList.push(callbackParamTmp);
			}
		});
		if(deletePageIdList.length==0){
			defaultAlert(_MULTILANG.themeModifyEmptyPage,null,function(){
			},null);
			return;
		}
		/*var callbackParam = {
			"pageId" : pageId
			,"mode" : this.editMode
		}*/

		defaultConfirm(
		_MULTILANG.themeModifyDeletePageConfirm
		//확인 - 계속 편집 ( 수정 페이지로 이동 시킴)0
		,function(param){
			//param의 mode가 각각 다를수있다 => 없다. 신규 테마냐 아니냐에 따라 ADD/MODIFY로 구분
			for (var i = 0; i < param.length; i++) {
				var pageAlias = that.themeDataMap[param[i].pageId].pageAlias;
				//메모리에서 해당 페이지 데이터 지우기
				//delete that.themeDataMap[param[i].pageId];
				//화면에서 지우기
				$("#" + param[i].pageId).remove();
				that.deletePageList.push(param[i].pageId);
			}

			//여기까지 메모리에서 데이터 지우는 로직

			//수정에서 삭제일 경우(이미 RDB 에 데이터가 저장 되어 있다.)
			/*if(that.editMode==="MODIFY"){
				//데이터 변경
				if(Object.keys(that.themeDataMap) != 0){
					that.addTheme(function(){
						defaultNotice(_MULTILANG.themeModifyDeletedPage, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
					});
				//페이지가 없기때문에 삭제
				}else{
					//that.removeTheme();
				}

			//신규 등록일 경우(RDB 에 데이터 없을 경우)
			}else{
				defaultNotice(_MULTILANG.themeModifyDeletedPage, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
			}*/
			defaultNotice(_MULTILANG.themeModifyDeletedPage, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
			return;
		}
		//취소 - 편집 끝내기
		,function(mode){
			return;
		},deletePageIdList);
		//
	}
	//페이지 생성 클릭 이벤트 선택된 레이아웃 템플릿 데이터를 가져와서 미리보기를 렌더링한다.
	,addLayoutPage : function(){
		var that = this;
		var popup = $("div#template-layer-popup");
		var pageAlias = $(popup).find("input#pageAlias").val();

		if(isNull(pageAlias)){
			defaultAlert(_MULTILANG.themeModifyNoPageName,null,function(){
				$(popup).find("input#pageAlias").focus();
			},null);
			return;
		}
		if(isNull($("select[name=layoutTemplateCode]").val())){
			defaultAlert(_MULTILANG.themeModifyNoSelectTemplate,null,null,null);
			return;
		}

		$.ajax({
			type	: "GET",
		  	url		: "/layout/code/" + $("select[name=layoutTemplateCode]").val(),
		  	data  : null,
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(result, status, xhr){
		  		if(result && result.data && result.data.layoutTemplateData){
		  			var themeTemplateData = JSON.parse(result.data.layoutTemplateData);
		  			themeTemplateData.pageLang = that.defaultLang;
		  			var pageId = that.putThemeData(themeTemplateData,pageAlias);
		  			//새로 만든 페이지를 메모리상 DataList에 추가해준다.
		  			//다국어 선택시 저장되지 않는 부분 해결
		  			that.themeDataList.push(themeTemplateData);
		  			that.closeEditPopup();
		  			that.renderPreview(pageId,"notice");
		  		}else{
		  			defaultAlert(_MULTILANG.themeModifyDataLoadFail,null,function(){
		  				location.reload(true);
		  			},null);
		  		}
		  	}
		});
	}
	//현재 페이지에 해당 뷰 리스트에 뷰 데이터 를 하나 추가하고 갱신된 데이터를 바탕으로 다시 그린다. (수정 팝업에서 뷰 리스트에 인덱스 값을 참조하기 때문에 , 추가 또는 삭제시 view 의 인덱스값이 재설정이 되어야 하기 때문)
	,addViewItem : function(viewType, pageId){
		var that = this;
		var theme = this.getThemeData(pageId);
		//추가가능한 뷰 개수
		var addableMaxCount = theme.pageData[viewType].addableMaxCount;
		//현재 렌더링 되어 있는 view 개수
		var index = theme.pageData[viewType].data.length;

		var typeCode = this.typeCode[viewType];
		var pageLang = theme.pageLang;
		//개수제한 값보다 같거나 클경우 생성 x
		if(index >= addableMaxCount){
			defaultAlert(_MULTILANG["themeModify" + typeCode] + _MULTILANG.themeModifyIs + " " + addableMaxCount + " " + _MULTILANG.themeModifyMax,null,null,null);
			return;
		}

		//포인터 참조를 하기떄문에 extend 사용 불가.
		//var view = $.extend({}, theme.pageData[viewType].data[index-1]);
		//var view = JSON.parse(JSON.stringify(theme.pageData[viewType].data[index-1]));
		//기존 마지막 인덱스꺼복사  ----> 에서 빈객체로 변경
		var view  = {
				"texts": {
					"ko": {"subject": "","content": ""},
					"us": {"subject": "","content": ""},
					"cn": {"subject": "","content": ""},
					"jp": {"subject": "","content": ""}
				},
				"actionType": "",
				"actionData": "",
				"sequence": 0,
				"files": {
					"ko": "",
					"us": "",
					"cn": "",
					"jp": "",
					"ko-focus": "",
					"us-focus": "",
					"cn-focus": "",
					"jp-focus": "",
		            "ko-thumb": "",
		            "us-thumb": "",
		            "cn-thumb": "",
		            "jp-thumb": "",
		            "ko-focus-thumb": "",
		            "us-focus-thumb": "",
		            "cn-focus-thumb": "",
		            "jp-focus-thumb": ""
				},
				"isVisible": true,
				"contentType": "",
				"gravity": 0
		}

		theme.pageData[viewType].data[index] = view;

		//갱신한 데이터로 다시 그릴 위치
		var target = $("#" + pageId).find(".content-" + viewType).find(".preview-items");
		//비우기
		$(target).empty();

		var multiLangText 	= theme.pageData[viewType].multiLangText;
		var multiLangFile 	= theme.pageData[viewType].multiLangFile;

		var addable = theme.pageData[viewType].addable;

		var html = '';
		for(var i in theme.pageData[viewType].data){
			var files  	= theme.pageData[viewType].data[i].files;
			var texts	= theme.pageData[viewType].data[i].texts;

			html += '				<li class="preview-item">';
			// 추가/삭제 버튼 추가 여부
			if(addable){
				//추가 버튼
				html += '		<div class="addView-div">';
				html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewItem(\'menu\',\''+pageId+'\'); return false;">';
				html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
				html += '			</a>';
				html += '		</div>';
				//삭제
				html += '		<div class="removeView-div">';
				html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewItem(\''+viewType+'\',\''+pageId+'\',\''+i+'\'); return false;">';
				html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
				html += '			</a>';
				html += '		</div>';
			}
			html += '					<a href="#" class="drop" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\''+viewType+'\',\''+i+'\'); return false;">';

			//다국어 이미지 또는 동영상 파일 사용여부
			if(multiLangFile){
				if(files[pageLang + "-thumb"]){
					html += '						<img class="'+viewType+'" name="'+this.typeCode[viewType]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
				}else{
					html += '						<img class="menu" name="'+this.typeCode[viewType]+'" index="'+i+'">';
					html += '						<div class="common-div '+viewType+'">';
					html += '							<div class="common-select-label-div">';
					html += '								<pre>'+_MULTILANG.themeModifyV004+'</pre>';
					html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
					html += '							</div>';
					html += '						</div>';
				}
				//html += '						<img class="'+viewType+'" name="'+this.typeCode[viewType]+'" index="'+i+'" src="'+files[that.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
			}

			//다국어 텍스트 파일 사용여부
			if(multiLangText){
				//설정된 텍스트 입력 타입  title, content
				var multiLangTextUseContentTypes = theme.pageData[viewType].multiLangTextUseContentTypes;
				for(var j in multiLangTextUseContentTypes){
					html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode[viewType]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
				}
			}

			html += '					</a>';
			html += '				</li>';
		}
		$(target).append(html);

		defaultNotice(pageId + " " + _MULTILANG.themeModifyAtPage + " " + _MULTILANG["themeModify" + typeCode] + " " + _MULTILANG.themeModifyAdded, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
	}
	//미리보기 영역을 삭제하고 themeDataMap 을 갱신  (index 재부여 프로세스 필요)
	,removeViewItem : function(viewType,pageId,index){
		var that = this;
		var theme = this.getThemeData(pageId);
		var pageLang = theme.pageLang;
		var typeCode = this.typeCode[viewType];

		//임시적으로 1개는 뷰를 유지하게끔 조건
		if(theme.pageData[viewType].data && theme.pageData[viewType].data.length === 1){
			defaultAlert(_MULTILANG.themeModifyNoMoreDelete,null,null,null);
			return;
		}

		//themeDataMap 에서 데이터 삭제
		var removeViewData = theme.pageData[viewType].data.splice(Number(index),1);

		//themeResourceList 에서 데이터 삭제
//		theme.pageData[viewType].multiLangFileTypes.forEach(function(type){
//			if(!isNull(removeViewData[0].files[type])){
//				var idx = that.themeResourceList.indexOf(removeViewData[0].files[type]);
//				if (idx > -1) {
//					that.themeResourceList.splice(idx, 1);
//				}
//			}
//		});
		//갱신한 데이터로 다시 그릴 위치
		var target = $("#" + pageId).find(".content-" + viewType).find(".preview-items");
		//비우기
		$(target).empty();

		var multiLangText 	= theme.pageData[viewType].multiLangText;
		var multiLangFile 	= theme.pageData[viewType].multiLangFile;

		var addable = theme.pageData[viewType].addable;

		//모든 뷰의 html 구조는 같다.
		var html = '';
		html += '			<ul class="preview-items">';
		for(var i in theme.pageData[viewType].data){
			var files  	= theme.pageData[viewType].data[i].files;
			var texts	= theme.pageData[viewType].data[i].texts;

			html += '				<li class="preview-item">';
			//추가/삭제 버튼 추가 여부
			if(addable){
				//추가 버튼
				html += '		<div class="addView-div">';
				html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewItem(\'menu\',\''+pageId+'\'); return false;">';
				html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
				html += '			</a>';
				html += '		</div>';
				//삭제 버튼
				html += '		<div class="removeView-div">';
				html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewItem(\''+viewType+'\',\''+pageId+'\',\''+i+'\'); return false;">';
				html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
				html += '			</a>';
				html += '		</div>';
			}
			html += '					<a href="#" class="drop" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\''+viewType+'\',\''+i+'\'); return false;">';

			//다국어 이미지 또는 동영상 파일 사용여부
			if(multiLangFile){
				if(files[pageLang + "-thumb"]){
					html += '						<img class="'+viewType+'" name="'+this.typeCode[viewType]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
				}else{
					html += '						<img class="menu" name="'+this.typeCode[viewType]+'" index="'+i+'">';
					html += '						<div class="common-div '+viewType+'">';
					html += '							<div class="common-select-label-div">';
					switch (this.typeCode[viewType]) {
					case "V001":
						html += '								<pre>'+_MULTILANG.themeModifyV001+'</pre>';
						break;
					case "V002":
						html += '								<pre>'+_MULTILANG.themeModifyV002+'</pre>';
						break;
					case "V003":
						html += '								<pre>'+_MULTILANG.themeModifyV003+'</pre>';
						break;
					case "V004":
						html += '								<pre>'+_MULTILANG.themeModifyV004+'</pre>';
						break;
					case "V005":
						html += '								<pre>'+_MULTILANG.themeModifyV005+'</pre>';
						break;
					case "V006":
						html += '								<pre>'+_MULTILANG.themeModifyV006+'</pre>';
						break;
					case "V007":
						html += '								<pre>'+_MULTILANG.themeModifyV007+'</pre>';
						break;
					case "V008":
						html += '								<pre>'+_MULTILANG.themeModifyV008+'</pre>';
						break;
					case "V009":
						html += '								<pre>'+_MULTILANG.themeModifyV009+'</pre>';
						break;
					case "V010":
						html += '								<pre>'+_MULTILANG.themeModifyV010+'</pre>';
						break;
					default:
						break;
					}
					html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
					html += '							</div>';
					html += '						</div>';
				}
				//html += '						<img class="'+viewType+'" name="'+this.typeCode[viewType]+'" index="'+i+'" src="'+files[that.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
			}

			//다국어 텍스트 파일 사용여부
			if(multiLangText){
				//설정된 텍스트 입력 타입  title, content
				var multiLangTextUseContentTypes = theme.pageData[viewType].multiLangTextUseContentTypes;
				for(var j in multiLangTextUseContentTypes){
					html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode[viewType]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
				}
			}

			html += '					</a>';
			html += '				</li>';
		}
		$(target).append(html);

		defaultNotice(pageId + " " + _MULTILANG.themeModifyAtPage + " " + _MULTILANG["themeModify" + typeCode] + " " + _MULTILANG.themeModifyDeleted, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
	}
	//슬라이드 페이지에 뷰 아이템을 추가한다.
	,addViewSlideItem : function(viewType, pageId, slideIndex){
		var that = this;
		var theme = this.getThemeData(pageId);
		var pageLang = theme.pageLang;

		//추가가능한 뷰 개수
		var addableMaxCount = theme.pageData[viewType].addableMaxCount;
		//현재 렌더링 되어 있는 view 개수
		var index = theme.pageData[viewType].data.length;

		var typeCode = this.typeCode[viewType];
		//개수제한 값보다 같거나 클경우 생성 x
		if(index >= addableMaxCount){
			defaultAlert(_MULTILANG["themeModify" + typeCode] + _MULTILANG.themeModifyIs + " " + addableMaxCount + " " + _MULTILANG.themeModifyMax,null,null,null);
			return;
		}

		//포인터 참조를 하기떄문에 extend 사용 불가.
		//var view = $.extend({}, theme.pageData[viewType].data[index-1]);
		//var view = JSON.parse(JSON.stringify(theme.pageData[viewType].data[index-1]));
		//기존 마지막 인덱스꺼복사  ----> 에서 빈객체로 변경
		var view  = {
				"texts": {
					"ko": {"subject": "","content": ""},
					"us": {"subject": "","content": ""},
					"cn": {"subject": "","content": ""},
					"jp": {"subject": "","content": ""}
				},
				"actionType": "",
				"actionData": "",
				"sequence": 0,
				"files": {
					"ko": "",
					"us": "",
					"cn": "",
					"jp": "",
					"ko-focus": "",
					"us-focus": "",
					"cn-focus": "",
					"jp-focus": "",
					"ko-thumb": "",
		            "us-thumb": "",
		            "cn-thumb": "",
		            "jp-thumb": "",
		            "ko-focus-thumb": "",
		            "us-focus-thumb": "",
		            "cn-focus-thumb": "",
		            "jp-focus-thumb": ""
				},
				"isVisible": true,
				"contentType": "",
				"gravity": 0
		}

		theme.pageData[viewType].data[index] = view;

		//갱신한 데이터로 다시 그릴 위치

		var target = $("#" + pageId).find(".content-" + viewType);
		//비우기
		$(target).empty();

		var addable = theme.pageData[viewType].addable;
		var col = theme.pageData[viewType].col;
		var row = theme.pageData[viewType].row;
		var total = theme.pageData[viewType].col * theme.pageData[viewType].row;
		var slidePageCount = Math.ceil(theme.pageData[viewType].data.length / total);

		var html = '';

		//슬라이드 구현 1페이지 이상일 경우 슬라이드 버튼 추가
		if(slidePageCount > 1){
			//왼버튼
			html += '<div class="slider-move-btn-left">';
			html += '	<a href="#" onclick="javascript:ThemeMaker.moveSlide(\'left\',\''+pageId+'\'); return false;">';
			html += '		<img src='+RESOURCE_PATH + "/images/icon/slide_left.png"+'>';
			html += '	</a>';
			html += '</div>';

			//오른 버튼
			html += '<div class="slider-move-btn-right">';
			html += '	<a href="#" onclick="javascript:ThemeMaker.moveSlide(\'right\',\''+pageId+'\'); return false;">';
			html += '		<img src='+RESOURCE_PATH + "/images/icon/slide_right.png"+'>';
			html += '	</a>';
			html += '</div>';
		}


		html += '			<div class="slider" style="width: '+(slidePageCount * 1000)+'px">';



		endPoint : for(var ii = 0; ii < slidePageCount; ii++){


			html += '			<ul class="preview-items" group="'+ii+'">';

			for(var i = (ii * total); i < (ii * total) + total ; i++){

				//데이터 갯수까지만 실행한다.
				if(i == theme.pageData[viewType].data.length) break endPoint;

				var files  = theme.pageData[viewType].data[i].files;
				var texts  = theme.pageData[viewType].data[i].texts;
				html += '				<li class="preview-item" style="width:calc(100% /'+col+'); height:calc(100% /'+row+');">';
				//삭제 버튼
				if(addable){
					//추가 버튼
					html += '		<div class="addView-div">';
					html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewSlideItem(\''+viewType+'\',\''+pageId+'\',\''+ii+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
					html += '			</a>';
					html += '		</div>';
					//삭제 버튼
					html += '		<div class="removeView-div">';
					html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewSlideItem(\''+viewType+'\',\''+pageId+'\',\''+i+'\',\''+ii+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
					html += '			</a>';
					html += '		</div>';
				}
				var multiLangText = theme.pageData[viewType].multiLangText;
				var multiLangFile = theme.pageData[viewType].multiLangFile;

				html += '					<a href="#" class="drop" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\''+viewType+'\',\''+i+'\'); return false;">';

				if(multiLangFile){
					if(files[pageLang + "-thumb"]){
						html += '						<img class="'+viewType+'" name="'+this.typeCode[viewType]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
					}else{
						html += '						<img class="'+viewType+'" name="'+this.typeCode[viewType]+'" index="'+i+'">';
						html += '						<div class="common-div '+viewType+'">';
						html += '							<div class="common-select-label-div">';
						switch (this.typeCode[viewType]) {
						case "V005":
							html += '								<pre>'+_MULTILANG.themeModifyV005+'</pre>';
							break;
						case "V006":
							html += '								<pre>'+_MULTILANG.themeModifyV006+'</pre>';
							break;
						case "V008":
							html += '								<pre>'+_MULTILANG.themeModifyV008+'</pre>';
							break;
						default:
							break;
						}
						html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
						html += '							</div>';
						html += '						</div>';
					}
					//html += '						<img class="'+viewType+'" name="'+this.typeCode[viewType]+'" index="'+i+'" src="'+files[that.defaultLang]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
				}
				//현재 타이틀에서만 노출
				if(multiLangText){
					var multiLangTextUseContentTypes = theme.pageData[viewType].multiLangTextUseContentTypes;
					for(var j in multiLangTextUseContentTypes){
						html += '			<span class="'+multiLangTextUseContentTypes[j]+'" name="'+this.typeCode[viewType]+'" index="'+i+'">'+texts[pageLang][multiLangTextUseContentTypes[j]]+'</span>';
					}
				}
				html += '					</a>';
				html += '				</li>';
			}
			html += '			</ul>';
		}
		html += '			</div>';
		$(target).append(html);

		defaultNotice(pageId + " " + _MULTILANG.themeModifyAtPage + " " + _MULTILANG["themeModify" + typeCode] + " " + _MULTILANG.themeModifyAdded, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
	}

	,removeViewSlideItem : function(viewType,pageId,index,slideIndex){

		var that = this;
		var theme = this.getThemeData(pageId);
		var pageLang = theme.pageLang;
		var typeCode = this.typeCode[viewType];
		//임시적으로 1개는 뷰를 유지하게끔 조건
		if(theme.pageData[viewType].data && theme.pageData[viewType].data.length === 1){
			defaultAlert(_MULTILANG.themeModifyNoMoreDelete,null,null,null);
			return;
		}
		//themeDataMap 에서 데이터 삭제
		var removeViewData = theme.pageData[viewType].data.splice(Number(index),1);
		//themeResourceList 에서 데이터 삭제
//		theme.pageData[viewType].multiLangFileTypes.forEach(function(type){
//			if(!isNull(removeViewData[0].files[type])){
//				var idx = that.themeResourceList.indexOf(removeViewData[0].files[type]);
//				if (idx > -1) {
//					that.themeResourceList.splice(idx, 1);
//				}
//			}
//		});
		//갱신한 데이터로 다시 그릴 위치
		var target = $("#" + pageId).find(".content-" + viewType);
		//비우기
		$(target).empty();

		var addable = theme.pageData[viewType].addable;
		var col = theme.pageData[viewType].col;
		var row = theme.pageData[viewType].row;
		var total = theme.pageData[viewType].col * theme.pageData[viewType].row;
		var slidePageCount = Math.ceil(theme.pageData[viewType].data.length / total);

		var html = '';

		//슬라이드 구현 1페이지 이상일 경우 슬라이드 버튼 추가
		if(slidePageCount > 1){
			//왼버튼
			html += '<div class="slider-move-btn-left">';
			html += '	<a href="#" onclick="javascript:ThemeMaker.moveSlide(\'left\',\''+pageId+'\'); return false;">';
			html += '		<img src='+RESOURCE_PATH + "/images/icon/slide_left.png"+'>';
			html += '	</a>';
			html += '</div>';

			//오른 버튼
			html += '<div class="slider-move-btn-right">';
			html += '	<a href="#" onclick="javascript:ThemeMaker.moveSlide(\'right\',\''+pageId+'\'); return false;">';
			html += '		<img src='+RESOURCE_PATH + "/images/icon/slide_right.png"+'>';
			html += '	</a>';
			html += '</div>';
		}


		html += '			<div class="slider" style="width: '+(slidePageCount * 1000)+'px">';



		endPoint : for(var ii = 0; ii < slidePageCount; ii++){

			html += '			<ul class="preview-items" group="'+ii+'">';

			//view 추가 버튼
			if(addable){

			}

			for(var i = (ii * total); i < (ii * total) + total ; i++){

				//데이터 갯수까지만 실행한다.
				if(i == theme.pageData[viewType].data.length) break endPoint;

				var files  = theme.pageData[viewType].data[i].files;
				var texts  = theme.pageData[viewType].data[i].texts;
				html += '				<li class="preview-item" style="width:calc(100% /'+col+'); height:calc(100% /'+row+');">';
				// 추가/삭제 버튼
				if(addable){
					//추가 버튼
					html += '		<div class="addView-div">';
					html += '			<a class="addView-a" href="#" onclick="ThemeMaker.addViewSlideItem(\''+viewType+'\',\''+pageId+'\',\''+ii+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyAdd+'" class="addView-img" src='+RESOURCE_PATH + "/images/icon/icon_plus.png"+'>';
					html += '			</a>';
					html += '		</div>';
					//삭제 버튼
					html += '		<div class="removeView-div">';
					html += '			<a class="removeView-a" href="#" onclick="ThemeMaker.removeViewSlideItem(\''+viewType+'\',\''+pageId+'\',\''+i+'\',\''+ii+'\'); return false;">';
					html += '				<img title="'+_MULTILANG.themeModifyDelete+'" class="removeView-img" src='+RESOURCE_PATH + "/images/icon/icon_minus.png"+'>';
					html += '			</a>';
					html += '		</div>';
				}
				var multiLangText = theme.pageData[viewType].multiLangText;
				var multiLangFile = theme.pageData[viewType].multiLangFile;

				html += '					<a class="drop" href="#" onclick="javascript:ThemeMaker.editView(\''+theme.pageId+'\',\''+viewType+'\',\''+i+'\'); return false;">';

				if(multiLangFile){
					if(files[pageLang + "-thumb"]){
						html += '						<img class="'+viewType+'" name="'+this.typeCode[viewType]+'" index="'+i+'" src="'+_FILE_SERVER_HOST+files[pageLang + "-thumb"]+'" onerror="this.src=\''+RESOURCE_PATH+'/images/noImg.png\';">';
					}else{
						html += '						<img class="'+viewType+'" name="'+this.typeCode[viewType]+'" index="'+i+'">';
						html += '						<div class="common-div '+viewType+'">';
						html += '							<div class="common-select-label-div">';
						switch (this.typeCode[viewType]) {
						case "V005":
							html += '								<pre>'+_MULTILANG.themeModifyV005+'</pre>';
							break;
						case "V006":
							html += '								<pre>'+_MULTILANG.themeModifyV006+'</pre>';
							break;
						case "V008":
							html += '								<pre>'+_MULTILANG.themeModifyV008+'</pre>';
							break;
						default:
							break;
						}
						html += '								<pre class="pre-select-img">'+_MULTILANG.themeModifySelectImage+'</pre>';
						html += '							</div>';
						html += '						</div>';
					}
				}

				//현재 타이틀에서만 노출
				if(multiLangText){

					var multiLangTextUseContentTypes = theme.pageData[viewType].multiLangTextUseContentTypes;
					for(var j in multiLangTextUseContentTypes){
						if(multiLangTextUseContentTypes[j] === "title"){
							html += '			<span class="subject" key="title" name="'+this.typeCode[viewType]+'" index="'+i+'">'+texts[pageLang].subject+'</span>';
						}

						if(multiLangTextUseContentTypes[j] === "content"){
							html += '			<span class="content" key="content" name="'+this.typeCode[viewType]+'" index="'+i+'">'+texts[pageLang].content+'</span>';
						}
					}
				}
				html += '					</a>';
				html += '				</li>';
			}
			html += '			</ul>';
		}
		html += '			</div>';
		$(target).append(html);

		defaultNotice(pageId + " " + _MULTILANG.themeModifyAtPage + " " + _MULTILANG["themeModify" + typeCode] + " " + _MULTILANG.themeModifyDeleted, "blue", "right", 2000, null, {x: 'right', y: 'top'} , null);
	}
	,changePageByLang : function(region,pageId) {
		//다국어 탭 클릭시 CSS 적용 => 라인적용
		$("#"+pageId).find("."+region+"-div").css("border","2px solid #19759b");
		$("#"+pageId).find("."+region+"-div").css("border-bottom","0px");
		$("#"+pageId).find("."+region+"-div").css("backgroundColor","white");
		$("#"+pageId).find("."+region+"-div").css("color","#19759b");

		$("#"+pageId).find(".select-lang-div").find(".col-md-3").each(function() {
			//나머지 => region 값이 같지 않을경우 Bottom Line만 그리기.
			if($(this).attr("class")!=$("#"+pageId).find("."+region+"-div").attr("class")){
				$(this).css("border","1px solid #c0c0c0");
				$(this).css("border-bottom","2px solid #19759b");
				$(this).css("backgroundColor","#fcfcfc");
			}
		});
	}
	,imgUploadAjax : function(obj,file,resultChoose){
		var that = this;
		//background만 다르다.
		/*파일을 저장하고 난뒤에 이미지 썸네일을 뿌리고, 테마 정보를 업데이트 해준다. => 팝업창에서 사용할 데이터*/

		//가맹점아이디
		var companyId = $("input[name=companyId]").val();
		//페이지 아이디
		var pageId = $(obj).parents("ul[class=template-preview-ul]").attr("id");
		//테마
		var theme = ThemeMaker.getThemeData(pageId);
		//이미지 Lang 타입
		var pageLang = ThemeMaker.themeDataMap[pageId].pageLang;
		//리소스 타입코드
    	var resourceTypeCode;
    	//뷰타입
    	var viewType;
    	//이미지 인덱스
		var imgIndex;

		//Background와 나머지를 구분하여 img값을 가져온다.
		resourceTypeCode = $(obj).find("img").attr("name");
		viewType = $(obj).find("img[name="+resourceTypeCode+"]").attr("class");
		imgIndex = $(obj).find("img[name="+resourceTypeCode+"]").attr("index");

    	//파일 데이터
    	var formData = new FormData();
    		formData.append('upload-file', file[0], file[0].name);
    		formData.append('companyId',companyId);
    		formData.append('pageLang',pageLang);
    		formData.append('resourceTypeCode',resourceTypeCode);

		//이미지 업로드 Ajax-START
		$.ajax({
			type	: "POST",
		  	url		: "/theme/fileUpload",
		  	data  : formData,
		  	processData : false,
		  	contentType : false,
		  	dataType	: "json",
		  	success	: function(result, status, xhr,data){
		  		//이미지 타입을 설정 => 일반 or 포커스
				if(resultChoose=="normal"){
					theme.pageData[viewType].data[imgIndex].files[pageLang] = result.imgUrl;
					theme.pageData[viewType].data[imgIndex].files[pageLang+"-thumb"] = result.thumbUrl;
					$(obj).find("img[name="+resourceTypeCode+"]").attr("src",result.thumbUrl);
					if($(obj).find(".common-div")){
						$(obj).find(".common-div").remove();
					}
				}else if(resultChoose=="focus"){
					theme.pageData[viewType].data[imgIndex].files[pageLang+"-focus"] = result.imgUrl;
					theme.pageData[viewType].data[imgIndex].files[pageLang+"-focus-thumb"] = result.thumbUrl;
				}
				defaultAlert(_MULTILANG.themeModifyUploadSuccess+","+_MULTILANG.themeModifyClickIcon,null,null,null);
		  	}
		});
	}
	,renderTemplateImage : function(code){
		$("#templateImageWrap > img#templateImage").attr("src",RESOURCE_PATH + "/images/theme/template/" + code + ".png");
	}
}

function test(val){
	console.log(val);
}
