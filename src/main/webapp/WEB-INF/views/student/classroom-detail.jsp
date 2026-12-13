<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${classroom.name} - Google Classroom</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
          <link rel="stylesheet"
      href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>
      .top-navbar {
            min-height: 64px;
            z-index: 1020;
        }

     

        .classroom-banner {
            background: linear-gradient(135deg, #1a73e8 0%, #174ea6 100%);
            min-height: 190px;
            display: flex;
            flex-direction: column;
            justify-content: flex-end;
            box-shadow: 0 1px 3px rgba(0, 0, 0, 0.12);
        }

        .classroom-banner h1 {
            font-size: 2rem;
            font-weight: 600;
            margin-bottom: 4px;
        }

        .classroom-banner h5 {
            font-weight: 400;
            opacity: 0.95;
            margin-bottom: 2px;
        }

        .gc-card {
            border: 1px solid #dadce0;
            border-radius: 8px;
            background-color: #ffffff;
        }

       .announce-card {
    cursor: default;
    transition: box-shadow 0.2s ease;
}

        .announce-card:hover {
            box-shadow: 0 2px 8px rgba(60, 64, 67, 0.15);
            border-color: #c6c6c6;
        }

        .announce-avatar {
            width: 38px;
            height: 38px;
            border-radius: 50%;
            background-color: #1a73e8;
            color: #ffffff;
            font-weight: 600;
            display: flex;
            align-items: center;
            justify-content: center;
            flex-shrink: 0;
        }

        .empty-stream-box {
            border: 1px dashed #dadce0;
            border-radius: 8px;
            background-color: #ffffff;
        }
        
.announcement-list {
    display: flex;
    flex-direction: column;
    gap: 16px;
}

.announce-card {
    border: 1px solid #dadce0;
    border-radius: 8px;
    background: #fff;
    padding: 20px;
    transition: box-shadow 0.2s ease;
}

.announce-card:hover {
    box-shadow: 0 2px 8px rgba(60, 64, 67, 0.15);
}

.announce-header {
    display: flex;
    align-items: center;
    gap: 12px;
    margin-bottom: 16px;
}

.announce-info {
    flex: 1;
}

.announce-title {
    font-size: 17px;
    font-weight: 600;
    color: #202124;
    margin-bottom: 8px;
}

.announce-content {
    color: #3c4043;
    white-space: pre-wrap;
    overflow-wrap: anywhere;
}

.attachment-list {
    display: flex;
    flex-direction: column;
    gap: 8px;
    margin-top: 16px;
}

.attachment-item {
    display: flex;
    align-items: center;
    gap: 10px;
    border: 1px solid #dadce0;
    border-radius: 6px;
    padding: 12px;
    color: #3c4043;
    background: #fff;
}

.attachment-item:hover {
    background: #f8f9fa;
}

.attachment-name {
    font-size: 14px;
    font-weight: 500;
    overflow-wrap: anywhere;
}
.announce-header .dropdown {
    margin-left: auto;
}

.announce-header .dropdown .btn {
    width: 36px;
    height: 36px;
    display: flex;
    align-items: center;
    justify-content: center;
    border: none;
}

.announce-header .dropdown-menu {
    min-width: 140px;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
}

/* Comment Section */
.comment-section {
    border-top: 1px solid #dadce0;
    margin-top: 20px;
    padding-top: 16px;
}

.comment-title {
    font-size: 14px;
    font-weight: 600;
    color: #5f6368;
    margin-bottom: 14px;
}

.comment-item {
    display: flex;
    gap: 10px;
    margin-bottom: 14px;
}

.comment-avatar {
    width: 32px;
    height: 32px;
    border-radius: 50%;
    background: #e8f0fe;
    color: #1a73e8;
    display: flex;
    align-items: center;
    justify-content: center;
    flex-shrink: 0;
}

.comment-body {
    flex: 1;
    min-width: 0;
    background: #f8f9fa;
    border-radius: 8px;
    padding: 10px 12px;
}

.comment-user {
    font-size: 13px;
    font-weight: 600;
    color: #202124;
}

.comment-content {
    font-size: 14px;
    color: #3c4043;
    white-space: pre-wrap;
    overflow-wrap: anywhere;
    margin-top: 4px;
}

.comment-actions {
    display: flex;
    gap: 12px;
    margin-top: 8px;
}

.comment-actions button {
    border: none;
    background: none;
    padding: 0;
    font-size: 12px;
    color: #5f6368;
}

.comment-actions button:hover {
    color: #1a73e8;
}

.comment-input-area {
    display: flex;
    gap: 10px;
    margin-top: 16px;
}

.comment-input-area textarea {
    resize: vertical;
    min-height: 40px;
    font-size: 14px;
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

            <!-- Classroom Tabs -->
 <!-- Student Classroom Header -->
<jsp:include page="/WEB-INF/views/fragment/student-classroom-header.jsp">
    <jsp:param name="activeTab" value="stream" />
</jsp:include>

            <!-- Classroom Content -->
            <div class="container py-4">

                <!-- Classroom Banner -->
                <div class="classroom-banner p-4 rounded-3 text-white">

                    <h1>
                        <c:out value="${classroom.name}" />
                    </h1>

                    <h5>
                        <c:out value="${classroom.section}" />
                    </h5>

                    <p class="mb-0">
                        <c:out value="${classroom.subject}" />
                    </p>

                </div>


                <!-- Stream Content -->
                <div class="row g-4 mt-1">

                    <!-- Left Column -->
                    <div class="col-md-4 col-lg-3">

                        <!-- Upcoming Card -->
                       <!-- Upcoming Card -->
<div class="card gc-card shadow-sm">
    <div class="card-body">

        <h6 class="fw-semibold text-secondary mb-3">
            Upcoming
        </h6>

        <c:choose>
            <c:when test="${not empty upcomingAssignments}">

                <c:forEach var="assignment"
                           items="${upcomingAssignments}">

                    <!-- Assignment Item (Not Clickable) -->
                    <div class="d-flex align-items-start gap-2 mb-3">

                        <div class="text-primary">
                            <i class="bi bi-file-earmark-text fs-5"></i>
                        </div>

                        <div class="flex-grow-1">

                            <div class="fw-semibold text-dark small">
                                <c:out value="${assignment.title}" />
                            </div>

                            <small class="text-muted">
                                Due:
                                <c:out value="${assignment.dueDate}" />
                            </small>

                        </div>

                    </div>

                </c:forEach>

            </c:when>

            <c:otherwise>

                <p class="text-muted small mb-0">
                    No work due soon
                </p>

            </c:otherwise>
        </c:choose>

        <hr class="my-3">

        <div class="text-end">
          <a href="${pageContext.request.contextPath}/assignment/student/list/${classroom.classroomId}?tab=assigned">
    View all
</a>
        </div>

    </div>
</div>

                    </div>


                    <!-- Main Stream -->
                    <div class="col-md-8 col-lg-9">

                       

<button type="button"
        class="btn btn-primary new-announcement-btn mb-3"
        data-bs-toggle="modal"
        data-bs-target="#announcementModal">
    + New announcement
</button>


<c:choose>

    <c:when test="${not empty announcements}">

        <div class="announcement-list">

            <c:forEach var="announcement" items="${announcements}">

                <div class="announce-card">

                    <!-- Announcement Header -->
                    <div class="announce-header">

                        <div class="announce-avatar">👤</div>

                        <div class="announce-info">

                            <div class="fw-semibold">
<c:out value="${announcement.userName}" />
                            </div>

                            <small class="text-muted">
                                <c:out value="${announcement.createdAt}" />
                            </small>

                        </div>

                        <!-- Three Dot Menu -->
<c:if test="${announcement.userId eq member.user.userId}">
                            <div class="dropdown">

                                <button type="button"
                                        class="btn btn-light btn-sm rounded-circle"
                                        data-bs-toggle="dropdown"
                                        aria-expanded="false"
                                        title="More options">

                                    <i class="bi bi-three-dots-vertical"></i>

                                </button>

                                <ul class="dropdown-menu dropdown-menu-end">

                                    <li>
                                        <button type="button"
                                                class="dropdown-item edit-announcement-btn">
                                            <i class="bi bi-pencil me-2"></i>
                                            Edit
                                        </button>
                                    </li>

                                    <li>
                                        <button type="button"
                                                class="dropdown-item text-danger delete-announcement-btn">
                                            <i class="bi bi-trash me-2"></i>
                                            Delete
                                        </button>
                                    </li>

                                </ul>

                            </div>

                        </c:if>

                    </div>

                    <!-- Announcement Title -->
                    <div class="announce-title">
                        <c:out value="${announcement.title}" />
                    </div>

                    <!-- Announcement Content -->
                    <div class="announce-content">
                        <c:out value="${announcement.content}" />
                    </div>

                    <!-- Attachments -->
                    <c:if test="${not empty announcement.attachments}">

                        <div class="attachment-list">

                            <c:forEach var="attachment"
                                       items="${announcement.attachments}">

                                <a href="${pageContext.request.contextPath}${attachment.filePath}"
                                   target="_blank"
                                   class="attachment-item text-decoration-none">

                                    <span>📎</span>

                                    <span class="attachment-name">
                                        <c:out value="${attachment.fileName}" />
                                    </span>

                                    <span class="ms-auto text-primary">
                                        <i class="bi bi-box-arrow-up-right"></i>
                                    </span>

                                </a>

                            </c:forEach>

                        </div>

                    </c:if>
                    
                    
<!-- Comment Section -->
<div class="comment-section">

    <div class="comment-title">
        <i class="bi bi-chat-left-text me-2"></i>
        Comments
        (<c:out value="${announcement.comments.size()}" />)
    </div>

    <!-- Comment List -->
    <c:forEach var="comment" items="${announcement.comments}">

        <div class="comment-item">

            <div class="comment-avatar">
                <i class="bi bi-person-fill"></i>
            </div>

            <div class="comment-body">

                <div class="d-flex justify-content-between align-items-start">

                    <div>
                        <div class="comment-user">
                            <c:out value="${comment.userName}" />
                        </div>

                        <small class="text-muted">
                            <c:out value="${comment.createdAt}" />
                        </small>
                    </div>

                    <!-- Only Comment Owner Can Edit/Delete -->
                    <c:if test="${comment.userId eq member.user.userId}">

                        <div class="dropdown">

                            <button type="button"
                                    class="btn btn-sm"
                                    data-bs-toggle="dropdown">
                                <i class="bi bi-three-dots-vertical"></i>
                            </button>

                            <ul class="dropdown-menu dropdown-menu-end">

                                <li>
                                    <button type="button"
                                            class="dropdown-item edit-comment-btn">
                                        <i class="bi bi-pencil me-2"></i>
                                        Edit
                                    </button>
                                </li>

                                <li>
                                    <button type="button"
                                            class="dropdown-item text-danger delete-comment-btn">
                                        <i class="bi bi-trash me-2"></i>
                                        Delete
                                    </button>
                                </li>

                            </ul>

                        </div>

                    </c:if>

                </div>

                <div class="comment-content">
                    <c:out value="${comment.content}" />
                </div>

                <!-- Edit Comment Form -->
                <c:if test="${comment.userId eq member.user.userId}">

                    <form action="${pageContext.request.contextPath}/comment/update"
                          method="post"
                          class="edit-comment-form d-none mt-2">

                        <input type="hidden"
                               name="commentId"
                               value="${comment.commentId}">

                        <input type="hidden"
                               name="classroomId"
                               value="${classroom.classroomId}">

                        <textarea name="content"
                                  class="form-control mb-2"
                                  rows="2"
                                  required><c:out value="${comment.content}" /></textarea>

                        <button type="submit"
                                class="btn btn-primary btn-sm">
                            Save
                        </button>

                        <button type="button"
                                class="btn btn-secondary btn-sm cancel-edit-comment">
                            Cancel
                        </button>

                    </form>

                </c:if>

                <!-- Delete Comment Form -->
                <c:if test="${comment.userId eq member.user.userId}">

                    <form action="${pageContext.request.contextPath}/comment/delete"
                          method="post"
                          class="delete-comment-form d-none">

                        <input type="hidden"
                               name="commentId"
                               value="${comment.commentId}">

                        <input type="hidden"
                               name="classroomId"
                               value="${classroom.classroomId}">

                    </form>

                </c:if>

            </div>

        </div>

    </c:forEach>

    <!-- Create Comment Form -->
    <form action="${pageContext.request.contextPath}/comment/create"
          method="post"
          class="comment-input-area">

        <input type="hidden"
               name="announcementId"
               value="${announcement.announcementId}">

        <input type="hidden"
               name="classroomId"
               value="${classroom.classroomId}">

        <textarea name="content"
                  class="form-control"
                  rows="1"
                  placeholder="Add a class comment..."
                  required></textarea>

        <button type="submit"
                class="btn btn-primary btn-sm align-self-end">
            <i class="bi bi-send"></i>
        </button>

    </form>

</div>
                    
                    <!-- Hidden Announcement Data for Edit -->
<div class="announcement-edit-data d-none">

    <span class="edit-announcement-id">
        <c:out value="${announcement.announcementId}" />
    </span>

    <span class="edit-announcement-title">
        <c:out value="${announcement.title}" />
    </span>

    <span class="edit-announcement-content"><c:out value="${announcement.content}" /></span>

    <!-- Existing Attachments -->
    <c:forEach var="attachment" items="${announcement.attachments}">
        <div class="edit-attachment">
            <span class="edit-attachment-id">
                <c:out value="${attachment.attachmentId}" />
            </span>

            <span class="edit-attachment-name">
                <c:out value="${attachment.fileName}" />
            </span>
        </div>
    </c:forEach>

</div>

                </div>

            </c:forEach>

        </div>

    </c:when>

    <c:otherwise>

        <div class="empty-stream-box text-center text-muted py-5 px-3">
            <p class="mb-0">No announcements yet</p>
        </div>

    </c:otherwise>

</c:choose>



                    </div>

                </div>

            </div>

        </main>

    </div>
<!-- Announcement Modal -->
<div class="modal fade" id="announcementModal"
     tabindex="-1" aria-labelledby="announcementModalLabel"
     aria-hidden="true">

    <div class="modal-dialog modal-lg modal-dialog-centered">
        <div class="modal-content">

            <div class="modal-header">
                <h5 class="modal-title" id="announcementModalLabel">
                    Create announcement
                </h5>

                <button type="button" class="btn-close"
                        data-bs-dismiss="modal"
                        aria-label="Close">
                </button>
            </div>

            <div class="modal-body">

                <form action="${pageContext.request.contextPath}/announcement/create"
                      method="post"
                      enctype="multipart/form-data">

                    <input type="hidden" name="classroomId"
                           value="${classroom.classroomId}">

                    <div class="mb-3">
                        <label class="form-label">Title</label>
                        <input type="text"
                               class="form-control"
                               name="title"
                               placeholder="Enter announcement title"
                               required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Announcement</label>
                        <textarea class="form-control"
                                  name="content"
                                  rows="5"
                                  placeholder="Write your announcement..."
                                  required></textarea>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Attachments</label>
                        <input type="file"
                               class="form-control"
                               name="attachments"
                               multiple
                               accept=".txt,.pdf,.jpg,.jpeg,.png,.doc,.docx,.ppt,.pptx,.xls,.xlsx">
                    </div>

                    <div class="modal-footer px-0 pb-0">
                        <button type="button"
                                class="btn btn-secondary"
                                data-bs-dismiss="modal">
                            Cancel
                        </button>

                        <button type="submit" class="btn btn-primary">
                            Post
                        </button>
                    </div>

                </form>

            </div>
        </div>
    </div>
</div>

<!-- Edit Announcement Modal -->
<div class="modal fade" id="editAnnouncementModal"
     tabindex="-1"
     aria-labelledby="editAnnouncementModalLabel"
     aria-hidden="true">

    <div class="modal-dialog modal-lg modal-dialog-centered">
        <div class="modal-content">

            <div class="modal-header">
                <h5 class="modal-title" id="editAnnouncementModalLabel">
                    Edit announcement
                </h5>

                <button type="button"
                        class="btn-close"
                        data-bs-dismiss="modal"
                        aria-label="Close">
                </button>
            </div>

            <div class="modal-body">

                <form id="editAnnouncementForm"
                      action="${pageContext.request.contextPath}/announcement/update"
                      method="post"
                      enctype="multipart/form-data">

                    <input type="hidden"
                           name="announcementId"
                           id="editAnnouncementId">

                    <input type="hidden"
                           name="classroomId"
                           value="${classroom.classroomId}">

                    <!-- Title -->
                    <div class="mb-3">
                        <label class="form-label">Title</label>

                        <input type="text"
                               class="form-control"
                               name="title"
                               id="editAnnouncementTitle"
                               required>
                    </div>

                    <!-- Content -->
                    <div class="mb-3">
                        <label class="form-label">Announcement</label>

                        <textarea class="form-control"
                                  name="content"
                                  id="editAnnouncementContent"
                                  rows="5"
                                  required></textarea>
                    </div>

                    <!-- Existing Attachments -->
                    <div class="mb-3">
                        <label class="form-label">
                            Existing Attachments
                        </label>

                        <div id="existingAttachmentList"
                             class="list-group">
                        </div>

                        <small class="text-muted">
                            Select Remove to delete an existing attachment.
                        </small>
                    </div>

                    <!-- New Attachments -->
                    <div class="mb-3">
                        <label class="form-label">
                            Add New Attachments
                        </label>

                        <input type="file"
                               class="form-control"
                               name="attachments"
                               id="editAnnouncementAttachments"
                               multiple
                               accept=".txt,.pdf,.jpg,.jpeg,.png,.doc,.docx,.ppt,.pptx,.xls,.xlsx">
                    </div>

                    <!-- Footer -->
                    <div class="modal-footer px-0 pb-0">

                        <button type="button"
                                class="btn btn-secondary"
                                data-bs-dismiss="modal">
                            Cancel
                        </button>

                        <button type="submit"
                                class="btn btn-primary">
                            Save changes
                        </button>

                    </div>

                </form>

            </div>
        </div>
    </div>
</div>

<!-- Delete Announcement Form -->
<form id="deleteAnnouncementForm"
      action="${pageContext.request.contextPath}/announcement/delete"
      method="post"
      style="display: none;">

    <input type="hidden"
           name="announcementId"
           id="deleteAnnouncementId">

    <input type="hidden"
           name="classroomId"
           value="${classroom.classroomId}">

</form>

    <!-- Bootstrap JavaScript -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
    </script>
    <script>
document.addEventListener("DOMContentLoaded", function () {

    const editModalElement =
        document.getElementById("editAnnouncementModal");

    const editModal =
        new bootstrap.Modal(editModalElement);

    const editForm =
        document.getElementById("editAnnouncementForm");

    const announcementIdInput =
        document.getElementById("editAnnouncementId");

    const titleInput =
        document.getElementById("editAnnouncementTitle");

    const contentInput =
        document.getElementById("editAnnouncementContent");

    const attachmentList =
        document.getElementById("existingAttachmentList");

    const newAttachmentInput =
        document.getElementById("editAnnouncementAttachments");


    // Edit Button Click
    document.querySelectorAll(".edit-announcement-btn")
        .forEach(function (button) {

            button.addEventListener("click", function () {

                const card = button.closest(".announce-card");

                const data =
                    card.querySelector(".announcement-edit-data");

                // Get announcement information
                announcementIdInput.value =
                    data.querySelector(".edit-announcement-id").textContent.trim();

                titleInput.value =
                    data.querySelector(".edit-announcement-title").textContent.trim();

                contentInput.value =
                    data.querySelector(".edit-announcement-content").textContent;

                // Clear previous attachment list
                attachmentList.innerHTML = "";

                // Reset new file input
                newAttachmentInput.value = "";


                // Display existing attachments
                const existingAttachments =
                    data.querySelectorAll(".edit-attachment");

                if (existingAttachments.length === 0) {

                    const emptyMessage =
                        document.createElement("div");

                    emptyMessage.className =
                        "list-group-item text-muted";

                    emptyMessage.textContent =
                        "No existing attachments";

                    attachmentList.appendChild(emptyMessage);

                } else {

                    existingAttachments.forEach(function (attachment) {

                        const attachmentId =
                            attachment.querySelector(
                                ".edit-attachment-id"
                            ).textContent.trim();

                        const attachmentName =
                            attachment.querySelector(
                                ".edit-attachment-name"
                            ).textContent.trim();


                        const item =
                            document.createElement("div");

                        item.className =
                            "list-group-item d-flex align-items-center justify-content-between";


                        const name =
                            document.createElement("span");

                        name.textContent = "📎 " + attachmentName;


                        const label =
                            document.createElement("label");

                        label.className =
                            "form-check-label text-danger small";


                        const checkbox =
                            document.createElement("input");

                        checkbox.type = "checkbox";

                        checkbox.name = "removeAttachmentIds";

                        checkbox.value = attachmentId;

                        checkbox.className =
                            "form-check-input me-2";


                        label.appendChild(checkbox);

                        label.appendChild(
                            document.createTextNode("Remove")
                        );


                        item.appendChild(name);

                        item.appendChild(label);

                        attachmentList.appendChild(item);

                    });
                }

                // Open Edit Modal
                editModal.show();

            });

        });

});
</script>

<script>
document.addEventListener("DOMContentLoaded", function () {

    // Get Delete Form
    const deleteForm =
        document.getElementById("deleteAnnouncementForm");

    const deleteAnnouncementId =
        document.getElementById("deleteAnnouncementId");


    // Delete Button Click
    document.querySelectorAll(".delete-announcement-btn")
        .forEach(function (button) {

            button.addEventListener("click", function () {

                // Get announcement card
                const card = button.closest(".announce-card");

                // Get announcement data
                const data =
                    card.querySelector(".announcement-edit-data");

                const announcementId =
                    data.querySelector(".edit-announcement-id")
                         .textContent.trim();


                // Confirm before deleting
                const confirmDelete = confirm(
                    "Are you sure you want to delete this announcement?"
                );

                if (!confirmDelete) {
                    return;
                }

                // Set announcement ID
                deleteAnnouncementId.value = announcementId;

                // Submit Delete Form
                deleteForm.submit();

            });

        });

});
</script>

<script>
document.addEventListener("DOMContentLoaded", function () {

    // Edit Comment
    document.querySelectorAll(".edit-comment-btn")
        .forEach(function (button) {

            button.addEventListener("click", function () {

                const commentBody =
                    button.closest(".comment-body");

                const editForm =
                    commentBody.querySelector(".edit-comment-form");

                editForm.classList.remove("d-none");
            });
        });


    // Cancel Edit Comment
    document.querySelectorAll(".cancel-edit-comment")
        .forEach(function (button) {

            button.addEventListener("click", function () {

                const editForm =
                    button.closest(".edit-comment-form");

                editForm.classList.add("d-none");
            });
        });


    // Delete Comment
    document.querySelectorAll(".delete-comment-btn")
        .forEach(function (button) {

            button.addEventListener("click", function () {

                const commentBody =
                    button.closest(".comment-body");

                const deleteForm =
                    commentBody.querySelector(".delete-comment-form");

                const confirmDelete = confirm(
                    "Are you sure you want to delete this comment?"
                );

                if (!confirmDelete) {
                    return;
                }

                deleteForm.submit();
            });
        });

});
</script>
</body>
</html>
