
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Classroom Invitation</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background: #f5f6fa;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .invitation-card {
            width: 100%;
            max-width: 480px;
            border: none;
            border-radius: 16px;
            padding: 30px;
        }

        .invitation-icon {
            width: 65px;
            height: 65px;
            background: #e8f0fe;
            color: #0d6efd;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 28px;
            margin: 0 auto 20px;
        }
    </style>
</head>

<body>

<div class="card shadow invitation-card">

    <c:choose>

        <c:when test="${not empty invitation}">

            <div class="text-center">

                <div class="invitation-icon">
                    <i class="bi bi-mortarboard"></i>
                    <span>🎓</span>
                </div>

                <h4 class="mb-2">Classroom Invitation</h4>

                <p class="text-muted">
                    You have been invited to join a classroom.
                </p>

            </div>

            <hr>

            <div class="mb-3">
                <small class="text-muted">Classroom</small>
                <h5>
                    <c:out value="${invitation.classroomName}" />
                </h5>
            </div>

            <div class="mb-3">
                <small class="text-muted">Invited by</small>
                <div>
                    <c:out value="${invitation.inviterName}" />
                </div>
            </div>

            <div class="mb-3">
                <small class="text-muted">Invitation Role</small>
                <div>
                    <c:out value="${invitation.invitationRole}" />
                </div>
            </div>

            <div class="mb-3">
                <small class="text-muted">Invited Email</small>
                <div>
                    <c:out value="${invitation.invitedEmail}" />
                </div>
            </div>

            <hr>

            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    <c:out value="${error}" />
                </div>
            </c:if>

            <c:choose>

                <c:when test="${invitation.status ne 'PENDING'}">

                    <div class="alert alert-warning">
                        This invitation is no longer available.
                    </div>

                </c:when>

                <c:when test="${not loggedIn}">

                    <div class="alert alert-info">
                        Please login with the invited email address
                        to accept this invitation.
                    </div>

                    <a href="${pageContext.request.contextPath}/login"
                       class="btn btn-primary w-100">
                        Login to Continue
                    </a>

                    <p class="text-muted small text-center mt-2">
                        After login, open this invitation link again.
                    </p>

                </c:when>

                <c:when test="${not emailMatches}">

                    <div class="alert alert-danger">
                        Your logged-in account email does not match
                        the invited email address.
                    </div>

                </c:when>

                <c:otherwise>

                    <form method="post"
                          action="${pageContext.request.contextPath}/invitation/${invitation.invitationCode}/accept">

                        <button type="submit"
                                class="btn btn-primary w-100">
                            Accept Invitation
                        </button>

                    </form>

                </c:otherwise>

            </c:choose>

        </c:when>

        <c:otherwise>

            <div class="text-center">

                <h4 class="text-danger">
                    Invalid Invitation
                </h4>

                <p class="text-muted mt-3">
                    <c:out value="${error}" />
                </p>

                <a href="${pageContext.request.contextPath}/login"
                   class="btn btn-outline-primary">
                    Go to Login
                </a>

            </div>

        </c:otherwise>

    </c:choose>

</div>

</body>
</html>
