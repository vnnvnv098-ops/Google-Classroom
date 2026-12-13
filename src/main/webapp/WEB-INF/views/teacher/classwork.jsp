<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>${classroom.name} - Classwork</title>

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
            --gc-hover: #f8f9fa;
        }

        .top-navbar {
            min-height: 64px;
            z-index: 1020;
        }

        .gc-classwork-wrap {
            max-width: 940px;
            margin: 0 auto;
        }

        .classwork-heading {
            color: var(--gc-blue);
            font-weight: 500;
            font-size: 1.5rem;
        }

        .btn-gc-create {
            background-color: var(--gc-blue);
            border-color: var(--gc-blue);
            border-radius: 999px;
            padding: 8px 18px;
            font-weight: 500;
            box-shadow: 0 1px 2px rgba(60, 64, 67, 0.25);
        }

        .btn-gc-create:hover,
        .btn-gc-create:focus {
            background-color: #1557b0;
            border-color: #1557b0;
        }

        .topic-section {
            margin-bottom: 28px;
        }

        .topic-header {
            padding: 12px 14px;
            display: flex;
            align-items: center;
            gap: 12px;
            border-bottom: 1px solid var(--gc-blue);
            border-radius: 8px 8px 0 0;
            transition: background-color 0.15s ease;
        }

        .topic-header:hover {
            background-color: var(--gc-hover);
        }

        .topic-icon {
            width: 36px;
            height: 36px;
            border-radius: 50%;
            background: var(--gc-blue-soft);
            color: var(--gc-blue);
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 18px;
            flex-shrink: 0;
        }

        .topic-name {
            flex: 1;
            font-size: 1.15rem;
            font-weight: 500;
            color: var(--gc-blue);
            overflow-wrap: anywhere;
        }

        .topic-menu-btn {
            border: none;
            background: transparent;
            color: var(--gc-muted);
            width: 36px;
            height: 36px;
            border-radius: 50%;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            transition: background-color 0.15s ease, color 0.15s ease;
        }

        .topic-menu-btn:hover {
            background: #e8eaed;
            color: var(--gc-text);
        }

        .assignment-list {
            padding-top: 10px;
        }

        .assignment-item {
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 14px;
            padding: 13px 18px;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            margin-bottom: 10px;
            background: #ffffff;
            transition: box-shadow 0.15s ease, background-color 0.15s ease;
        }

        .assignment-item:hover {
            background: #fcfdff;
            box-shadow: 0 1px 4px rgba(60, 64, 67, 0.16);
        }

        .assignment-info {
            display: flex;
            align-items: center;
            gap: 14px;
            min-width: 0;
            flex: 1;
        }

        .assignment-toggle-btn {
            border: none;
            background: transparent;
            padding: 0;
            text-align: left;
            cursor: pointer;
            color: inherit;
        }

        .assignment-toggle-btn:focus-visible {
            outline: 2px solid var(--gc-blue);
            outline-offset: 4px;
            border-radius: 5px;
        }

        .assignment-icon {
            width: 38px;
            height: 38px;
            border-radius: 50%;
            background: var(--gc-blue);
            color: #ffffff;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 17px;
            flex-shrink: 0;
        }

        .assignment-title {
            font-size: 0.95rem;
            font-weight: 500;
            color: var(--gc-text);
            overflow-wrap: anywhere;
            margin-bottom: 2px;
        }

        .assignment-details {
            font-size: 0.8rem;
            color: var(--gc-muted);
        }

        .assignment-overview {
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            background: #ffffff;
            padding: 22px;
            margin-top: -3px;
            margin-bottom: 14px;
        }

        .overview-heading {
            font-size: 1.05rem;
            font-weight: 600;
            color: var(--gc-text);
            margin-bottom: 16px;
        }

        .overview-info {
            display: flex;
            flex-wrap: wrap;
            gap: 12px 24px;
            margin-bottom: 18px;
            color: var(--gc-muted);
            font-size: 0.9rem;
        }

        .overview-info i {
            color: var(--gc-blue);
            margin-right: 5px;
        }

        .overview-attachments {
            border-top: 1px solid #e8eaed;
            border-bottom: 1px solid #e8eaed;
            padding: 16px 0;
            margin-bottom: 18px;
        }

        .overview-attachment-item {
            display: flex;
            align-items: center;
            gap: 10px;
            padding: 9px 12px;
            border: 1px solid var(--gc-border);
            border-radius: 7px;
            margin-top: 8px;
            color: var(--gc-text);
            text-decoration: none;
            font-size: 0.9rem;
            overflow-wrap: anywhere;
        }

        .overview-attachment-item:hover {
            background: var(--gc-hover);
            border-color: #b6c8e8;
        }

        .overview-attachment-item i {
            color: var(--gc-blue);
            font-size: 18px;
            flex-shrink: 0;
        }

        .overview-actions {
            display: flex;
            align-items: center;
            justify-content: space-between;
            width: 100%;
            gap: 10px;
            flex-wrap: wrap;
        }

        .overview-action-btn {
            border: 1px solid var(--gc-border);
            background: #ffffff;
            color: var(--gc-blue);
            border-radius: 7px;
            padding: 9px 16px;
            font-size: 0.9rem;
            font-weight: 500;
            display: inline-flex;
            align-items: center;
            gap: 8px;
        }

        .overview-action-btn:hover,
        .overview-action-btn[aria-expanded="true"] {
            background: var(--gc-blue-soft);
            border-color: #c2d7ff;
        }

        .assignment-subsection {
            border-top: 1px solid #e8eaed;
            margin-top: 18px;
            padding-top: 18px;
        }

        .assignment-subsection h6 {
            font-weight: 600;
            color: var(--gc-text);
            margin-bottom: 12px;
        }

        .instruction-content {
            color: var(--gc-text);
            font-size: 0.92rem;
            line-height: 1.7;
            white-space: pre-wrap;
            overflow-wrap: anywhere;
        }

        .review-placeholder {
            border: 1px dashed var(--gc-border);
            border-radius: 8px;
            background: #fafbfc;
            padding: 24px;
            text-align: center;
            color: var(--gc-muted);
        }

        .review-placeholder i {
            font-size: 28px;
            color: var(--gc-blue);
        }

        .no-topic-heading {
            font-size: 1.05rem;
            font-weight: 500;
            color: var(--gc-muted);
            margin: 24px 0 10px;
            padding-bottom: 8px;
            border-bottom: 1px solid var(--gc-border);
        }

        .empty-classwork {
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            background: #ffffff;
            padding: 56px 24px;
        }

        .empty-classwork i {
            font-size: 46px;
            color: var(--gc-blue);
        }

        .topic-arrow {
            color: var(--gc-muted);
            padding: 6px;
            border-radius: 50%;
            transition: transform 0.2s ease, background-color 0.15s ease;
        }

        .topic-arrow:hover {
            background: #e8eaed;
        }

        .topic-arrow[aria-expanded="false"] {
            transform: rotate(-90deg);
        }

        .modal-content {
            border: 1px solid var(--gc-border);
            border-radius: 10px;
        }

        .modal-header {
            border-bottom: 1px solid #e8eaed;
            padding: 16px 24px;
        }

        .modal-body {
            padding: 20px 24px;
        }

        .modal-footer {
            border-top: 1px solid #e8eaed;
            padding: 12px 24px;
        }

        .attachment-box {
            background: #f8f9fa;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            padding: 14px;
        }

        @media (max-width: 576px) {
            .assignment-overview {
                padding: 16px;
            }

            .overview-actions {
                flex-direction: column;
            }

            .overview-action-btn {
                justify-content: center;
                width: 100%;
            }
        }

        /* Edit Assignment Modal */
        #editAssignmentModal .modal-dialog {
            height: calc(100vh - 2rem);
            max-height: calc(100vh - 2rem);
        }

        #editAssignmentModal .modal-content {
            height: 100%;
            max-height: 100%;
            display: flex;
            flex-direction: column;
            overflow: hidden;
        }

        #editAssignmentModal form {
            display: flex;
            flex-direction: column;
            flex: 1 1 auto;
            min-height: 0;
            overflow: hidden;
        }

        #editAssignmentModal .modal-header {
            flex-shrink: 0;
        }

        #editAssignmentModal .modal-body {
            flex: 1 1 auto;
            min-height: 0;
            overflow-y: auto;
        }

        #editAssignmentModal .modal-footer {
            display: flex !important;
            flex-shrink: 0;
            justify-content: flex-end;
            gap: 8px;
            background: #fff;
            border-top: 1px solid #dee2e6;
        }

        /* Create Assignment Modal */
        #createAssignmentModal .modal-dialog {
            height: calc(100vh - 2rem);
            max-height: calc(100vh - 2rem);
        }

        #createAssignmentModal .modal-content {
            height: 100%;
            max-height: 100%;
            display: flex;
            flex-direction: column;
            overflow: hidden;
        }

        #createAssignmentModal form {
            display: flex;
            flex-direction: column;
            flex: 1 1 auto;
            min-height: 0;
            overflow: hidden;
        }

        #createAssignmentModal .modal-header {
            flex-shrink: 0;
        }

        #createAssignmentModal .modal-body {
            flex: 1 1 auto;
            min-height: 0;
            overflow-y: auto;
        }

        #createAssignmentModal .modal-footer {
            flex-shrink: 0;
            background: #fff;
        }

        /* Edit Material Modal */
        #editMaterialModal .modal-dialog {
            height: calc(100vh - 2rem);
            max-height: calc(100vh - 2rem);
        }

        #editMaterialModal .modal-content {
            height: 100%;
            max-height: 100%;
            display: flex;
            flex-direction: column;
            overflow: hidden;
        }

        #editMaterialModal form {
            display: flex;
            flex-direction: column;
            flex: 1 1 auto;
            min-height: 0;
            overflow: hidden;
        }

        #editMaterialModal .modal-header {
            flex-shrink: 0;
        }

        #editMaterialModal .modal-body {
            flex: 1 1 auto;
            min-height: 0;
            overflow-y: auto;
        }

        #editMaterialModal .modal-footer {
            display: flex !important;
            flex-shrink: 0;
            justify-content: flex-end;
            gap: 8px;
            background: #fff;
            border-top: 1px solid #dee2e6;
        }
        /* Dashboard Header */
.top-navbar {
    z-index: 1020 !important;
}

/* Modal should appear above Dashboard Header */
.modal {
    z-index: 2000 !important;
}

.modal-backdrop {
    z-index: 1990 !important;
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

            <!-- Classroom Header / Tabs -->
            <jsp:include page="/WEB-INF/views/fragment/teacher-classroom-header.jsp">
                <jsp:param name="activeTab" value="classwork" />
            </jsp:include>

            <div class="container py-4">
                <div class="gc-classwork-wrap">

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

                    <!-- Classwork Header & Create Dropdown -->
                    <div class="d-flex align-items-center justify-content-between mb-4 pb-2 border-bottom flex-wrap gap-3">

                        <div>
                            <h4 class="classwork-heading mb-1">
                                Classwork
                            </h4>
                            <p class="text-muted small mb-0">
                                Organize topics and create assignments for your students.
                            </p>
                        </div>

                        <!-- Create Dropdown -->
                        <div class="dropdown">

                            <button type="button"
                                    class="btn btn-primary btn-gc-create dropdown-toggle"
                                    data-bs-toggle="dropdown"
                                    aria-expanded="false">

                                <i class="bi bi-plus-lg me-1"></i>
                                Create
                            </button>

                            <ul class="dropdown-menu dropdown-menu-end shadow-sm">

                                <li>
                                    <button type="button"
                                            class="dropdown-item py-2"
                                            data-bs-toggle="modal"
                                            data-bs-target="#createTopicModal">

                                        <i class="bi bi-folder-plus me-2 text-primary"></i>
                                        Topic
                                    </button>
                                </li>

                                <li>
                                    <button type="button"
                                            class="dropdown-item py-2"
                                            data-bs-toggle="modal"
                                            data-bs-target="#createAssignmentModal">

                                        <i class="bi bi-file-earmark-text me-2 text-primary"></i>
                                        Assignment
                                    </button>
                                </li>

                                <li><hr class="dropdown-divider"></li>

                             <li>
    <a class="dropdown-item py-2"
       href="${pageContext.request.contextPath}/quiz/create/${classroom.classroomId}">

        <i class="bi bi-ui-checks me-2"></i>
        Quiz
    </a>
</li>
                                <li>
    <button type="button"
            class="dropdown-item py-2"
            data-bs-toggle="modal"
            data-bs-target="#createQuestionModal">

        <i class="bi bi-question-circle me-2 text-primary"></i>
        Question
    </button>
</li>

                                <li>
                                    <a class="dropdown-item py-2"
                                       href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/material/create">

                                        <i class="bi bi-file-earmark me-2"></i>
                                        Material
                                    </a>
                                </li>

                            </ul>
                        </div>
                    </div>

                    <!-- Empty State -->
<c:if test="${empty topics
              and empty assignments
              and empty materials
              and empty quizList}">                        <div class="empty-classwork text-center">
                            <i class="bi bi-journal-plus"></i>
                            <h5 class="mt-3 text-dark fw-normal">This is where you'll assign work</h5>
                            <p class="text-muted small mb-0">
                                Create a topic or assignment to get started.
                            </p>
                        </div>
                    </c:if>

                    <!-- Topics -->
                    <c:forEach var="topic" items="${topics}">

                        <div class="topic-section">

                            <div class="topic-header">

                                <div class="topic-icon"
                                     data-bs-toggle="collapse"
                                     data-bs-target="#teacher-topic-${topic.topicId}"
                                     aria-expanded="true"
                                     style="cursor: pointer;">

                                    <i class="bi bi-folder2"></i>
                                </div>

                                <div class="topic-name"
                                     data-bs-toggle="collapse"
                                     data-bs-target="#teacher-topic-${topic.topicId}"
                                     aria-expanded="true"
                                     style="cursor: pointer;">

                                    <c:out value="${topic.topicName}" />
                                </div>

                                <i class="bi bi-chevron-down topic-arrow"
                                   data-bs-toggle="collapse"
                                   data-bs-target="#teacher-topic-${topic.topicId}"
                                   aria-expanded="true"
                                   style="cursor: pointer;">
                                </i>

                                <!-- Topic Menu -->
                                <div class="dropdown">

                                    <button type="button"
                                            class="topic-menu-btn"
                                            data-bs-toggle="dropdown"
                                            aria-expanded="false">

                                        <i class="bi bi-three-dots-vertical"></i>
                                    </button>

                                    <ul class="dropdown-menu dropdown-menu-end shadow-sm">

                                        <li>
                                            <button type="button"
                                                    class="dropdown-item edit-topic-btn"
                                                    data-topic-id="${topic.topicId}"
                                                    data-topic-name="<c:out value='${topic.topicName}'/>">

                                                <i class="bi bi-pencil me-2"></i>
                                                Edit
                                            </button>
                                        </li>

                                        <li>
                                            <button type="button"
                                                    class="dropdown-item text-danger delete-topic-btn"
                                                    data-topic-id="${topic.topicId}">

                                                <i class="bi bi-trash me-2"></i>
                                                Delete
                                            </button>
                                        </li>

                                    </ul>
                                </div>
                            </div>

                            <!-- Topic Content -->
                            <div class="collapse show"
                                 id="teacher-topic-${topic.topicId}">

                                <div class="assignment-list">

                                    <!-- Assignments under this Topic -->
                                    <c:forEach var="assignment" items="${assignments}">

                                        <c:if test="${assignment.topicId eq topic.topicId}">

                                            <!-- Assignment Row -->
                                            <div class="assignment-item">

                                                <button type="button"
                                                        class="assignment-info assignment-toggle-btn"
                                                        data-bs-toggle="collapse"
                                                        data-bs-target="#assignment-overview-${assignment.assignmentId}"
                                                        aria-expanded="false"
                                                        aria-controls="assignment-overview-${assignment.assignmentId}">

                                                    <div class="assignment-icon">
                                                        <i class="bi bi-journal-text"></i>
                                                    </div>

                                                    <div class="min-w-0">

                                                        <div class="assignment-title">
                                                            <c:out value="${assignment.title}" />
                                                        </div>

                                                        <div class="assignment-details">

                                                            <c:if test="${not empty assignment.points}">
                                                                <span>
                                                                    <i class="bi bi-star me-1"></i>${assignment.points} points
                                                                </span>
                                                            </c:if>

                                                            <c:if test="${not empty assignment.dueDateDisplay}">
    <span class="mx-2 text-muted">•</span>
    <span>
        <i class="bi bi-calendar3 me-1"></i>
        Due: <c:out value="${assignment.dueDateDisplay}" />
    </span>
</c:if>
                                                        </div>
                                                    </div>
                                                    
                                                </button>

                                                <!-- Assignment Menu -->
                                                <div class="dropdown">

                                                    <button type="button"
                                                            class="topic-menu-btn"
                                                            data-bs-toggle="dropdown"
                                                            aria-expanded="false">

                                                        <i class="bi bi-three-dots-vertical"></i>
                                                    </button>

                                                    <ul class="dropdown-menu dropdown-menu-end shadow-sm">

                                                        <li>
                                                            <button type="button"
                                                                    class="dropdown-item edit-assignment-btn"
                                                                    data-assignment-id="${assignment.assignmentId}"
                                                                    data-title="<c:out value='${assignment.title}'/>"
                                                                    data-instruction="<c:out value='${assignment.instruction}'/>"
                                                                    data-points="${assignment.points}"
                                                                    data-due-date="${assignment.dueDate}"
                                                                    data-topic-id="${assignment.topicId}">

                                                                <i class="bi bi-pencil me-2"></i>
                                                                Edit
                                                            </button>
                                                        </li>

                                                        <li>
                                                            <button type="button"
                                                                    class="dropdown-item text-danger delete-assignment-btn"
                                                                    data-assignment-id="${assignment.assignmentId}">

                                                                <i class="bi bi-trash me-2"></i>
                                                                Delete
                                                            </button>
                                                        </li>

                                                    </ul>
                                                </div>
                                            </div>

                                            <!-- Assignment Overview -->
                                            <div class="collapse"
                                                 id="assignment-overview-${assignment.assignmentId}">

                                                <div class="assignment-overview">

                                                    <h6 class="overview-heading">
                                                        <i class="bi bi-file-earmark-text me-2 text-primary"></i>
                                                        Assignment Overview
                                                    </h6>

                                                    <h5 class="mb-3">
                                                        <c:out value="${assignment.title}" />
                                                    </h5>

                                                    <div class="overview-info">

                                                        <c:if test="${not empty assignment.points}">
                                                            <span>
                                                                <i class="bi bi-star"></i>
                                                                <strong>${assignment.points}</strong> points
                                                            </span>
                                                        </c:if>

                                                        <c:if test="${not empty assignment.dueDateDisplay}">
    <span>
        <i class="bi bi-calendar3"></i>
        Due: <c:out value="${assignment.dueDateDisplay}" />
    </span>
</c:if>

                                                    </div>

                                                    <!-- Assignment Attachments -->
                                                    <div class="overview-attachments">

                                                        <div class="fw-semibold small mb-2">
                                                            <i class="bi bi-paperclip me-1"></i>
                                                            Teacher Attachments
                                                        </div>

                                                        <c:choose>

                                                            <c:when test="${not empty assignmentAttachmentMap[assignment.assignmentId]}">

                                                                <c:forEach var="attachment"
                                                                           items="${assignmentAttachmentMap[assignment.assignmentId]}">

                                                                    <c:choose>
                                                                        <c:when test="${attachment.attachmentType eq 'FILE'}">
                                                                            <c:url var="attachmentHref"
                                                                                   value="${attachment.attachmentUrl}" />
                                                                        </c:when>
                                                                        <c:otherwise>
                                                                            <c:set var="attachmentHref"
                                                                                   value="${attachment.attachmentUrl}" />
                                                                        </c:otherwise>
                                                                    </c:choose>

                                                                    <a class="overview-attachment-item"
                                                                       href="${attachmentHref}"
                                                                       target="_blank"
                                                                       rel="noopener noreferrer">

                                                                        <c:choose>
                                                                            <c:when test="${attachment.attachmentType eq 'YOUTUBE'}">
                                                                                <i class="bi bi-youtube text-danger"></i>
                                                                            </c:when>
                                                                            <c:when test="${attachment.attachmentType eq 'LINK'}">
                                                                                <i class="bi bi-link-45deg"></i>
                                                                            </c:when>
                                                                            <c:otherwise>
                                                                                <i class="bi bi-file-earmark"></i>
                                                                            </c:otherwise>
                                                                        </c:choose>

                                                                        <span>
                                                                            <c:out value="${attachment.attachmentName}" />
                                                                        </span>

                                                                        <i class="bi bi-box-arrow-up-right ms-auto"></i>
                                                                    </a>

                                                                </c:forEach>

                                                            </c:when>

                                                            <c:otherwise>
                                                                <p class="text-muted small mb-0">
                                                                    No attachments added.
                                                                </p>
                                                            </c:otherwise>

                                                        </c:choose>
                                                    </div>

                                                    <!-- View Instruction / Review Work -->
                                                    <div class="overview-actions">

                                                        <a href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/assignment/${assignment.assignmentId}"
                                                           class="overview-action-btn text-decoration-none">

                                                            <i class="bi bi-book"></i>
                                                            View Instruction
                                                        </a>

                                                        <a href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/assignment/${assignment.assignmentId}?tab=student-work"
                                                           class="overview-action-btn text-decoration-none">

                                                            <i class="bi bi-people"></i>
                                                            Review Work
                                                        </a>

                                                    </div>

                                                </div>
                                            </div>

                                        </c:if>

                                    </c:forEach>

                                    <!-- Materials under this Topic -->
                                    <c:forEach var="material" items="${materials}">

                                        <c:if test="${material.topicId eq topic.topicId}">

                                            <!-- Material Row -->
                                            <div class="assignment-item">

                                                <button type="button"
                                                        class="assignment-info assignment-toggle-btn"
                                                        data-bs-toggle="collapse"
                                                        data-bs-target="#material-overview-${material.materialId}"
                                                        aria-expanded="false"
                                                        aria-controls="material-overview-${material.materialId}">

                                                    <div class="assignment-icon">
                                                        <i class="bi bi-file-earmark"></i>
                                                    </div>

                                                    <div class="min-w-0">

                                                        <div class="assignment-title">
                                                            <c:out value="${material.title}" />
                                                        </div>

                                                        <div class="assignment-details">
                                                            <i class="bi bi-folder2 me-1"></i>
                                                            Material
                                                        </div>

                                                    </div>
                                                </button>

                                                <!-- Material Menu -->
                                                <div class="dropdown">

                                                    <button type="button"
                                                            class="topic-menu-btn"
                                                            data-bs-toggle="dropdown"
                                                            aria-expanded="false">

                                                        <i class="bi bi-three-dots-vertical"></i>
                                                    </button>

                                                    <ul class="dropdown-menu dropdown-menu-end shadow-sm">

                                                        <li>
                                                            <button type="button"
                                                                    class="dropdown-item edit-material-btn"
                                                                    data-material-id="${material.materialId}"
                                                                    data-title="<c:out value='${material.title}'/>"
                                                                    data-description="<c:out value='${material.description}'/>"
                                                                    data-topic-id="${material.topicId}">

                                                                <i class="bi bi-pencil me-2"></i>
                                                                Edit
                                                            </button>
                                                        </li>

                                                        <li>
                                                            <button type="button"
                                                                    class="dropdown-item text-danger delete-material-btn"
                                                                    data-material-id="${material.materialId}">

                                                                <i class="bi bi-trash me-2"></i>
                                                                Delete
                                                            </button>
                                                        </li>

                                                    </ul>
                                                </div>
                                            </div>

                                            <!-- Material Overview -->
                                            <div class="collapse"
                                                 id="material-overview-${material.materialId}">

                                                <div class="assignment-overview">

                                                    <h5 class="mb-3">
                                                        <c:out value="${material.title}" />
                                                    </h5>

                                                    <c:if test="${not empty material.description}">
                                                        <div class="instruction-content mb-3">
                                                            <c:out value="${material.description}" />
                                                        </div>
                                                    </c:if>

                                                    <!-- Material Attachments -->
                                                    <div class="overview-attachments">

                                                        <div class="fw-semibold small mb-2">
                                                            <i class="bi bi-paperclip me-1"></i>
                                                            Attachments
                                                        </div>

                                                        <c:choose>

                                                            <c:when test="${not empty material.attachments}">

                                                                <c:forEach var="attachment"
                                                                           items="${material.attachments}">

                                                                    <c:choose>
                                                                        <c:when test="${attachment.attachmentType eq 'FILE'}">
                                                                            <c:url var="materialAttachmentHref"
                                                                                   value="${attachment.attachmentUrl}" />
                                                                        </c:when>
                                                                        <c:otherwise>
                                                                            <c:set var="materialAttachmentHref"
                                                                                   value="${attachment.attachmentUrl}" />
                                                                        </c:otherwise>
                                                                    </c:choose>

                                                                    <a class="overview-attachment-item"
                                                                       href="${materialAttachmentHref}"
                                                                       target="_blank"
                                                                       rel="noopener noreferrer">

                                                                        <c:choose>
                                                                            <c:when test="${attachment.attachmentType eq 'YOUTUBE'}">
                                                                                <i class="bi bi-youtube text-danger"></i>
                                                                            </c:when>
                                                                            <c:when test="${attachment.attachmentType eq 'LINK'}">
                                                                                <i class="bi bi-link-45deg"></i>
                                                                            </c:when>
                                                                            <c:otherwise>
                                                                                <i class="bi bi-file-earmark"></i>
                                                                            </c:otherwise>
                                                                        </c:choose>

                                                                        <span>
                                                                            <c:out value="${attachment.attachmentName}" />
                                                                        </span>

                                                                        <i class="bi bi-box-arrow-up-right ms-auto"></i>
                                                                    </a>

                                                                </c:forEach>

                                                            </c:when>

                                                            <c:otherwise>
                                                                <p class="text-muted small mb-0">
                                                                    No attachments added.
                                                                </p>
                                                            </c:otherwise>

                                                        </c:choose>
                                                    </div>

                                                </div>
                                            </div>

                                        </c:if>

                                    </c:forEach>
                                    
                                    
<!-- Questions under this Topic -->
<c:forEach var="question" items="${questionList}">

    <c:if test="${question.topicId eq topic.topicId}">

        <div class="assignment-item">

            <div class="assignment-info">

                <div class="assignment-icon">
                    <i class="bi bi-question-circle"></i>
                </div>

                <div class="min-w-0">

                    <div class="assignment-title">
                        <c:out value="${question.title}" />
                    </div>

                    <div class="assignment-details">
                        ${question.questionType}

                        <span class="mx-2">•</span>

                        ${question.points} points

                        <c:if test="${not empty question.dueDateDisplay}">
    <span class="mx-2">•</span>
    Due: <c:out value="${question.dueDateDisplay}" />
</c:if>
                    </div>

                </div>
                

            </div>

            <!-- Question Menu -->
            <div class="dropdown">

                <button type="button"
                        class="topic-menu-btn"
                        data-bs-toggle="dropdown">
                    <i class="bi bi-three-dots-vertical"></i>
                </button>

                <ul class="dropdown-menu dropdown-menu-end shadow-sm">

                    <li>
                        <button type="button"
                                class="dropdown-item edit-question-btn"
                                data-question-id="${question.questionId}"
                                data-title="<c:out value='${question.title}'/>"
                                data-instructions="<c:out value='${question.instructions}'/>"
                                data-type="${question.questionType}"
                                data-points="${question.points}"
                                data-visibility="${question.visibility}"
                                data-due-date="${question.dueDate}"
                                data-topic-id="${question.topicId}">

                            <i class="bi bi-pencil me-2"></i>
                            Edit
                        </button>
                    </li>

                    <li>
                        <button type="button"
                                class="dropdown-item text-danger delete-question-btn"
                                data-question-id="${question.questionId}">

                            <i class="bi bi-trash me-2"></i>
                            Delete
                        </button>
                    </li>

                </ul>

            </div>

        </div>

    </c:if>

</c:forEach>
                                    

                                </div>
                            </div>
                        </div>

                    </c:forEach>
                    
                    <!-- Questions -->


                    <!-- Check No Topic Items -->
                    <c:set var="hasNoTopic" value="false" />

                    <c:forEach var="assignment" items="${assignments}">
                        <c:if test="${empty assignment.topicId}">
                            <c:set var="hasNoTopic" value="true" />
                        </c:if>
                    </c:forEach>

                    <c:forEach var="material" items="${materials}">
                        <c:if test="${empty material.topicId}">
                            <c:set var="hasNoTopic" value="true" />
                        </c:if>
                    </c:forEach>
                    
                    
                    <%-- Quiz Section --%>

<%-- Quiz Section --%>
<c:if test="${not empty quizList}">
    <div class="mt-4 mb-4">
        <h5 class="fw-semibold mb-3">
            <i class="bi bi-ui-checks me-2"></i>
            Quizzes
        </h5>

        <c:forEach var="quiz" items="${quizList}">
           <a href="${pageContext.request.contextPath}/quiz/detail/${quiz.quizId}"
   class="text-decoration-none text-dark">

                <div class="assignment-item d-flex align-items-center
                            justify-content-between p-3 mb-2">

                    <div class="d-flex align-items-center">
                        <div class="assignment-icon me-3">
                            <i class="bi bi-ui-checks"></i>
                        </div>

                        <div>
                            <div class="fw-semibold">
                                <c:out value="${quiz.title}" />
                            </div>

                            <small class="text-muted">
                                ${quiz.totalPoints} points

                                <c:if test="${not empty quiz.timeLimitMinutes}">
                                    &nbsp;·&nbsp;
                                    ${quiz.timeLimitMinutes} minutes
                                </c:if>
                            </small>

                            <c:if test="${not empty quiz.dueDateDisplay}">
                                <div class="small text-muted">
                                    Due: ${quiz.dueDateDisplay}
                                </div>
                            </c:if>
                        </div>
                    </div>

                    <i class="bi bi-chevron-right text-muted"></i>
                </div>
            </a>
        </c:forEach>
    </div>
</c:if>


                    <!-- No Topic Section -->
                    <c:if test="${hasNoTopic}">

                        <div class="topic-section">

                            <!-- No Topic Header -->
                            <div class="topic-header"
                                 data-bs-toggle="collapse"
                                 data-bs-target="#teacher-topic-no-topic"
                                 aria-expanded="true"
                                 style="cursor: pointer;">

                                <div class="topic-icon">
                                    <i class="bi bi-folder2-open"></i>
                                </div>

                                <div class="topic-name">
                                    No topic
                                </div>

                                <i class="bi bi-chevron-down topic-arrow"></i>

                            </div>

                            <!-- No Topic Content -->
                            <div class="collapse show"
                                 id="teacher-topic-no-topic">

                                <div class="assignment-list">

                                    <!-- Assignments without Topic -->
                                    <c:forEach var="assignment" items="${assignments}">

                                        <c:if test="${empty assignment.topicId}">

                                            <!-- Assignment Row -->
                                            <div class="assignment-item">

                                                <button type="button"
                                                        class="assignment-info assignment-toggle-btn"
                                                        data-bs-toggle="collapse"
                                                        data-bs-target="#assignment-overview-${assignment.assignmentId}"
                                                        aria-expanded="false"
                                                        aria-controls="assignment-overview-${assignment.assignmentId}">

                                                    <div class="assignment-icon">
                                                        <i class="bi bi-journal-text"></i>
                                                    </div>

                                                    <div class="min-w-0">

                                                        <div class="assignment-title">
                                                            <c:out value="${assignment.title}" />
                                                        </div>

                                                        <div class="assignment-details">

                                                            <c:if test="${not empty assignment.points}">
                                                                <span>
                                                                    <i class="bi bi-star me-1"></i>${assignment.points} points
                                                                </span>
                                                            </c:if>

                                                            <c:if test="${not empty assignment.dueDateDisplay}">
    <span class="mx-2 text-muted">•</span>
    <span>
        <i class="bi bi-calendar3 me-1"></i>
        Due: <c:out value="${assignment.dueDateDisplay}" />
    </span>
</c:if>

                                                        </div>
                                                    </div>
                                                </button>

                                                <!-- Assignment Menu -->
                                                <div class="dropdown">

                                                    <button type="button"
                                                            class="topic-menu-btn"
                                                            data-bs-toggle="dropdown"
                                                            aria-expanded="false">

                                                        <i class="bi bi-three-dots-vertical"></i>
                                                    </button>

                                                    <ul class="dropdown-menu dropdown-menu-end shadow-sm">

                                                        <li>
                                                            <button type="button"
                                                                    class="dropdown-item edit-assignment-btn"
                                                                    data-assignment-id="${assignment.assignmentId}"
                                                                    data-title="<c:out value='${assignment.title}'/>"
                                                                    data-instruction="<c:out value='${assignment.instruction}'/>"
                                                                    data-points="${assignment.points}"
                                                                    data-due-date="${assignment.dueDate}"
                                                                    data-topic-id="">

                                                                <i class="bi bi-pencil me-2"></i>
                                                                Edit
                                                            </button>
                                                        </li>

                                                        <li>
                                                            <button type="button"
                                                                    class="dropdown-item text-danger delete-assignment-btn"
                                                                    data-assignment-id="${assignment.assignmentId}">

                                                                <i class="bi bi-trash me-2"></i>
                                                                Delete
                                                            </button>
                                                        </li>

                                                    </ul>
                                                </div>
                                            </div>

                                            <!-- Assignment Overview -->
                                            <div class="collapse"
                                                 id="assignment-overview-${assignment.assignmentId}">

                                                <div class="assignment-overview">

                                                    <h6 class="overview-heading">
                                                        <i class="bi bi-file-earmark-text me-2 text-primary"></i>
                                                        Assignment Overview
                                                    </h6>

                                                    <h5 class="mb-3">
                                                        <c:out value="${assignment.title}" />
                                                    </h5>

                                                    <div class="overview-info">

                                                        <c:if test="${not empty assignment.points}">
                                                            <span>
                                                                <i class="bi bi-star"></i>
                                                                <strong>${assignment.points}</strong> points
                                                            </span>
                                                        </c:if>

                                                        <c:if test="${not empty assignment.dueDateDisplay}">
    <span>
        <i class="bi bi-calendar3"></i>
        Due: <c:out value="${assignment.dueDateDisplay}" />
    </span>
</c:if>

                                                    </div>

                                                    <!-- Assignment Attachments -->
                                                    <div class="overview-attachments">

                                                        <div class="fw-semibold small mb-2">
                                                            <i class="bi bi-paperclip me-1"></i>
                                                            Teacher Attachments
                                                        </div>

                                                        <c:choose>

                                                            <c:when test="${not empty assignmentAttachmentMap[assignment.assignmentId]}">

                                                                <c:forEach var="attachment"
                                                                           items="${assignmentAttachmentMap[assignment.assignmentId]}">

                                                                    <c:choose>
                                                                        <c:when test="${attachment.attachmentType eq 'FILE'}">
                                                                            <c:url var="attachmentHref"
                                                                                   value="${attachment.attachmentUrl}" />
                                                                        </c:when>
                                                                        <c:otherwise>
                                                                            <c:set var="attachmentHref"
                                                                                   value="${attachment.attachmentUrl}" />
                                                                        </c:otherwise>
                                                                    </c:choose>

                                                                    <a class="overview-attachment-item"
                                                                       href="${attachmentHref}"
                                                                       target="_blank"
                                                                       rel="noopener noreferrer">

                                                                        <c:choose>
                                                                            <c:when test="${attachment.attachmentType eq 'YOUTUBE'}">
                                                                                <i class="bi bi-youtube text-danger"></i>
                                                                            </c:when>
                                                                            <c:when test="${attachment.attachmentType eq 'LINK'}">
                                                                                <i class="bi bi-link-45deg"></i>
                                                                            </c:when>
                                                                            <c:otherwise>
                                                                                <i class="bi bi-file-earmark"></i>
                                                                            </c:otherwise>
                                                                        </c:choose>

                                                                        <span>
                                                                            <c:out value="${attachment.attachmentName}" />
                                                                        </span>

                                                                        <i class="bi bi-box-arrow-up-right ms-auto"></i>
                                                                    </a>

                                                                </c:forEach>

                                                            </c:when>

                                                            <c:otherwise>
                                                                <p class="text-muted small mb-0">
                                                                    No attachments added.
                                                                </p>
                                                            </c:otherwise>

                                                        </c:choose>
                                                    </div>

                                                    
<!-- View Instruction / Review Work -->
<div class="overview-actions">

    <a href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/assignment/${assignment.assignmentId}"
       class="overview-action-btn text-decoration-none">

        <i class="bi bi-book"></i>
        View Instruction
    </a>

    <a href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/assignment/${assignment.assignmentId}?tab=student-work"
       class="overview-action-btn text-decoration-none">

        <i class="bi bi-people"></i>
        Review Work
    </a>

</div>


                                                    <!-- Teacher Instruction -->
                                                    <div class="collapse"
                                                         id="assignment-instruction-${assignment.assignmentId}">

                                                        <div class="assignment-subsection">

                                                            <h6>
                                                                <i class="bi bi-book me-2 text-primary"></i>
                                                                Teacher Instruction
                                                            </h6>

                                                            <div class="instruction-content">

                                                                <c:choose>
                                                                    <c:when test="${not empty assignment.instruction}">
                                                                        <c:out value="${assignment.instruction}" />
                                                                    </c:when>

                                                                    <c:otherwise>
                                                                        <span class="text-muted">
                                                                            No instruction provided.
                                                                        </span>
                                                                    </c:otherwise>
                                                                </c:choose>

                                                            </div>
                                                        </div>
                                                    </div>

                                                    <!-- Student Submissions -->
                                                    <div class="collapse"
                                                         id="assignment-review-${assignment.assignmentId}">

                                                        <div class="assignment-subsection">

                                                            <h6>
                                                                <i class="bi bi-people me-2 text-primary"></i>
                                                                Student Submissions
                                                            </h6>

                                                            <div class="review-placeholder">

                                                                <i class="bi bi-inbox"></i>

                                                                <p class="fw-semibold text-dark mt-2 mb-1">
                                                                    Student submissions
                                                                </p>

                                                                <p class="small mb-0">
                                                                    Student submission list, status and grades will be connected in the next step.
                                                                </p>

                                                            </div>
                                                        </div>
                                                    </div>

                                                </div>
                                            </div>

                                        </c:if>

                                    </c:forEach>

                                    <!-- Materials without Topic -->
                                    <c:forEach var="material" items="${materials}">

                                        <c:if test="${empty material.topicId}">

                                            <!-- Material Row -->
                                            <div class="assignment-item">

                                                <button type="button"
                                                        class="assignment-info assignment-toggle-btn"
                                                        data-bs-toggle="collapse"
                                                        data-bs-target="#material-overview-${material.materialId}"
                                                        aria-expanded="false"
                                                        aria-controls="material-overview-${material.materialId}">

                                                    <div class="assignment-icon">
                                                        <i class="bi bi-file-earmark"></i>
                                                    </div>

                                                    <div class="min-w-0">

                                                        <div class="assignment-title">
                                                            <c:out value="${material.title}" />
                                                        </div>

                                                        <div class="assignment-details">
                                                            <i class="bi bi-folder2-open me-1"></i>
                                                            Material
                                                        </div>

                                                    </div>
                                                </button>

                                                <!-- Material Menu -->
                                                <div class="dropdown">

                                                    <button type="button"
                                                            class="topic-menu-btn"
                                                            data-bs-toggle="dropdown"
                                                            aria-expanded="false">

                                                        <i class="bi bi-three-dots-vertical"></i>
                                                    </button>

                                                    <ul class="dropdown-menu dropdown-menu-end shadow-sm">

                                                        <li>
                                                            <button type="button"
                                                                    class="dropdown-item edit-material-btn"
                                                                    data-material-id="${material.materialId}"
                                                                    data-title="<c:out value='${material.title}'/>"
                                                                    data-description="<c:out value='${material.description}'/>"
                                                                    data-topic-id="">

                                                                <i class="bi bi-pencil me-2"></i>
                                                                Edit
                                                            </button>
                                                        </li>

                                                        <li>
                                                            <button type="button"
                                                                    class="dropdown-item text-danger delete-material-btn"
                                                                    data-material-id="${material.materialId}">

                                                                <i class="bi bi-trash me-2"></i>
                                                                Delete
                                                            </button>
                                                        </li>

                                                    </ul>
                                                </div>
                                            </div>

                                            <!-- Material Overview -->
                                            <div class="collapse"
                                                 id="material-overview-${material.materialId}">

                                                <div class="assignment-overview">

                                                    <h5 class="mb-3">
                                                        <c:out value="${material.title}" />
                                                    </h5>

                                                    <c:if test="${not empty material.description}">
                                                        <div class="instruction-content mb-3">
                                                            <c:out value="${material.description}" />
                                                        </div>
                                                    </c:if>

                                                    <!-- Material Attachments -->
                                                    <div class="overview-attachments">

                                                        <div class="fw-semibold small mb-2">
                                                            <i class="bi bi-paperclip me-1"></i>
                                                            Attachments
                                                        </div>

                                                        <c:choose>

                                                            <c:when test="${not empty material.attachments}">

                                                                <c:forEach var="attachment"
                                                                           items="${material.attachments}">

                                                                    <c:choose>
                                                                        <c:when test="${attachment.attachmentType eq 'FILE'}">
                                                                            <c:url var="materialAttachmentHref"
                                                                                   value="${attachment.attachmentUrl}" />
                                                                        </c:when>
                                                                        <c:otherwise>
                                                                            <c:set var="materialAttachmentHref"
                                                                                   value="${attachment.attachmentUrl}" />
                                                                        </c:otherwise>
                                                                    </c:choose>

                                                                    <a class="overview-attachment-item"
                                                                       href="${materialAttachmentHref}"
                                                                       target="_blank"
                                                                       rel="noopener noreferrer">

                                                                        <c:choose>
                                                                            <c:when test="${attachment.attachmentType eq 'YOUTUBE'}">
                                                                                <i class="bi bi-youtube text-danger"></i>
                                                                            </c:when>
                                                                            <c:when test="${attachment.attachmentType eq 'LINK'}">
                                                                                <i class="bi bi-link-45deg"></i>
                                                                            </c:when>
                                                                            <c:otherwise>
                                                                                <i class="bi bi-file-earmark"></i>
                                                                            </c:otherwise>
                                                                        </c:choose>

                                                                        <span>
                                                                            <c:out value="${attachment.attachmentName}" />
                                                                        </span>

                                                                        <i class="bi bi-box-arrow-up-right ms-auto"></i>
                                                                    </a>

                                                                </c:forEach>

                                                            </c:when>

                                                            <c:otherwise>
                                                                <p class="text-muted small mb-0">
                                                                    No attachments added.
                                                                </p>
                                                            </c:otherwise>

                                                        </c:choose>
                                                    </div>

                                                </div>
                                            </div>

                                        </c:if>

                                    </c:forEach>
                                    
                                    
<!-- Questions without Topic -->
<c:forEach var="question" items="${questionList}">

    <c:if test="${empty question.topicId}">

        <div class="assignment-item">

            <div class="assignment-info">

                <div class="assignment-icon">
                    <i class="bi bi-question-circle"></i>
                </div>

                <div class="min-w-0">

                    <div class="assignment-title">
                        <c:out value="${question.title}" />
                    </div>

                    <div class="assignment-details">
                        ${question.questionType}
                        <span class="mx-2">•</span>
                        ${question.points} points

                      <c:if test="${not empty question.dueDateDisplay}">
    <span class="mx-2">•</span>
    Due: <c:out value="${question.dueDateDisplay}" />
</c:if>
                    </div>

                </div>

            </div>

            <div class="dropdown">

                <button type="button"
                        class="topic-menu-btn"
                        data-bs-toggle="dropdown">
                    <i class="bi bi-three-dots-vertical"></i>
                </button>

                <ul class="dropdown-menu dropdown-menu-end shadow-sm">

                    <li>
                        <button type="button"
                                class="dropdown-item edit-question-btn"
                                data-question-id="${question.questionId}"
                                data-title="<c:out value='${question.title}'/>"
                                data-instructions="<c:out value='${question.instructions}'/>"
                                data-type="${question.questionType}"
                                data-points="${question.points}"
                                data-visibility="${question.visibility}"
                                data-due-date="${question.dueDate}"
                                data-topic-id="">
                            <i class="bi bi-pencil me-2"></i>
                            Edit
                        </button>
                    </li>

                    <li>
                        <button type="button"
                                class="dropdown-item text-danger delete-question-btn"
                                data-question-id="${question.questionId}">
                            <i class="bi bi-trash me-2"></i>
                            Delete
                        </button>
                    </li>

                </ul>

            </div>

        </div>

    </c:if>

</c:forEach>
                                    

                                </div>
                            </div>
                        </div>

                    </c:if>

                </div>
            </div>

        </main>
    </div>
    
    <!-- Create Question Modal -->
<div class="modal fade"
     id="createQuestionModal"
     tabindex="-1"
     aria-hidden="true">

    <div class="modal-dialog modal-lg modal-dialog-centered">

        <div class="modal-content">

            <form action="${pageContext.request.contextPath}/question/create"
                  method="post">

                <div class="modal-header">
                    <h5 class="modal-title fw-normal">Create Question</h5>

                    <button type="button"
                            class="btn-close"
                            data-bs-dismiss="modal">
                    </button>
                </div>

                <div class="modal-body">

                    <input type="hidden"
                           name="classroomId"
                           value="${classroom.classroomId}">

                    <div class="mb-3">
                        <label class="form-label fw-semibold">Title</label>

                        <input type="text"
                               class="form-control"
                               name="title"
                               maxlength="255"
                               placeholder="Question title"
                               required>
                    </div>
                    
                    <div class="mb-3">
    <label class="form-label">Topic</label>
    <select name="topicId" class="form-select">
        <option value="">No topic</option>
        <c:forEach var="topic" items="${topics}">
            <option value="${topic.topicId}">
                <c:out value="${topic.topicName}" />
            </option>
        </c:forEach>
    </select>
</div>

                    <div class="mb-3">
                        <label class="form-label fw-semibold">
                            Instructions
                        </label>

                       <textarea class="form-control"
          name="instructions"
          rows="3"
          placeholder="Add instructions..."
          required></textarea>
                    </div>

                    <div class="row g-3 mb-3">

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">
                                Question Type
                            </label>

                            <select class="form-select"
                                    name="questionType"
                                    id="createQuestionType"
                                    required>

                                <option value="SHORT_ANSWER">
                                    Short Answer
                                </option>

                                <option value="MULTIPLE_CHOICE">
                                    Multiple Choice
                                </option>

                            </select>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">
                                Points
                            </label>

                            <input type="number"
                                   class="form-control"
                                   name="points"
                                   min="0"
                                   step="0.01"
                                   value="10">
                        </div>

                    </div>

                    <div class="row g-3 mb-3">

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">
                                Due Date
                            </label>

                            <input type="datetime-local"
                                   class="form-control"
                                   name="dueDate">
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">
                                Visibility
                            </label>

                            <select class="form-select"
                                    name="visibility">

                                <option value="PUBLIC_TO_CLASS">
                                    Public to Class
                                </option>

                                <option value="PRIVATE">
                                    Private
                                </option>

                            </select>
                        </div>

                    </div>

                    <!-- Multiple Choice Options -->
                    <div id="createQuestionOptions"
                         class="attachment-box"
                         style="display:none;">

                        <label class="form-label fw-semibold">
                            Answer Options
                        </label>

                        <div id="questionOptionsContainer">

                            <div class="row g-2 mb-2 question-option-row">

                                <div class="col-9">
                                    <input type="text"
                                           class="form-control"
                                           name="optionTexts"
                                           placeholder="Option 1">
                                </div>

                                <div class="col-3">
                                    <div class="form-check mt-2">
                                        <input type="radio"
                                               class="form-check-input"
                                               name="correctOptionIndex"
                                               value="0"
                                               required>

                                        <label class="form-check-label small">
                                            Correct
                                        </label>
                                    </div>
                                </div>

                            </div>

                            <div class="row g-2 mb-2 question-option-row">

                                <div class="col-9">
                                    <input type="text"
                                           class="form-control"
                                           name="optionTexts"
                                           placeholder="Option 2">
                                </div>

                                <div class="col-3">
                                    <div class="form-check mt-2">
                                        <input type="radio"
                                               class="form-check-input"
                                               name="correctOptionIndex"
                                               value="1"
                                               required>

                                        <label class="form-check-label small">
                                            Correct
                                        </label>
                                    </div>
                                </div>

                            </div>

                        </div>

                        <button type="button"
                                class="btn btn-sm btn-outline-primary rounded-pill mt-2"
                                id="addQuestionOption">

                            <i class="bi bi-plus-lg me-1"></i>
                            Add option
                        </button>

                    </div>

                </div>

                <div class="modal-footer">

                    <button type="button"
                            class="btn btn-light"
                            data-bs-dismiss="modal">
                        Cancel
                    </button>

                    <button type="submit"
                            class="btn btn-primary px-4">
                        Create
                    </button>

                </div>

            </form>
        </div>
    </div>
</div>


<!-- Edit Question Modal -->
<div class="modal fade"
     id="editQuestionModal"
     tabindex="-1"
     aria-hidden="true">

    <div class="modal-dialog modal-lg modal-dialog-centered">

        <div class="modal-content">

            <form action="${pageContext.request.contextPath}/question/update"
                  method="post">

                <div class="modal-header">
                    <h5 class="modal-title fw-normal">Edit Question</h5>

                    <button type="button"
                            class="btn-close"
                            data-bs-dismiss="modal">
                    </button>
                </div>

                <div class="modal-body">

                    <input type="hidden"
                           name="questionId"
                           id="editQuestionId">

                    <input type="hidden"
                           name="classroomId"
                           value="${classroom.classroomId}">

                    <div class="mb-3">
                        <label class="form-label fw-semibold">Title</label>

                        <input type="text"
                               class="form-control"
                               name="title"
                               id="editQuestionTitle"
                               required>
                    </div>
                    
                    <div class="mb-3">
    <label class="form-label fw-semibold">Topic</label>
    <select name="topicId"
            class="form-select"
            id="editQuestionTopic">

        <option value="">No topic</option>

        <c:forEach var="topic" items="${topics}">
            <option value="${topic.topicId}">
                <c:out value="${topic.topicName}" />
            </option>
        </c:forEach>

    </select>
</div>

                    <div class="mb-3">
                        <label class="form-label fw-semibold">
                            Instructions
                        </label>

                        <textarea class="form-control"
                                  name="instructions"
                                  id="editQuestionInstructions"
                                  rows="3"></textarea>
                    </div>

                    <div class="row g-3">

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">
                                Question Type
                            </label>

                            <select class="form-select"
                                    name="questionType"
                                    id="editQuestionType">

                                <option value="SHORT_ANSWER">
                                    Short Answer
                                </option>

                                <option value="MULTIPLE_CHOICE">
                                    Multiple Choice
                                </option>

                            </select>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">
                                Points
                            </label>

                            <input type="number"
                                   class="form-control"
                                   name="points"
                                   id="editQuestionPoints"
                                   min="0"
                                   step="0.01">
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">
                                Due Date
                            </label>

                            <input type="datetime-local"
                                   class="form-control"
                                   name="dueDate"
                                   id="editQuestionDueDate">
                        </div>

                        <div class="col-md-6">
                            <label class="form-label fw-semibold">
                                Visibility
                            </label>

                            <select class="form-select"
                                    name="visibility"
                                    id="editQuestionVisibility">

                                <option value="PUBLIC_TO_CLASS">
                                    Public to Class
                                </option>

                                <option value="PRIVATE">
                                    Private
                                </option>

                            </select>
                        </div>

                    </div>

                    <div class="alert alert-info small mt-3 mb-0">
                        Editing the question does not update its existing answer options.
                    </div>

                </div>

                <div class="modal-footer">

                    <button type="button"
                            class="btn btn-light"
                            data-bs-dismiss="modal">
                        Cancel
                    </button>

                    <button type="submit"
                            class="btn btn-primary px-4">
                        Save changes
                    </button>

                </div>

            </form>
        </div>
    </div>
</div>


<form id="deleteQuestionForm"
      action="${pageContext.request.contextPath}/question/delete"
      method="post"
      style="display:none;">

    <input type="hidden"
           name="questionId"
           id="deleteQuestionId">

    <input type="hidden"
           name="classroomId"
           value="${classroom.classroomId}">

</form>


    <!-- Create Assignment Modal -->
    <div class="modal fade"
         id="createAssignmentModal"
         tabindex="-1"
         aria-hidden="true">

        <div class="modal-dialog modal-lg modal-dialog-scrollable">
            <div class="modal-content">

                <form action="${pageContext.request.contextPath}/assignment/create"
                      method="post"
                      enctype="multipart/form-data">

                    <div class="modal-header">

                        <h5 class="modal-title fw-normal">Create Assignment</h5>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal">
                        </button>

                    </div>

                    <div class="modal-body">

                        <input type="hidden"
                               name="classroomId"
                               value="${classroom.classroomId}">

                        <div class="mb-3">

                            <label class="form-label small fw-semibold text-dark">
                                Title
                            </label>

                            <input type="text"
                                   class="form-control"
                                   name="title"
                                   maxlength="255"
                                   placeholder="Assignment title"
                                   required>
                        </div>

                        <div class="mb-3">

                            <label class="form-label small fw-semibold text-dark">
                                Instructions (optional)
                            </label>

                            <textarea class="form-control"
                                      name="instruction"
                                      rows="4"
                                      placeholder="Add instructions for students..."></textarea>
                        </div>

                        <div class="row g-3 mb-3">

                            <div class="col-md-4">

                                <label class="form-label small fw-semibold text-dark">
                                    Points
                                </label>

                                <input type="number"
                                       class="form-control"
                                       name="points"
                                       min="0"
                                       step="0.01"
                                       placeholder="100">
                            </div>

                            <div class="col-md-4">

                                <label class="form-label small fw-semibold text-dark">
                                    Due date
                                </label>

                                <input type="datetime-local"
                                       class="form-control"
                                       name="dueDate">
                            </div>

                            <div class="col-md-4">

                                <label class="form-label small fw-semibold text-dark">
                                    Topic
                                </label>

                                <select class="form-select" name="topicId">

                                    <option value="">No topic</option>

                                    <c:forEach var="topic" items="${topics}">
                                        <option value="${topic.topicId}">
                                            <c:out value="${topic.topicName}" />
                                        </option>
                                    </c:forEach>

                                </select>
                            </div>
                        </div>

                        <!-- Attachments -->
                        <div class="attachment-box">

                            <label class="form-label small fw-semibold text-dark mb-2">
                                <i class="bi bi-paperclip me-1"></i>
                                Attachments
                            </label>

                            <!-- Upload Files -->
                            <div class="mb-3">

                                <label class="form-label small text-muted">
                                    Upload files
                                </label>

                                <input type="file"
                                       class="form-control form-control-sm"
                                       name="attachments"
                                       id="assignmentFiles"
                                       multiple
                                       accept=".txt,.pdf,.jpg,.jpeg,.png,.doc,.docx,.ppt,.pptx,.xls,.xlsx">

                                <div class="form-text">
                                    You can select multiple files.
                                </div>

                                <div id="selectedFiles" class="mt-2"></div>
                            </div>

                            <!-- Add Links -->
                            <div>

                                <label class="form-label small text-muted">
                                    Add links
                                </label>

                                <div id="assignmentLinks">

                                    <div class="row g-2 mb-2 assignment-link-row">

                                        <div class="col-md-5">
                                            <input type="text"
                                                   class="form-control form-control-sm"
                                                   name="linkNames"
                                                   placeholder="Link name">
                                        </div>

                                        <div class="col-md-7">
                                            <input type="url"
                                                   class="form-control form-control-sm"
                                                   name="linkUrls"
                                                   placeholder="https://example.com">
                                        </div>

                                    </div>
                                </div>

                                <button type="button"
                                        class="btn btn-sm btn-outline-primary rounded-pill px-3"
                                        id="addAssignmentLink">

                                    <i class="bi bi-plus-lg me-1"></i>
                                    Add link
                                </button>
                            </div>

                        </div>

                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-light"
                                data-bs-dismiss="modal">
                            Cancel
                        </button>

                        <button type="submit" class="btn btn-primary px-4">
                            Assign
                        </button>

                    </div>

                </form>
            </div>
        </div>
    </div>

    <!-- Edit Assignment Modal -->
    <div class="modal fade"
         id="editAssignmentModal"
         tabindex="-1"
         aria-hidden="true">

        <div class="modal-dialog modal-lg modal-dialog-centered modal-dialog-scrollable">

            <div class="modal-content">

                <form action="${pageContext.request.contextPath}/assignment/update"
                      method="post"
                      enctype="multipart/form-data">

                    <div class="modal-header">

                        <h5 class="modal-title fw-normal">Edit Assignment</h5>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal">
                        </button>

                    </div>

                    <div class="modal-body">

                        <input type="hidden"
                               name="assignmentId"
                               id="editAssignmentId">

                        <input type="hidden"
                               name="classroomId"
                               value="${classroom.classroomId}">

                        <div class="mb-3">

                            <label class="form-label small fw-semibold text-dark">
                                Title
                            </label>

                            <input type="text"
                                   class="form-control"
                                   name="title"
                                   id="editAssignmentTitle"
                                   maxlength="255"
                                   required>
                        </div>

                        <div class="mb-3">

                            <label class="form-label small fw-semibold text-dark">
                                Instructions
                            </label>

                            <textarea class="form-control"
                                      name="instruction"
                                      id="editAssignmentInstruction"
                                      rows="4"></textarea>
                        </div>

                        <div class="row g-3 mb-3">

                            <div class="col-md-4">

                                <label class="form-label small fw-semibold text-dark">
                                    Points
                                </label>

                                <input type="number"
                                       class="form-control"
                                       name="points"
                                       id="editAssignmentPoints"
                                       min="0"
                                       step="0.01">
                            </div>

                            <div class="col-md-4">

                                <label class="form-label small fw-semibold text-dark">
                                    Due date
                                </label>

                                <input type="datetime-local"
                                       class="form-control"
                                       name="dueDate"
                                       id="editAssignmentDueDate">
                            </div>

                            <div class="col-md-4">

                                <label class="form-label small fw-semibold text-dark">
                                    Topic
                                </label>

                                <select class="form-select"
                                        name="topicId"
                                        id="editAssignmentTopic">

                                    <option value="">No topic</option>

                                    <c:forEach var="topic" items="${topics}">
                                        <option value="${topic.topicId}">
                                            <c:out value="${topic.topicName}" />
                                        </option>
                                    </c:forEach>

                                </select>
                            </div>
                        </div>

                        <!-- Existing Attachments -->
                        <div class="mb-3">

                            <label class="form-label small fw-semibold text-dark">
                                Existing Attachments
                            </label>

                            <div id="existingAssignmentAttachments"
                                 class="attachment-box">
                                <!-- JavaScript ဖြင့် ပြမယ် -->
                            </div>

                        </div>

                        <!-- Add New Files & Links -->
                        <div class="attachment-box">

                            <div class="mb-3">

                                <label class="form-label small fw-semibold text-dark">
                                    Add new files
                                </label>

                                <input type="file"
                                       class="form-control form-control-sm"
                                       name="attachments"
                                       id="editAssignmentFiles"
                                       multiple
                                       accept=".txt,.pdf,.jpg,.jpeg,.png,.doc,.docx,.ppt,.pptx,.xls,.xlsx">

                                <div id="editSelectedFiles" class="mt-2"></div>
                            </div>

                            <div>

                                <label class="form-label small fw-semibold text-dark">
                                    Add new links
                                </label>

                                <div id="editAssignmentLinks">

                                    <div class="row g-2 mb-2">

                                        <div class="col-md-5">
                                            <input type="text"
                                                   class="form-control form-control-sm"
                                                   name="linkNames"
                                                   placeholder="Link name">
                                        </div>

                                        <div class="col-md-7">
                                            <input type="url"
                                                   class="form-control form-control-sm"
                                                   name="linkUrls"
                                                   placeholder="https://example.com">
                                        </div>

                                    </div>
                                </div>

                                <button type="button"
                                        class="btn btn-sm btn-outline-primary rounded-pill px-3"
                                        id="addEditAssignmentLink">

                                    <i class="bi bi-plus-lg me-1"></i>
                                    Add link
                                </button>

                            </div>

                        </div>

                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-light"
                                data-bs-dismiss="modal">
                            Cancel
                        </button>

                        <button type="submit" class="btn btn-primary px-4">
                            Save changes
                        </button>

                    </div>

                </form>
            </div>
        </div>
    </div>

    <!-- Delete Assignment Form -->
    <form id="deleteAssignmentForm"
          action="${pageContext.request.contextPath}/assignment/delete"
          method="post"
          style="display:none;">

        <input type="hidden"
               name="assignmentId"
               id="deleteAssignmentId">

        <input type="hidden"
               name="classroomId"
               value="${classroom.classroomId}">

    </form>

    <!-- Edit Material Modal -->
    <div class="modal fade"
         id="editMaterialModal"
         tabindex="-1"
         aria-hidden="true">

        <div class="modal-dialog modal-lg modal-dialog-centered modal-dialog-scrollable">

            <div class="modal-content">

                <form action="${pageContext.request.contextPath}/material/update"
                      method="post"
                      enctype="multipart/form-data">

                    <div class="modal-header">

                        <h5 class="modal-title fw-normal">Edit Material</h5>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal">
                        </button>

                    </div>

                    <div class="modal-body">

                        <input type="hidden"
                               name="materialId"
                               id="editMaterialId">

                        <input type="hidden"
                               name="classroomId"
                               value="${classroom.classroomId}">

                        <div class="mb-3">

                            <label class="form-label small fw-semibold text-dark">
                                Title
                            </label>

                            <input type="text"
                                   class="form-control"
                                   name="title"
                                   id="editMaterialTitle"
                                   maxlength="225"
                                   required>
                        </div>

                        <div class="mb-3">

                            <label class="form-label small fw-semibold text-dark">
                                Description (optional)
                            </label>

                            <textarea class="form-control"
                                      name="description"
                                      id="editMaterialDescription"
                                      rows="4"></textarea>
                        </div>

                        <div class="mb-3">

                            <label class="form-label small fw-semibold text-dark">
                                Topic
                            </label>

                            <select class="form-select"
                                    name="topicId"
                                    id="editMaterialTopic">

                                <option value="">No topic</option>

                                <c:forEach var="topic" items="${topics}">
                                    <option value="${topic.topicId}">
                                        <c:out value="${topic.topicName}" />
                                    </option>
                                </c:forEach>

                            </select>
                        </div>

                        <!-- Existing Attachments -->
                        <div class="mb-3">

                            <label class="form-label small fw-semibold text-dark">
                                Existing Attachments
                            </label>

                            <div id="existingMaterialAttachments"
                                 class="attachment-box">
                                <span class="text-muted small">
                                    No existing attachments loaded.
                                </span>
                            </div>

                        </div>

                        <!-- Add New Files, YouTube & Links -->
                        <div class="attachment-box">

                            <div class="mb-3">

                                <label class="form-label small fw-semibold text-dark">
                                    Add new files
                                </label>

                                <input type="file"
                                       class="form-control form-control-sm"
                                       name="files"
                                       id="editMaterialFiles"
                                       multiple
                                       accept=".txt,.pdf,.jpg,.jpeg,.png,.doc,.docx,.ppt,.pptx,.xls,.xlsx">

                                <div id="editMaterialSelectedFiles" class="mt-2"></div>
                            </div>

                            <div class="mb-3">

                                <label class="form-label small fw-semibold text-dark">
                                    Add YouTube URLs
                                </label>

                                <div id="editMaterialYoutube">

                                    <div class="mb-2">
                                        <input type="url"
                                               class="form-control form-control-sm"
                                               name="youtubeUrls"
                                               placeholder="https://www.youtube.com/watch?v=...">
                                    </div>
                                </div>

                                <button type="button"
                                        class="btn btn-sm btn-outline-primary rounded-pill px-3"
                                        id="addEditMaterialYoutube">

                                    <i class="bi bi-plus-lg me-1"></i>
                                    Add YouTube link
                                </button>

                            </div>

                            <div>

                                <label class="form-label small fw-semibold text-dark">
                                    Add new links
                                </label>

                                <div id="editMaterialLinks">

                                    <div class="mb-2">
                                        <input type="url"
                                               class="form-control form-control-sm"
                                               name="linkUrls"
                                               placeholder="https://example.com">
                                    </div>
                                </div>

                                <button type="button"
                                        class="btn btn-sm btn-outline-primary rounded-pill px-3"
                                        id="addEditMaterialLink">

                                    <i class="bi bi-plus-lg me-1"></i>
                                    Add link
                                </button>

                            </div>

                        </div>

                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-light"
                                data-bs-dismiss="modal">
                            Cancel
                        </button>

                        <button type="submit" class="btn btn-primary px-4">
                            Save changes
                        </button>

                    </div>

                </form>
            </div>
        </div>
    </div>

    <!-- Delete Material Form -->
    <form id="deleteMaterialForm"
          action="${pageContext.request.contextPath}/material/delete"
          method="post"
          style="display:none;">

        <input type="hidden"
               name="materialId"
               id="deleteMaterialId">

        <input type="hidden"
               name="classroomId"
               value="${classroom.classroomId}">

    </form>

    <!-- Create Topic Modal -->
    <div class="modal fade"
         id="createTopicModal"
         tabindex="-1"
         aria-hidden="true">

        <div class="modal-dialog modal-dialog-centered">

            <div class="modal-content">

                <form action="${pageContext.request.contextPath}/topic/create"
                      method="post">

                    <div class="modal-header">

                        <h5 class="modal-title fw-normal">
                            Create topic
                        </h5>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal">
                        </button>

                    </div>

                    <div class="modal-body">

                        <input type="hidden"
                               name="classroomId"
                               value="${classroom.classroomId}">

                        <div>

                            <label class="form-label small fw-semibold text-dark">
                                Topic name
                            </label>

                            <input type="text"
                                   class="form-control"
                                   name="topicName"
                                   maxlength="225"
                                   placeholder="Enter topic name"
                                   required>

                        </div>

                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-light"
                                data-bs-dismiss="modal">
                            Cancel
                        </button>

                        <button type="submit"
                                class="btn btn-primary px-4">
                            Create
                        </button>

                    </div>

                </form>
            </div>
        </div>
    </div>

    <!-- Edit Topic Modal -->
    <div class="modal fade"
         id="editTopicModal"
         tabindex="-1"
         aria-hidden="true">

        <div class="modal-dialog modal-dialog-centered">

            <div class="modal-content">

                <form action="${pageContext.request.contextPath}/topic/update"
                      method="post">

                    <div class="modal-header">

                        <h5 class="modal-title fw-normal">
                            Rename topic
                        </h5>

                        <button type="button"
                                class="btn-close"
                                data-bs-dismiss="modal">
                        </button>

                    </div>

                    <div class="modal-body">

                        <input type="hidden"
                               name="topicId"
                               id="editTopicId">

                        <input type="hidden"
                               name="classroomId"
                               value="${classroom.classroomId}">

                        <div>

                            <label class="form-label small fw-semibold text-dark">
                                Topic name
                            </label>

                            <input type="text"
                                   class="form-control"
                                   name="topicName"
                                   id="editTopicName"
                                   maxlength="225"
                                   required>

                        </div>

                    </div>

                    <div class="modal-footer">

                        <button type="button"
                                class="btn btn-light"
                                data-bs-dismiss="modal">
                            Cancel
                        </button>

                        <button type="submit"
                                class="btn btn-primary px-4">
                            Save
                        </button>

                    </div>

                </form>
            </div>
        </div>
    </div>

    <!-- Delete Topic Form -->
    <form id="deleteTopicForm"
          action="${pageContext.request.contextPath}/topic/delete"
          method="post"
          style="display:none;">

        <input type="hidden"
               name="topicId"
               id="deleteTopicId">

        <input type="hidden"
               name="classroomId"
               value="${classroom.classroomId}">

    </form>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    <script>
        document.addEventListener("DOMContentLoaded", function () {

            const editTopicModalEl = document.getElementById("editTopicModal");
            const editTopicModal = editTopicModalEl
                ? new bootstrap.Modal(editTopicModalEl)
                : null;

            document.querySelectorAll(".edit-topic-btn").forEach(btn => {
                btn.addEventListener("click", function () {

                    document.getElementById("editTopicId").value =
                        this.dataset.topicId || "";

                    document.getElementById("editTopicName").value =
                        this.dataset.topicName || "";

                    if (editTopicModal) {
                        editTopicModal.show();
                    }
                });
            });

            document.querySelectorAll(".delete-topic-btn").forEach(btn => {
                btn.addEventListener("click", function () {

                    if (confirm("Are you sure you want to delete this topic?")) {

                        document.getElementById("deleteTopicId").value =
                            this.dataset.topicId || "";

                        document.getElementById("deleteTopicForm").submit();
                    }
                });
            });

            const editAssignmentModalEl =
                document.getElementById("editAssignmentModal");

            const editAssignmentModal = editAssignmentModalEl
                ? new bootstrap.Modal(editAssignmentModalEl)
                : null;


                document.querySelectorAll(".edit-assignment-btn").forEach(btn => {
                    btn.addEventListener("click", function () {

                        const assignmentId = this.dataset.assignmentId || "";

                        document.getElementById("editAssignmentId").value =
                            assignmentId;

                        document.getElementById("editAssignmentTitle").value =
                            this.dataset.title || "";

                        document.getElementById("editAssignmentInstruction").value =
                            this.dataset.instruction || "";

                        document.getElementById("editAssignmentPoints").value =
                            this.dataset.points || "";

                        document.getElementById("editAssignmentDueDate").value =
                            this.dataset.dueDate || "";

                        document.getElementById("editAssignmentTopic").value =
                            this.dataset.topicId || "";

                        // Load Existing Assignment Attachments
                        const attachmentContainer =
                            document.getElementById("existingAssignmentAttachments");

                        if (attachmentContainer) {

                            // Clear previous attachments
                            attachmentContainer.innerHTML =
                                '<p class="text-muted small">Loading attachments...</p>';

                            const contextPath = '${pageContext.request.contextPath}';

                            fetch(contextPath + "/assignment/attachments/" +
                                encodeURIComponent(assignmentId))
                                .then(response => {
                                    if (!response.ok) {
                                        throw new Error("Failed to load attachments");
                                    }
                                    return response.json();
                                })
                                .then(attachments => {

                                    attachmentContainer.innerHTML = "";

                                    if (!attachments || attachments.length === 0) {
                                        attachmentContainer.innerHTML =
                                            '<p class="text-muted small">No existing attachments.</p>';
                                        return;
                                    }

                                    attachments.forEach(attachment => {

                                        const item = document.createElement("div");
                                        item.className =
                                            "d-flex justify-content-between align-items-center border rounded p-2 mb-2";

                                        const info = document.createElement("div");
                                        info.className = "me-2";

                                        const link = document.createElement("a");
                                        link.className = "text-decoration-none";
                                        link.textContent =
                                            attachment.attachmentName || "Attachment";

                                        if (attachment.attachmentType === "FILE") {

                                            link.href = contextPath +
                                                attachment.attachmentUrl;

                                            link.target = "_blank";
                                            link.rel = "noopener noreferrer";

                                        } else if (attachment.attachmentType === "LINK") {

                                            try {
                                                const url = new URL(
                                                    attachment.attachmentUrl
                                                );

                                                if (url.protocol === "http:" ||
                                                    url.protocol === "https:") {

                                                    link.href = url.href;
                                                    link.target = "_blank";
                                                    link.rel = "noopener noreferrer";

                                                } else {
                                                    link.textContent =
                                                        attachment.attachmentName +
                                                        " (Invalid URL)";
                                                }

                                            } catch (error) {
                                                link.textContent =
                                                    attachment.attachmentName +
                                                    " (Invalid URL)";
                                            }
                                        }

                                        info.appendChild(link);

                                        const removeBtn = document.createElement("button");
                                        removeBtn.type = "button";
                                        removeBtn.className =
                                            "btn btn-sm btn-outline-danger";
                                        removeBtn.textContent = "Remove";

                                        removeBtn.addEventListener("click", function () {

                                            const hiddenInput =
                                                document.createElement("input");

                                            hiddenInput.type = "hidden";
                                            hiddenInput.name = "removeAttachmentIds";
                                            hiddenInput.value = attachment.attachmentId;

                                            attachmentContainer.appendChild(hiddenInput);

                                            item.remove();
                                        });

                                        item.appendChild(info);
                                        item.appendChild(removeBtn);

                                        attachmentContainer.appendChild(item);
                                    });
                                })
                                .catch(error => {
                                    console.error(error);

                                    attachmentContainer.innerHTML =
                                        '<p class="text-danger small">Unable to load existing attachments.</p>';
                                });
                        }

                        if (editAssignmentModal) {
                            editAssignmentModal.show();
                        }
                    });
                });


            document.querySelectorAll(".delete-assignment-btn").forEach(btn => {
                btn.addEventListener("click", function () {

                    if (confirm("Are you sure you want to delete this assignment?")) {

                        document.getElementById("deleteAssignmentId").value =
                            this.dataset.assignmentId || "";

                        document.getElementById("deleteAssignmentForm").submit();
                    }
                });
            });

            const editMaterialModalEl =
                document.getElementById("editMaterialModal");

            const editMaterialModal = editMaterialModalEl
                ? new bootstrap.Modal(editMaterialModalEl)
                : null;

            document.querySelectorAll(".edit-material-btn").forEach(btn => {
                btn.addEventListener("click", function () {

                    document.getElementById("editMaterialId").value =
                        this.dataset.materialId || "";

                    document.getElementById("editMaterialTitle").value =
                        this.dataset.title || "";

                    document.getElementById("editMaterialDescription").value =
                        this.dataset.description || "";

                    document.getElementById("editMaterialTopic").value =
                        this.dataset.topicId || "";

                    if (editMaterialModal) {
                        editMaterialModal.show();
                    }
                });
            });

            document.querySelectorAll(".delete-material-btn").forEach(btn => {
                btn.addEventListener("click", function () {

                    if (confirm("Are you sure you want to delete this material?")) {

                        document.getElementById("deleteMaterialId").value =
                            this.dataset.materialId || "";

                        document.getElementById("deleteMaterialForm").submit();
                    }
                });
            });

            const addLinkBtn =
                document.getElementById("addAssignmentLink");

            const linksContainer =
                document.getElementById("assignmentLinks");

            if (addLinkBtn && linksContainer) {

                addLinkBtn.addEventListener("click", function () {

                    const row = document.createElement("div");

                    row.className = "row g-2 mb-2 assignment-link-row";

                    row.innerHTML = `
                        <div class="col-md-5">
                            <input type="text"
                                   class="form-control form-control-sm"
                                   name="linkNames"
                                   placeholder="Link name">
                        </div>
                        <div class="col-md-7">
                            <input type="url"
                                   class="form-control form-control-sm"
                                   name="linkUrls"
                                   placeholder="https://example.com">
                        </div>
                    `;

                    linksContainer.appendChild(row);
                });
            }

            const addEditLinkBtn =
                document.getElementById("addEditAssignmentLink");

            const editLinksContainer =
                document.getElementById("editAssignmentLinks");

            if (addEditLinkBtn && editLinksContainer) {

                addEditLinkBtn.addEventListener("click", function () {

                    const row = document.createElement("div");

                    row.className = "row g-2 mb-2";

                    row.innerHTML = `
                        <div class="col-md-5">
                            <input type="text"
                                   class="form-control form-control-sm"
                                   name="linkNames"
                                   placeholder="Link name">
                        </div>
                        <div class="col-md-7">
                            <input type="url"
                                   class="form-control form-control-sm"
                                   name="linkUrls"
                                   placeholder="https://example.com">
                        </div>
                    `;

                    editLinksContainer.appendChild(row);
                });
            }

            const addEditMaterialYoutubeBtn =
                document.getElementById("addEditMaterialYoutube");

            const editMaterialYoutubeContainer =
                document.getElementById("editMaterialYoutube");

            if (addEditMaterialYoutubeBtn && editMaterialYoutubeContainer) {

                addEditMaterialYoutubeBtn.addEventListener("click", function () {

                    const div = document.createElement("div");

                    div.className = "mb-2";

                    div.innerHTML = `
                        <input type="url"
                               class="form-control form-control-sm"
                               name="youtubeUrls"
                               placeholder="https://www.youtube.com/watch?v=...">
                    `;

                    editMaterialYoutubeContainer.appendChild(div);
                });
            }

            const addEditMaterialLinkBtn =
                document.getElementById("addEditMaterialLink");

            const editMaterialLinksContainer =
                document.getElementById("editMaterialLinks");

            if (addEditMaterialLinkBtn && editMaterialLinksContainer) {

                addEditMaterialLinkBtn.addEventListener("click", function () {

                    const div = document.createElement("div");

                    div.className = "mb-2";

                    div.innerHTML = `
                        <input type="url"
                               class="form-control form-control-sm"
                               name="linkUrls"
                               placeholder="https://example.com">
                    `;

                    editMaterialLinksContainer.appendChild(div);
                });
            }
            
         // Question Type Toggle
            const createQuestionType =
                document.getElementById("createQuestionType");

            const createQuestionOptions =
                document.getElementById("createQuestionOptions");

            const questionOptionsContainer =
                document.getElementById("questionOptionsContainer");

            function toggleQuestionOptions() {

                const isMultipleChoice =
                    createQuestionType.value === "MULTIPLE_CHOICE";

                createQuestionOptions.style.display =
                    isMultipleChoice ? "block" : "none";

                questionOptionsContainer
                    .querySelectorAll('input[name="optionTexts"]')
                    .forEach(input => {
                        input.required = isMultipleChoice;
                    });

                questionOptionsContainer
                    .querySelectorAll('input[name="correctOptionIndex"]')
                    .forEach(input => {
                        input.required = isMultipleChoice;
                    });
            }

            createQuestionType.addEventListener("change", toggleQuestionOptions);

            toggleQuestionOptions();


            // Add Question Option
            let questionOptionCount = 2;

            document.getElementById("addQuestionOption")
                .addEventListener("click", function () {

                    const row = document.createElement("div");

                    row.className = "row g-2 mb-2 question-option-row";

                    row.innerHTML = `
                        <div class="col-9">
                            <input type="text"
                                   class="form-control"
                                   name="optionTexts"
                                   placeholder="Option ${questionOptionCount + 1}"
                                   required>
                        </div>

                        <div class="col-3">
                            <div class="form-check mt-2">
                                <input type="radio"
                                       class="form-check-input"
                                       name="correctOptionIndex"
                                       value="${questionOptionCount}"
                                       required>

                                <label class="form-check-label small">
                                    Correct
                                </label>
                            </div>
                        </div>
                    `;

                    questionOptionsContainer.appendChild(row);

                    questionOptionCount++;
                });


         // Edit Question
            const editQuestionModalEl =
                document.getElementById("editQuestionModal");

            const editQuestionModal =
                new bootstrap.Modal(editQuestionModalEl);

            document.querySelectorAll(".edit-question-btn").forEach(btn => {

                btn.addEventListener("click", function () {

                    document.getElementById("editQuestionId").value =
                        this.dataset.questionId || "";

                    document.getElementById("editQuestionTitle").value =
                        this.dataset.title || "";

                    document.getElementById("editQuestionInstructions").value =
                        this.dataset.instructions || "";

                    document.getElementById("editQuestionType").value =
                        this.dataset.type || "SHORT_ANSWER";

                    document.getElementById("editQuestionPoints").value =
                        this.dataset.points || "";

                    document.getElementById("editQuestionVisibility").value =
                        this.dataset.visibility || "PUBLIC_TO_CLASS";

                    document.getElementById("editQuestionDueDate").value =
                        this.dataset.dueDate || "";

                    // Set Topic
                    document.getElementById("editQuestionTopic").value =
                        this.dataset.topicId || "";

                    editQuestionModal.show();
                });

            });


            // Delete Question
            document.querySelectorAll(".delete-question-btn").forEach(btn => {

                btn.addEventListener("click", function () {

                    if (confirm("Are you sure you want to delete this question?")) {

                        document.getElementById("deleteQuestionId").value =
                            this.dataset.questionId || "";

                        document.getElementById("deleteQuestionForm").submit();
                    }
                });
            });

        });
    </script>

</body>
</html>
