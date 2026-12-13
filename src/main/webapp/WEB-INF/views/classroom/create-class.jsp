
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

<jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />
        <main class="dashboard-main">

            <div class="container">

                <div class="create-class-section">

                    <div class="create-class-heading">
                        <h1>Create Class</h1>
                        <p>Create a new classroom for your students.</p>
                    </div>

                    <c:if test="${not empty error}">
                        <div class="create-class-error">
                            ${error}
                        </div>
                    </c:if>

                    <div class="create-class-card">

                        <form action="${pageContext.request.contextPath}/create-class"
                              method="post">

                            <div class="create-class-form-group">
                                <label for="name">Class Name</label>
                                <input type="text"
                                       id="name"
                                       name="name"
                                       maxlength="150"
                                       required>
                            </div>

                            <div class="create-class-form-group">
                                <label for="section">Section</label>
                                <input type="text"
                                       id="section"
                                       name="section"
                                       maxlength="100">
                            </div>

                            <div class="create-class-form-group">
                                <label for="subject">Subject</label>
                                <input type="text"
                                       id="subject"
                                       name="subject"
                                       maxlength="100">
                            </div>

                            <div class="create-class-form-group">
                                <label for="room">Room</label>
                                <input type="text"
                                       id="room"
                                       name="room"
                                       maxlength="100">
                            </div>

                            <div class="create-class-form-group">
                                <label for="description">Description</label>
                                <textarea id="description"
                                          name="description"
                                          rows="4"></textarea>
                            </div>

                            <div class="create-class-actions">

                                <a class="create-class-cancel"
                                   href="${pageContext.request.contextPath}/dashboard">
                                    Cancel
                                </a>

                                <button type="submit"
                                        class="create-class-submit">
                                    Create
                                </button>

                            </div>

                        </form>

                    </div>

                </div>

            </div>

        </main>

    </div>

</body>
</html>
