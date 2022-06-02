Date.prototype.yyyymmddhhmmsssss = function() {
	var yyyy = this.getFullYear();
	var mm = this.getMonth() < 9 ? "0" + (this.getMonth() + 1) : (this.getMonth() + 1); // getMonth() is zero-based
	var dd  = this.getDate() < 10 ? "0" + this.getDate() : this.getDate();
	var hh = this.getHours() < 10 ? "0" + this.getHours() : this.getHours();
	var min = this.getMinutes() < 10 ? "0" + this.getMinutes() : this.getMinutes();
	var ss = this.getSeconds() < 10 ? "0" + this.getSeconds() : this.getSeconds();
	var sss = this.getMilliseconds();
	if(sss < 10) {
		sss= "00" +  this.getMilliseconds();
	} else if(sss < 100) {
		sss= "0" + this.getMilliseconds();
	}
	return "".concat(yyyy).concat(mm).concat(dd).concat(" ").concat(hh).concat(min).concat(ss).concat(sss);
};

$.fn.serializeObject = function() {
	var o = {};
	var a = this.serializeArray();
	$.each(a, function() {
		if (o[this.name]) {
			if (!o[this.name].push) {
				o[this.name] = [o[this.name]];
			}
			o[this.name].push(this.value || '');
		} else {
			o[this.name] = this.value || '';
		}
	});
	return o;
};

//401 에러 ( 세션 만료시 ajax 요청 처리 )
$(document).ajaxError(function( event, request, settings ) {
	console.log("ajaxError");

	if(request.status === 401){
		defaultAlert(_MULTILANG.commonRequirLogin,null,function(){
			location.href="/";
		});
	}
});

$(document).ready(function(){

	setDefaultLang();
	//클릭이벤트 잡아서 레이어 감추기
	$(document).on("click",function(e){
		//.hideLayerGroup라는 class를 가진이외의 영역에서 클릭이벤트가 일어났을때
		var container = $(".hideLayerGroup");
		if (!container.is(e.target) && container.has(e.target).length === 0){
			//container가 아닌곳에서 클릭이벤트가 일어낫을 경우만 현재 if문에 들어온다
			$(".hideLayerGroup").css("display","none");
		}
	});

	JBOX_MODAL = new jBox("Modal");
	JBOX_IMAGE = new jBox('Image',{
		maxWidth:700
		,maxHeight:500
		,imageCounter : true
		//,closeOnMouseleave : true
	});//<a href="/image1_large.jpg" title="My title 1" data-jbox-image="gallery1"><img src="/image1_small.jpg" alt=""></a> << 사용방법

	setDatepickerLang();

	if($("input#searchTextForm")){
		$("input#searchTextForm").keypress(function (e) {
			if (e.which == 13){
				$("input[name=searchText]").val(e.target.value);
				searchFormSubmit("frm");
			}
		});
	}

	//모달 떳을때 엔터키 입력 재전송 방지
	$("body").keydown(function(key) {
		if(key.keyCode == 13) {
			if($("div.jBox-Modal").css("display") === "block"){
				JBOX_MODAL.close();
				return false;
			}
		}
	});
});

/**
 * 이벤트 버블링 제거
 * @param event
 * @returns
 */
function stopClickEventBubbling(event){
   if (event && event.preventDefault) {
      event.preventDefault();
      event.stopPropagation();
    }
    else {
       event = event || window.event;
       event.cancelBubble = true;
       event.returnValue = false;
    }
}
/**
 * 정규식 검사
 * @param reg
 * @param value
 * @returns
 */
function getRegExpResult(reg,value){
	var result = reg.exec(value);
    if(!result){
    	return false;
    }else{
    	return true;
    }
}

/**
 *
 * @param obj
 * @returns
 */
function isNull(obj){
	if(obj == '' || obj == null || obj == undefined || obj == NaN || isNull == "null" || isNull == "undefined"){
		return true;
	}else{
		//공백만 입력 체크 추가
		if(obj.toString().replace(/ /gi, "").length === 0){
			return true;
		}else{
			return false;
		}
	}
}

/**
 * 로컬스토리지 저장
 * @param name
 * @param obj
 * @returns
 */
function setLocalStorage(name,obj){
	localStorage.setItem(name, obj);
}

/**
 * 로컬 스토리지 삭제
 * @param name
 * @returns
 */
function removeLocalStorage(name){
	localStorage.removeItem(name);
}

/**
 * 로컬스토리지에서 특정 객체 가져오기
 * @param name
 * @returns
 */
function getItemLocalStorage(name){
	return localStorage.getItem(name);
}



/**
 * 세션스토리지 저장
 * @param name
 * @param obj
 * @returns
 */
function setSessionStorage(name,obj){
	sessionStorage.setItem(name, obj);
}

/**
 * 세션 스토리지 삭제
 * @param name
 * @returns
 */
function removeSessionStorage(name){
	sessionStorage.removeItem(name);
}

/**
 * 세션 스토리지에서 특정 객체 가져오기
 * @param name
 * @returns
 */
function getItemSessionStorage(name){
	return sessionStorage.getItem(name);
}


/**
 * 체크 박스 전체 체크
 * all check 전체 체크
 * ex)<input type="checkbox" children_name="childrend name" onchange="checkBoxAllCheck(this)">
 * children_name = 하위 체크 박스의 name 어트리뷰트 값
 * @param obj
 * @returns
 */
function checkBoxAllCheck(obj,className){
	console.log("checkBoxAllCheck");
	var box_name = $(obj).attr("children_name");
	if($(obj).is(":checked")){
		$("input[name="+box_name+"]").prop("checked",true);
	}else{
		$("input[name="+box_name+"]").prop("checked",false);
	}

	if(typeof callback === "function"){
		callback($("input[name="+box_name+"]"));
	}
	//공지페이지 에서만 사용
	if(className){
		if($(obj).is(":checked")){
			$("input[name="+box_name+"]").parent().parent().parent().addClass("selected");
		}else{
			$("input[name="+box_name+"]").parent().parent().parent().removeClass("selected");
		}
		var bool = true;
		$("input." + className).each(function(){
			bool = $(this).prop("checked");
			if(!bool)return false;
		});

		//전체선택 체크 여부
		if(bool){
			$("input#client_checkbox_all").prop("checked",true);
		}else{
			$("input#client_checkbox_all").prop("checked",false);
		}
	}
}

/**
 * 하위 체크 박스
 * 전체 클릭 후 하나의 객체 체크 해제시 전체 체크 박스 체크 해제와
 * 객체를 하나씩 체크하여 전체 체크시 전체 체크 박스 자동 체크
 * ex)<input type="checkbox" name="체크박스 이름 = 상위 children_name 값" onchange="javascript:checkBoxOneCheck(this,전체 체크박스 id);"/>
 * @param obj
 * @param allCheckId
 * @returns
 */
function checkBoxOneCheck(obj,allCheckId,className){
	var box_name = $(obj).attr("name");
	var check_box_objs = $("[name="+box_name+"]");
	var checkBoxLength = $(check_box_objs).length;

	//체크해제시
	if(!$(obj).is(":checked")){
		$("#"+allCheckId).prop("checked",false);
	}else{
		//모두체크가 되었을 경우만
		if(checkBoxLength == $("[name="+box_name+"]:checked").length){
			$("#"+allCheckId).prop("checked",true);
		}
	}

	//공지페이지 에서만 사용
	if(className){
		if($(obj).is(":checked")){
			$(obj).parent().parent().parent().addClass("selected");
		}else{
			$(obj).parent().parent().parent().removeClass("selected");
		}

		var bool = true;
		$("input." + className).each(function(){
			bool = $(this).prop("checked");
			if(!bool)return false;
		});

		//전체선택 체크여부
		if(bool){
			$("input#client_checkbox_all").prop("checked",true);
		}else{
			$("input#client_checkbox_all").prop("checked",false);
		}
	}
}

function setDatepickerLang(){
	var lang = getCookie("lang");
	var lc = "kr-ko";
	if(lang === "ko"){
		lc = "kr-ko";
	}else if(lang === "us"){
		lc = "en-us";
	}else if(lang === "cn"){
		lc = "zh-cn";
	}else if(lang === "jp"){
		lc = "ja-jp";
	}else{
		lc = "kr-ko";
	}
	//달력 포맷 전역 셋팅
	$('.datepicker').each(function(){
		$(this).datepicker({
			icons: {
	             rightIcon: '<i class="material-icons">date_range</i>'
	        }
			,uiLibrary: "bootstrap4"
			,keyboardNavigation: true
			,locale: lc
			,header: true
	        ,modal:false
	        ,footer:false
	        ,calendarWeeks:false
	        ,format: "yyyy-mm-dd"
		});
	});
}


/**
 * 기본 알럿 창
 * @param content 알림 내용
 * @param title 알림 제목
 * @param width 알림 레이어 넓이
 * @returns
 */
function defaultAlert(content,title,callback,width){
	//console.log(new Error().stack);
	JBOX_MODAL.setTitle(isNull(title) ? _MULTILANG.commonDefaultAlertHeader : title);
	JBOX_MODAL.setContent(isNull(content) ? '' : content);
	JBOX_MODAL.open({
		width : isNull(width) ? 400 : width
		,onClose : function(){
			if(typeof callback === "function")callback();
		}
	});
}

/**
 * 기본 공지
 * @param content 내용
 * @param color 색상
 * @param align 정렬
 * @param autoClose 사라지는 시간
 * @param minWidth 레이어 최소 넓이
 * @param attributes 속성 추가생성 방향및 레이어 위치
 * @param offset 기준 px 조정값
 * @returns
 */
function defaultNotice(content,color,align,timer,minWidth,attributes,offset){
	new jBox('Notice', {
	    content: isNull(content) ? _MULTILANG.commonDefaultNoticeContent : content
	    ,color: isNull(color) ? 'red' : color
	    ,align : isNull(align) ? 'right': align
	    ,autoClose : isNull(timer) ? 3000 : timer
	    ,minWidth : isNull(minWidth) ? 300 : minWidth
		,attributes:isNull(attributes) ? {x: 'right', y: 'bottom'} : attributes//
		,offset : isNull(offset) ? {x : 15 , y : 15} : offset
	});
}
/**
 * 기본 컨펌 함수
 * @param content 질의내용
 * @param confirmFunc 확인시 콜백
 * @param cancelFunc 취소시 콜백
 * @param data 콜백 데이터
 * @returns
 */
function defaultConfirm(content,confirmFunc,cancelFunc,data){
	new jBox('Confirm', {
		content: isNull(content) ? 'Do you want to continue?' : content
	    ,confirmButton: _MULTILANG.commonConfirmBtnOk
	    ,cancelButton: _MULTILANG.commonConfirmBtnCancel
	    ,confirm: function(){
	    	if(typeof confirmFunc === "function"){
	    		if(!isNull(data)){
	    			confirmFunc(data);
	    		}else{
	    			confirmFunc();
	    		}
	    	}
	    }
	    ,cancel: function(){
	    	if(typeof cancelFunc === "function"){
	    		if(!isNull(data)){
	    			cancelFunc(data);
	    		}else{
	    			cancelFunc();
	    		}
	    	}
	    }

	}).open();
}

/**
 * @author 김태경
 * @param cName
 * @param cValue
 * @param cDay
 * @returns
 * @desc 쿠키 생성
 */
function setCookie(cName, cValue, cDay){
	//var expire = new Date();
	//expire.setDate(expire.getDate() + cDay);
	cookies = cName + '=' + escape(cValue) + '; path=/ '; // 한글 깨짐을 막기위해 escape(cValue)를 합니다.
	if(typeof cDay != 'undefined') cookies += ';expires=;';
		document.cookie = cookies;
    }
 
/**
 * @author 김태경
 * @param cName
 * @returns
 * @desc 쿠키 가져오기
 */
function getCookie(cName) {
	cName = cName + '=';
	var cookieData = document.cookie;
	var start = cookieData.indexOf(cName);
	var cValue = '';
	if(start != -1){
		start += cName.length;
		var end = cookieData.indexOf(';', start);
		if(end == -1)end = cookieData.length;
            cValue = cookieData.substring(start, end);
    }
	return unescape(cValue);
}


/**
 * 검색 공통
 * @param formId
 * @desc 폼아이디를 받아서 submit 실행
 */
function searchFormSubmit(formName){
	$("input[name=currPage]").val("1");
	$("form[name="+formName+"]").submit();
}

/**
 * @author 김태경
 * @param cate
 * @returns
 * @desc 주소검색 팝업
 */
function goAddrPopup(cate){
	var w 		= 570;//윈도우 팝업 넓이
	var h 		= 420;//윈오두 팝업 높이
	var left 	= screen.width/2 - w/2;
  	var top 	= screen.height/2 - h/2;
	var pop 	= window.open("/addrSearchPopup?cate=" + cate,"pop","width="+w+",height="+h+",left="+left+",top="+top+", scrollbars=yes, resizable=yes, ");
}

/**
 * @author 김태경
 * @param roadFullAddr
 * @param roadAddrPart1
 * @param addrDetail
 * @param roadAddrPart2
 * @param engAddr
 * @param jibunAddr
 * @param zipNo
 * @param admCd
 * @param rnMgtSn
 * @param bdMgtSn
 * @param detBdNmList
 * @param bdNm
 * @param bdKdcd
 * @param siNm
 * @param sggNm
 * @param emdNm
 * @param liNm
 * @param rn
 * @param udrtYn
 * @param buldMnnm
 * @param buldSlno
 * @param mtYn
 * @param lnbrMnnm
 * @param lnbrSlno
 * @param emdNo
 * @param cate
 * @returns
 * @desc 검색된 주소결과를 input 에 채워주는 콜백함수
 */
function jusoCallBack(roadFullAddr,roadAddrPart1,addrDetail,roadAddrPart2,engAddr, jibunAddr, zipNo, admCd, rnMgtSn, bdMgtSn,detBdNmList,bdNm,bdKdcd,siNm,sggNm,emdNm,liNm,rn,udrtYn,buldMnnm,buldSlno,mtYn,lnbrMnnm,lnbrSlno,emdNo,cate){
	//회사 주소 검색 일때
	if(cate == "companyAddress"){
		$("input[name=companyZipCode]").val(zipNo);
		$("input[name=companyAddress]").val(roadAddrPart1);
		$("input[name=companyAddressDetail]").val(addrDetail);
	}
}

/**
 * @author 김태경
 * @param obj
 * @param width
 * @param src
 * @returns
 * @desc 파일업로드 미리보기 영역 렌더( 현재 미사용 )
 */
function uploadImageNone(obj,width,src){
	$(obj).css("width",width);
	$(obj).attr("src",src);
}

/**
 * @author 정지원
 * @param List<Object>
 * @param duplicate
 * @returns List<Object>
 * @desc List<Object>에서 duplicate Key 중복 제거 Function
 */
function removeDuplicateVoList(list,duplicate) {
	var result = list.filter(function(item1, idx1){
	    return list.findIndex(function(item2, idx){
	        return item1[duplicate] == item2[duplicate]
	    }) == idx1;
	});
	return result;
}

/**
 * 서버 - > 클라이언트 푸시
 * @param action
 * @returns
 */
function commonSendMessageToClientList(paramArray, action, callback){
	$.ajax({
		type	: "POST",
	  	url		: "/clients/push",
	  	data  : JSON.stringify(paramArray),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		if(typeof callback === "function"){
	  			callback(data);
	  		}
	  	}
	});

}

function commonSendMessageToClient(param, action, callback){
	$.ajax({
		type	: "POST",
	  	url		: "/client/push",
	  	data  : JSON.stringify(param),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		if(typeof callback === "function"){
	  			callback(data);
	  		}
	  	}
	});

}

function numberToDateYYYYMMDD(numberDate){
	if(numberDate){
		return moment.unix(Number(numberDate)/1000).format("YYYY-MM-DD")
	}else{
		return "";
	}
}

function byteCalculation(bytes) {
    var bytes = parseInt(bytes);
    var s = ['bytes', 'KB', 'MB', 'GB', 'TB', 'PB'];
    var e = Math.floor(Math.log(bytes)/Math.log(1024));
    if(e == "-Infinity") return "0 "+s[0];
    else
    return (bytes/Math.pow(1024, Math.floor(e))).toFixed(2)+" "+s[e];
}

function setDefaultLang(){
	if(isNull(getCookie("lang"))){
		setCookie("lang",_MULTILANG_DEFAULT, -1);
	}
}


function addParameter(url, param, value) {
    var val = new RegExp('(\\?|\\&)' + param + '=.*?(?=(&|$))'),
        parts = url.toString().split('#'),
        url = parts[0],
        hash = parts[1]
        qstring = /\?.+$/,
        newURL = url;
    if (val.test(url)){
        newURL = url.replace(val, '$1' + param + '=' + value);
    }else if (qstring.test(url)){
        newURL = url + '&' + param + '=' + value;
    }else{
        newURL = url + '?' + param + '=' + value;
    }
    if (hash){
        newURL += '#' + hash;
    }
    return newURL;
}

function moveToPageWithReturnUrl(targetUrl){
	var url = encodeURIComponent(location.pathname + location.search);
	//기존의  get 파라미터가 있는경우.....
	if(targetUrl.indexOf("?") != -1){
		location.href = targetUrl + "&returnUrl=" + url;
	}else{
		location.href = targetUrl + "?returnUrl=" + url;
	}
}
function moveToReutrnUrl(){
	if(isNull($("input[name=returnUrl]").val())){
		history.back();
	}else{
		location.href = $("input[name=returnUrl]").val();
	}
}

//확인
function chkNum(obj) {
	if(!$.isNumeric($(obj).val())){
		alert("숫자만 입력가능합니다.");
		$(obj).val("");
		$(obj).focus();
		return;
	}
}
/**Img Video Validation-START**/
function getExtension(filename) {
    var parts = filename.split('.');
    return parts[parts.length - 1];
}

function isImage(filename) {
    var ext = getExtension(filename);
    switch (ext.toLowerCase()) {
    case 'jpg':
    case 'gif':
    case 'bmp':
    case 'png':
        //etc
        return true;
    }
    return false;
}

function isVideo(filename) {
    var ext = getExtension(filename);
    switch (ext.toLowerCase()) {
    case 'm4v':
    case 'avi':
    case 'mpg':
    case 'mp4':
        // etc
        return true;
    }
    return false;
}
/**Img Video Validation-END**/