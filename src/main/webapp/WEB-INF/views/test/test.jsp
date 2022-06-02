<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<script type="text/javascript" src="/resources/lib/startbootstrap-sb-admin/vendor/jquery/jquery.min.js"></script>
<script type="text/javascript">
$(document).ready(function(){
	console.log("ready!");
});







//1건 insert
function POST_ONE(){
 	var param = {
		"actionTypeCode" : "C012"
		,"actionTypeName" : "코드003"
		,"adminId" : 1
	}

 	var param = {
		"test" : "C012"
	}

 	//{"actionTypeCode":"C012","actionTypeName":"코드003","adminId":1}
	$.ajax({
		type	: "POST",
	  	url		: "/api/post",
//	  	async : true,
	  	data  : JSON.stringify(param),
	  	cache : true,
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	beforeSend  : function(){

	  	},
	  	success	: function(data, status, xhr){
			console.log(data);
			//console.log(status);
			//console.log(xhr);

	  	},
	  	error	: function(xhr, status, error){
	  		console.log(xhr);
			//console.log(status);
			//console.log(error);
	  	},
	  	complete : function(xhr, status){
	  		//console.log(xhr);
			//console.log(status);
	  	}
	});
}

//2건 이상 insert
function POST_LIST(){

	var paramArray = new Array();
	var param1 = {
		"actionTypeCode" : "C013"
		,"actionTypeName" : "코드001"
		,"adminId" : 1
	}

	var param2 = {
		"actionTypeCode" : "C014"
		,"actionTypeName" : "코드002"
		,"adminId" : 1
	}

	paramArray.push(param1);
	paramArray.push(param2);

	console.log(paramArray);

	$.ajax({
		type	: "POST",
	  	url		: "/actionTypeList",
//	  	async : true,
	  	data  : JSON.stringify(paramArray),
	  	processData : true,
	  	cache : true,
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	beforeSend  : function(){

	  	},
	  	success	: function(data, status, xhr){
			console.log(data);
			//console.log(status);
			//console.log(xhr);

	  	},
	  	error	: function(xhr, status, error){
	  		//console.log(xhr);
			//console.log(status);
			//console.log(error);
	  	},
	  	complete : function(xhr, status){
	  		//console.log(xhr);
			//console.log(status);
	  	}
	});
}

//1건 select
function GET_ONE(){
	$.ajax({
		type	: "GET",
	  	url		: "/actionType/C001",
//	  	async : true,
	  	data  : null,
	  	processData : true,
	  	cache : true,
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	beforeSend  : function(){

	  	},
	  	success	: function(data, status, xhr){
			console.log(data);
			//console.log(status);
			//console.log(xhr);

	  	},
	  	error	: function(xhr, status, error){
	  		//console.log(xhr);
			//console.log(status);
			//console.log(error);
	  	},
	  	complete : function(xhr, status){
	  		//console.log(xhr);
			//console.log(status);
	  	}
	});
}

//2건 이상 select
function GET_LIST(){
	$.ajax({
		type	: "GET",
	  	url		: "/actionTypeList",
//	  	async : true,
	  	data  : null,
	  	processData : true,
	  	cache : true,
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	beforeSend  : function(){

	  	},
	  	success	: function(data, status, xhr){
			console.log(data);
			//console.log(status);
			//console.log(xhr);

	  	},
	  	error	: function(xhr, status, error){
	  		//console.log(xhr);
			//console.log(status);
			//console.log(error);
	  	},
	  	complete : function(xhr, status){
	  		//console.log(xhr);
			//console.log(status);
	  	}
	});
}
//1건 업데이트
function PUT(){
 	var param = {
		"actionTypeCode" : "C001"
		,"actionTypeName" : "코드변경7"
		,"adminId" : 2
		,"useYn" : "N"
	}

 	$.ajax({
 		type	: "PUT",
 		url		: "/actionType",
// 		async : true,
 		data  : JSON.stringify(param),
 		cache : true,
 		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
 		dataType	: "json",
 		beforeSend  : function(){

 		},
 		success	: function(data, status, xhr){
 		console.log(data);
 		//console.log(status);
 		//console.log(xhr);

 		},
 		error	: function(xhr, status, error){
 			console.log(xhr);
 		//console.log(status);
 		//console.log(error);
 		},
 		complete : function(xhr, status){
 			//console.log(xhr);
 		//console.log(status);
 		}
 	});

}
function DELETE(){

	$.ajax({
		type	: "DELETE",
	  	url		: "/actionType/C014",
//	  	async : true,
	  	data  : null,
	  	processData : true,
	  	cache : true,
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	beforeSend  : function(){

	  	},
	  	success	: function(data, status, xhr){
			console.log(data);
			//console.log(status);
			//console.log(xhr);

	  	},
	  	error	: function(xhr, status, error){
	  		//console.log(xhr);
			//console.log(status);
			//console.log(error);
	  	},
	  	complete : function(xhr, status){
	  		//console.log(xhr);
			//console.log(status);
	  	}
	});
}


function COUNT(){

	$.ajax({
		type	: "GET",
	  	url		: "/actionTypeCount",
//	  	async : true,
	  	data  : null,
	  	processData : true,
	  	cache : true,
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	beforeSend  : function(){

	  	},
	  	success	: function(data, status, xhr){
			console.log(data);
			//console.log(status);
			//console.log(xhr);

	  	},
	  	error	: function(xhr, status, error){
	  		//console.log(xhr);
			//console.log(status);
			//console.log(error);
	  	},
	  	complete : function(xhr, status){
	  		//console.log(xhr);
			//console.log(status);
	  	}
	});
}

function JSON_STRING(){
	var data = new Array();
	var test = {
		"test" : test
	}

	data.push(test);
	//var data = Object.values(test);

	//console.log(data);
	var themeDataMap = {};

	themeDataMap["test"] = "test";


	var param = {
		"param" : themeDataMap
	}

	$.ajax({
 		type	: "PUT",
 		url		: "/jsonTest",
// 		async : true,
 		data  : JSON.stringify(param),
 		cache : true,
 		contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
 		dataType	: "json",
 		beforeSend  : function(){

 		},
 		success	: function(data, status, xhr){
 		console.log(data);
 		//console.log(status);
 		//console.log(xhr);

 		},
 		error	: function(xhr, status, error){
 			console.log(xhr);
 		//console.log(status);
 		//console.log(error);
 		},
 		complete : function(xhr, status){
 			//console.log(xhr);
 		//console.log(status);
 		}
 	});
}

</script>
<style type="text/css">
div.container{
	width: 1024px;
	margin: 0 auto;
}

</style>
<title>테스트 페이지</title>
</head>
<body>
	<div class="container">
		<h1>REST-API 테스트</h1>
		<button type="button" onclick="javascript:POST_ONE(); return false;">POST 등록 (단건)</button>
		<button type="button" onclick="javascript:POST_LIST(); return false;">POST 등록 (다건)</button>
		<button type="button" onclick="javascript:GET_ONE(); return false;">GET 조회 (단건)</button>
		<button type="button" onclick="javascript:GET_LIST(); return false;">GET 조회 (다건)</button>
		<button type="button" onclick="javascript:PUT(); return false;">PUT 변경</button>
		<button type="button" onclick="javascript:DELETE();return false;">DELETE 삭제 </button>
		<button type="button" onclick="javascript:COUNT();return false;">GET 카운트</button>
		<button type="button" onclick="javascript:JSON_STRING();return false;">JSON 테스트</button>
	</div>
</body>
</html>
