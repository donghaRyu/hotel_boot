$(document).ready(function(){
	//init();
	//페이지당 출력 리스트 변경시 페이지 리로드
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
});

function displayToken() {
  const token = getCookie('accessToken')
  if(token) {
    Kakao.Auth.setAccessToken(token)
    Kakao.Auth.getStatusInfo(({ status }) => {
      if(status === 'connected') {
        document.getElementById('token-result').innerText = 'login success. token: ' + Kakao.Auth.getAccessToken()
      } else {
        Kakao.Auth.setAccessToken(null)
      }
    });
  }
}

/**
 * @author 	김태경
 * @returns
 * @desc 	카테고리 리스트 삭제
 * @modify	최승환
 */
function removeCategoryList(){

	defaultConfirm(
	"카테고리 삭제시 관련된 모든 데이터 (상품 정보)가 삭제 됩니다. 정말 삭제 하시겟습니까?"
	//확인
	,function(){
		var paramArray = [];
		$("input[name=category_checkbox]").each(function(){
			if($(this).is(":checked")){
				var category = {
					"categoryId"		: $(this).attr("category-id")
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
		  	url		: "/shopping/categorys",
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
 * @desc 	카테고리 삭제
 * @modify 	최승환
 */
function removeCategory(categoryId,companyId){
	defaultConfirm(
	_MULTILANG.commonDelete
	//"카테고리 삭제시 관련된 모든 데이터 (상품정보)가 삭제 됩니다. 정말 삭제 하시겟습니까?"
	//확인
	,function(){
		var param = {
				"categoryId" : categoryId
				,"companyId" : companyId
			}

			$.ajax({
				type	: "DELETE",
			  	url		: "/shopping/category",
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

/**
 * @author 	김태경
 * @returns
 * @desc 	카테고리 검색
 * @modify	최승환
 */
function setCategorySearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=companyId]").val($("#companyIdForm").val());
	$("input[name=categoryName]").val($("#categoryNameForm").val());

	searchFormSubmit("frm");
}