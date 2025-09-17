<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="taglib.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title><c:out value="${pageTitle}" default="Default Title" /></title>
</head>
<body class="bg-gray-100 min-h-screen flex flex-col">
    <jsp:include page="topbar.jsp" />
    <div class="flex flex-1">
        <jsp:include page="navbar.jsp" />
        <div class="flex-1 p-6">
            <jsp:include page="header.jsp" />
            <main class="container mx-auto">
                <jsp:include page="${param.content}" />
            </main>
        </div>
    </div>
    <jsp:include page="footer.jsp" />
</body>
</html>