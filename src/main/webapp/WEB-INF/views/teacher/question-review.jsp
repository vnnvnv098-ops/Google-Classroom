
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Question Review - ${classroom.name}</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
          rel="stylesheet">

    <style>
        body {
            background: #f8f9fa;
        }

        .review-container {
            padding: 25px;
        }

        .review-card {
            background: #fff;
            border: 1px solid #e8eaed;
            border-radius: 12px;
            padding: 18px 20px;
            transition: box-shadow 0.2s, transform 0.2s;
        }

        .review-card:hover {
            box-shadow: 0 3px 12px rgba(0,0,0,0.08);
            transform: translateY(-2px);
        }

        .review-icon {
            width: 44px;
            height: 44px;
            border-radius: 50%;
            background: #e8f0fe;
            color: #1a73e8;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 20px;
            flex-shrink: 0;
        }

        .review-title {
            color: #202124;
            font-weight: 600;
            font-size: 15px;
        }

        .review-student {
            color: #5f6368;
            font-size: 13px;
        }

        .review-date {
            color: #80868b;
            font-size: 12px;
        }

        .turned-in-badge {
            background: #fef7e0;
            color: #b06000;
            font-size: 12px;
            padding: 6px 10px;
            border-radius: 20px;
            font-weight: 500;
        }

        .review-action {
            color: #1a73e8;
            font-size: 13px;
            font-weight: 600;
            text-decoration: none;
            white-space: nowrap;
        }

        .review-action:hover {
            text-decoration: underline;
        }

        .empty-review {
            padding: 65px 20px;
            text-align: center;
        }

        .empty-review i {
            font-size: 45px;
            color: #adb5bd;
        }

        @media (max-width: 576px) {
            .review-container {
                padding: 15px;
            }

            .review-card {
                padding: 15px;
            }
        }
    </style>
</head>

<body class="dashboard-body">

    <%-- Main Dashboard Header --%>
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <%-- Dashboard Sidebar --%>
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <%-- Main Content --%>
        <main class="dashboard-main">

            <div class="review-container">

                <%-- Question Review Header --%>
                <div class="mb-4">

                    <h4 class="fw-semibold mb-1">
                        Question Review
                    </h4>

                    <p class="text-muted small mb-3">
                        ${classroom.name}
                    </p>

                    <ul class="nav nav-tabs">

                        <li class="nav-item">
                            <a class="nav-link ${activeTab eq 'to-review' ? 'active' : ''}"
                               href="${pageContext.request.contextPath}/teacher/question-review/${classroom.classroomId}?tab=to-review">

                                To Review
                            </a>
                        </li>

                        <li class="nav-item">
                            <a class="nav-link ${activeTab eq 'reviewed' ? 'active' : ''}"
                               href="${pageContext.request.contextPath}/teacher/question-review/${classroom.classroomId}?tab=reviewed">

                                Reviewed
                            </a>
                        </li>

                    </ul>
                </div>

                <%-- To Review List --%>
                <c:choose>

                    <c:when test="${activeTab eq 'to-review'}">

                        <div class="mb-3">
                            <h5 class="fw-semibold mb-1">
                                To review
                            </h5>

                            <p class="text-muted small mb-0">
                                Student question responses that need reviewing.
                            </p>
                        </div>

                        <c:choose>

                            <c:when test="${not empty responses}">

                                <div class="d-flex flex-column gap-3">

                                    <c:forEach var="response" items="${responses}">

                                        <a class="text-decoration-none"
                                           href="${pageContext.request.contextPath}/teacher/question-response/${classroom.classroomId}/${response.responseId}">

                                            <div class="review-card">

                                                <div class="d-flex align-items-center gap-3">

                                                    <div class="review-icon">
                                                        <i class="bi bi-patch-question"></i>
                                                    </div>

                                                    <div class="flex-grow-1">

                                                        <div class="review-title mb-1">
                                                            <c:out value="${response.questionTitle}" />
                                                        </div>

                                                        <div class="review-student">
                                                            <i class="bi bi-person me-1"></i>
                                                            <c:out value="${response.userName}" />
                                                        </div>

                                                        <div class="review-date mt-2">
                                                            <i class="bi bi-clock me-1"></i>
                                                            Submitted:
                                                            <c:out value="${response.submittedAt}" />
                                                        </div>

                                                    </div>

                                                    <div class="d-flex flex-column align-items-end gap-2">

                                                        <span class="turned-in-badge">
                                                            <i class="bi bi-check-circle me-1"></i>
                                                            Submitted
                                                        </span>

                                                        <span class="review-action">
                                                            Review
                                                            <i class="bi bi-chevron-right ms-1"></i>
                                                        </span>

                                                    </div>

                                                </div>

                                            </div>

                                        </a>

                                    </c:forEach>

                                </div>

                            </c:when>

                            <c:otherwise>

                                <div class="review-card empty-review">

                                    <i class="bi bi-inbox"></i>

                                    <h5 class="fw-semibold mt-3">
                                        No questions to review
                                    </h5>

                                    <p class="text-muted small mb-0">
                                        Student question responses that need reviewing will appear here.
                                    </p>

                                </div>

                            </c:otherwise>

                        </c:choose>

                    </c:when>

                    <%-- Reviewed List --%>
                    <c:when test="${activeTab eq 'reviewed'}">

                        <div class="mb-3">

                            <h5 class="fw-semibold mb-1">
                                Reviewed
                            </h5>

                            <p class="text-muted small mb-0">
                                Question responses that have been graded and returned.
                            </p>

                        </div>

                        <c:choose>

                            <c:when test="${not empty responses}">

                                <div class="d-flex flex-column gap-3">

                                    <c:forEach var="response" items="${responses}">

                                        <a class="text-decoration-none"
                                           href="${pageContext.request.contextPath}/teacher/question-response/${classroom.classroomId}/${response.responseId}">

                                            <div class="review-card">

                                                <div class="d-flex align-items-center gap-3">

                                                    <div class="review-icon">
                                                        <i class="bi bi-patch-check"></i>
                                                    </div>

                                                    <div class="flex-grow-1">

                                                        <div class="review-title mb-1">
                                                            <c:out value="${response.questionTitle}" />
                                                        </div>

                                                        <div class="review-student">
                                                            <i class="bi bi-person me-1"></i>
                                                            <c:out value="${response.userName}" />
                                                        </div>

                                                        <div class="review-date mt-2">
                                                            <i class="bi bi-clock me-1"></i>
                                                            Returned:
                                                            <c:out value="${response.returnedAt}" />
                                                        </div>

                                                    </div>

                                                    <div class="d-flex flex-column align-items-end gap-2">

                                                        <span class="badge bg-success">
                                                            <i class="bi bi-check-circle me-1"></i>
                                                            Reviewed
                                                        </span>

                                                        <span class="review-action">
                                                            View
                                                            <i class="bi bi-chevron-right ms-1"></i>
                                                        </span>

                                                    </div>

                                                </div>

                                            </div>

                                        </a>

                                    </c:forEach>

                                </div>

                            </c:when>

                            <c:otherwise>

                                <div class="review-card empty-review">

                                    <i class="bi bi-check2-circle"></i>

                                    <h5 class="fw-semibold mt-3">
                                        No reviewed questions
                                    </h5>

                                    <p class="text-muted small mb-0">
                                        Graded and returned question responses will appear here.
                                    </p>

                                </div>

                            </c:otherwise>

                        </c:choose>

                    </c:when>

                </c:choose>

            </div>

        </main>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
