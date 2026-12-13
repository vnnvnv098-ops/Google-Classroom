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

        .classwork-wrap {
            max-width: 920px;
            margin: 0 auto;
        }

        .classwork-heading {
            color: var(--gc-blue);
            font-weight: 500;
            font-size: 1.5rem;
        }

        .topic-section {
            margin-bottom: 28px;
        }

        .topic-header {
            padding: 12px 16px;
            display: flex;
            align-items: center;
            gap: 12px;
            border-bottom: 1px solid var(--gc-blue);
            cursor: pointer;
            user-select: none;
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

        .topic-arrow {
            color: var(--gc-muted);
            transition: transform 0.2s ease;
        }

        .topic-header[aria-expanded="false"] .topic-arrow {
            transform: rotate(-90deg);
        }

        .cw-item-card {
            background: #ffffff;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            padding: 14px 18px;
            margin-top: 10px;
            display: flex;
            align-items: center;
            justify-content: space-between;
            gap: 16px;
            transition: box-shadow 0.15s ease, background-color 0.15s ease;
        }

        .cw-item-card:hover {
            background-color: #fcfdff;
            box-shadow: 0 1px 4px rgba(60, 64, 67, 0.18);
        }

        .cw-item-left {
            display: flex;
            align-items: center;
            gap: 14px;
            min-width: 0;
            flex: 1;
        }

        .cw-item-icon {
            width: 38px;
            height: 38px;
            border-radius: 50%;
            background: var(--gc-blue);
            color: #ffffff;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 18px;
            flex-shrink: 0;
        }

        .cw-item-title {
            font-size: 0.95rem;
            font-weight: 500;
            color: var(--gc-text);
            margin-bottom: 2px;
            overflow-wrap: anywhere;
        }

        .cw-item-desc {
            font-size: 0.84rem;
            color: var(--gc-muted);
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
            max-width: 520px;
        }

        .cw-item-meta {
            display: flex;
            align-items: center;
            gap: 14px;
            font-size: 0.8rem;
            color: var(--gc-muted);
            flex-shrink: 0;
        }

        /* Material Overview & Attachments */
        .material-toggle-btn {
            width: 100%;
            text-align: left;
            cursor: pointer;
        }

        .material-overview {
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            background: #ffffff;
            padding: 20px;
            margin-top: -3px;
            margin-bottom: 10px;
        }

        .material-description {
            color: var(--gc-text);
            font-size: 0.92rem;
            line-height: 1.7;
            white-space: pre-wrap;
            overflow-wrap: anywhere;
        }

        .overview-attachments {
            border-top: 1px solid #e8eaed;
            padding-top: 14px;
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

        @media (max-width: 767.98px) {
            .cw-item-card {
                flex-direction: column;
                align-items: flex-start;
            }
            .cw-item-meta {
                padding-left: 52px;
            }
            .cw-item-desc {
                max-width: 100%;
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

            <!-- Student Classroom Header -->
            <jsp:include page="/WEB-INF/views/fragment/student-classroom-header.jsp">
                <jsp:param name="activeTab" value="classwork" />
            </jsp:include>

            <div class="container py-4">
                <div class="classwork-wrap">

                    <!-- Classwork Heading -->
                    <div class="d-flex justify-content-between align-items-center mb-4 pb-2 border-bottom">
                        <div>
                            <h4 class="classwork-heading mb-1">
                                Classwork
                            </h4>
                            <p class="text-muted small mb-0">
                                View topics and assignments shared by your teacher.
                            </p>
                        </div>
                    </div>

                    <!-- Topic List -->
                    <c:choose>
<c:when test="${not empty topics
    or not empty assignments
    or not empty materials
    or not empty questionList}">
                            <!-- Topics -->
                            <c:forEach var="topic" items="${topics}">
                                <div class="topic-section">

                                    <div class="topic-header"
                                         data-bs-toggle="collapse"
                                         data-bs-target="#topic-${topic.topicId}"
                                         aria-expanded="true">

                                        <div class="topic-icon">
                                            <i class="bi bi-folder2"></i>
                                        </div>

                                        <div class="topic-name">
                                            <c:out value="${topic.topicName}" />
                                        </div>

                                        <i class="bi bi-chevron-down topic-arrow"></i>
                                    </div>

                                    <!-- Items under this Topic -->
                                    <div class="collapse show" id="topic-${topic.topicId}">

                                        <!-- Assignments under this Topic -->
                                        <c:forEach var="assignment" items="${assignments}">
                                            <c:if test="${assignment.topicId eq topic.topicId}">

                                                <a href="${pageContext.request.contextPath}/assignment/student/detail/${assignment.assignmentId}"
                                                   class="text-decoration-none text-dark">

                                                    <div class="cw-item-card">
                                                        <div class="cw-item-left">
                                                            <div class="cw-item-icon">
                                                                <i class="bi bi-journal-text"></i>
                                                            </div>

                                                            <div class="min-w-0">
                                                                <div class="cw-item-title">
                                                                    <c:out value="${assignment.title}" />
                                                                </div>
                                                                <c:if test="${not empty assignment.instruction}">
                                                                    <div class="cw-item-desc">
                                                                        <c:out value="${assignment.instruction}" />
                                                                    </div>
                                                                </c:if>
                                                            </div>
                                                        </div>

                                                        <div class="cw-item-meta">
                                                            <span>
                                                                <i class="bi bi-star me-1"></i>
                                                                <c:out value="${assignment.points}" /> pts
                                                            </span>

                                                            <span>
                                                                <i class="bi bi-calendar3 me-1"></i>
                                                                Due:
                                                                <c:choose>
                                                                    <c:when test="${not empty assignment.dueDate}">
                                                                        <c:out value="${assignment.dueDate}" />
                                                                    </c:when>
                                                                    <c:otherwise>
                                                                        No due date
                                                                    </c:otherwise>
                                                                </c:choose>
                                                            </span>
                                                        </div>
                                                    </div>

                                                </a>

                                            </c:if>
                                        </c:forEach>

                                        <!-- Materials under this Topic -->
                                        <c:forEach var="material" items="${materials}">
                                            <c:if test="${material.topicId eq topic.topicId}">

                                                <!-- Material Row -->
                                                <button type="button"
                                                        class="cw-item-card material-toggle-btn"
                                                        data-bs-toggle="collapse"
                                                        data-bs-target="#student-material-overview-${material.materialId}"
                                                        aria-expanded="false"
                                                        aria-controls="student-material-overview-${material.materialId}">

                                                    <div class="cw-item-left">
                                                        <div class="cw-item-icon">
                                                            <i class="bi bi-file-earmark"></i>
                                                        </div>

                                                        <div class="min-w-0">
                                                            <div class="cw-item-title">
                                                                <c:out value="${material.title}" />
                                                            </div>
                                                            <c:if test="${not empty material.description}">
                                                                <div class="cw-item-desc">
                                                                    <c:out value="${material.description}" />
                                                                </div>
                                                            </c:if>
                                                        </div>
                                                    </div>

                                                    <div class="cw-item-meta">
                                                        <span>
                                                            <i class="bi bi-folder2 me-1"></i>
                                                            Material
                                                        </span>
                                                    </div>
                                                </button>

                                                <!-- Material Overview -->
                                                <div class="collapse"
                                                     id="student-material-overview-${material.materialId}">

                                                    <div class="material-overview">

                                                        <h5 class="mb-3">
                                                            <c:out value="${material.title}" />
                                                        </h5>

                                                        <c:if test="${not empty material.description}">
                                                            <div class="material-description mb-3">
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
<c:if test="${question.topicId eq topic.topicId
             and not empty question.dueDate
             and question.dueDate ge currentDateTime}">
             
        <a href="${pageContext.request.contextPath}/question/student/detail/${question.questionId}"
           class="text-decoration-none text-dark">

            <div class="cw-item-card">

                <div class="cw-item-left">

                    <div class="cw-item-icon">
                        <i class="bi bi-patch-question"></i>
                    </div>

                    <div class="min-w-0">

                        <div class="cw-item-title">
                            <c:out value="${question.title}" />
                        </div>

                        <c:if test="${not empty question.instructions}">
                            <div class="cw-item-desc">
                                <c:out value="${question.instructions}" />
                            </div>
                        </c:if>

                    </div>
                </div>

                <div class="cw-item-meta">

                    <span>
                        <i class="bi bi-ui-checks me-1"></i>

                        <c:choose>
                            <c:when test="${question.questionType eq 'MULTIPLE_CHOICE'}">
                                Multiple Choice
                            </c:when>
                            <c:otherwise>
                                Short Answer
                            </c:otherwise>
                        </c:choose>
                    </span>

                    <span>
                        <i class="bi bi-star me-1"></i>
                        <c:out value="${question.points}" /> pts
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

            </div>

        </a>

    </c:if>
</c:forEach>
                                    </div>

                                </div>
                            </c:forEach>

                            <!-- Assignments & Materials without Topic -->
                            <c:set var="hasOtherItems" value="false" />
                            <c:forEach var="assignment" items="${assignments}">
                                <c:if test="${empty assignment.topicId}">
                                    <c:set var="hasOtherItems" value="true" />
                                </c:if>
                            </c:forEach>
                            <c:forEach var="material" items="${materials}">
                                <c:if test="${empty material.topicId}">
                                    <c:set var="hasOtherItems" value="true" />
                                </c:if>
                            </c:forEach>
                            <c:forEach var="question" items="${questionList}">
    <c:if test="${empty question.topicId}">
        <c:set var="hasOtherItems" value="true" />
    </c:if>
</c:forEach>

                            <c:if test="${hasOtherItems}">
                                <div class="topic-section">

                                    <div class="topic-header"
                                         data-bs-toggle="collapse"
                                         data-bs-target="#topic-other"
                                         aria-expanded="true">

                                        <div class="topic-icon">
                                            <i class="bi bi-folder2-open"></i>
                                        </div>

                                        <div class="topic-name">
                                            No Topic
                                        </div>

                                        <i class="bi bi-chevron-down topic-arrow"></i>
                                    </div>

                                    <div class="collapse show" id="topic-other">

                                        <!-- Assignments without Topic -->
                                        <c:forEach var="assignment" items="${assignments}">
                                            <c:if test="${empty assignment.topicId}">

                                                <a href="${pageContext.request.contextPath}/assignment/student/detail/${assignment.assignmentId}"
                                                   class="text-decoration-none text-dark">

                                                    <div class="cw-item-card">
                                                        <div class="cw-item-left">
                                                            <div class="cw-item-icon">
                                                                <i class="bi bi-journal-text"></i>
                                                            </div>

                                                            <div class="min-w-0">
                                                                <div class="cw-item-title">
                                                                    <c:out value="${assignment.title}" />
                                                                </div>
                                                                <c:if test="${not empty assignment.instruction}">
                                                                    <div class="cw-item-desc">
                                                                        <c:out value="${assignment.instruction}" />
                                                                    </div>
                                                                </c:if>
                                                            </div>
                                                        </div>

                                                        <div class="cw-item-meta">
                                                            <span>
                                                                <i class="bi bi-star me-1"></i>
                                                                <c:out value="${assignment.points}" /> pts
                                                            </span>

                                                            <span>
                                                                <i class="bi bi-calendar3 me-1"></i>
                                                                Due:
                                                                <c:choose>
                                                                    <c:when test="${not empty assignment.dueDate}">
                                                                        <c:out value="${assignment.dueDate}" />
                                                                    </c:when>
                                                                    <c:otherwise>
                                                                        No due date
                                                                    </c:otherwise>
                                                                </c:choose>
                                                            </span>
                                                        </div>
                                                    </div>

                                                </a>

                                            </c:if>
                                        </c:forEach>

                                        <!-- Materials without Topic -->
                                        <c:forEach var="material" items="${materials}">
                                            <c:if test="${empty material.topicId}">

                                                <!-- Material Row -->
                                                <button type="button"
                                                        class="cw-item-card material-toggle-btn"
                                                        data-bs-toggle="collapse"
                                                        data-bs-target="#student-material-overview-${material.materialId}"
                                                        aria-expanded="false"
                                                        aria-controls="student-material-overview-${material.materialId}">

                                                    <div class="cw-item-left">
                                                        <div class="cw-item-icon">
                                                            <i class="bi bi-file-earmark"></i>
                                                        </div>

                                                        <div class="min-w-0">
                                                            <div class="cw-item-title">
                                                                <c:out value="${material.title}" />
                                                            </div>
                                                            <c:if test="${not empty material.description}">
                                                                <div class="cw-item-desc">
                                                                    <c:out value="${material.description}" />
                                                                </div>
                                                            </c:if>
                                                        </div>
                                                    </div>

                                                    <div class="cw-item-meta">
                                                        <span>
                                                            <i class="bi bi-folder2-open me-1"></i>
                                                            Material
                                                        </span>
                                                    </div>
                                                </button>

                                                <!-- Material Overview -->
                                                <div class="collapse"
                                                     id="student-material-overview-${material.materialId}">

                                                    <div class="material-overview">

                                                        <h5 class="mb-3">
                                                            <c:out value="${material.title}" />
                                                        </h5>

                                                        <c:if test="${not empty material.description}">
                                                            <div class="material-description mb-3">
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

        <a href="${pageContext.request.contextPath}/question/student/detail/${question.questionId}"
           class="text-decoration-none text-dark">

            <div class="cw-item-card">

                <div class="cw-item-left">

                    <div class="cw-item-icon">
                        <i class="bi bi-patch-question"></i>
                    </div>

                    <div class="min-w-0">

                        <div class="cw-item-title">
                            <c:out value="${question.title}" />
                        </div>

                        <c:if test="${not empty question.instructions}">
                            <div class="cw-item-desc">
                                <c:out value="${question.instructions}" />
                            </div>
                        </c:if>

                    </div>
                </div>

                <div class="cw-item-meta">

                    <span>
                        <i class="bi bi-ui-checks me-1"></i>

                        <c:choose>
                            <c:when test="${question.questionType eq 'MULTIPLE_CHOICE'}">
                                Multiple Choice
                            </c:when>
                            <c:otherwise>
                                Short Answer
                            </c:otherwise>
                        </c:choose>
                    </span>

                    <span>
                        <i class="bi bi-star me-1"></i>
                        <c:out value="${question.points}" /> pts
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

            </div>

        </a>

    </c:if>
</c:forEach>
                                    </div>

                                </div>
                            </c:if>

                        </c:when>

                        <c:otherwise>
                            <div class="empty-classwork text-center">
                                <i class="bi bi-journal-plus"></i>

                                <h5 class="mt-3 text-dark fw-normal">
                                    This is where you'll see classwork
                                </h5>

                                <p class="text-muted mb-0 small">
                                    Your teacher hasn't added any classwork yet.
                                </p>
                            </div>
                        </c:otherwise>
                    </c:choose>

                </div>
            </div>

        </main>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>