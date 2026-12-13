
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard | Classroom</title>

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/public.css">
</head>

<body class="dashboard-body">

    <!-- Dashboard Header -->
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <!-- Dashboard Layout -->
    <div class="dashboard-layout">

        <!-- Sidebar -->
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <!-- Main Content -->
        <main class="dashboard-main">

            <section class="dashboard-section">

                <h1>Welcome to Classroom!</h1>

                <p>
                    Hello, ${sessionScope.loginUser.name}
                </p>

                <p>
                    Manage your classrooms, assignments and learning
                    activities in one place.
                </p>

                <div class="dashboard-actions">

                    <div class="dashboard-card">
                        <h3>My Classes</h3>
                        <p>View and manage your classrooms.</p>
                    </div>

                  <a href="${pageContext.request.contextPath}/join-class"
   class="dashboard-card">

    <h3>Join a Class</h3>
    <p>Join a classroom using a class code.</p>

</a>

<a href="${pageContext.request.contextPath}/create-class"
   class="dashboard-card">

    <h3>Create a Class</h3>
    <p>Create your own classroom.</p>

</a>

                </div>

            </section>

        </main>

    </div>

</body>
</html>
