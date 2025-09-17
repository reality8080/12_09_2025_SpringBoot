<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/views/layouts/taglib.jsp" %>
<jsp:include page="/WEB-INF/views/layouts/default.jsp">
    <jsp:param name="content" value="/WEB-INF/views/manager/video-form-content.jsp" />
    <jsp:param name="pageTitle" value="${not empty video.videoId ? 'Edit Video' : 'Create Video'}" />
</jsp:include>