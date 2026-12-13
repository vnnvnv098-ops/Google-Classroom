<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${assignment.title} - Assignment</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/public.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
        :root {
            --gc-blue: #1a73e8;
            --gc-blue-soft: #e8f0fe;
            --gc-green: #1e8e3e;
            --gc-green-soft: #e6f4ea;
            --gc-border: #dadce0;
            --gc-text: #202124;
            --gc-muted: #5f6368;
            --gc-hover: #f8f9fa;
        }

        .gc-detail-wrap {
            max-width: 1040px;
            margin: 0 auto;
        }

        .gc-subtabs {
            display: flex;
            align-items: center;
            gap: 24px;
            border-bottom: 1px solid var(--gc-border);
            margin-bottom: 24px;
            padding-left: 8px;
        }

        .gc-subtab-btn {
            position: relative;
            background: transparent;
            border: none;
            padding: 12px 4px;
            font-size: 0.9rem;
            font-weight: 500;
            color: var(--gc-muted);
            cursor: pointer;
            transition: color 0.15s ease;
        }

        .gc-subtab-btn:hover {
            color: var(--gc-text);
        }

        .gc-subtab-btn.active {
            color: var(--gc-blue);
        }

        .gc-subtab-btn.active::after {
            content: "";
            position: absolute;
            left: 0;
            right: 0;
            bottom: -1px;
            height: 3px;
            background: var(--gc-blue);
            border-radius: 3px 3px 0 0;
        }

        .gc-assignment-header {
            display: flex;
            align-items: flex-start;
            justify-content: space-between;
            gap: 16px;
        }

        .gc-assignment-icon {
            width: 44px;
            height: 44px;
            border-radius: 50%;
            background: var(--gc-green-soft);
            color: var(--gc-green);
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 21px;
            flex-shrink: 0;
        }

        .gc-assignment-title {
            font-size: 1.85rem;
            font-weight: 400;
            color: var(--gc-green);
            line-height: 1.25;
            overflow-wrap: anywhere;
            margin-bottom: 6px;
        }

        .gc-author-meta {
            font-size: 0.8rem;
            color: var(--gc-muted);
        }

        .gc-points-row {
            font-size: 0.85rem;
            font-weight: 500;
            color: var(--gc-text);
            padding-bottom: 14px;
            border-bottom: 1px solid var(--gc-border);
            margin-top: 12px;
        }

        .gc-instruction-text {
            font-size: 0.92rem;
            color: var(--gc-text);
            line-height: 1.65;
            white-space: pre-wrap;
            overflow-wrap: anywhere;
            margin-top: 18px;
        }

        .gc-attachment-card {
            display: inline-flex;
            align-items: center;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            background: #ffffff;
            text-decoration: none;
            color: var(--gc-text);
            overflow: hidden;
            max-width: 340px;
            transition: box-shadow 0.15s ease, background-color 0.15s ease;
        }

        .gc-attachment-card:hover {
            background: var(--gc-hover);
            box-shadow: 0 1px 4px rgba(60, 64, 67, 0.18);
        }

        .gc-attachment-preview {
            width: 76px;
            height: 68px;
            background: #f1f3f4;
            border-right: 1px solid var(--gc-border);
            display: flex;
            align-items: center;
            justify-content: center;
            flex-shrink: 0;
            color: var(--gc-muted);
            font-size: 24px;
        }

        .gc-attachment-body {
            padding: 10px 14px;
            min-width: 0;
        }

        .gc-attachment-name {
            font-size: 0.85rem;
            font-weight: 500;
            color: var(--gc-text);
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }

        .gc-attachment-type {
            font-size: 0.75rem;
            color: var(--gc-muted);
            margin-top: 2px;
        }

        .gc-comments-section {
            margin-top: 26px;
            padding-top: 18px;
            border-top: 1px solid var(--gc-border);
        }

        /* Google Classroom Student Work Layout */
        .gc-work-layout {
            display: grid;
            grid-template-columns: 280px 1fr;
            gap: 20px;
            align-items: start;
        }

        .gc-panel {
            background: #ffffff;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            overflow: hidden;
        }

        .gc-panel-header {
            padding: 14px 18px;
            border-bottom: 1px solid var(--gc-border);
            background: #ffffff;
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 8px;
        }

        .gc-student-row {
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 10px;
            padding: 12px 16px;
            border-bottom: 1px solid #f1f3f4;
            text-decoration: none;
            color: var(--gc-text);
            transition: background-color 0.15s ease;
        }

        .gc-student-row:last-child {
            border-bottom: none;
        }

        .gc-student-row:hover {
            background: var(--gc-hover);
        }

        .gc-student-row.active {
            background: var(--gc-blue-soft);
            color: var(--gc-blue);
            font-weight: 500;
        }

        .gc-avatar-sm {
            width: 32px;
            height: 32px;
            border-radius: 50%;
            background: var(--gc-blue);
            color: #ffffff;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            font-size: 0.85rem;
            font-weight: 600;
            flex-shrink: 0;
        }

        .gc-status-pill {
            font-size: 0.75rem;
            font-weight: 500;
            padding: 4px 10px;
            border-radius: 999px;
        }

        .gc-status-turned-in {
            background: var(--gc-green-soft);
            color: var(--gc-green);
        }

        .gc-status-returned {
            background: var(--gc-blue-soft);
            color: var(--gc-blue);
        }

        .gc-status-draft {
            background: #f1f3f4;
            color: var(--gc-muted);
        }

        .gc-submission-section {
            padding: 18px 20px;
            border-bottom: 1px solid #eceff1;
        }

        .gc-submission-section:last-child {
            border-bottom: none;
        }

        .gc-answer-box {
            background: #f8f9fa;
            border: 1px solid #e8eaed;
            border-radius: 8px;
            padding: 14px 16px;
            white-space: pre-wrap;
            overflow-wrap: anywhere;
            font-size: 0.92rem;
            line-height: 1.6;
        }

        .gc-work-attachment {
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 12px;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            padding: 10px 14px;
            margin-bottom: 8px;
            background: #ffffff;
        }

        .gc-work-attachment:last-child {
            margin-bottom: 0;
        }

        .gc-grade-input-group .form-control {
            max-width: 120px;
            font-weight: 600;
            color: var(--gc-text);
        }

        @media (max-width: 820px) {
            .gc-work-layout {
                grid-template-columns: 1fr;
            }
        }

        @media (max-width: 576px) {
            .gc-assignment-title {
                font-size: 1.4rem;
            }

            .gc-attachment-card {
                max-width: 100%;
                width: 100%;
            }
        }
    </style>
</head>
<body class="dashboard-body">

    <!-- Top Navigation -->
       <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />


    <!-- Dashboard Layout -->
    <div class="dashboard-layout">

        <!-- Sidebar -->
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <!-- Main Content -->
        <main class="dashboard-main">

            <!-- Classroom Header -->
            <jsp:include page="/WEB-INF/views/fragment/teacher-classroom-header.jsp">
                <jsp:param name="activeTab" value="classwork" />
            </jsp:include>

            <div class="container py-4">
                <div class="gc-detail-wrap">

                    <!-- Flash Messages -->
                    <c:if test="${not empty success}">
                        <div class="alert alert-success alert-dismissible fade show" role="alert">
                            <c:out value="${success}" />
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger alert-dismissible fade show" role="alert">
                            <c:out value="${error}" />
                            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                        </div>
                    </c:if>

                    <!-- Back to Classwork -->
                    <div class="mb-2">
                        <a href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/classwork"
                           class="btn btn-link text-decoration-none text-secondary px-0 small">
                            <i class="bi bi-arrow-left me-1"></i>
                            Back to Classwork
                        </a>
                    </div>

                    <!-- Google Classroom Style Sub-tabs: Instructions | Student work -->
                    <div class="gc-subtabs" role="tablist">
                        <button type="button"
                                class="gc-subtab-btn ${param.tab ne 'student-work' ? 'active' : ''}"
                                id="tab-instructions-btn"
                                data-bs-toggle="tab"
                                data-bs-target="#tab-instructions-pane"
                                role="tab"
                                aria-selected="${param.tab ne 'student-work'}">
                            Instructions
                        </button>
                        <button type="button"
                                class="gc-subtab-btn ${param.tab eq 'student-work' ? 'active' : ''}"
                                id="tab-student-work-btn"
                                data-bs-toggle="tab"
                                data-bs-target="#tab-student-work-pane"
                                role="tab"
                                aria-selected="${param.tab eq 'student-work'}">
                            Student work
                        </button>
                    </div>

                    <div class="tab-content">

                        <!-- Instructions Tab Pane -->
                        <div class="tab-pane fade ${param.tab ne 'student-work' ? 'show active' : ''}"
                             id="tab-instructions-pane"
                             role="tabpanel">

                            <div class="gc-assignment-header">
                                <div class="d-flex align-items-start gap-3 min-w-0">
                                    <div class="gc-assignment-icon">
                                        <i class="bi bi-journal-text"></i>
                                    </div>
                                    <div class="min-w-0">
                                        <h1 class="gc-assignment-title">
                                            <c:out value="${assignment.title}" />
                                        </h1>
                                        <div class="gc-author-meta">
                                            <c:out value="${classroom.name}" />
                                            <c:if test="${not empty assignment.dueDate}">
                                                • Due: <c:out value="${assignment.dueDate}" />
                                            </c:if>
                                            <c:if test="${not empty assignment.topicId}">
                                                • Topic assigned
                                            </c:if>
                                        </div>
                                    </div>
                                </div>

                                <a href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/classwork"
                                   class="btn btn-light btn-sm rounded-circle"
                                   title="Back to Classwork">
                                    <i class="bi bi-three-dots-vertical"></i>
                                </a>
                            </div>

                            <div class="gc-points-row">
                                <c:choose>
                                    <c:when test="${not empty assignment.points}">
                                        <c:out value="${assignment.points}" /> points
                                    </c:when>
                                    <c:otherwise>
                                        Ungraded
                                    </c:otherwise>
                                </c:choose>
                            </div>

                            <div class="gc-instruction-text">
                                <c:choose>
                                    <c:when test="${not empty assignment.instruction}">
                                        <c:out value="${assignment.instruction}" />
                                    </c:when>
                                    <c:otherwise>
                                        <span class="text-muted">No instructions provided.</span>
                                    </c:otherwise>
                                </c:choose>
                            </div>

                            <c:if test="${not empty attachments}">
                                <div class="mt-4 d-flex flex-wrap gap-3">
                                    <c:forEach var="attachment" items="${attachments}">
                                        <c:choose>
                                            <c:when test="${attachment.attachmentType eq 'LINK'}">
                                                <a href="${attachment.attachmentUrl}"
                                                   target="_blank"
                                                   rel="noopener noreferrer"
                                                   class="gc-attachment-card">
                                                    <div class="gc-attachment-preview text-success">
                                                        <i class="bi bi-link-45deg"></i>
                                                    </div>
                                                    <div class="gc-attachment-body">
                                                        <div class="gc-attachment-name">
                                                            <c:out value="${attachment.attachmentName}" />
                                                        </div>
                                                        <div class="gc-attachment-type">Link</div>
                                                    </div>
                                                </a>
                                            </c:when>
                                            <c:otherwise>
                                                <a href="${pageContext.request.contextPath}${attachment.attachmentUrl}"
                                                   target="_blank"
                                                   rel="noopener noreferrer"
                                                   class="gc-attachment-card">
                                                    <div class="gc-attachment-preview text-primary">
                                                        <i class="bi bi-file-earmark-text"></i>
                                                    </div>
                                                    <div class="gc-attachment-body">
                                                        <div class="gc-attachment-name">
                                                            <c:out value="${attachment.attachmentName}" />
                                                        </div>
                                                        <div class="gc-attachment-type">
                                                            <c:out value="${attachment.attachmentType}" />
                                                        </div>
                                                    </div>
                                                </a>
                                            </c:otherwise>
                                        </c:choose>
                                    </c:forEach>
                                </div>
                            </c:if>

                            <div class="gc-comments-section">
                                <div class="d-flex align-items-center gap-2 text-secondary small fw-medium">
                                    <i class="bi bi-people fs-6"></i>
                                    <span>Class comments</span>
                                </div>
                            </div>
                        </div>

                        <!-- Student Work Tab Pane (Google Classroom Style UI) -->
                        <div class="tab-pane fade ${param.tab eq 'student-work' ? 'show active' : ''}"
                             id="tab-student-work-pane"
                             role="tabpanel">

                            <div class="gc-work-layout">

                                <!-- Left Column: Students List / Selected Student -->
                                <div class="gc-panel">
                                    <div class="gc-panel-header">
                                        <span class="fw-semibold small text-dark">
                                            <i class="bi bi-people me-1 text-primary"></i>
                                            Students
                                        </span>
                                        <span class="badge bg-light text-dark border">
                                            <c:out value="${assignment.points}" /> pts
                                        </span>
                                    </div>

                                    <c:choose>
                                        <c:when test="${not empty submissions}">
                                            <c:forEach var="item" items="${submissions}">
                                                <a href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/assignment/${assignment.assignmentId}?tab=student-work&submissionId=${item.submissionId}"
                                                   class="gc-student-row ${not empty submissionObj and submissionObj.submissionId eq item.submissionId ? 'active' : ''}">
                                                    <div class="d-flex align-items-center gap-2 min-w-0">
                                                        <span class="gc-avatar-sm">
                                                            <c:out value="${item.userName.substring(0, 1)}" />
                                                        </span>
                                                        <span class="text-truncate small">
                                                            <c:out value="${item.userName}" />
                                                        </span>
                                                    </div>
                                                    <span class="small text-muted">
                                                        <c:choose>
                                                            <c:when test="${not empty item.marks}">
                                                                <c:out value="${item.marks}" />
                                                            </c:when>
                                                            <c:otherwise>
                                                                —
                                                            </c:otherwise>
                                                        </c:choose>
                                                    </span>
                                                </a>
                                            </c:forEach>
                                        </c:when>
                                        <c:when test="${not empty submissionObj}">
                                            <div class="gc-student-row active">
                                                <div class="d-flex align-items-center gap-2 min-w-0">
                                                    <span class="gc-avatar-sm">
                                                        <c:out value="${submissionObj.userName.substring(0, 1)}" />
                                                    </span>
                                                    <span class="text-truncate small">
                                                        <c:out value="${submissionObj.userName}" />
                                                    </span>
                                                </div>
                                                <span class="small">
                                                    <c:choose>
                                                        <c:when test="${not empty submissionObj.marks}">
                                                            <c:out value="${submissionObj.marks}" />
                                                        </c:when>
                                                        <c:otherwise>
                                                            —
                                                        </c:otherwise>
                                                    </c:choose>
                                                </span>
                                            </div>
                                        </c:when>
                                        <c:otherwise>
                                            <div class="p-4 text-center text-muted small">
                                                No student submissions yet.
                                            </div>
                                        </c:otherwise>
                                    </c:choose>
                                </div>

                                <!-- Right Column: Submission Detail & Grading Panel -->
                                <div class="gc-panel">
                                    <c:choose>
                                        <c:when test="${not empty submissionObj}">
                                            <!-- Student Header & Status -->
                                            <div class="gc-panel-header">
                                                <div class="d-flex align-items-center gap-3 min-w-0">
                                                    <span class="gc-avatar-sm" style="width: 38px; height: 38px; font-size: 1rem;">
                                                        <c:out value="${submissionObj.userName.substring(0, 1)}" />
                                                    </span>
                                                    <div class="min-w-0">
                                                        <div class="fw-semibold text-dark text-truncate">
                                                            <c:out value="${submissionObj.userName}" />
                                                        </div>
                                                        <div class="text-muted small">
                                                            Submitted: <c:out value="${submissionObj.submittedAt}" />
                                                        </div>
                                                    </div>
                                                </div>

                                                <div>
                                                    <c:choose>
                                                        <c:when test="${submissionObj.status == 'TURNED_IN'}">
                                                            <span class="gc-status-pill gc-status-turned-in">Turned in</span>
                                                        </c:when>
                                                        <c:when test="${submissionObj.status == 'RETURNED'}">
                                                            <span class="gc-status-pill gc-status-returned">Returned</span>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="gc-status-pill gc-status-draft">Draft</span>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </div>
                                            </div>

                                            <!-- Student Answer -->
                                            <div class="gc-submission-section">
                                                <h6 class="fw-semibold small text-muted text-uppercase mb-2">
                                                    Student's Answer
                                                </h6>
                                                <c:choose>
                                                    <c:when test="${not empty submissionObj.textResponse}">
                                                        <div class="gc-answer-box">
                                                            <c:out value="${submissionObj.textResponse}" />
                                                        </div>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <div class="text-muted small fst-italic">
                                                            No text response provided.
                                                        </div>
                                                    </c:otherwise>
                                                </c:choose>
                                            </div>

                                            <!-- Student Attachments -->
                                            <div class="gc-submission-section">
                                                <h6 class="fw-semibold small text-muted text-uppercase mb-2">
                                                    Attachments
                                                </h6>
                                                <c:choose>
                                                    <c:when test="${not empty submissionObj.attachments}">
                                                        <c:forEach var="attachment" items="${submissionObj.attachments}">
                                                            <div class="gc-work-attachment">
                                                                <div class="d-flex align-items-center gap-2 min-w-0">
                                                                    <i class="bi bi-file-earmark-check text-primary fs-5"></i>
                                                                    <span class="small fw-medium text-truncate">
                                                                        <c:out value="${attachment.fileName}" />
                                                                    </span>
                                                                </div>
                                                                <a href="${pageContext.request.contextPath}${attachment.filePath}"
                                                                   target="_blank"
                                                                   rel="noopener noreferrer"
                                                                   class="btn btn-sm btn-outline-primary rounded-pill px-3">
                                                                    Open
                                                                </a>
                                                            </div>
                                                        </c:forEach>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <div class="text-muted small fst-italic">
                                                            No attachments uploaded.
                                                        </div>
                                                    </c:otherwise>
                                                </c:choose>
                                            </div>

                                            <!-- Grading & Return Section -->
                                            <div class="gc-submission-section">
                                                <h6 class="fw-semibold small text-muted text-uppercase mb-3">
                                                    Grade & Private Feedback
                                                </h6>

                                                <c:choose>
                                                    <c:when test="${submissionObj.status == 'TURNED_IN' || submissionObj.status == 'RETURNED'}">
                                                        <form action="${pageContext.request.contextPath}/submission/teacher/return/${submissionObj.submissionId}"
                                                              method="post">
                                                            <input type="hidden"
                                                                   name="assignmentId"
                                                                   value="${submissionObj.assignmentId}">

                                                            <div class="mb-3">
                                                                <label class="form-label small fw-semibold text-dark">
                                                                    Grade
                                                                </label>
                                                                <div class="input-group gc-grade-input-group">
                                                                    <input type="number"
                                                                           name="marks"
                                                                           class="form-control"
                                                                           min="0"
                                                                           max="${submissionObj.assignmentPoints}"
                                                                           step="0.01"
                                                                           value="${submissionObj.marks}"
                                                                           required>
                                                                    <span class="input-group-text bg-light">
                                                                        / <c:out value="${submissionObj.assignmentPoints}" />
                                                                    </span>
                                                                </div>
                                                            </div>

                                                            <div class="mb-3">
                                                                <label class="form-label small fw-semibold text-dark">
                                                                    Private comments
                                                                </label>
                                                                <textarea name="privateFeedback"
                                                                          class="form-control"
                                                                          rows="4"
                                                                          placeholder="Add private comment for ${submissionObj.userName}..."><c:out value="${submissionObj.privateFeedback}" /></textarea>
                                                            </div>

                                                            
<div class="d-flex justify-content-end">
    <button type="submit" class="btn btn-primary rounded-pill px-4">

        <c:choose>
            <c:when test="${submissionObj.status == 'RETURNED'}">
                <i class="bi bi-pencil-square me-1"></i>
                Update Grade
            </c:when>

            <c:otherwise>
                <i class="bi bi-send me-1"></i>
                Return
            </c:otherwise>
        </c:choose>

    </button>
</div>

                                                        </form>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <div class="alert alert-light border text-muted small mb-0">
                                                            This submission has not been turned in yet. You can grade it after the student turns it in.
                                                        </div>
                                                    </c:otherwise>
                                                </c:choose>
                                            </div>
                                        </c:when>
                                        <c:otherwise>
                                            <div class="p-5 text-center text-muted">
                                                <i class="bi bi-inbox fs-2 text-primary d-block mb-2"></i>
                                                <div class="fw-medium text-dark mb-1">Select a student</div>
                                                <div class="small">Choose a student submission to view their work and add a grade.</div>
                                            </div>
                                        </c:otherwise>
                                    </c:choose>
                                </div>

                            </div>
                        </div>

                    </div>

                </div>
            </div>

        </main>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        document.addEventListener("DOMContentLoaded", function () {
            const tabButtons = document.querySelectorAll(".gc-subtab-btn");
            tabButtons.forEach(btn => {
                btn.addEventListener("shown.bs.tab", function () {
                    tabButtons.forEach(b => b.classList.remove("active"));
                    this.classList.add("active");
                });
            });
        });
    </script>
</body>
</html>