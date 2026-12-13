
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Invitations | Classroom</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">

    <style>
        .invitation-section {
            padding: 30px;
        }

        .invitation-list {
            display: grid;
            gap: 18px;
            margin-top: 25px;
        }

        .invitation-card {
            background: white;
            border: 1px solid #e5e7eb;
            border-radius: 12px;
            padding: 22px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.04);
        }

        .invitation-card h3 {
            margin: 0 0 12px;
        }

        .invitation-info {
            color: #666;
            margin: 8px 0;
        }

        .invitation-actions {
            display: flex;
            gap: 10px;
            margin-top: 20px;
        }

        .accept-btn {
            background: #198754;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 6px;
            cursor: pointer;
        }

        .empty-invitation {
            background: white;
            padding: 35px;
            text-align: center;
            border-radius: 12px;
            border: 1px solid #e5e7eb;
        }
        .decline-btn {
    background: #dc3545;
    color: white;
    border: none;
    padding: 10px 20px;
    border-radius: 6px;
    cursor: pointer;
}
    </style>
</head>

<body class="dashboard-body">

    <!-- Dashboard Header -->
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <!-- Sidebar -->
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <!-- Main Content -->
        <main class="dashboard-main">

            <section class="invitation-section">

                <h1>Invitations</h1>

                <p>
                    Classes that teachers have invited you to join.
                </p>

                <c:if test="${not empty successMessage}">
                    <div class="alert alert-success">
                        <c:out value="${successMessage}" />
                    </div>
                </c:if>

                <c:if test="${not empty errorMessage}">
                    <div class="alert alert-danger">
                        <c:out value="${errorMessage}" />
                    </div>
                </c:if>

                <div class="invitation-list">

                    <c:choose>

                        <c:when test="${not empty invitationList}">

                            <c:forEach var="invitation"
                                       items="${invitationList}">

                                <div class="invitation-card">

                                    <h3>
                                        <c:out value="${invitation.classroomName}" />
                                    </h3>

                                    <p class="invitation-info">
                                        <strong>Invited by:</strong>
                                        <c:out value="${invitation.inviterName}" />
                                    </p>

                                    <p class="invitation-info">
                                        <strong>Role:</strong>
                                        <c:out value="${invitation.invitationRole}" />
                                    </p>

                                    <p class="invitation-info">
                                        <strong>Invited Email:</strong>
                                        <c:out value="${invitation.invitedEmail}" />
                                    </p>

                                    <p class="invitation-info">
                                        <strong>Expires:</strong>
                                        <c:out value="${invitation.expiresAt}" />
                                    </p>

                                    <div class="invitation-actions">

                                        <form action="${pageContext.request.contextPath}/invitation/${invitation.invitationCode}/accept"
                                              method="post">

                                            <button type="submit"
                                                    class="accept-btn">
                                                Accept Invitation
                                            </button>

                                        </form>
                                        <form action="${pageContext.request.contextPath}/invitation/${invitation.invitationCode}/decline"
      method="post">

    <button type="submit"
            class="decline-btn">
        Decline
    </button>

</form>

                                    </div>

                                </div>

                            </c:forEach>

                        </c:when>

                        <c:otherwise>

                            <div class="empty-invitation">

                                <h3>No invitations yet</h3>

                                <p>
                                    You don't have any pending class invitations.
                                </p>

                            </div>

                        </c:otherwise>

                    </c:choose>

                </div>

            </section>

        </main>

    </div>

</body>
</html>
