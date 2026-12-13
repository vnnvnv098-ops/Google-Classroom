
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${question.title} - Question</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
        :root {
            --gc-blue: #1a73e8;
            --gc-border: #dadce0;
            --gc-text: #202124;
            --gc-muted: #5f6368;
        }

        .question-wrap {
            max-width: 850px;
            margin: 0 auto;
        }

        .question-card {
            background: #fff;
            border: 1px solid var(--gc-border);
            border-radius: 10px;
            padding: 26px;
            margin-bottom: 20px;
        }

        .question-title {
            font-size: 1.5rem;
            font-weight: 500;
            color: var(--gc-text);
            overflow-wrap: anywhere;
        }

        .question-meta {
            display: flex;
            flex-wrap: wrap;
            gap: 18px;
            color: var(--gc-muted);
            font-size: 0.88rem;
        }

        .question-instructions {
            white-space: pre-wrap;
            overflow-wrap: anywhere;
            line-height: 1.7;
            color: var(--gc-text);
        }

        .option-item {
            display: flex;
            align-items: center;
            gap: 12px;
            padding: 14px 16px;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            margin-bottom: 10px;
            cursor: pointer;
            transition: background 0.15s ease;
        }

        .option-item:hover {
            background: #f8f9fa;
        }

        .option-item input {
            width: 18px;
            height: 18px;
            cursor: pointer;
            flex-shrink: 0;
        }

        .option-text {
            color: var(--gc-text);
            overflow-wrap: anywhere;
        }

        .answer-textarea {
            min-height: 180px;
            resize: vertical;
        }

        .submit-btn {
            background: var(--gc-blue);
            color: #fff;
            border: none;
            border-radius: 6px;
            padding: 10px 24px;
        }

        .submit-btn:hover {
            background: #1557b0;
            color: #fff;
        }

        .selected-option {
            border-color: var(--gc-blue);
            background: #e8f0fe;
        }

        .locked-answer {
            background: #f8f9fa;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            padding: 16px;
        }

        @media (max-width: 767px) {
            .question-card {
                padding: 18px;
            }

            .question-title {
                font-size: 1.25rem;
            }
        }
    </style>
</head>

<body class="dashboard-body">

    <%-- Header --%>
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <%-- Sidebar --%>
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <main class="dashboard-main">

            <%-- Classroom Header --%>
            <jsp:include page="/WEB-INF/views/fragment/student-classroom-header.jsp">
                <jsp:param name="activeTab" value="classwork" />
            </jsp:include>

            <div class="container py-4">
                <div class="question-wrap">

                    <%-- Determine Response Lock Status --%>
                    <c:set var="isLocked" value="false" />
                    <c:set var="isReturned" value="false" />

                    <c:if test="${not empty response}">

                        <%-- Multiple Choice locks after submission --%>
                        <c:if test="${question.questionType eq 'MULTIPLE_CHOICE'
                                     and (response.status eq 'SUBMITTED'
                                     or response.status eq 'RETURNED')}">

                            <c:set var="isLocked" value="true" />
                        </c:if>

                        <%-- Short Answer locks only after teacher returns --%>
                        <c:if test="${question.questionType eq 'SHORT_ANSWER'
                                     and response.status eq 'RETURNED'}">

                            <c:set var="isLocked" value="true" />
                        </c:if>

                        <c:if test="${response.status eq 'RETURNED'}">
                            <c:set var="isReturned" value="true" />
                        </c:if>

                    </c:if>

                    <%-- Back Button --%>
                    <div class="mb-3">
                        <a href="${pageContext.request.contextPath}/classroom/${question.classroomId}/classwork"
                           class="text-decoration-none text-secondary">

                            <i class="bi bi-arrow-left me-2"></i>
                            Back to Classwork
                        </a>
                    </div>

                    <%-- Question Information --%>
                    <div class="question-card">

                        <div class="d-flex justify-content-between align-items-start gap-3 mb-3">

                            <h4 class="question-title mb-0">
                                <c:out value="${question.title}" />
                            </h4>

                            <span class="badge bg-primary">

                                <c:choose>
                                    <c:when test="${question.questionType eq 'MULTIPLE_CHOICE'}">
                                        Multiple Choice
                                    </c:when>

                                    <c:otherwise>
                                        Short Answer
                                    </c:otherwise>
                                </c:choose>

                            </span>

                        </div>

                        <div class="question-meta mb-4">

                            <span>
                                <i class="bi bi-star me-1"></i>
                                <c:out value="${question.points}" /> points
                            </span>

                            <span>
                                <i class="bi bi-calendar3 me-1"></i>
                                Due:

                                <c:choose>
                                    <c:when test="${not empty question.dueDate}">
                                        <c:out value="${question.dueDate}" />
                                    </c:when>

                                    <c:otherwise>
                                        No due date
                                    </c:otherwise>
                                </c:choose>
                            </span>

                        </div>

                        <hr>

                        <div class="question-instructions">
                            <c:out value="${question.instructions}" />
                        </div>

                    </div>

                    <%-- Response Status --%>
                    <c:if test="${not empty response}">

                        <c:choose>

                            <%-- Multiple Choice Locked --%>
                            <c:when test="${question.questionType eq 'MULTIPLE_CHOICE' and isLocked}">

                                <div class="alert alert-success">
                                    <i class="bi bi-lock-fill me-2"></i>

                                    <strong>Answer Submitted</strong>

                                    <p class="mb-0 mt-1">
                                        Your answer has been submitted and locked.
                                        You cannot change your answer.
                                    </p>
                                </div>

                            </c:when>

                            <%-- Short Answer Returned and Locked --%>
                            <c:when test="${question.questionType eq 'SHORT_ANSWER' and isReturned}">

                                <div class="alert alert-success">
                                    <i class="bi bi-lock-fill me-2"></i>

                                    <strong>Answer Returned</strong>

                                    <p class="mb-0 mt-1">
                                        Your teacher has graded and returned your answer.
                                        You cannot change it anymore.
                                    </p>
                                </div>

                            </c:when>

                            <%-- Short Answer Submitted but Editable --%>
                            <c:when test="${question.questionType eq 'SHORT_ANSWER' and response.status eq 'SUBMITTED'}">

                                <div class="alert alert-info">
                                    <i class="bi bi-info-circle me-2"></i>

                                    <strong>Answer Submitted</strong>

                                    <p class="mb-0 mt-1">
                                        Your answer is waiting for teacher review.
                                        You can still edit and resubmit it until your teacher returns it.
                                    </p>
                                </div>

                            </c:when>

                            <c:otherwise>

                                <div class="alert alert-info">
                                    Your response status:
                                    <strong>
                                        <c:out value="${response.status}" />
                                    </strong>
                                </div>

                            </c:otherwise>

                        </c:choose>

                    </c:if>

                    <%-- Answer Section --%>
                    <div class="question-card">

                        <h5 class="mb-4">
                            <i class="bi bi-pencil-square me-2"></i>
                            Your Answer
                        </h5>

                        <c:choose>

                            <%-- LOCKED ANSWER --%>
                            <c:when test="${isLocked}">

                                <%-- Multiple Choice Result --%>
                                <c:if test="${question.questionType eq 'MULTIPLE_CHOICE'}">

                                    <c:forEach var="option" items="${optionList}">

                                        <div class="option-item ${response.optionId eq option.optionId ? 'selected-option' : ''}">

                                            <input type="radio"
                                                   disabled
                                                   ${response.optionId eq option.optionId ? 'checked' : ''}>

                                            <span class="option-text">
                                                <c:out value="${option.optionText}" />
                                            </span>

                                            <c:if test="${response.optionId eq option.optionId}">

                                                <span class="badge bg-primary ms-auto">
                                                    Your Answer
                                                </span>

                                            </c:if>

                                        </div>

                                    </c:forEach>

                                    <%-- MC Correct / Incorrect --%>
                                    <c:choose>

                                        <c:when test="${response.marks gt 0
                                                        and response.marks eq question.points}">

                                            <div class="alert alert-success mt-4 mb-3">

                                                <h5 class="mb-2">
                                                    <i class="bi bi-check-circle-fill me-2"></i>
                                                    Correct!
                                                </h5>

                                                Your answer is correct.

                                            </div>

                                        </c:when>

                                        <c:otherwise>

                                            <div class="alert alert-danger mt-4 mb-3">

                                                <h5 class="mb-2">
                                                    <i class="bi bi-x-circle-fill me-2"></i>
                                                    Incorrect
                                                </h5>

                                                Your answer is incorrect.

                                            </div>

                                        </c:otherwise>

                                    </c:choose>

                                    <div class="d-flex justify-content-between align-items-center border rounded p-3">

                                        <strong>Your Marks</strong>

                                        <strong>
                                            <c:out value="${response.marks}" />
                                            /
                                            <c:out value="${question.points}" />
                                        </strong>

                                    </div>

                                </c:if>

                                <%-- Short Answer Returned Result --%>
                                <c:if test="${question.questionType eq 'SHORT_ANSWER'}">

                                    <div class="locked-answer">

                                        <div class="fw-semibold mb-2">
                                            Your Submitted Answer
                                        </div>

                                        <div style="white-space: pre-wrap; overflow-wrap: anywhere;">
                                            <c:out value="${response.answerText}" />
                                        </div>

                                    </div>

                                    <div class="alert alert-success mt-4">

                                        <h6 class="mb-2">
                                            <i class="bi bi-check-circle me-2"></i>
                                            Graded by Teacher
                                        </h6>

                                        Your answer has been reviewed.

                                    </div>

                                    <div class="border rounded p-3 mb-3">

                                        <div class="d-flex justify-content-between align-items-center">

                                            <strong>Your Marks</strong>

                                            <strong>
                                                <c:out value="${response.marks}" />
                                                /
                                                <c:out value="${question.points}" />
                                            </strong>

                                        </div>

                                    </div>

                                    <c:if test="${not empty response.feedback}">

                                        <div class="border rounded p-3">

                                            <h6 class="mb-2">
                                                <i class="bi bi-chat-left-text me-2"></i>
                                                Teacher Feedback
                                            </h6>

                                            <div style="white-space: pre-wrap;">
                                                <c:out value="${response.feedback}" />
                                            </div>

                                        </div>

                                    </c:if>

                                </c:if>

                            </c:when>

                            <%-- ANSWER FORM (NOT LOCKED) --%>
                            <c:otherwise>

                                <form action="${pageContext.request.contextPath}/question/student/response/submit"
                                      method="post">

                                    <input type="hidden"
                                           name="questionId"
                                           value="${question.questionId}">

                                    <%-- Multiple Choice --%>
                                    <c:choose>

                                        <c:when test="${question.questionType eq 'MULTIPLE_CHOICE'}">

                                            <div class="mb-3">

                                                <label class="form-label fw-semibold">
                                                    Select one answer
                                                </label>

                                                <c:forEach var="option" items="${optionList}">

                                                    <label class="option-item">

                                                        <input type="radio"
                                                               name="optionId"
                                                               value="${option.optionId}"
                                                               required
                                                               ${not empty response and response.optionId eq option.optionId ? 'checked' : ''}>

                                                        <span class="option-text">
                                                            <c:out value="${option.optionText}" />
                                                        </span>

                                                    </label>

                                                </c:forEach>

                                            </div>

                                        </c:when>

                                        <%-- Short Answer --%>
                                        <c:otherwise>

                                            <div class="mb-3">

                                                <label for="answerText"
                                                       class="form-label fw-semibold">

                                                    Write your answer

                                                </label>

                                                <textarea
                                                    class="form-control answer-textarea"
                                                    id="answerText"
                                                    name="answerText"
                                                    placeholder="Type your answer here..."
                                                    required><c:out value="${response.answerText}" /></textarea>

                                            </div>

                                        </c:otherwise>

                                    </c:choose>

                                    <hr>

                                    <div class="d-flex justify-content-end">

                                        <button type="submit" class="submit-btn">

                                            <i class="bi bi-send me-2"></i>

                                            <c:choose>

                                                <c:when test="${question.questionType eq 'SHORT_ANSWER'
                                                                and response.status eq 'SUBMITTED'}">

                                                    Update Answer

                                                </c:when>

                                                <c:otherwise>
                                                    Submit Answer
                                                </c:otherwise>

                                            </c:choose>

                                        </button>

                                    </div>

                                </form>

                            </c:otherwise>

                        </c:choose>

                    </div>

                </div>
            </div>

        </main>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
