<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Dashboard | Classroom</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
        href="${pageContext.request.contextPath}/resources/css/public.css">

    <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
        .class-list-section {
            margin-top: 24px;
        }

        .class-list-section h2 {
            margin-bottom: 18px;
            font-size: 1.3rem;
            font-weight: 600;
            color: #202124;
        }

        .class-list-container {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(290px, 1fr));
            gap: 20px;
            align-items: stretch;
        }

        /* Student / Teacher ခွဲခြားမနေဘဲ card အားလုံး တစ်ညီတညွတ်တည်း */
        .class-card-wrapper {
            display: flex;
            flex-direction: column;
            justify-content: space-between;
            height: 100%;
            min-height: 235px;
            background: #ffffff;
            border: 1px solid #e0e3e7;
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 1px 4px rgba(0, 0, 0, 0.04);
            transition: transform 0.2s ease, box-shadow 0.2s ease, border-color 0.2s ease;
        }

        .class-card-wrapper:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 16px rgba(0, 0, 0, 0.07);
            border-color: #c6dafc;
        }

        .class-card {
            flex: 1;
            display: flex;
            flex-direction: column;
            text-decoration: none;
            color: inherit;
        }

        .class-card-header {
            padding: 16px 20px;
            background: #1a73e8;
            color: #ffffff;
        }

        .class-card-header h3 {
            margin: 0;
            font-size: 1.1rem;
            font-weight: 600;
            line-height: 1.35;
            color: #ffffff;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }

        .class-card-body {
            flex: 1;
            padding: 16px 20px;
            background: #ffffff;
            display: flex;
            flex-direction: column;
            gap: 6px;
        }

        .class-card-body p {
            margin: 0;
            font-size: 0.9rem;
            line-height: 1.45;
            color: #3c4043;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }

        .class-card-body strong {
            color: #202124;
            font-weight: 600;
        }

        /* Footer ကို Student / Teacher နှစ်မျိုးလုံး အမြင့်နဲ့ နေရာ တူညီစေရန် */
        .class-card-footer {
            display: flex;
            justify-content: space-between;
            align-items: center;
            min-height: 52px;
            padding: 10px 16px;
            background: #f8f9fa;
            border-top: 1px solid #eceff1;
            gap: 8px;
        }

        .class-role-badge {
            display: inline-flex;
            align-items: center;
            padding: 4px 10px;
            border-radius: 999px;
            background: #e8f0fe;
            color: #1967d2;
            font-size: 0.78rem;
            font-weight: 600;
        }

        .class-card-actions {
            display: flex;
            align-items: center;
            gap: 8px;
            margin-left: auto;
        }

        .class-card-actions form {
            margin: 0;
        }

        .edit-class-btn,
        .archive-class-btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            gap: 5px;
            padding: 6px 11px;
            border-radius: 6px;
            font-size: 0.82rem;
            font-weight: 500;
            text-decoration: none;
            cursor: pointer;
            transition: background-color 0.2s ease, border-color 0.2s ease;
        }

        .edit-class-btn {
            background: #ffffff;
            color: #1967d2;
            border: 1px solid #d2e3fc;
        }

        .archive-class-btn {
            background: #ffffff;
            color: #c62828;
            border: 1px solid #fad2cf;
        }

        .edit-class-btn:hover {
            background: #e8f0fe;
        }

        .archive-class-btn:hover {
            background: #fce8e6;
        }

        .empty-class-message {
            grid-column: 1 / -1;
            text-align: center;
            padding: 40px 20px;
            background: #ffffff;
            border: 1px dashed #dadce0;
            border-radius: 12px;
            color: #5f6368;
        }
        .edit-class-btn,
.archive-class-btn {
    font-family: inherit;
    line-height: normal;
}
    </style>

</head>

<body class="dashboard-body">

    <!-- Dashboard Header -->
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <!-- Dashboard Layout -->
    <div class="dashboard-layout">

        <!-- Sidebar -->
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <!-- Main Content -->
        <main class="dashboard-main">

            <section class="dashboard-section">

                <h1>Welcome to Classroom!</h1>

                <p>
                    Hello, ${sessionScope.loginUser.name}
                </p>

                <p>
                    Manage your classrooms, assignments and learning
                    activities in one place.
                </p>

                <!-- CLASS LIST -->
                <div class="class-list-section">

                    <h2>My Classes</h2>

                    <div class="class-list-container">

                        <c:choose>

                            <c:when test="${not empty classList}">

                                <c:forEach var="member" items="${classList}">

                                    <div class="class-card-wrapper">

                                        <!-- Class Card -->
                                        <a href="${pageContext.request.contextPath}/classroom/${member.classroom.classroomId}"
                                           class="class-card">

                                            <div class="class-card-header">

                                                <h3>
                                                    <c:out value="${member.classroom.name}" />
                                                </h3>

                                            </div>

                                            <div class="class-card-body">

                                                <p>
                                                    <strong>Section:</strong>
                                                    <c:out value="${member.classroom.section}" />
                                                </p>

                                                <p>
                                                    <strong>Subject:</strong>
                                                    <c:out value="${member.classroom.subject}" />
                                                </p>

                                                <p>
                                                    <strong>Room:</strong>
                                                    <c:out value="${member.classroom.room}" />
                                                </p>

                                            </div>

                                        </a>

                                        <!-- Class Card Footer -->
                                        <div class="class-card-footer">

                                            <span class="class-role-badge">
                                                <c:out value="${member.memberRole}" />
                                            </span>

                                            <!-- Owner Actions Only -->
                                            <c:if test="${member.classroom.user.userId == sessionScope.loginUser.userId}">

                                                <div class="class-card-actions">

                                                   <!-- Edit Class -->
<button type="button"
        class="edit-class-btn"
        onclick="openEditClassModal(this)"
        data-id="<c:out value='${member.classroom.classroomId}'/>"
        data-name="<c:out value='${member.classroom.name}'/>"
        data-section="<c:out value='${member.classroom.section}'/>"
        data-subject="<c:out value='${member.classroom.subject}'/>"
        data-room="<c:out value='${member.classroom.room}'/>"
        data-description="<c:out value='${member.classroom.description}'/>">

    <i class="bi bi-pencil-square"></i>
    Edit
</button>
                                                    <!-- Archive Class -->
                                                    <form action="${pageContext.request.contextPath}/archive-class/${member.classroom.classroomId}"
                                                          method="post"
                                                          onsubmit="return confirm('Are you sure you want to archive this class?');">

                                                        <button type="submit" class="archive-class-btn">

                                                            <i class="bi bi-archive"></i>
                                                            Archive

                                                        </button>

                                                    </form>

                                                </div>

                                            </c:if>

                                        </div>

                                    </div>

                                </c:forEach>

                            </c:when>

                            <c:otherwise>

                                <div class="empty-class-message">

                                    <h3>No classes yet</h3>

                                    <p>
                                        Create a class or join an existing class
                                        to get started.
                                    </p>

                                </div>

                            </c:otherwise>

                        </c:choose>

                    </div>

                </div>

            </section>

        </main>

    </div>

    <!-- CREATE CLASS MODAL -->
    <div id="createClassModal"
         class="create-class-modal">

        <div class="create-class-modal-content">

            <div class="create-class-modal-header">

                <h2>Create Class</h2>

                <button type="button"
                        class="create-class-close"
                        onclick="closeCreateClassModal()">

                    &times;

                </button>

            </div>

            <c:if test="${not empty error}">

                <div class="create-class-error">

                    <c:out value="${error}" />

                </div>

            </c:if>

            <form action="${pageContext.request.contextPath}/create-class"
                  method="post">

                <div class="create-class-form-group">

                    <label for="name">Class Name</label>

                    <input type="text"
                           id="name"
                           name="name"
                           maxlength="150"
                           value="<c:out value='${classroom.name}'/>"
                           required>

                </div>

                <div class="create-class-form-group">

                    <label for="section">Section</label>

                    <input type="text"
                           id="section"
                           name="section"
                           maxlength="100"
                           value="<c:out value='${classroom.section}'/>">

                </div>

                <div class="create-class-form-group">

                    <label for="subject">Subject</label>

                    <input type="text"
                           id="subject"
                           name="subject"
                           maxlength="100"
                           value="<c:out value='${classroom.subject}'/>">

                </div>

                <div class="create-class-form-group">

                    <label for="room">Room</label>

                    <input type="text"
                           id="room"
                           name="room"
                           maxlength="100"
                           value="<c:out value='${classroom.room}'/>">

                </div>

                <div class="create-class-form-group">

                    <label for="description">Description</label>

                    <textarea id="description"
                              name="description"
                              rows="4"><c:out value="${classroom.description}"/></textarea>

                </div>

                <div class="create-class-actions">

                    <button type="button"
                            class="create-class-cancel"
                            onclick="closeCreateClassModal()">

                        Cancel

                    </button>

                    <button type="submit"
                            class="create-class-submit">

                        Create

                    </button>

                </div>

            </form>

        </div>

    </div>

    <!-- JOIN CLASS MODAL -->
    <div id="joinClassModal"
         class="create-class-modal">

        <div class="create-class-modal-content">

            <div class="create-class-modal-header">

                <h2>Join Class</h2>

                <button type="button"
                        class="create-class-close"
                        onclick="closeJoinClassModal()">

                    &times;

                </button>

            </div>

            <c:if test="${not empty error}">

                <div class="create-class-error">

                    <c:out value="${error}" />

                </div>

            </c:if>

            <form action="${pageContext.request.contextPath}/join-class"
                  method="post">

                <div class="create-class-form-group">

                    <label for="classCode">Class Code</label>

                    <input type="text"
                           id="classCode"
                           name="classCode"
                           placeholder="Enter class code"
                           maxlength="50"
                           required>

                </div>

                <div class="create-class-actions">

                    <button type="button"
                            class="create-class-cancel"
                            onclick="closeJoinClassModal()">

                        Cancel

                    </button>

                    <button type="submit"
                            class="create-class-submit">

                        Join

                    </button>

                </div>

            </form>

        </div>

    </div>
<!-- EDIT CLASS MODAL -->
<div id="editClassModal" class="create-class-modal">

    <div class="create-class-modal-content">

        <div class="create-class-modal-header">

            <h2>Edit Class</h2>

            <button type="button"
                    class="create-class-close"
                    onclick="closeEditClassModal()">
                &times;
            </button>

        </div>

        <form id="editClassForm"
              method="post">

            <div class="create-class-form-group">
                <label for="editName">Class Name</label>

                <input type="text"
                       id="editName"
                       name="name"
                       maxlength="150"
                       required>
            </div>

            <div class="create-class-form-group">
                <label for="editSection">Section</label>

                <input type="text"
                       id="editSection"
                       name="section"
                       maxlength="100">
            </div>

            <div class="create-class-form-group">
                <label for="editSubject">Subject</label>

                <input type="text"
                       id="editSubject"
                       name="subject"
                       maxlength="100">
            </div>

            <div class="create-class-form-group">
                <label for="editRoom">Room</label>

                <input type="text"
                       id="editRoom"
                       name="room"
                       maxlength="100">
            </div>

            <div class="create-class-form-group">
                <label for="editDescription">Description</label>

                <textarea id="editDescription"
                          name="description"
                          rows="4"></textarea>
            </div>

            <div class="create-class-actions">

                <button type="button"
                        class="create-class-cancel"
                        onclick="closeEditClassModal()">
                    Cancel
                </button>

                <button type="submit"
                        class="create-class-submit">
                    Save Changes
                </button>

            </div>

        </form>

    </div>

</div>
    <script>

        function openCreateClassModal() {
            document.getElementById("createClassModal")
                    .classList.add("show");
        }

        function closeCreateClassModal() {
            document.getElementById("createClassModal")
                    .classList.remove("show");
        }

        document.getElementById("createClassModal")
            .addEventListener("click", function(event) {
                if (event.target === this) {
                    closeCreateClassModal();
                }
            });

        function openJoinClassModal() {
            document.getElementById("joinClassModal")
                    .classList.add("show");
        }

        function closeJoinClassModal() {
            document.getElementById("joinClassModal")
                    .classList.remove("show");
        }

        document.getElementById("joinClassModal")
            .addEventListener("click", function(event) {
                if (event.target === this) {
                    closeJoinClassModal();
                }
            });

        // Reopen modal when validation error occurs
        window.addEventListener("DOMContentLoaded", function() {

            const shouldOpenCreate = "${openCreateModal}";
            const shouldOpenJoin = "${openJoinModal}";

            if (shouldOpenCreate === "true") {
                openCreateClassModal();
            }

            if (shouldOpenJoin === "true") {
                openJoinClassModal();
            }

        });
        
        function openEditClassModal(button) {

            console.log("Edit button clicked");

            const modal = document.getElementById("editClassModal");

            console.log("Modal:", modal);

            const form = document.getElementById("editClassForm");

            const classroomId = button.dataset.id;

            form.action = "${pageContext.request.contextPath}/edit-class/" + classroomId;

            document.getElementById("editName").value = button.dataset.name || "";
            document.getElementById("editSection").value = button.dataset.section || "";
            document.getElementById("editSubject").value = button.dataset.subject || "";
            document.getElementById("editRoom").value = button.dataset.room || "";
            document.getElementById("editDescription").value = button.dataset.description || "";

            modal.classList.add("show");
        }
        function closeEditClassModal() {

            const modal = document.getElementById("editClassModal");

            modal.classList.remove("show");
        }
    </script>

</body>

</html>