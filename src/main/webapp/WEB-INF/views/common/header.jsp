<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ page isELIgnored="false" %>
<%@ page import="com.alan.cms.account.vo.AccountVo"%>
<spring:message code="header.loginlog" var="header_loginlog"> </spring:message>
<spring:message code="header.logout" var="header_logout"> </spring:message>
<script src="${resource_path }/js/common/header.js?${resource_version}"></script>
<link href="${resource_path }/css/common/header.css?${resource_version}" rel="stylesheet" >

<nav class="navbar navbar-expand navbar-dark bg-dark static-top">
	<a class="navbar-brand mr-1" href="/rooms">ALAN</a>
	<button class="btn btn-link btn-sm text-white order-1 order-sm-0" id="sidebarToggle" href="#">
		<i class="fas fa-bars"></i>
	</button>
	<!-- Navbar Search -->
	<form class="d-none d-md-inline-block form-inline ml-auto mr-0 mr-md-3 my-2 my-md-0">
		<div class="input-group">
			<!-- 검색 버튼 일단 사용안함  -->
			<!-- <input type="text" class="form-control" placeholder="Search for..." aria-label="Search" aria-describedby="basic-addon2">
			<div class="input-group-append">
				<button class="btn btn-primary" type="button"> <i class="fas fa-search"></i>
				</button>
			</div> -->
		</div>
	</form>
	<!-- Navbar -->
	<ul class="navbar-nav ml-auto ml-md-0">
		<%
			AccountVo account = (AccountVo) request.getAttribute("user");
		%>
		<li class="nav-item"><a class="nav-link" href="/account/<%=account.getAccountId()%>"><b><%=account.getAccount() %></b>&nbsp;<spring:message code="header.welcome"/></a></li>
		<%
			//가맹점 회원 중 호텔 타입인 가맹점 회원에게만 노출
			if (account.getAccountTypeId() == 2) {
		%>
			<li class="nav-item dropdown no-arrow mx-1">
				<a class="nav-link dropdown-toggle" href="#" id="alertsDropdown" role="button" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
					<i class="fas fa-bell fa-fw"></i>
					<span id="roomCount" class="badge badge-danger" style="margin: 0;"></span>
				</a>
				<div class="dropdown-menu dropdown-menu-right" aria-labelledby="alertsDropdown">
					<div class="dropdown-divider"></div>
					<a class="dropdown-item" href="/manage/frontCallLogs"><spring:message code="header.frontcall"/></a>
				</div>
			</li>
			<script type="text/javascript">
				getRoomNotiBeingProcessedListCount();
				setInterval(function(){
					getRoomNotiBeingProcessedListCount();
				},30000);
			</script>
		<%

			}
		%>
		<li class="nav-item dropdown no-arrow">
			<a class="nav-link dropdown-toggle" href="#" id="userDropdown" role="button" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
				<i class="fas fa-user-circle fa-fw"></i>
			</a>
			<div class="dropdown-menu dropdown-menu-right" aria-labelledby="userDropdown">
				<a class="dropdown-item" href="/loginLogs"><spring:message code="header.loginlog"/></a>
				<div class="dropdown-divider"></div>
				<a class="dropdown-item" href="#" data-toggle="modal" data-target="#logoutModal"><spring:message code="header.logout"/></a>
			</div>
		</li>
	</ul>
	&nbsp;&nbsp;
	<div class="form-group" id="multilang-div">
		<select class="form-control" name="lang" id="lang">
			<option value="ko"><spring:message code="common.lang.ko"/></option>
			<option value="us"><spring:message code="common.lang.us"/></option>
			<option value="cn"><spring:message code="common.lang.cn"/></option>
			<option value="jp"><spring:message code="common.lang.jp"/></option>
		</select>
	</div>
</nav>