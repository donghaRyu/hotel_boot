<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<%-- 이부분에서 spring message code를 가져와 multi lang으로 사용하기 위해 variable 정의 --%>
<spring:message code="room.nohost" var="roomNohost"/>
<spring:message code="room.join" var="roomJoin"/>
<spring:message code="room.try" var="roomTry"/>
<spring:message code="room.noTheme" var="roomNoTheme"/>
<spring:message code="room.noSelected" var="roomNoSelected"/>
<spring:message code="common.requirLogin" var="commonRequirLogin"/>
<spring:message code="room.b.code" var="roomBCode"/>
<spring:message code="room.f.code" var="roomFCode"/>
<spring:message code="room.r.code" var="roomRCode"/>
<spring:message code="common.all" var="commonAll"/>
<spring:message code="common.wrong.file" var="commonWrongFile"/>
<spring:message code="room.no.excel" var="roomNoExcel"/>
<spring:message code="room.server.error" var="roomServerError"/>
<spring:message code="room.reset.complete" var="roomResetComplete"/>
<spring:message code="room.manage.stb" var="roomManageStb"/>

<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script>
// lang 값에 따라 단어들이 변할 수 있게 해당 key에 삽입
_MULTILANG["roomNohost"] = '${roomNohost}';
_MULTILANG["roomJoin"] = '${roomJoin}';
_MULTILANG["roomTry"] = '${roomTry}';
_MULTILANG["roomNoTheme"] = '${roomNoTheme}';
_MULTILANG["roomNoSelected"] = '${roomNoSelected}';
_MULTILANG["commonRequirLogin"] = '${commonRequirLogin}';
_MULTILANG["roomBCode"] = '${roomBCode}';
_MULTILANG["roomFCode"] = '${roomFCode}';
_MULTILANG["roomRCode"] = '${roomRCode}';
_MULTILANG["commonAll"] = '${commonAll}';
_MULTILANG["commonWrongFile"] = '${commonWrongFile}';
_MULTILANG["roomNoExcel"] = '${roomNoExcel}';
_MULTILANG["roomServerError"] = '${roomServerError}';
_MULTILANG["roomResetComplete"] = '${roomResetComplete}';
_MULTILANG["roomManageStb"] = '${roomManageStb}';

</script>
<link href="${resource_path }/lib/startbootstrap-sb-admin/vendor/datatables/dataTables.bootstrap4.css" rel="stylesheet">
<link href="${resource_path }/css/common/pagination.css?${resource_version}" rel="stylesheet" >
<link href="${resource_path }/css/room/roomTms.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/shopping/kakao.js?${resource_version}"></script>
<script src="${resource_path }/js/shopping/category.js?${resource_version}"></script>
<link href="${resource_path }/css/common/excelTms.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/common/excelVer2.js?${resource_version}"></script>

</head>

<body id="page-top">
	<!-- 헤더 공통 -->
	<%@include file="/WEB-INF/views/common/header.jsp"%>
	<div id="wrapper">
		<!-- 사이드바 공통 -->
		<%@include file="/WEB-INF/views/common/sidebar.jsp"%>
		<!--// 사이드바 공통 -->
		<!-- 컨텐츠 -->
		<div id="content-wrapper">
			<!-- /.container-fluid -->
			<div class="container-fluid">
				<!-- Breadcrumbs-->
				<div class="common-title">
					<ol class="breadcrumb">
						<li class="breadcrumb-item"><spring:message code="shopping.shopping.manage"/></li>
						<li class="breadcrumb-item active"><a href="/rooms"><spring:message code="shopping.category"/></a></li>
					</ol>
					<spring:message code="shopping.category"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<form name="frm" action="/shopping/categorys" method="get">
							<input type="hidden" name="currPage" value="${data.currPage }">
							<input type="hidden" name="pageRow" value="${data.pageRow }">
							<input type="hidden" name="startDate" value="${data.startDate }">
							<input type="hidden" name="endDate" value="${data.endDate }">
							<input type="hidden" name="useYn" value="${data.useYn }">
							<input type="hidden" name="companyId" value="${data.companyId}">
							<input type="hidden" name="categoryName" value="${data.categoryName }">
						</form>
						<div class="table-responsive">
							<div id="dataTable_wrapper" class="dataTables_wrapper dt-bootstrap4">

								<!-- 검색폼 -->
								<div class="row search-form-wrap">
									<div class="col-sm-12 col-md-12 search-form">
										<!-- 공통 -->
										<div class="form-inline form-group search-form-row">
											<label for="startDate" class="col-sm-1 control-label search-form-cell"><spring:message code="common.registerDate"/>:</label>
											<div class="col-sm-4 search-form-cell">
												<div class="form-inline">
													<input id="startDateForm" name="startDateForm" class="form-control datepicker" value="${data.startDate }"/>
													&nbsp;~&nbsp;
													<input id="endDateForm" name="endDateForm" class="form-control datepicker" value="${data.endDate }">
												</div>
											</div>
										</div>
										<div class="form-inline form-group search-form-row">
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="common.useYn"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<select class="form-control full-width" name="useYnForm" id="useYnForm">
													<option	value=""><spring:message code="common.all"/></option>
													<option ${data.useYn eq 'Y' ? 'selected' : '' } value="Y"><spring:message code="common.use"/></option>
													<option ${data.useYn eq 'N' ? 'selected' : '' } value="N"><spring:message code="common.notUse"/></option>
												</select>
											</div>
										</div>
										<!--// 공통 -->
										<!-- 페이지별 셋팅 -->
										<%-- 1:통합관리자 2:가맹점관리자 --%>
										<c:if test="${accountTypeId == 1 }">
											<div class="form-inline form-group search-form-row" id="companyPositionInfoWrap">
												<label for="companyIdForm" class="col-sm-1 control-label search-form-cell"><spring:message code="room.company"/>:</label>
												<div class="col-sm-2 search-form-cell">
													<select class="form-control full-width" name="companyIdForm" id="companyIdForm">
														<option	value="0"><spring:message code="common.all"/></option>
														<c:forEach var="companyIdList" items="${data.companyIdList }">
															<option value="${companyIdList.companyId }" ${data.companyId eq companyIdList.companyId  ? 'selected' : ''} >${companyIdList.companyName }</option>
														</c:forEach>
													</select>
												</div>
											</div>
										</c:if>
										<div class="form-inline form-group search-form-row">
											<label for="useYnForm" class="col-sm-1 control-label search-form-cell"><spring:message code="shopping.category.name"/>:</label>
											<div class="col-sm-2 search-form-cell">
												<input class="form-control full-width" name="categoryNameForm" id="categoryNameForm" value="${data.categoryName }"/>
											</div>
										</div>
										<!--// 페이지별 셋팅 -->
										<!-- 검색 버튼 영역 -->
										<div class="form-inline form-group search-form-row">
											<div class="col-sm-12 search-button-area">
												<button type="button" class="btn btn-primary common-btn-search" onclick="javascript:setCategorySearchForm();"><spring:message code="common.btn.search"/><img src="/resources/images/icon/icon_search_white.png"/></button>
											</div>
										</div>
										<!--// 검색 버튼 영역 -->
									</div>
								</div>
								<!--// 검색폼 끝 -->
								<div class="col-sm-12 col-md-12 custom-table-info">
									<div class="dataTables_info" id="dataTable_info" role="status" aria-live="polite"><b><fmt:formatNumber value="${data.total}" pattern="#,###" /></b> <spring:message code="common.rowResult"/></div>
								</div>
								<div class="row common-row">
									<div class="common-search-row">
										<div>
										<!-- 엑셀 다운로드 -->
											<form id="roomListExcel" method="post" enctype="multipart/form-data">
												<div class="col-sm-12 col-md-12 excelUploadWrap">
													<div class="filebox">
														<div class="excel-upload-div">
															<button title="<spring:message code="room.title.excel"/>" class="btn btn-white" type="button" onclick="javascript:excelDownLoad();"><spring:message code="room.btn.excel"/><img src="/resources/images/icon/icon_download_black.png"/></button>
														</div>
													</div>
												</div>
											</form>
										<!-- 엑셀 업로드 끝 -->
										</div>
									</div>
								</div>
								<div class="page-row-div row">
									<div class="page-row-child select-delete">
										<button class="btn room-delete-btn" onclick="javascript:removeCategoryList();"><spring:message code="room.btn.chdel"/></button>&nbsp;
									</div>
									<div class="page-search">
										<div class="dataTables_length" id="dataTable_length">
											<label>
												<select id="select_pageRow" aria-controls="dataTable" class="form-control common-search-page-select">
													<option ${data.pageRow eq '10' ? 'selected':'' } value="10">10</option>
													<option ${data.pageRow eq '25' ? 'selected':'' } value="25">25</option>
													<option ${data.pageRow eq '50' ? 'selected':'' } value="50">50</option>
													<option ${data.pageRow eq '100' ? 'selected':'' } value="100">100</option>
												</select> <spring:message code="common.rowCount"/>
											</label>
										</div>
									</div>
								</div>
								<div class="table-responsive">
									<table class="table table-hover custom-table">
										<thead>
											<!-- 엑셀 다운로드 관련 프로퍼티 설정 -->
											<tr id="excelHeaderInfo" orderName="selectCategoryList" searchFormId="frm" saveFileName="카테고리현황">
												<th>
													<div class="custom-control custom-checkbox">
														<input id="category_checkbox_all" type="checkbox" class="custom-control-input" children_name="category_checkbox" onchange="checkBoxAllCheck(this);">
														<label class="custom-control-label" for="category_checkbox_all"></label>
													</div>
												</th>
												<!-- 다운로드-->
												<th class="excel-cell" keyParam="rownum" valueParam=<spring:message code="common.rownum"/>><spring:message code="common.rownum"/></th>
											<%-- 1:통합관리자 2:가맹점관리자 --%>
											<c:if test="${accountTypeId == 1 }">
												<th class="excel-cell" keyParam="company_name" valueParam=<spring:message code="room.company"/>><spring:message code="room.company"/></th>
											</c:if>
												<th class="excel-cell" keyParam="category_code" valueParam=<spring:message code="shopping.category.code"/>><spring:message code="shopping.category.code"/></th>
												<th class="excel-cell" keyParam="category_name" valueParam=<spring:message code="shopping.category.name"/>><spring:message code="shopping.category.name"/></th>
												<th class="excel-cell" keyParam="use_yn" valueParam=<spring:message code="common.useYn"/>><spring:message code="common.useYn"/></th>
												<th class="excel-cell" keyParam="register_date" valueParam=<spring:message code="common.registerDate"/>><spring:message code="common.registerDate"/></th>
												<th></th>
											</tr>
										</thead>
										<tbody>
											<c:choose>
												<c:when test="${not empty data.categoryList }">
													<c:forEach var="category" items="${data.categoryList }" varStatus="status">
														<tr>
															<td>
																<div class="custom-control custom-checkbox">
																	<input id="category_checkbox_${status.index}" category-id="${category.categoryId}" company-id="${category.companyId }" type="checkbox" name="category_checkbox" class="custom-control-input" onchange="javascript:checkBoxOneCheck(this,'category_checkbox_all');">
																	<label class="custom-control-label" for="category_checkbox_${status.index}"></label>
																</div>
															</td>
															<td>${category.rownum }</td>
														<%-- 1:통합관리자 2:가맹점관리자 --%>
														<c:if test="${accountTypeId == 1 }">
															<td>${category.companyName }</td>
														</c:if>
															<td>${category.categoryCode }</td>
															<td>${category.categoryName }</td>
															<td>${category.useYn}</td>
															<td><fmt:formatDate value="${category.registerDate}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
															<td><button class="btn btn-primary" onclick="javascript:moveToPageWithReturnUrl('/shopping/category/${category.categoryId}');"><spring:message code="common.btn.update"/><img class="image_icon" src="/resources/images/icon/icon_mode_edit_white.png"/></button>
															&nbsp;<button class="btn btn-warning" onclick="javascript:removeCategory(${category.categoryId},${category.companyId});"><spring:message code="common.btn.delete"/><img src="/resources/images/icon/icon_delete_black.png"/></button>&nbsp;
														</tr>
													</c:forEach>
												</c:when>
												<c:otherwise>
													<tr>
														<td class="noData" colspan="10">
															<img src="${resource_path }/images/icon/nodata.png">
														</td>
													</tr>
												</c:otherwise>
											</c:choose>
										</tbody>
									</table>
									<table class="table">
										<tbody>
											<tr>${data.pagination}</tr>
										</tbody>
									</table>
								</div>
							</div>
						</div>
						<button class="btn btn-primary btn-add" onclick="javascript:moveToPageWithReturnUrl('/shopping/category');"><spring:message code="common.btn.add"/></button>
						<a id="send-to-btn" href="#" onclick="javascript:sendTo();">
						  <img src="//k.kakaocdn.net/14/dn/btqc6xrxbuT/7VJk7YSWITkz9K9pbXEffk/o.jpg" alt="나에게 보내기 버튼" />
						</a>
						<a id="send-to-btn" href="#" onclick="javascript:accountInfo();">
						  <img src="//k.kakaocdn.net/14/dn/btqc6xrxbuT/7VJk7YSWITkz9K9pbXEffk/o.jpg" alt="나에게 보내기 버튼" />
						</a>
					</div>
					<div class="card-footer small text-muted">${page_menu_cardMessage }</div>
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
	var clientId = "31298052f149efb7e1841eccbcf6fef4";
	var accessToken = "e7Z-smbGRDl1oj36Xs2qHq4qhyLn30MLnKr3sx3MCj1zFwAAAYFazezE";
	Kakao.init(clientId);
	console.log(Kakao.isInitialized());
	function sendTo() {
	  Kakao.Auth.authorize({
	    redirectUri: 'https://localhost:8082/shopping/categorys'
	  });
	}
	function getToken() {
		$.ajax({
			type:"POST",
			url:"https://kauth.kakao.com/oauth/token",
			data:{grant_type:"authorization_code",client_id:clientId,redirect_uri:"https://localhost:8082/shopping/categorys",code:"gJlIUhirP5u4jNA3GT8qj-q3TINUt2EbSc9I4Ph3w-98swqdb3YZhn6TgurNc2iFNkqRIQorDNQAAAGBWsl0qw"},
			beforeSend: function (xhr){
				xhr.setRequestHeader("Content-type","application/x-www-form-urlencoded;charset=UTF-8");
			},
			success: function (res) {
	            console.log(res);
	        },
			error:function(e){
				console.log(e);
			}
		})
	}
	function accountInfo() {
		Kakao.Auth.setAccessToken(accessToken);
		Kakao.API.request({
			url: '/v1/api/talk/friends',
		    success: function(response) {
		        console.log(response);
		    },
		    fail: function(error) {
		        console.log(error);
		    }
		});
	}
	
	/* Kakao.API.request({
		  url: '/v1/api/talk/friends/message/send',
		  data: {
		    receiver_uuids: ['receiver_uuids'],
		    template_id: TEMPLATE_ID,
		  },
		  success: function(response) {
		    console.log(response);
		  },
		  fail: function(error) {
		    console.log(error);
		  },
		}); */
	
	function accountInfo() {
		Kakao.Auth.setAccessToken(accessToken);
		Kakao.Auth.login({
		      success: function() {
		        Kakao.API.request({
		          url: '/v2/api/talk/memo/default/send',
		          data: {
		            template_object: {
		              object_type: 'feed',
		              content: {
		                title: '딸기 치즈 케익',
		                description: '#케익 #딸기 #삼평동 #카페 #분위기 #소개팅',
		                image_url:
		                  'http://k.kakaocdn.net/dn/Q2iNx/btqgeRgV54P/VLdBs9cvyn8BJXB3o7N8UK/kakaolink40_original.png',
		                link: {
		                  mobile_web_url: 'https://developers.kakao.com',
		                  web_url: 'https://developers.kakao.com',
		                },
		              },
		              social: {
		                like_count: 286,
		                comment_count: 45,
		                shared_count: 845,
		              },
		              buttons: [
		                {
		                  title: '웹으로 보기',
		                  link: {
		                    mobile_web_url: 'https://developers.kakao.com',
		                    web_url: 'https://developers.kakao.com',
		                  },
		                },
		                {
		                  title: '앱으로 보기',
		                  link: {
		                    mobile_web_url: 'https://developers.kakao.com',
		                    web_url: 'https://developers.kakao.com',
		                  },
		                },
		              ],
		            },
		          },
		          success: function(res) {
		            alert('success: ' + JSON.stringify(res))
		          },
		          fail: function(err) {
		            alert('error: ' + JSON.stringify(err))
		          },
		        })
		      },
		      fail: function(err) {
		        alert('failed to login: ' + JSON.stringify(err))
		      },
		    })
	}
</script>
</html>