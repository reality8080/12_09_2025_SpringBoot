<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/views/layouts/taglib.jsp" %>
<jsp:include page="/WEB-INF/views/layouts/default.jsp">
    <jsp:param name="content" value="/WEB-INF/views/admin/category-form-content.jsp" />
    <jsp:param name="pageTitle" value="${not empty category.cateid ? 'Edit Category' : 'Create Category'}" />
</jsp:include>