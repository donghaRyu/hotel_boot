$(document).ready(function(){
	//init();
	//페이지당 출력 리스트 변경시 페이지 리로드
	$("select#select_pageRow").change(function(e){
		$("input[name=pageRow]").val(e.target.value);
		searchFormSubmit("frm");
	});
	
	$("select[id^='receiptStatusSelect']").change(function(e){
		console.log(e.target.value);
		console.log(e.target.id.split('Select')[1]);
		var param = {
				"orderId" : e.target.id.split('Select')[1]
				,"receiptStatus" : e.target.value
			}

			$.ajax({
				type	: "PATCH",
			  	url		: "/shopping/order",
			  	data  : JSON.stringify(param),
			  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
			  	dataType	: "json",
			  	success	: function(data, status, xhr){
			  		defaultAlert(data.msg,null,function(){
			  			location.reload();
					},null);

			  	},
			  	error : function(e) {
					alert("실패하였습니다.");
					console.log(e);
			}
			});
	});
});

/**
 * @author 	김태경
 * @returns
 * @desc 	주문정보 검색
 * @modify	최승환
 */
function setOrderSearchForm(){
	$("input[name=startDate]").val($("#startDateForm").val());
	$("input[name=endDate]").val($("#endDateForm").val());
	$("input[name=useYn]").val($("#useYnForm").val());
	$("input[name=companyId]").val($("#companyIdForm").val());
	$("input[name=roomName]").val($("#roomNameForm").val());
	$("input[name=orderCode]").val($("#orderCodeForm").val());
	$("input[name=orderStatus]").val($("#orderStatusForm").val());
	$("input[name=receiptStatus]").val($("#receiptStatusFrom").val());
	$("input[name=orderPerson]").val($("#orderPersonForm").val());
	$("input[name=orderPhone]").val($("#orderPhoneForm").val());

	searchFormSubmit("frm");
}