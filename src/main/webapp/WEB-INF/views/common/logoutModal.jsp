<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<!-- 스크롤 탑 버튼 일단 넣어놈 -->
<a class="scroll-to-top rounded" href="#page-top"> <i class="fas fa-angle-up"></i></a>
<div class="modal fade" id="logoutModal" tabindex="-1" role="dialog" aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog" role="document">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="exampleModalLabel"><spring:message code="modal.logouttitle"/></h5>
				<button class="close" type="button" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">×</span></button>
			</div>
			<div class="modal-body"><spring:message code="modal.logoutdescription"/></div>
			<div class="modal-footer">
				<button class="btn btn-warning" type="button" data-dismiss="modal"><spring:message code="common.btn.cancel"/></button>
				<!-- logout function 은 header.js 선언되어 있음 -->
				<a class="btn btn-primary btn-logout" href="#" onclick="javascript:logout(); return false;"><spring:message code="modal.logout"/></a>
			</div>
		</div>
	</div>
</div>