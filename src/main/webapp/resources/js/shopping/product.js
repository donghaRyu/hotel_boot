
$(document).ready(function(){
	//init();
	//페이지당 출력 리스트 변경시 페이지 리로드
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
});

/**
 * @author 	김태경
 * @returns
 * @desc 	상품 리스트 삭제
 * @modify	최승환
 */
function removeProductList(){

	defaultConfirm(
	_MULTILANG.commonDelete
	//"선택하신 상품 정보가 삭제 됩니다. 정말 삭제 하시겟습니까?"
	//확인
	,function(){
		var paramArray = [];
		$("input[name=product_checkbox]").each(function(){
			if($(this).is(":checked")){
				var category = {
					"productId"		: $(this).attr("product-id")
					,"companyId"		: $(this).attr("company-id")
				}
				paramArray.push(category);
			}
		});
		if(paramArray.length == 0){
			defaultAlert(_MULTILANG.roomNoSelected,null,null,null);
			return;
		}
		$.ajax({
			type	: "DELETE",
		  	url		: "/shopping/products",
		  	data  : JSON.stringify(paramArray),
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(data, status, xhr){
		  		defaultAlert(data.msg,null,function(){
		  			location.reload();
				},null);

		  	}
		});
	}
	//취소
	,function(){
		return;
	},null);
}

/**
 * @author 	김태경
 * @param 	categoryId
 * @param 	companyId
 * @returns
 * @desc 	상품 삭제
 * @modify 	최승환
 */
function removeProduct(productId,companyId){
	defaultConfirm(
	"해당 상품정보가 삭제 됩니다. 정말 삭제 하시겟습니까?"
	//확인
	,function(){
		var param = {
				"productId" : productId
				,"companyId" : companyId
			}

			$.ajax({
				type	: "DELETE",
			  	url		: "/shopping/product",
			  	data  : JSON.stringify(param),
			  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			  	dataType	: "json",
			  	success	: function(data, status, xhr){
			  		defaultAlert(data.msg,null,function(){
			  			location.reload();
					},null);

			  	}
			});
	}
	//취소
	,function(){
		return;
	},null);
}

function getCompanyPositionInfo(obj){
	if($(obj).val() == 0){
		//공간정보 input form 삭제 및  전송 폼 값 초기화
		$("#companyPositionInfoWrap .companyPositionForm").remove();
		$("input[name=categoryId").val(0);
	}else{
		//요기서 그룹 검색 체크후 렌더링 처리 분기 (그룹 체크시 공간정보 불러오지 않음)
		var param = {
			"companyId" : $(obj).val()
		}
		$.ajax({
			type	: "POST",
			url		: "/shopping/product/categorys",
			data  : JSON.stringify(param),
			contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			dataType	: "json",
			success	: function(data, status, xhr){
				if(data.result === XHR_REQUEST_SUCCESS){
					setCompanyPositionInfo(data);
				}else{
					defaultAlert(data.msg,null,function(){
						location.reload();
					},null);
				}
			}
		});
	}
}

function setCompanyPositionInfo(data){
	$("#companyPositionInfoWrap .companyPositionForm").remove();
	var html = '';
	html += '<div class="col-sm-2 search-form-cell companyPositionForm">';
	html += '	<select class="form-control full-width" name="categoryIdForm" id="categoryIdForm">';
	html += '		<option value="0">'+_MULTILANG.categoryName+'</option>';
	for(var i in data.categoryList){
		html += '<option value="'+data.categoryList[i].categoryId+'">'+data.categoryList[i].categoryName+'</option>';
	}
	html += '	</select>';
	html += '</div>';

	$("#companyPositionInfoWrap").append(html);
}


/**
 * @author 	김태경
 * @returns
 * @desc 	상품 검색
 * @modify	최승환
 */
function setProductSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=companyId]").val($("#companyIdForm").val());
	$("input[name=productName]").val($("#productNameForm").val());
	if($("#companyIdForm").val() == 0){
		$("input[name=categoryId]").val(0);
	}else{
		$("input[name=categoryId]").val($("#categoryIdForm").val());
	}

	searchFormSubmit("frm");
}


function getCookie(name) {
	var value = document.cookie.match('(^|;) ?' + name + '=([^;]*)(;|$)');
	return value? value[2] : null;
}
