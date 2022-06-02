/**
 *
 */
$(document).ready(function(){
	getMenuList();
});

/**
 * @author 김태경
 * @desc 메뉴 리스트를 조회한다.
 * @returns
 */
function getMenuList(){
	if(isNull(getCookie("accessToken"))) return;
	$.ajax({
		type : "GET"
		,url : "/menus/account"
		,data : null
		,dataType : "json"
		,success : function(result, status, xhr) {
			if(result.result === XHR_REQUEST_SUCCESS){

				setMenu(result.data);
			}else{
				defaultAlert(result.msg,null,null,null);
			}
		}
	});
}

/**
 * @author 김태경
 * @desc 메뉴 array 를 tree로 변환해서 리턴한다.
 * @param arr
 * @returns
 */
function convertMenuTree(arr) {
	var tree = [],
	mappedArr = {},
	arrElem,
	mappedElem;

	for(var i = 0, len = arr.length; i < len; i++) {
		arrElem = arr[i];
		mappedArr[arrElem.menuId] = arrElem;
		mappedArr[arrElem.menuId]['children'] = [];
	}
	for (var id in mappedArr) {
		if (mappedArr.hasOwnProperty(id)) {
			mappedElem = mappedArr[id];
			if (mappedElem.parentId) {
				mappedArr[mappedElem['parentId']]['children'].push(mappedElem);
			}
			else {
				tree.push(mappedElem);
			}
		}
	}
	//menuSort와 menuOrderId 순서대로 Sorting
	for(var i in tree){
		tree[i].children.sort(function (a, b) {
			return a.menuOrderId < b.menuOrderId ? -1 : a.menuOrderId > b.menuOrderId ? 1 : 0;
		});
	}
	tree.sort(function (a, b) {
		return a.menuSort < b.menuSort ? -1 : a.menuSort > b.menuSort ? 1 : 0;
	});
	return tree;
}

/**
 * @user 김태경
 * @desc 메뉴를 화면에 랜더링한다(현제 2dept 까지만 가능)
 * @param data
 * @returns
 */
function setMenu(data){
	var target = $("#sidebar-ul");
	var html = '';
	var menuTree = convertMenuTree(data);
	if(!isNull(menuTree)){
		for(var i in menuTree){
			//active
			if(!isNull(menuTree[i].children)){
				html += '<li class="nav-item dropdown">';
				html += '	<a class="nav-link dropdown-toggle" href="#" id="pagesDropdown_'+menuTree[i].menuLink+'" role="button" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">';
				switch (menuTree[i].menuId) {
				case 1:
					html +='<img class="menu-icon" src="/resources/images/icon/category_icon_btb.png"/>';
					break;
				case 8:
					html +='<img class="menu-icon" src="/resources/images/icon/category_icon_account.png"/>';
					break;
				case 11:
					html +='<img class="menu-icon" src="/resources/images/icon/category_icon_manage.png"/>';
					break;
				case 20:
					html +='<img class="menu-icon" src="/resources/images/icon/category_icon_solution.png"/>';
					break;
				case 21:
					html +='<img class="menu-icon" src="/resources/images/icon/category_icon_platform.png"/>';
					break;
				case 35:
					html +='<img class="menu-icon" src="/resources/images/icon/category_icon_iot.png"/>';
					break;

				default:
					html += '		<i class="fas fa-fw fa-folder"></i>';
					break;
				}
				html += '		<span>'+menuTree[i].name+'</span>';
				html += '	</a>';
				html += '	<div class="dropdown-menu" aria-labelledby="pagesDropdown_'+menuTree[i].menuId+'">';
				var subMenu = menuTree[i].children;
				for(var j in subMenu){
					html += '		<a class="dropdown-item" href="'+subMenu[j].menuLink+'">'+subMenu[j].name+'</a>';
				}
				html += '	</div>';
				html += '</li>';
			}else{
				html += '<li class="nav-item">';
				html += '	<a class="nav-link" href="'+menuTree[i].menuLink+'">';
				html += '		<i class="fas fa-fw fa-tachometer-alt"></i>';
				html += '		<span>'+menuTree[i].name+'</span>';
				html += '	</a>';
				html += '</li>';
			}
		}
	}
	if(html != ''){
		$(target).append(html);
	}
}
