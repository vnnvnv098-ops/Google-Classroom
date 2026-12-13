<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title><c:out value="${assignmentObj.title}"/> - Submission</title>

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

    .submission-layout {
        max-width: 1040px;
        margin: 0 auto;
    }

    .gc-panel {
        background: #ffffff;
        border: 1px solid var(--gc-border);
        border-radius: 8px;
        padding: 22px;
        margin-bottom: 20px;
    }

    .status-pill {
        font-size: 0.78rem;
        font-weight: 500;
        padding: 5px 12px;
        border-radius: 999px;
    }

    .file-row {
        border: 1px solid var(--gc-border);
        border-radius: 8px;
        padding: 10px 14px;
        background: #ffffff;
        transition: background-color 0.15s ease;
    }

    .file-row:hover {
        background: #f8f9fa;
    }

    .feedback-box {
        background: #f8f9fa;
        border-left: 4px solid var(--gc-blue);
        border-radius: 6px;
        padding: 14px 16px;
    }
</style>
</head>

<body class="dashboard-body">

<!-- Top Navbar -->
<jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

<div class="dashboard-layout">

    <!-- Sidebar -->
    <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

    <main class="dashboard-main">

        <div class="container py-4">
            <div class="submission-layout">

                <!-- Back to Assignment Detail -->
                <div class="mb-3">
                    <a href="${pageContext.request.contextPath}/assignment/student/detail/${assignmentObj.assignmentId}"
                       class="btn btn-outline-secondary btn-sm rounded-pill px-3">
                        <i class="bi bi-arrow-left me-1"></i>
                        Back to Assignment
                    </a>
                </div>

                <!-- Flash Messages -->
                <c:if test="${not empty success}">
                    <div class="alert alert-success alert-dismissible fade show d-flex align-items-center gap-2" role="alert">
                        <i class="bi bi-check-circle-fill"></i>
                        <div><c:out value="${success}"/></div>
                        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                    </div>
                </c:if>

                <c:if test="${not empty error}">
                    <div class="alert alert-danger alert-dismissible fade show d-flex align-items-center gap-2" role="alert">
                        <i class="bi bi-exclamation-triangle-fill"></i>
                        <div><c:out value="${error}"/></div>
                        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                    </div>
                </c:if>

                <div class="row g-4 align-items-start">

                    <!-- Left Column: Assignment Summary & Draft Editor -->
                    <div class="col-lg-7">

                        <!-- Assignment Information -->
                        <div class="gc-panel">
                            <div class="d-flex align-items-start gap-3 mb-2">
                                <div class="rounded-circle d-flex align-items-center justify-content-center text-white flex-shrink-0"
                                     style="width: 40px; height: 40px; background: var(--gc-blue);">
                                    <i class="bi bi-journal-text"></i>
                                </div>

                                <div>
                                    <h4 class="fw-normal mb-1" style="color: var(--gc-blue);">
                                        <c:out value="${assignmentObj.title}"/>
                                    </h4>

                                    <div class="d-flex flex-wrap gap-3 text-muted small">
                                        <span>
                                            <i class="bi bi-star me-1"></i>
                                            <c:out value="${assignmentObj.points}"/> points
                                        </span>
                                        <span>
                                            <i class="bi bi-calendar-event me-1"></i>
                                            Due:
                                            <c:choose>
                                                <c:when test="${not empty assignmentObj.dueDate}">
                                                    <c:out value="${assignmentObj.dueDate}"/>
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

                            <div class="small fw-semibold text-dark mb-1">Instructions</div>
                            <p class="text-secondary small mb-0" style="white-space: pre-line;">
                                <c:out value="${assignmentObj.instruction}"/>
                            </p>
                        </div>

                        <!-- Save Draft Form: Text + Attachments -->
                        <c:if test="${submissionObj.status == 'DRAFT'}">
                            <div class="gc-panel">
                                <h6 class="fw-semibold text-dark mb-3">
                                    <i class="bi bi-pencil-square me-1 text-primary"></i>
                                    Work & Attachments
                                </h6>

                                <form action="${pageContext.request.contextPath}/submission/save-draft"
                                      method="post"
                                      enctype="multipart/form-data">

                                    <input type="hidden"
                                           name="assignmentId"
                                           value="${assignmentObj.assignmentId}">

                                    <div class="mb-3">
                                        <label class="form-label small fw-semibold text-dark">
                                            Your Answer
                                        </label>

                                        <textarea name="textResponse"
                                                  class="form-control"
                                                  rows="6"
                                                  placeholder="Write your answer here..."><c:out value="${submissionObj.textResponse}"/></textarea>
                                    </div>

                                    <div class="mb-3">
                                        <label class="form-label small fw-semibold text-dark">
                                            Add Attachments
                                        </label>

                                        <input type="file"
                                               name="files"
                                               class="form-control"
                                               multiple>

                                        <div class="form-text">
                                            Maximum 5MB per file and 10MB total.
                                        </div>
                                    </div>

                                    <button type="submit" class="btn btn-outline-primary">
                                        <i class="bi bi-save me-1"></i>
                                        Save Draft
                                    </button>

                                </form>
                            </div>
                        </c:if>

                    </div>

                    <!-- Right Column: Google Classroom "Your work" Action Card -->
                    <div class="col-lg-5">
                        <div class="gc-panel shadow-sm">

                            <div class="d-flex justify-content-between align-items-center mb-3">
                                <h5 class="fw-normal text-dark mb-0">Your work</h5>

                                <c:choose>
                                    <c:when test="${submissionObj.status == 'TURNED_IN'}">
                                        <span class="status-pill bg-success-subtle text-success border border-success-subtle">
                                            Turned in
                                        </span>
                                    </c:when>
                                    <c:when test="${submissionObj.status == 'RETURNED'}">
                                        <span class="status-pill bg-primary-subtle text-primary border border-primary-subtle">
                                            Graded / Returned
                                        </span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="status-pill bg-light text-secondary border">
                                            <c:out value="${submissionObj.status}"/>
                                        </span>
                                    </c:otherwise>
                                </c:choose>
                            </div>

                            <!-- Saved Text Response Preview when not editing draft or alongside files -->
                            <c:if test="${not empty submissionObj.textResponse and submissionObj.status != 'DRAFT'}">
                                <div class="mb-3">
                                    <div class="small fw-semibold text-muted mb-1">Submitted Answer</div>
                                    <div class="border rounded p-3 bg-light small text-break" style="white-space: pre-line;">
                                        <c:out value="${submissionObj.textResponse}"/>
                                    </div>
                                </div>
                            </c:if>

                            <!-- Existing Attachments -->
                            <div class="mb-3">
                                <div class="small fw-semibold text-dark mb-2">
                                    <i class="bi bi-paperclip me-1"></i>
                                    Attachments
                                </div>

                                <c:choose>
                                    <c:when test="${not empty submissionObj.attachments}">

                                        <c:forEach var="attachment" items="${submissionObj.attachments}">
                                            <div class="file-row d-flex justify-content-between align-items-center gap-2 mb-2">
                                                <div class="d-flex align-items-center gap-2 min-w-0">
                                                    <i class="bi bi-file-earmark-check text-primary fs-5 flex-shrink-0"></i>
                                                    <a href="${pageContext.request.contextPath}${attachment.filePath}"
                                                       target="_blank"
                                                       class="text-decoration-none fw-medium small text-truncate">
                                                        <c:out value="${attachment.fileName}"/>
                                                    </a>
                                                </div>

                                                <c:if test="${submissionObj.status == 'DRAFT'}">
                                                    <form action="${pageContext.request.contextPath}/submission/attachment/delete"
                                                          method="post"
                                                          class="flex-shrink-0">

                                                        <input type="hidden"
                                                               name="attachmentId"
                                                               value="${attachment.attachmentId}">

                                                        <input type="hidden"
                                                               name="assignmentId"
                                                               value="${assignmentObj.assignmentId}">

                                                        <button type="submit"
                                                                class="btn btn-sm btn-outline-danger py-0 px-2"
                                                                title="Delete attachment"
                                                                onclick="return confirm('Delete this attachment?')">
                                                            <i class="bi bi-trash"></i>
                                                        </button>

                                                    </form>
                                                </c:if>
                                            </div>
                                        </c:forEach>

                                    </c:when>

                                    <c:otherwise>
                                        <p class="text-muted small mb-0">
                                            No attachments uploaded yet.
                                        </p>
                                    </c:otherwise>
                                </c:choose>
                            </div>

                            <!-- Turn In -->
                            <c:if test="${submissionObj.status == 'DRAFT'}">
                                <hr class="my-3">

                                <form action="${pageContext.request.contextPath}/submission/turn-in/${submissionObj.submissionId}"
                                      method="post">

                                    <input type="hidden"
                                           name="assignmentId"
                                           value="${assignmentObj.assignmentId}">

                                    <div class="d-grid">
                                        <button type="submit"
                                                class="btn btn-primary fw-medium"
                                                onclick="return confirm('Are you sure you want to turn in this assignment?')">
                                            <i class="bi bi-check2-circle me-1"></i>
                                            Turn In
                                        </button>
                                    </div>

                                </form>
                            </c:if>

                            <!-- Unsubmit -->
                            <c:if test="${submissionObj.status == 'TURNED_IN'}">
                                <hr class="my-3">

                                <form action="${pageContext.request.contextPath}/submission/unsubmit/${submissionObj.submissionId}"
                                      method="post">

                                    <input type="hidden"
                                           name="assignmentId"
                                           value="${assignmentObj.assignmentId}">

                                    <div class="d-grid">
                                        <button type="submit"
                                                class="btn btn-outline-secondary fw-medium"
                                                onclick="return confirm('Are you sure you want to unsubmit this assignment?')">
                                            <i class="bi bi-arrow-counterclockwise me-1"></i>
                                            Unsubmit
                                        </button>
                                    </div>

                                </form>
                            </c:if>

                            <!-- Returned Feedback -->
                            <c:if test="${submissionObj.status == 'RETURNED'}">
                                <hr class="my-3">

                                <div class="feedback-box">
                                    <div class="d-flex justify-content-between align-items-center mb-2">
                                        <span class="small fw-semibold text-dark">Grade</span>
                                        <span class="fw-semibold text-primary">
                                            <c:out value="${submissionObj.marks}"/> / <c:out value="${assignmentObj.points}"/>
                                        </span>
                                    </div>

                                    <div class="small fw-semibold text-dark mb-1">Private Comments</div>
                                    <p class="small text-secondary mb-0" style="white-space: pre-line;">
                                        <c:out value="${submissionObj.privateFeedback}"/>
                                    </p>
                                </div>
                            </c:if>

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