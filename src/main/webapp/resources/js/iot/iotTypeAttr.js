/**
 *
 */
$(document).ready(function(){

});

//변경 폼의 validation check

function inputCheckValidation(target,callback){
	var check = true;
	var returnParam = {}
	$(target).find("input[adept-param=true],select[adept-param=true]").each(function(){
		var that = $(this);

		//공백입력 방지 validation check : 공백입력 방지
		if($(that).attr("black-check") === "true"){
			if(getRegExpResult(SPACE_REGULAR_EXPRESSTION,$(that).val())){
				check = false;
				defaultAlert(_MULTILANG.codeTypeNameSpaceWrong, null, function(){
					$(that).focus();
				}, null);
				return false;
			}
		}
		if(!$(that).val()){
			defaultAlert(_MULTILANG.iotTypeAttrInsertMsg, null, function(){
				$(that).focus();
			}, null);
			return false;
		}
		returnParam[$(that).attr("name")] = $(that).val();
	});
	if(check){
		callback(returnParam);
	}
}

//관리자 계정 타입
function updateType(target,id,url){
	inputCheckValidation($("#" + target).find("#" + id),function(result){
		$.ajax({
			type	: "PUT",
		  	url		: url,
		  	data  : JSON.stringify(result),
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(data, status, xhr){
		  		defaultAlert(data.msg,null,function(){
		  			location.reload();
				},null);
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
	});
}

function removeType(name,id,url){
	var param = {};
	param[name] = id;
	$.ajax({
		type	: "DELETE",
	  	url		: url,
	  	data  : JSON.stringify(param),
	  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
	  	dataType	: "json",
	  	success	: function(data, status, xhr){
	  		defaultAlert(data.msg,null,function(){
	  			location.reload();
			},null);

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

function addType(target,url){
	inputCheckValidation($("#" + target),function(result){
		$.ajax({
			type	: "POST",
			url		: url,
		  	data  : JSON.stringify(result),
		  	contentType : "application/json; charset=UTF-8", //default "application/x-www-form-urlencoded; charset=UTF-8"
		  	dataType	: "json",
		  	success	: function(data, status, xhr){
		  		defaultAlert(data.msg,null,function(){
		  			location.reload();
				},null);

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
	});
}
