<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>${assignmentObj.title} | Assignment</title>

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
        --gc-blue-soft: #e8f0fe;
        --gc-border: #dadce0;
        --gc-text: #202124;
        --gc-muted: #5f6368;
    }

    .top-navbar {
        min-height: 64px;
        z-index: 1020;
    }

    .detail-layout {
        max-width: 1020px;
        margin: 0 auto;
    }

    .gc-card {
        background: #ffffff;
        border: 1px solid var(--gc-border);
        border-radius: 8px;
        margin-bottom: 20px;
    }

    .assignment-badge {
        width: 44px;
        height: 44px;
        border-radius: 50%;
        background: var(--gc-blue);
        color: #ffffff;
        display: inline-flex;
        align-items: center;
        justify-content: center;
        font-size: 20px;
        flex-shrink: 0;
    }

    .assignment-title {
        color: var(--gc-blue);
        font-weight: 500;
    }

    .attachment-item {
        border: 1px solid var(--gc-border);
        border-radius: 8px;
        padding: 12px 16px;
        margin-bottom: 10px;
        display: flex;
        align-items: center;
        justify-content: space-between;
        gap: 12px;
        background: #ffffff;
        transition: background-color 0.15s ease;
    }

    .attachment-item:hover {
        background-color: #f8f9fa;
    }

    .attachment-name {
        overflow-wrap: anywhere;
    }

    .your-work-box {
        background: #ffffff;
        border: 1px solid var(--gc-border);
        border-radius: 8px;
        padding: 20px;
    }
</style>
</head>

<body class="dashboard-body">

<!-- Navbar -->
<jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

<div class="dashboard-layout">

    <!-- Sidebar -->
    <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

    <main class="dashboard-main">

        <!-- Classroom Header -->
        <jsp:include page="/WEB-INF/views/fragment/student-classroom-header.jsp">
            <jsp:param name="activeTab" value="classwork" />
        </jsp:include>

        <div class="container py-4">
            <div class="detail-layout">

                <!-- Back Button -->
                <div class="mb-3">
                    <a href="${pageContext.request.contextPath}/classroom/${assignmentObj.classroomId}/classwork"
                        class="btn btn-outline-secondary btn-sm rounded-pill px-3">
                        <i class="bi bi-arrow-left me-1"></i>
                        Back to Classwork
                    </a>
                </div>

                <div class="row g-4 align-items-start">

                    <!-- Left Column: Assignment Details & Teacher Attachments -->
                    <div class="col-lg-8">

                        <!-- Assignment Information -->
                        <div class="gc-card p-4">
                            <div class="d-flex align-items-start gap-3 mb-3">
                                <div class="assignment-badge">
                                    <i class="bi bi-journal-text"></i>
                                </div>

                                <div class="flex-grow-1">
                                    <h3 class="assignment-title fs-4 mb-2">
                                        <c:out value="${assignmentObj.title}" />
                                    </h3>

                                    <div class="d-flex flex-wrap gap-3 text-muted small">
                                        <span>
                                            <i class="bi bi-star me-1"></i>
                                            <c:out value="${assignmentObj.points}" /> points
                                        </span>

                                        <span>
                                            <i class="bi bi-calendar-event me-1"></i>
                                            Due:
                                            <c:choose>
                                                <c:when test="${not empty assignmentObj.dueDate}">
                                                    <c:out value="${assignmentObj.dueDate}" />
                                                </c:when>
                                                <c:otherwise>
                                                    No due date
                                                </c:otherwise>
                                            </c:choose>
                                        </span>
                                    </div>
                                </div>
                            </div>

                            <hr class="my-3">

                            <h6 class="fw-semibold text-dark mb-2">Instructions</h6>

                            <c:choose>
                                <c:when test="${not empty assignmentObj.instruction}">
                                    <div class="text-break text-secondary" style="white-space: pre-line;">
                                        <c:out value="${assignmentObj.instruction}" />
                                    </div>
                                </c:when>

                                <c:otherwise>
                                    <p class="text-muted mb-0 small">
                                        No instructions provided.
                                    </p>
                                </c:otherwise>
                            </c:choose>
                        </div>

                        <!-- Teacher Attachments -->
                        <div class="gc-card p-4">
                            <h6 class="fw-semibold text-dark mb-3">
                                <i class="bi bi-paperclip me-1"></i>
                                Reference Materials & Attachments
                            </h6>

                            <c:choose>
                                <c:when test="${not empty attachmentList}">

                                    <c:forEach var="attachment" items="${attachmentList}">

                                        <div class="attachment-item">

                                            <div class="d-flex align-items-center gap-3 min-w-0">

                                                <c:choose>
                                                    <c:when test="${attachment.attachmentType eq 'FILE'}">
                                                        <i class="bi bi-file-earmark-text fs-4 text-primary flex-shrink-0"></i>
                                                    </c:when>

                                                    <c:otherwise>
                                                        <i class="bi bi-link-45deg fs-4 text-success flex-shrink-0"></i>
                                                    </c:otherwise>
                                                </c:choose>

                                                <div class="attachment-name min-w-0">
                                                    <div class="fw-medium text-dark small text-truncate">
                                                        <c:out value="${attachment.attachmentName}" />
                                                    </div>

                                                    <small class="text-muted">
                                                        <c:out value="${attachment.attachmentType}" />
                                                    </small>
                                                </div>
                                            </div>

                                            <c:choose>

                                                <c:when test="${attachment.attachmentType eq 'FILE'}">
                                                    <a href="${pageContext.request.contextPath}${attachment.attachmentUrl}"
                                                        target="_blank"
                                                        class="btn btn-outline-primary btn-sm flex-shrink-0">
                                                        <i class="bi bi-box-arrow-up-right me-1"></i>
                                                        View
                                                    </a>
                                                </c:when>

                                                <c:otherwise>
                                                    <a href="${attachment.attachmentUrl}"
                                                        target="_blank"
                                                        rel="noopener noreferrer"
                                                        class="btn btn-outline-success btn-sm flex-shrink-0">
                                                        <i class="bi bi-box-arrow-up-right me-1"></i>
                                                        Open
                                                    </a>
                                                </c:otherwise>

                                            </c:choose>

                                        </div>

                                    </c:forEach>

                                </c:when>

                                <c:otherwise>
                                    <p class="text-muted mb-0 small">
                                        No attachments provided by the teacher.
                                    </p>
                                </c:otherwise>
                            </c:choose>
                        </div>

                    </div>

                    <!-- Right Column: Google Classroom Style "Your work" Box -->
                    <div class="col-lg-4">
                        <div class="your-work-box shadow-sm">
                            <div class="d-flex justify-content-between align-items-center mb-2">
                                <h5 class="fw-normal text-dark mb-0">Your work</h5>
                                <span class="badge rounded-pill bg-light text-primary border">
                                    Assignment
                                </span>
                            </div>

                            <p class="text-muted small mb-3">
                                Open the submission workspace to write your response, attach files, and turn in your work.
                            </p>

                            <div class="d-grid">
                                <a href="${pageContext.request.contextPath}/submission/assignment/${assignmentObj.assignmentId}"
                                    class="btn btn-primary fw-medium">
                                    <i class="bi bi-upload me-1"></i>
                                    View Assignment
                                </a>
                            </div>
                        </div>
                    </div>

                </div>
            </div>
        </div>

    </main>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>