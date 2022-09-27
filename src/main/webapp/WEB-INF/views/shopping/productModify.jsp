<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="roomModify.noroom" 		var="roomModifyNoroom"></spring:message>
<spring:message code="roomModify.noip" 		var="roomModifyNoip"></spring:message>
<spring:message code="roomModify.nomac" 		var="roomModifyNomac"></spring:message>
<spring:message code="roomModify.noos" 		var="roomModifyNoos"></spring:message>
<spring:message code="roomModify.nomodel" 		var="roomModifyNomodel"></spring:message>
<spring:message code="roomModify.nocompany" 		var="roomModifyNocompany"></spring:message>
<spring:message code="roomModify.notheme" 		var="roomModifyNotheme"></spring:message>
<spring:message code="roomModify.noposition" 		var="roomModifyNoposition"></spring:message>
<spring:message code="roomModify.space.mac" 		var="roomModifySpaceMac"></spring:message>
<spring:message code="roomModify.space.ip" 		var="roomModifySpaceIp"></spring:message>
<spring:message code="roomModify.space.room" 		var="roomModifySpaceRoom"></spring:message>
<spring:message code="common.requirLogin" 		var="commonRequirLogin"></spring:message>
<spring:message code="roomModify.b.code" 		var="roomModifyBcode"></spring:message>
<spring:message code="roomModify.r.code" 		var="roomModifyRcode"></spring:message>
<spring:message code="roomModify.f.code" 		var="roomModifyFcode"></spring:message>
<spring:message code="roomModify.theme" 		var="roomModifyTheme"></spring:message>
<spring:message code="common.use" 				var="commonUse"></spring:message>
<spring:message code="common.notUse" 				var="commonNotUse"></spring:message>
<spring:message code="shopping.category.name" var="categoryName"/>
<spring:message code="shopping.category" var="category"/>
<!DOCTYPE html>
<html>
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
_MULTILANG["roomModifyNoroom"] = '${roomModifyNoroom}';
_MULTILANG["roomModifyNoip"] = '${roomModifyNoip}';
_MULTILANG["roomModifyNomac"] = '${roomModifyNomac}';
_MULTILANG["roomModifyNoos"] = '${roomModifyNoos}';
_MULTILANG["roomModifyNomodel"] = '${roomModifyNomodel}';
_MULTILANG["roomModifyNocompany"] = '${roomModifyNocompany}';
_MULTILANG["roomModifyNotheme"] = '${roomModifyNotheme}';
_MULTILANG["roomModifyNoposition"] = '${roomModifyNoposition}';
_MULTILANG["roomModifySpaceMac"] = '${roomModifySpaceMac}';
_MULTILANG["roomModifySpaceIp"] = '${roomModifySpaceIp}';
_MULTILANG["roomModifySpaceRoom"] = '${roomModifySpaceRoom}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["roomModifyBcode"] = '${roomModifyBcode}';
_MULTILANG["roomModifyRcode"] = '${roomModifyRcode}';
_MULTILANG["roomModifyFcode"] = '${roomModifyFcode}';
_MULTILANG["roomModifyTheme"] = '${roomModifyTheme}';
_MULTILANG["commonUse"] = '${commonUse}';
_MULTILANG["commonNotUse"] = '${commonNotUse}';
_MULTILANG["categoryName"] = '${categoryName}';
_MULTILANG["category"] = '${category}';
</script>

<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/room/roomModifyTms.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/shopping/productModify.js?${resource_version}"></script>

<%-- editor --%>
<script src="${resource_path}/summernote/summernote-bs4.min.js" type="text/javascript" ></script>
<script src="${resource_path}/summernote/plugin/hello/summernote-ext-hello.js" type="text/javascript" ></script>
<script src="${resource_path}/summernote/plugin/specialchars/summernote-ext-specialchars.js" type="text/javascript" ></script>
<link href="${resource_path}/summernote/summernote-bs4.min.css" rel="stylesheet">
<style type="text/css">
    button[data-name=resizedDataImage]  {
        position: relative;
        overflow: hidden;
    }

    button[data-name=resizedDataImage] input {
        position: absolute;
        top: 0;
        right: 0;
        margin: 0;
        opacity: 0;
        font-size: 200px;
        max-width: 100%;
        -ms-filter: 'alpha(opacity=0)';
        direction: ltr;
        cursor: pointer;
    }
</style>
</head>
<body id="page-top">
	<!-- 헤더 공통 -->
	<%@include file="/WEB-INF/views/common/header.jsp"%>
	<div id="wrapper">
		<!-- 사이드바 공통 -->
		<%@include file="/WEB-INF/views/common/sidebar.jsp"%>
		<!--// 사이드바 공통 -->
		<!-- returnUrl -->
		<input type="hidden" name="returnUrl" value="${returnUrl }"/>
		<!--// returnUrl -->
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="shopping.shopping.manage"/></li>
						<li class="breadcrumb-item"><a href="/shopping/products"><spring:message code="shopping.product.info"/></a></li>
						<c:choose>
							<c:when test="${empty data.product }">
								<li class="breadcrumb-item active"><spring:message code="shopping.product.info"/> <spring:message code="registration"/></li>
							</c:when>
							<c:otherwise>
								<li class="breadcrumb-item active"><spring:message code="shopping.product.info"/> <spring:message code="modify"/></li>
							</c:otherwise>
						</c:choose>
					</ol>
					<c:choose>
						<c:when test="${empty data.product }">
							<spring:message code="shopping.product.info"/> <spring:message code="registration"/>
						</c:when>
						<c:otherwise>
							<spring:message code="shopping.product.info"/> <spring:message code="modify"/>
						</c:otherwise>
					</c:choose>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<input type="hidden" name="productId" value="${data.product.productId }">
						<input type="hidden" name="lang" value="${lang }">
						<input type="hidden" name="companyId" value="${companyId }">
						<input type="hidden" name="productImg" value="${data.product.productImg }">
						<div class="form-group">
							<div class="form-row" id="companyPositionInfoWrap">
							<c:if test="${accountTypeId == 1 }">
								<div class="col-md-2 mb-2">
									<label for="companyId"><spring:message code="roomModify.company"/></label>
									<select class="form-control" name="companyId" id="companyId" onchange="javascript:getCompanyPositionInfo(this);">
										<option value="0"><spring:message code="roomModify.select.company"/></option>
										<c:forEach var="companyIdList" items="${list.companyIdList }">
											<option ${data.product.companyId eq companyIdList.companyId ? 'selected':'' } value="${companyIdList.companyId }">${companyIdList.companyName }</option>
										</c:forEach>
									</select>
								</div>
							</c:if>
								<c:if test="${companyId ne 0}">
								<div class="col-md-2 mb-2 companyPositionForm">
									<label for="categoryId" value="카테고리"><spring:message code="shopping.category"/></label>
									<select class="form-control" name="categoryId" id="categoryId">
										<option value="0">카테고리를 선택하세요</option>
										<c:forEach var="categoryList" items="${list.categoryList }">
											<option ${data.product.categoryId eq categoryList.categoryId ? 'selected':'' } value="${categoryList.categoryId }">${categoryList.categoryName }</option>
										</c:forEach>
									</select>
								</div>
								</c:if>
								<div class="col-md-2 mb-2">
									<label for="productCode" value="상품 코드"><spring:message code="shopping.product.code"/></label>
									<input maxlength="10" name="productCode" id="productCode" type="text" class="form-control" value="${data.product.productCode }" placeholder="">
								</div>
								
								<c:choose>
									<c:when test="${lang == 'ko' }">
										<div class="col-md-2 mb-2">
											<label for="productNameKo" value="상품명 한국어"><spring:message code="shopping.product.name"/></label>
											<input maxlength="50" name="productNameKo" id="productNameKo" type="text" class="form-control" value="${data.product.productNameKo }" placeholder="">
										</div>
										<div class="col-md-2 mb-2">
											<label for="productDetailKo" value="상품설명 한국어"><spring:message code="shopping.product.detail"/></label><br>
											<input type="button" id="buttonProductDetailKo" value="클릭시 작성 가능"/>
										</div>
									</c:when>
									<c:when test="${lang == 'us' }">
										<div class="col-md-2 mb-2">
											<label for="productNameUs" value="상품명 영어"><spring:message code="shopping.product.name"/></label>
											<input maxlength="50" name="productNameUs" id="productNameUs" type="text" class="form-control" value="${data.product.productNameUs }" placeholder="">
										</div>
										<div class="col-md-2 mb-2">
											<label for="productDetailUs" value="상품설명 영어"><spring:message code="shopping.product.detail"/></label><br>
											<input type="button" id="buttonProductDetailUs" value="Can be written when clicked"/>
										</div>
									</c:when>
									<c:when test="${lang == 'cn' }">
										<div class="col-md-2 mb-2">
											<label for="productNameCn" value="상품명 중국어"><spring:message code="shopping.product.name"/></label>
											<input maxlength="50" name="productNameCn" id="productNameCn" type="text" class="form-control" value="${data.product.productNameCn }" placeholder="">
										</div>
										<div class="col-md-2 mb-2">
											<label for="productDetailCn" value="상품설명 중국어"><spring:message code="shopping.product.detail"/></label><br>
											<input type="button" id="buttonProductDetailCn" value="点击时可以写入"/>
										</div>
									</c:when>
									<c:when test="${lang == 'jp' }">
										<div class="col-md-2 mb-2">
											<label for="productNameJp" value="상품명 일본어"><spring:message code="shopping.product.name"/></label>
											<input maxlength="50" name="productNameJp" id="productNameJp" type="text" class="form-control" value="${data.product.productNameJp }" placeholder="">
										</div>
										<div class="col-md-2 mb-2">
											<label for="productDetailJp" value="상품설명 일본어"><spring:message code="shopping.product.detail"/></label><br>
											<input type="button" id="buttonProductDetailJp" value="クリックで書き込み可能"/>
										</div>
									</c:when>
									<c:otherwise>
										<div class="col-md-2 mb-2">
											<label for="productNameDefault" value="상품명 기본"><spring:message code="shopping.product.name"/></label>
											<input maxlength="50" name="productNameDefault" id="productNameDefault" type="text" class="form-control" value="${data.product.productNameDefault }" placeholder="">
										</div>
										<div class="col-md-2 mb-2">
											<label for="productDetailDefault" value="상품설명 기본"><spring:message code="shopping.product.detail"/></label><br>
											<input type="button" id="buttonProductDetailDefault" value="클릭시 작성 가능"/>
										</div>
									</c:otherwise>
								</c:choose>
								
								<div class="col-md-2 mb-2">
									<label for="productCode" value="상품 가격"><spring:message code="shopping.product.price"/></label>
									<input maxlength="10" name="productPrice" id="productPrice" type="text" class="form-control" value="${data.product.productPrice }" placeholder="">
								</div>
								<div class="col-md-2 mb-2">
									<label for="useYn" value="상품 매진 여부"><spring:message code="shopping.product.soldoutYn"/></label>
									<select class="form-control" name="productSoldOutYn" id="productSoldOutYn">
										<option ${data.product.productSoldOutYn eq 'N' ? 'selected':'' } value="N"><spring:message code="sale"/></option>
										<option ${data.product.productSoldOutYn eq 'Y' ? 'selected':'' } value="Y"><spring:message code="soldout"/></option>
									</select>
								</div>
								<div class="col-md-2 mb-2">
									<label for="useYn"><spring:message code="common.useYn"/></label>
									<select class="form-control" name="useYn" id="useYn">
										<option ${data.product.useYn eq 'Y' ? 'selected':'' } value="Y"><spring:message code="common.use"/></option>
										<option ${data.product.useYn eq 'N' ? 'selected':'' } value="N"><spring:message code="common.notUse"/></option>
									</select>
								</div>
								<div class="col-sm-12 col-md-12 excelUploadWrap">
									<div class="filebox">
										<label title="대표 이미지파일 업로드" for="excelFile"><spring:message code="image.upload"/></label>
										<input type="file" id="imgUpload" name="imgUpload" class="upload-hidden" value="123">
										<c:if test="${data.product.productImg != null && data.product.productImg != '' && !empty data.product.productImg}">
											<img src=${data.product.productImg }>
										</c:if>
										<div id="imgShowing"></div>
									</div>
								</div>
								<div id="productDetailDefault" style="display:none;">
									<textarea class="summernote" name="productDetailDefault" placeholder="제품 상세 설명을 입력하세요."></textarea>
								</div>
								<div id="productDetailKo" style="display:none;">
									<textarea class="summernote" name="productDetailKo" placeholder="제품 상세 설명을 입력하세요."></textarea>
								</div>
								<div id="productDetailUs" style="display:none;">
									<textarea class="summernote" name="productDetailUs" placeholder="Please enter a product description."></textarea>
								</div>
								<div id="productDetailCn" style="display:none;">
									<textarea class="summernote" name="productDetailCn" placeholder="请输入产品描述。"></textarea>
								</div>
								<div id="productDetailJp" style="display:none;">
									<textarea class="summernote" name="productDetailJp" placeholder="製品の説明を入力してください。"></textarea>
								</div>
							</div>
						</div>
				        <div class="form-row">
							<div class="col-md-12 mb-12 center-block">
								<c:choose>
									<c:when test="${empty data.product }">
										<button class="btn btn-primary" onclick="javascript:updateProduct(); return false;"><spring:message code="common.btn.add"/></button>
									</c:when>
									<c:otherwise>
										<button class="btn btn-primary" onclick="javascript:updateProduct(); return false;"><spring:message code="common.btn.update"/></button>
									</c:otherwise>
								</c:choose>
								<button class="btn btn-warning" onclick="javascript:moveToReutrnUrl(); return false;"><spring:message code="common.btn.cancel"/></button>
							</div>
						</div>
					</div>
					<div class="card-footer small text-muted"></div>
				</div>
			</div>
			<!-- 푸터 공통-->
			<%@include file="/WEB-INF/views/common/footer.jsp"%>
			<!--// 푸터 공통-->
		</div>
		<!--// 컨텐츠 -->
	</div>
	<!-- /#wrapper -->
	<%@include file="/WEB-INF/views/common/logoutModal.jsp"%>
</body>
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
<script>
$(function(){
	let fileSize = 1;	//이미지 용량 조절 MB 단위
	$('.summernote').summernote({
		  toolbar: [
			    // [groupName, [list of button]]
			    ['fontname', ['fontname']],
			    ['fontsize', ['fontsize']],
			    ['style', ['bold', 'italic', 'underline','strikethrough', 'clear']],
			    ['color', ['forecolor','color']],
			    ['table', ['table']],
			    ['para', ['ul', 'ol', 'paragraph']],
			    ['height', ['height']],
			    ['insert',['picture','link','video']],
			    ['view', ['fullscreen', 'help']],
			  ],
			fontNames: ['Arial', 'Arial Black', 'Comic Sans MS', 'Courier New','맑은 고딕','궁서','굴림체','굴림','돋움체','바탕체'],
			fontSizes: ['8','9','10','11','12','14','16','18','20','22','24','28','30','36','50','72'],
			inheritPlaceholder: true,
			height:300,
			maximumImageFileSize: fileSize*1024*1024, //1MB
			callbacks: {	//여기 부분이 이미지를 첨부하는 부분
				onImageUpload : function(files) {
					if(files[0].type.split("/")[1] == 'jpg' || files[0].type.split("/")[1] == 'jpeg' || files[0].type.split("/")[1] == 'png' || files[0].type.split("/")[1] == 'gif' || files[0].type.split("/")[1] == 'bmp') {
						if(files[0].size <= fileSize*1024*1024){
							uploadSummernoteImageFile(files[0],this);
							console.log(files[0]);
							console.log(files);
						} else {
							alert("파일 용량이 "+fileSize+"MB를 초과하였습니다. 용량을 확인해 주세요");
						}
					}else {
						alert("jpg, jpeg, png, gif, bmp 파일만 업로드 가능합니다. 확장자를 확인해 주세요");
					}
				},
				onPaste: function (e) {
					console.log("e : ",e)
					var clipboardData = e.originalEvent.clipboardData;
					if (clipboardData && clipboardData.items && clipboardData.items.length) {
						var item = clipboardData.items[0];
						if (item.kind === 'file' && item.type.indexOf('image/') !== -1) {
							e.preventDefault();
						}
					}
				}
			}
	  });
	//제품 상세 내용 summernote로 가져오기
	$("textarea[name=productDetailDefault]").summernote('code','${data.product.productDetailDefault}');
	$("textarea[name=productDetailKo]").summernote('code','${data.product.productDetailKo}');
	$("textarea[name=productDetailUs]").summernote('code','${data.product.productDetailUs}');
	$("textarea[name=productDetailCn]").summernote('code','${data.product.productDetailCn}');
	$("textarea[name=productDetailJp]").summernote('code','${data.product.productDetailJp}');
	/**
	* 상세 내용 작성 버픈 클릭 시 이벤트
	*/
	$('#buttonProductDetailDefault').click(function(){
		$("div[id^='productDetail']").hide();
		$('div#productDetailDefault').show();
	});
	$('#buttonProductDetailKo').click(function(){
		$("div[id^='productDetail']").hide();
		$('div#productDetailKo').show();
	});
	$('#buttonProductDetailUs').click(function(){
		$("div[id^='productDetail']").hide();
		$('div#productDetailUs').show();
	});
	$('#buttonProductDetailCn').click(function(){
		$("div[id^='productDetail']").hide();
		
		$('div#productDetailCn').show();
	});
	$('#buttonProductDetailJp').click(function(){
		$("div[id^='productDetail']").hide();
		$('div#productDetailJp').show();
	});
});
/**
* 이미지 파일 업로드
*/
$('#imgUpload').change(function(){
	var file = $('#imgUpload').prop('files')[0];
	var data = new FormData();
	data.append("file", file);
	$.ajax({
		data : data,
		type : "POST",
		url : "/uploadImageFile",
		cache : false,
		contentType : false,
		processData : false,
		success : function(result) {
			//미리보기 이미지 생성
			var tag = "<img src="+result.url+">";
			$('input[name=productImg]').val(result.url);
			$('#imgShowing').append(tag);
		},
		error : function(error) {
			console.log("ajax에러 : ");
			console.log(error)
		}
	});
});
function uploadSummernoteImageFile(file, editor) {
	var data = new FormData();
	data.append("file", file);
	$.ajax({
		data : data,
		type : "POST",
		url : "/uploadImageFile",
		cache : false,
		contentType : false,
		processData : false,
		success : function(result) {
			$(editor).summernote('insertImage', result.url);
		},
		error : function(error) {
			console.log("ajax에러 : ");
			console.log(error)
		}
	});
}
</script>
</html>