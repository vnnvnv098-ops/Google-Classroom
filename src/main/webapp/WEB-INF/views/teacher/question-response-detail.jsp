
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Student Response - ${classroom.name}</title>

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

        .detail-container {
            padding: 25px;
            max-width: 1100px;
            margin: 0 auto;
        }

        .back-link {
            display: inline-flex;
            align-items: center;
            gap: 8px;
            color: #5f6368;
            text-decoration: none;
            font-size: 14px;
            margin-bottom: 20px;
        }

        .back-link:hover {
            color: #1a73e8;
        }

        .detail-card {
            background: #fff;
            border: 1px solid #e8eaed;
            border-radius: 12px;
            padding: 25px;
            margin-bottom: 20px;
        }

        .question-title {
            color: #202124;
            font-size: 21px;
            font-weight: 600;
        }

        .student-info {
            color: #5f6368;
            font-size: 14px;
        }

        .section-title {
            font-size: 16px;
            font-weight: 600;
            color: #202124;
            margin-bottom: 15px;
        }

        .answer-box {
            background: #f8f9fa;
            border: 1px solid #e8eaed;
            border-radius: 8px;
            padding: 18px;
            min-height: 100px;
            white-space: pre-wrap;
            word-break: break-word;
        }

        .form-label {
            font-size: 14px;
            font-weight: 600;
            color: #3c4043;
        }

        .form-control {
            border-radius: 8px;
            padding: 10px 12px;
        }

        .status-badge {
            display: inline-block;
            padding: 6px 12px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 500;
        }

        .status-submitted {
            background: #fef7e0;
            color: #b06000;
        }

        .status-returned {
            background: #e6f4ea;
            color: #137333;
        }

        .btn-return {
            background: #1a73e8;
            color: #fff;
            border: none;
            border-radius: 8px;
            padding: 10px 22px;
            font-weight: 500;
        }

        .btn-return:hover {
            background: #1765cc;
            color: #fff;
        }

        @media (max-width: 576px) {
            .detail-container {
                padding: 15px;
            }

            .detail-card {
                padding: 18px;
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

            <div class="detail-container">

                <%-- Back to Question Review --%>
                <a class="back-link"
                   href="${pageContext.request.contextPath}/teacher/question-review/${classroom.classroomId}">

                    <i class="bi bi-arrow-left"></i>
                    Back to Question Review

                </a>

                <%-- Question Information --%>
                <div class="detail-card">

                    <div class="d-flex justify-content-between align-items-start flex-wrap gap-3">

                        <div>

                            <div class="text-muted small mb-2">
                                <c:out value="${classroom.name}" />
                            </div>

                            <h4 class="question-title mb-2">
                                <c:out value="${response.questionTitle}" />
                            </h4>

                            <div class="student-info">
                                <i class="bi bi-person me-1"></i>
                                <c:out value="${response.userName}" />
                            </div>

                        </div>

                        <c:choose>

                            <c:when test="${response.status eq 'SUBMITTED'}">
                                <span class="status-badge status-submitted">
                                    <i class="bi bi-clock me-1"></i>
                                    Submitted
                                </span>
                            </c:when>

                            <c:otherwise>
                                <span class="status-badge status-returned">
                                    <i class="bi bi-check-circle me-1"></i>
                                    Returned
                                </span>
                            </c:otherwise>

                        </c:choose>

                    </div>

                    <hr>

                    <div class="row g-3">

                        <div class="col-md-6">

                            <div class="text-muted small">
                                Question Type
                            </div>

                            <div class="fw-semibold">

                                <c:choose>

                                    <c:when test="${response.questionType eq 'MULTIPLE_CHOICE'}">
                                        Multiple Choice
                                    </c:when>

                                    <c:otherwise>
                                        Short Answer
                                    </c:otherwise>

                                </c:choose>

                            </div>

                        </div>

                        <div class="col-md-6">

                            <div class="text-muted small">
                                Submitted At
                            </div>

                            <div class="fw-semibold">
                                <c:out value="${response.submittedAt}" />
                            </div>

                        </div>

                    </div>

                </div>

                <%-- Student Answer --%>
                <div class="detail-card">

                    <h5 class="section-title">
                        <i class="bi bi-chat-left-text me-2"></i>
                        Student's Answer
                    </h5>

                    <c:choose>

                        <c:when test="${response.questionType eq 'MULTIPLE_CHOICE'}">

                            <div class="answer-box">
                                <i class="bi bi-check-circle-fill text-success me-2"></i>
                                <c:out value="${response.optionText}" />
                            </div>

                        </c:when>

                        <c:otherwise>

                            <div class="answer-box">
                                <c:out value="${response.answerText}" />
                            </div>

                        </c:otherwise>

                    </c:choose>

                </div>

                <%-- Grading Section --%>
                <div class="detail-card">

                    <%-- Invalid Marks Error --%>
                    <c:if test="${param.error eq 'invalidMarks'}">

                        <div class="alert alert-danger">
                            <i class="bi bi-exclamation-circle me-2"></i>

                            Invalid marks! Marks must be between 0 and
                            <c:out value="${response.questionPoints}" />.
                        </div>

                    </c:if>

                    <h5 class="section-title">
                        <i class="bi bi-pencil-square me-2"></i>
                        Grade and Feedback
                    </h5>

                    <c:choose>

                        <%-- Returned Response: Read Only --%>
                        <c:when test="${response.status eq 'RETURNED'}">

                            <div class="mb-3">

                                <label class="form-label fw-bold">
                                    Marks
                                </label>

                                <div class="form-control bg-light">
                                    <c:out value="${response.marks}" />
                                    /
                                    <c:out value="${response.questionPoints}" />
                                </div>

                            </div>

                            <div class="mb-3">

                                <label class="form-label fw-bold">
                                    Feedback
                                </label>

                                <div class="form-control bg-light"
                                     style="min-height: 80px; white-space: pre-wrap;">

                                    <c:choose>

                                        <c:when test="${not empty response.feedback}">
                                            <c:out value="${response.feedback}" />
                                        </c:when>

                                        <c:otherwise>
                                            No feedback provided.
                                        </c:otherwise>

                                    </c:choose>

                                </div>

                            </div>

                            <div class="text-muted small">
                                <i class="bi bi-check-circle me-1"></i>

                                Returned at:
                                <c:out value="${response.returnedAt}" />
                            </div>

                        </c:when>

                        <%-- Short Answer: Teacher Grading Form --%>
                        <c:when test="${response.questionType eq 'SHORT_ANSWER'}">

                            <form method="post"
                                  action="${pageContext.request.contextPath}/teacher/question-response/${classroom.classroomId}/${response.responseId}/return">

                                <div class="mb-3">

                                    <label class="form-label fw-bold">
                                        Marks
                                    </label>

                                    <div class="text-muted small mb-2">
                                        Maximum marks:
                                        <c:out value="${response.questionPoints}" />
                                    </div>

                                    <input type="number"
                                           class="form-control"
                                           name="marks"
                                           min="0"
                                           max="${response.questionPoints}"
                                           step="0.01"
                                           required
                                           placeholder="Enter marks">

                                </div>

                                <div class="mb-3">

                                    <label class="form-label fw-bold">
                                        Feedback
                                    </label>

                                    <textarea class="form-control"
                                              name="feedback"
                                              rows="4"
                                              placeholder="Write feedback for the student..."></textarea>

                                </div>

                                <div class="d-flex justify-content-end">

                                    <button type="submit" class="btn-return">
                                        <i class="bi bi-send me-2"></i>
                                        Return
                                    </button>

                                </div>

                            </form>

                        </c:when>

                        <%-- Multiple Choice: Auto Graded --%>
                        <c:otherwise>

                            <div class="mb-3">

                                <label class="form-label fw-bold">
                                    Auto-graded Marks
                                </label>

                                <div class="form-control bg-light">
                                    <c:out value="${response.marks}" />
                                    /
                                    <c:out value="${response.questionPoints}" />
                                </div>

                            </div>

                            <p class="text-muted small">
                                <i class="bi bi-info-circle me-1"></i>
                                Multiple Choice questions are automatically graded.
                            </p>

                        </c:otherwise>

                    </c:choose>

                </div>

            </div>

        </main>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
