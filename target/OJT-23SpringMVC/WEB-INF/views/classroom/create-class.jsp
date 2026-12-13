
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Create Class</title>

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/public.css">
</head>
<body>

    <%@ include file="/WEB-INF/views/fragment/dashboard-header.jsp" %>

    <div class="dashboard-layout">

        <%@ include file="/WEB-INF/views/fragment/dashboard-sidebar.jsp" %>

        <main class="dashboard-main">

            <div class="container">

                <h2>Create Class</h2>
                <p>Create a new classroom for your students.</p>

                <c:if test="${not empty error}">
                    <div class="alert alert-danger">
                        ${error}
                    </div>
                </c:if>

                <form action="${pageContext.request.contextPath}/create-class"
                      method="post">

                    <div class="form-group">
                        <label>Class Name *</label>
                        <input type="text" name="name"
                               maxlength="150" required>
                    </div>

                    <div class="form-group">
                        <label>Section</label>
                        <input type="text" name="section"
                               maxlength="100">
                    </div>

                    <div class="form-group">
                        <label>Subject</label>
                        <input type="text" name="subject"
                               maxlength="100">
                    </div>

                    <div class="form-group">
                        <label>Room</label>
                        <input type="text" name="room"
                               maxlength="100">
                    </div>

                    <div class="form-group">
                        <label>Description</label>
                        <textarea name="description" rows="4"></textarea>
                    </div>

                    <button type="submit">Create</button>

                    <a href="${pageContext.request.contextPath}/dashboard">
                        Cancel
                    </a>

                </form>

            </div>

        </main>

    </div>

</body>
</html>
