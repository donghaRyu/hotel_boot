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
	$("input[name=receiptYn]").val($("#receiptYn").val());
	$("input[name=orderPerson]").val($("#orderPersonForm").val());
	$("input[name=orderPhone]").val($("#orderPhoneForm").val());

	searchFormSubmit("frm");
}