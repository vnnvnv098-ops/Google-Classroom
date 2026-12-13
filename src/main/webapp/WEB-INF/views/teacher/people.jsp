<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title><c:out value="${classroom.name}" /> - People</title>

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

        .people-layout {
            max-width: 960px;
            margin: 0 auto;
        }

        .gc-panel {
            background: #ffffff;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            padding: 22px;
            margin-bottom: 20px;
        }

        .people-section-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 12px;
            padding-bottom: 14px;
            margin-bottom: 12px;
            border-bottom: 1px solid var(--gc-border);
        }

        .people-section-header h4 {
            color: var(--gc-blue);
            font-size: 1.2rem;
            font-weight: 500;
            margin: 0;
        }

        .people-count {
            color: var(--gc-muted);
            font-size: 0.875rem;
            font-weight: 500;
        }

        .person-row {
            display: flex;
            align-items: center;
            padding: 12px 10px;
            border-bottom: 1px solid #f1f3f4;
            border-radius: 6px;
            transition: background-color 0.15s ease;
        }

        .person-row:hover {
            background-color: #f8f9fa;
        }

        .person-row:last-child {
            border-bottom: none;
        }

        .person-avatar {
            width: 40px;
            height: 40px;
            min-width: 40px;
            border-radius: 50%;
            background-color: var(--gc-blue-soft);
            color: var(--gc-blue);
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 0.95rem;
            font-weight: 600;
            margin-right: 14px;
        }

        .student-avatar {
            background-color: #e6f4ea;
            color: #188038;
        }

        .person-name {
            font-size: 0.95rem;
            font-weight: 500;
            color: var(--gc-text);
            margin: 0;
        }

        .empty-state {
            padding: 28px 16px;
            text-align: center;
            color: var(--gc-muted);
            font-size: 0.9rem;
        }

        .empty-state i {
            font-size: 28px;
            color: var(--gc-muted);
            display: block;
            margin-bottom: 8px;
        }

        .invite-btn {
            display: inline-flex;
            align-items: center;
            gap: 8px;
            padding: 7px 14px;
            border: 1px solid var(--gc-blue);
            border-radius: 6px;
            background-color: #ffffff;
            color: var(--gc-blue);
            font-size: 0.875rem;
            font-weight: 500;
            text-decoration: none;
            transition: all 0.2s ease;
        }

        .invite-btn:hover {
            background-color: var(--gc-blue-soft);
            color: #174ea6;
        }

        @media (max-width: 576px) {
            .gc-panel {
                padding: 16px;
            }

            .invite-btn {
                padding: 6px 10px;
                font-size: 0.8rem;
            }
        }
        .invite-btn {
    display: inline-flex;
    align-items: center;
    gap: 8px;
    padding: 8px 16px;
    border: 1px solid #1a73e8;
    border-radius: 6px;
    background-color: #ffffff;
    color: #1a73e8;
    font-size: 14px;
    font-weight: 500;
    font-family: Arial, sans-serif;
    cursor: pointer;
    transition: all 0.2s ease;
}

.invite-btn:hover {
    background-color: #e8f0fe;
    color: #174ea6;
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

            <%-- Teacher Classroom Tabs --%>
            <jsp:include page="/WEB-INF/views/fragment/teacher-classroom-header.jsp">
                <jsp:param name="activeTab" value="people" />
            </jsp:include>

            <div class="container py-4">
                <div class="people-layout">
                
               
<!-- SUCCESS MESSAGE -->
<c:if test="${not empty successMessage}">
    <div class="alert alert-success alert-dismissible fade show"
         role="alert">

        ${successMessage}

        <c:if test="${not empty invitationLink}">
            <hr>
            <p class="mb-2">Invitation Link:</p>

            <div class="input-group">
                <input type="text"
                       class="form-control"
                       id="invitationLink"
                       value="${invitationLink}"
                       readonly>

                <button type="button"
                        class="btn btn-outline-primary"
                        onclick="copyInvitationLink()">
                    <i class="bi bi-clipboard"></i> Copy
                </button>
            </div>
        </c:if>

        <button type="button"
                class="btn-close"
                data-bs-dismiss="alert">
        </button>
    </div>
</c:if>

<!-- ERROR MESSAGE -->
<c:if test="${not empty errorMessage}">
    <div class="alert alert-danger alert-dismissible fade show"
         role="alert">

        ${errorMessage}

        <button type="button"
                class="btn-close"
                data-bs-dismiss="alert">
        </button>
    </div>
</c:if>

                    <%-- Teachers Section --%>
                    <div class="gc-panel">

                        <div class="people-section-header">
                            <h4>
                                <i class="bi bi-person-badge me-2"></i>Teachers
                            </h4>

                            <div class="d-flex align-items-center gap-3">
                                <span class="people-count">
                                    ${fn:length(teachers)}
                                    <c:choose>
                                        <c:when test="${fn:length(teachers) == 1}">
                                            teacher
                                        </c:when>
                                        <c:otherwise>
                                            teachers
                                        </c:otherwise>
                                    </c:choose>
                                </span>

                                <%-- Invite Button (Not Connected Yet) --%>
                                <button type="button"
        class="invite-btn"
        data-bs-toggle="modal"
        data-bs-target="#invitePeopleModal">
    <i class="bi bi-person-plus"></i>
    Invite people
</button>
                            </div>
                        </div>

                        <c:choose>
                            <c:when test="${not empty teachers}">
                                <c:forEach var="person" items="${teachers}">
                                    <div class="person-row">
                                        <div class="person-avatar">
                                            <c:choose>
                                             <c:when test="${not empty person.userName}">
    ${fn:toUpperCase(fn:substring(person.userName, 0, 1))}
</c:when>
                                                <c:otherwise>
                                                    ?
                                                </c:otherwise>
                                            </c:choose>
                                        </div>

                                        <p class="person-name">
<c:out value="${person.userName}" />                                        </p>
                                    </div>
                                </c:forEach>
                            </c:when>

                            <c:otherwise>
                                <div class="empty-state">
                                    <i class="bi bi-people"></i>
                                    No teachers found.
                                </div>
                            </c:otherwise>
                        </c:choose>

                    </div>

                    <%-- Students Section --%>
                    <div class="gc-panel">

                        <div class="people-section-header">
                            <h4>
                                <i class="bi bi-mortarboard me-2"></i>Students
                            </h4>

                            <span class="people-count">
                                ${fn:length(students)}
                                <c:choose>
                                    <c:when test="${fn:length(students) == 1}">
                                        student
                                    </c:when>
                                    <c:otherwise>
                                        students
                                    </c:otherwise>
                                </c:choose>
                            </span>
                        </div>

                        <c:choose>
                            <c:when test="${not empty students}">
                                <c:forEach var="person" items="${students}">
                                    <div class="person-row">
                                        <div class="person-avatar student-avatar">
                                            <c:choose>
<c:when test="${not empty person.userName}">
    ${fn:toUpperCase(fn:substring(person.userName, 0, 1))}
</c:when>                                                <c:otherwise>
                                                    ?
                                                </c:otherwise>
                                            </c:choose>
                                        </div>

                                        <p class="person-name">
<c:out value="${person.userName}" />                                        </p>
                                    </div>
                                </c:forEach>
                            </c:when>

                            <c:otherwise>
                                <div class="empty-state">
                                    <i class="bi bi-person"></i>
                                    No students have joined this class yet.
                                </div>
                            </c:otherwise>
                        </c:choose>

                    </div>

                </div>
                
<!-- Invite People Modal -->

<!-- Invite People Modal -->
<div class="modal fade" id="invitePeopleModal"
     tabindex="-1" aria-labelledby="invitePeopleModalLabel"
     aria-hidden="true">

    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">

            <div class="modal-header">
                <h5 class="modal-title" id="invitePeopleModalLabel">
                    Invite people
                </h5>

                <button type="button" class="btn-close"
                        data-bs-dismiss="modal"></button>
            </div>

            <div class="modal-body">

                <p class="text-muted mb-3">
                    Choose who you want to invite to this classroom.
                </p>

                <!-- Invite Student -->
                <div class="border rounded-3 p-3 mb-3">
                    <div class="d-flex align-items-center">

                        <div class="me-3 text-success fs-3">
                            <i class="bi bi-mortarboard"></i>
                        </div>

                        <div class="flex-grow-1">
                            <h6 class="mb-1">Invite Student</h6>
                            <small class="text-muted">
                                Invite students to join this classroom.
                            </small>
                        </div>

                        <button type="button"
                                class="btn btn-outline-primary btn-sm"
                                data-bs-dismiss="modal"
                                data-bs-toggle="modal"
                                data-bs-target="#inviteStudentModal">
                            Select
                        </button>

                    </div>
                </div>

                <!-- Invite Teacher -->
                <div class="border rounded-3 p-3">
                    <div class="d-flex align-items-center">

                        <div class="me-3 text-primary fs-3">
                            <i class="bi bi-person-workspace"></i>
                        </div>

                        <div class="flex-grow-1">
                            <h6 class="mb-1">Invite Teacher</h6>
                            <small class="text-muted">
                                Invite another teacher to this classroom.
                            </small>
                        </div>

                        <button type="button"
                                class="btn btn-outline-primary btn-sm"
                                data-bs-dismiss="modal"
                                data-bs-toggle="modal"
                                data-bs-target="#inviteTeacherModal">
                            Select
                        </button>

                    </div>
                </div>

            </div>
        </div>
    </div>
</div>


<!-- Invite Student Form Modal -->
<div class="modal fade" id="inviteStudentModal"
     tabindex="-1" aria-labelledby="inviteStudentModalLabel"
     aria-hidden="true">

    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">

            <form method="post"
                  action="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/invite">

                <div class="modal-header">
                    <h5 class="modal-title" id="inviteStudentModalLabel">
                        Invite Student
                    </h5>

                    <button type="button" class="btn-close"
                            data-bs-dismiss="modal"></button>
                </div>

                <div class="modal-body">

                    <input type="hidden"
                           name="invitationRole"
                           value="STUDENT">

                    <div class="mb-3">
                        <label class="form-label">Student Email</label>

                        <input type="email"
                               name="invitedEmail"
                               class="form-control"
                               placeholder="Enter student email"
                               required>
                    </div>

                    <small class="text-muted">
                        An invitation will be created for this student.
                    </small>

                </div>

                <div class="modal-footer">
                    <button type="button"
                            class="btn btn-secondary"
                            data-bs-dismiss="modal">
                        Cancel
                    </button>

                    <button type="submit" class="btn btn-primary">
                        Send Invitation
                    </button>
                </div>

            </form>

        </div>
    </div>
</div>


<!-- Invite Teacher Form Modal -->
<div class="modal fade" id="inviteTeacherModal"
     tabindex="-1" aria-labelledby="inviteTeacherModalLabel"
     aria-hidden="true">

    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">

            <form method="post"
                  action="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/invite">

                <div class="modal-header">
                    <h5 class="modal-title" id="inviteTeacherModalLabel">
                        Invite Teacher
                    </h5>

                    <button type="button" class="btn-close"
                            data-bs-dismiss="modal"></button>
                </div>

                <div class="modal-body">

                    <input type="hidden"
                           name="invitationRole"
                           value="TEACHER">

                    <div class="mb-3">
                        <label class="form-label">Teacher Email</label>

                        <input type="email"
                               name="invitedEmail"
                               class="form-control"
                               placeholder="Enter teacher email"
                               required>
                    </div>

                    <small class="text-muted">
                        An invitation will be created for this teacher.
                    </small>

                </div>

                <div class="modal-footer">
                    <button type="button"
                            class="btn btn-secondary"
                            data-bs-dismiss="modal">
                        Cancel
                    </button>

                    <button type="submit" class="btn btn-primary">
                        Send Invitation
                    </button>
                </div>

            </form>

        </div>
    </div>
</div>
           
            </div>

        </main>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>