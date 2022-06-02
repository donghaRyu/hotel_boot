<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib prefix="fmt"  uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@include file="/WEB-INF/views/common/staticInfo.jsp"%>
<spring:message code="resourceWrite.input.file.name" var="resourceWriteInputFileName"></spring:message>
<spring:message code="resourceWrite.no.file.name" var="resourceWriteNoFileName"></spring:message>
<spring:message code="resourceWrite.exists.file.name" var="resourceWriteExistsFileName"></spring:message>
<spring:message code="resourceWrite.size.over" var="resourceWriteSizeOver"></spring:message>
<spring:message code="resourceWrite.btn.upload.all" var="resourceWriteBtnUploadAll"></spring:message>
<spring:message code="common.btn.cancel" var="commonBtnCancel"></spring:message>
<spring:message code="resource.lang.common" var="resourceLangCommon"/>
<spring:message code="common.lang.ko" var="commonLangKo"/>
<spring:message code="common.lang.us" var="commonLangUs"/>
<spring:message code="common.lang.cn" var="commonLangCn"/>
<spring:message code="common.lang.jp" var="commonLangJp"/>
<spring:message code="resourceWrite.files.added" var="resourceWriteFilesAdded"/>


<!DOCTYPE html>
<html lang="ko">
<head>
<%@include file="/WEB-INF/views/common/include.jsp"%>
<script type="text/javascript">
_MULTILANG["resourceWriteInputFileName"] = '${resourceWriteInputFileName}';
_MULTILANG["resourceWriteNoFileName"] = '${resourceWriteNoFileName}';
_MULTILANG["resourceWriteExistsFileName"] = '${resourceWriteExistsFileName}';
_MULTILANG["resourceWriteSizeOver"] = '${resourceWriteSizeOver}';
_MULTILANG["resourceWriteBtnUploadAll"] = '${resourceWriteBtnUploadAll}';
_MULTILANG["commonBtnCancel"] = '${commonBtnCancel}';
_MULTILANG["resourceWriteFilesAdded"] = '${resourceWriteFilesAdded}';
var companyIdList = new Array();
var resourceTypeList = new Array();
</script>
<link href="${resource_path }/lib/jquery/fileupload/css/style.css"rel="stylesheet" >
<link href="${resource_path }/lib/jquery/fileupload/css/blueimp-gallery.min.css" rel="stylesheet" >
<link href="${resource_path }/lib/jquery/fileupload/css/jquery.fileupload.css" rel="stylesheet" >
<link href="${resource_path }/lib/jquery/fileupload/css/jquery.fileupload-ui.css" rel="stylesheet" >
<link href="${resource_path }/css/flatform/resourceWriteTms.css?${resource_version}" rel="stylesheet" >
<script src="${resource_path }/js/flatform/resourceWriteTms.js?${resource_version}"></script>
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
						<li class="breadcrumb-item"><spring:message code="resourceWrite.nav1"/></li>
						<li class="breadcrumb-item active"><a href="/resource"><spring:message code="resourceWrite.nav2"/></a></li>
						<li class="breadcrumb-item"><spring:message code="resourceWrite.nav3"/></li>
					</ol>
					<spring:message code="resourceWrite.title"/>
				</div>
				<div class="card mb-3 common-card">
					<div class="card-body">
						<div class="form-row">
							<div class="table-responsive">
								<div id="dataTable_wrapper" class="dataTables_wrapper dt-bootstrap4">
									<div class="row search-form-wrap">
										<div class="col-sm-12 col-md-12 search-form">
											<div class="form-inline form-group search-form-row">
												<div class="col-md-2 search-form-cell">
													<div class="form-group">
														<select class="form-control full-width" name="companyIdForCheckBox">
															<c:forEach var="companyIdList" items="${data.companyIdList }">
																<option value="${companyIdList.companyId }">${companyIdList.companyName }</option>
															</c:forEach>
														</select>
													</div>
												</div>
												<div class="col-md-2 search-form-cell">
													<div class="form-group">
														<button class="btn btn-primary" onclick="javascript:companyIdSelectCheckedItem();"><spring:message code="resourceWrite.btn.adept.company"/></button>
													</div>
												</div>
											</div>
											<div class="form-inline form-group search-form-row">
												<div class="col-md-2 search-form-cell">
													<div class="form-group">
														<select class="form-control full-width" name="resourceTypeIdForCheckBox">
															<c:forEach var="resourceTypeList" items="${data.resourceTypeList }">
																<option type-code="${resourceTypeList.typeCode }" value="${resourceTypeList.resourceTypeId }">${resourceTypeList.resourceTypeName}</option>
															</c:forEach>
														</select>
													</div>
												</div>
												<div class="col-md-2 search-form-cell">
													<div class="form-group">
														<button class="btn btn-primary" onclick="javascript:resourceTypeIdSelectCheckedItem();"><spring:message code="resourceWrite.btn.adept.file"/></button>
													</div>
												</div>
											</div>
											<div class="form-inline form-group search-form-row">
												<div class="col-md-2 search-form-cell">
													<div class="form-group">
														<select class="form-control full-width" name="resourceLangTypeForCheckBox">
															<option value="common"><spring:message code="resource.lang.common"/></option>
															<option value="ko"><spring:message code="common.lang.ko"/></option>
															<option value="us"><spring:message code="common.lang.us"/></option>
															<option value="cn"><spring:message code="common.lang.cn"/></option>
															<option value="jp"><spring:message code="common.lang.jp"/></option>
														</select>
													</div>
												</div>
												<div class="col-md-2 search-form-cell">
													<div class="form-group">
														<button class="btn btn-primary" onclick="javascript:resourceLangTypeSelectCheckedItem();"><spring:message code="resourceWrite.btn.adept.lang"/></button>
													</div>
												</div>
											</div>
											<div class="form-inline form-group search-form-row">
												<div class="col-md-2 search-form-cell">
												</div>
												<div class="col-md-2 search-form-cell">
													<div class="form-group">
														<button class="btn btn-primary" onclick="javascript:setAliasFileOriginNameSelectCheckedItem('reboot');"><spring:message code="resourceWrite.btn.adept.alias"/></button>
													</div>
												</div>
											</div>
										</div>
									</div>
									<form id="fileupload" action="/resource/write" method="POST" enctype="multipart/form-data">
								        <div class="fileupload-buttonbar">
								            <div class="col-sm-12 col-md-12">
								                <span class="btn btn-success fileinput-button">
								                    <i class="glyphicon glyphicon-plus"></i>
								                    <span><spring:message code="resourceWrite.btn.find.file"/></span>
								                    <input type="file" name="files[]" multiple>
								                </span>
								                <button class="btn btn-primary" onclick="javascript:location.href='/resource'; return false;"><spring:message code="resourceWrite.to.list"/></button>
								            </div>

								            <!-- The global progress state -->
								            <div class="col-sm-12 col-md-12 fileupload-progress fade">
								                <!-- The global progress bar -->
								                <div class="progress progress-striped active" role="progressbar" aria-valuemin="0" aria-valuemax="100">
								                    <div class="progress-bar progress-bar-success" style="width:0%;"></div>
								                </div>
								                <!-- The extended global progress state -->
								                <div class="progress-extended">&nbsp;</div>
								            </div>
								        </div>
								        <!-- The table listing the files available for upload/download -->
								        <table role="presentation" class="table table-hover custom-resource-table">
											<thead>
												<tr>
													<th>
														<div class="custom-control custom-checkbox">
															<input id="resource_checkbox_all" type="checkbox" class="custom-control-input" children_name="resource_checkbox" onchange="checkBoxAllCheck(this);">
															<label class="custom-control-label" for="resource_checkbox_all"></label>
														</div>
													</th>
													<th><spring:message code="resourceWrite.file.alias"/></th>
													<th><spring:message code="resource.company"/></th>
													<th><spring:message code="resource.view.type"/></th>
													<th><spring:message code="resource.lang.type"/></th>
													<th><spring:message code="resourceWrite.file.preview"/></th>
													<th><spring:message code="resourceWrite.file.origin"/></th>
													<th><spring:message code="resourceWrite.file.size"/></th>
													<th></th>
												</tr>
											</thead>
								        	<tbody class="files">
								        	</tbody>
								        </table>
								    </form>
									<c:forEach var="company" items="${data.companyIdList }">
										<script type="text/javascript">
											var companyId = '${company.companyId}';
											var companyName = '${company.companyName}';
											var company = {
												"companyId" : companyId
												,"companyName": companyName
											}
											companyIdList.push(company);
										</script>
									</c:forEach>
									<c:forEach var="resourceType" items="${data.resourceTypeList }">
										<script type="text/javascript">
											var resourceTypeId = '${resourceType.resourceTypeId}';
											var resourceTypeName = '${resourceType.resourceTypeName}';
											var typeCode = '${resourceType.typeCode}';
											var resourceType = {
												"resourceTypeId" : resourceTypeId
												,"resourceTypeName" : resourceTypeName
												,"typeCode": typeCode
											}
											resourceTypeList.push(resourceType);
										</script>
									</c:forEach>
									<script id="template-upload" type="text/x-tmpl">
									{% for (var i=0, file; file=o.files[i]; i++) { %}
    									<tr id="{%=file.name%}" class="template-upload fade resourceList">
											<td>
												<div class="custom-control custom-checkbox">
													<input id="jb-checkbox_{%=file.name%}" type="checkbox" name="resource_checkbox" class="custom-control-input" onchange="javascript:checkBoxOneCheck(this,'client_checkbox_all');">
													<label class="custom-control-label" for="jb-checkbox_{%=file.name%}"></label>
												</div>
											</td>
											<td>
												<input name="resourceAlias" class="form-control" required>
											</td>
											<td>
												<select name="companyId" class="form-control">
													{% for ( var j in companyIdList) { %}
														<option value={%=companyIdList[j].companyId%}>{%=companyIdList[j].companyName%}</option>
													{% } %}
												<select>
											</td>
											<td>
												<select name="resourceTypeId" class="form-control" onchange="javascript:changeTypeCode(this);">
													{% for ( var j in resourceTypeList) { %}
														<option type-code="{%=resourceTypeList[j].typeCode%}" value={%=resourceTypeList[j].resourceTypeId%}>{%=resourceTypeList[j].resourceTypeName%}</option>
													{% } %}
												<select>
												<input type="hidden" name="typeCode" value="{%=resourceTypeList[0].typeCode%}">
											</td>
											<td>
												<select name="resourceLangType" class="form-control">
													<option value="common">${resourceLangCommon}</option>
													<option value="ko">${commonLangKo}</option>
													<option value="us">${commonLangUs}</option>
													<option value="cn">${commonLangCn}</option>
													<option value="jp">${commonLangJp}</option>
												<select>
											</td>
        									<td>
	            								<span class="preview"></span>
        									</td>
        									<td>
	            								<input name="oname" class="form-control" value="{%=file.name%}" readonly>
            									<strong class="error text-danger"></strong>
        									</td>
        									<td>
	            								<p class="size">Processing...</p>
            									<div class="progress progress-striped active" role="progressbar" aria-valuemin="0" aria-valuemax="100" aria-valuenow="0"><div class="progress-bar progress-bar-success" style="width:0%;"></div></div>
        									</td>
        									<td>
	            								{% if (!i && !o.options.autoUpload) { %}
                									<button class="btn btn-primary start">
	                    								<i class="glyphicon glyphicon-upload"></i>
														<span>${resourceWriteBtnUploadAll}</span>
                										</button>
            									{% } %}
            									{% if (!i) { %}
	                								<button class="btn btn-warning cancel">
                    									<i class="glyphicon glyphicon-ban-circle"></i>
                    									<span>${commonBtnCancel}</span>
                									</button>
            									{% } %}
											</td>
    									</tr>
									{% } %}
									</script>
									<!-- The template to display files available for download -->
									<script id="template-download" type="text/x-tmpl">
									{% for (var i=0, file; file=o.files[i]; i++) { %}
	    								<tr class="template-download fade">
        									<td>
	            								<span class="preview">
                									{% if (file.thumbnailUrl) { %}
                    								<a href="{%=file.url%}" title="{%=file.name%}" download="{%=file.name%}" data-gallery><img src="{%=file.thumbnailUrl%}"></a>
                									{% } %}
            									</span>
        									</td>
        									<td>
	            								<p class="name">
                									{% if (file.url) { %}
	                    								<a href="{%=file.url%}" title="{%=file.name%}" download="{%=file.name%}" {%=file.thumbnailUrl?'data-gallery':''%}>{%=file.name%}</a>
                									{% } else { %}
	                    								<span>{%=file.name%}</span>
                									{% } %}
            									</p>
	            									{% if (file.error) { %}
														<div><span class="label label-danger">Error</span> {%=file.error%}</div>
            										{% } %}
        									</td>
        									<td>
	            								<span class="size">{%=o.formatFileSize(file.size)%}</span>
        									</td>
        									<td>
	            								{% if (file.deleteUrl) { %}
                									<button class="btn btn-danger delete" data-type="{%=file.deleteType%}" data-url="{%=file.deleteUrl%}"{% if (file.deleteWithCredentials) { %} data-xhr-fields='{"withCredentials":true}'{% } %}>
	                    								<i class="glyphicon glyphicon-trash"></i>
                    									<span>Delete</span>
                									</button>
                									<input type="checkbox" name="delete" value="1" class="toggle">
            									{% } else { %}
	                								<button class="btn btn-warning cancel">
                    									<i class="glyphicon glyphicon-ban-circle"></i>
                    									<span>Cancel</span>
                									</button>
            									{% } %}
        									</td>
    									</tr>
									{% } %}
									</script>

								</div>
							</div>
						</div>
						<div class="dragImageWrap">
							<img src="${resource_path }/images/icon/drag.png">
						</div>
					</div>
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
<script src="${resource_path }/lib/jquery/fileupload/js/vendor/jquery.ui.widget.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/tmpl.min.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/load-image.all.min.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/canvas-to-blob.min.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/bootstrap.min.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/jquery.iframe-transport.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/jquery.fileupload.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/jquery.fileupload-process.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/jquery.fileupload-image.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/jquery.fileupload-audio.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/jquery.fileupload-video.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/jquery.fileupload-validate.js"></script>
<script src="${resource_path }/lib/jquery/fileupload/js/jquery.fileupload-ui.js"></script>
<!--[if (gte IE 8)&(lt IE 10)]>
<script src="${resource_path }/resources/lib/jquery/fileupload/js/cors/jquery.xdr-transport.js"></script>
<![endif]-->
<script src="${resource_path }/lib/startbootstrap-sb-admin/js/sb-admin.min.js"></script>
</html>