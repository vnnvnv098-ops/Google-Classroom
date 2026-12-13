<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Material - ${classroom.name}</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;500&display=swap" rel="stylesheet">

    <style>
        :root {
            --gc-blue: #1a73e8;
            --gc-blue-hover: #1557b0;
            --gc-bg: #f8f9fa;
            --gc-input-bg: #f1f3f4;
            --gc-input-focus: #e8eaed;
            --gc-border: #dadce0;
            --gc-text: #3c4043;
            --gc-muted: #5f6368;
        }

        body {
            font-family: 'Roboto', -apple-system, BlinkMacSystemFont, sans-serif;
            background-color: var(--gc-bg);
            color: var(--gc-text);
            margin: 0;
            padding: 0;
        }

        /* Google Classroom Top Header */
        .gc-topbar {
            height: 64px;
            background: #ffffff;
            border-bottom: 1px solid var(--gc-border);
            position: sticky;
            top: 0;
            z-index: 1030;
            padding: 0 24px;
        }

        .gc-close-btn {
            width: 40px;
            height: 40px;
            border-radius: 50%;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            color: var(--gc-muted);
            text-decoration: none;
            transition: background 0.2s;
        }

        .gc-close-btn:hover {
            background-color: #f1f3f4;
            color: var(--gc-text);
        }

        .gc-material-icon {
            width: 36px;
            height: 36px;
            border-radius: 50%;
            background-color: #e8f0fe;
            color: var(--gc-blue);
            display: inline-flex;
            align-items: center;
            justify-content: center;
            font-size: 18px;
        }

        .gc-btn-post {
            background-color: var(--gc-blue);
            color: #ffffff;
            font-weight: 500;
            font-size: 14px;
            padding: 8px 24px;
            border-radius: 4px;
            border: none;
            transition: background 0.2s, box-shadow 0.2s;
        }

        .gc-btn-post:hover {
            background-color: var(--gc-blue-hover);
            color: #ffffff;
            box-shadow: 0 1px 2px 0 rgba(60,64,67,0.3), 0 1px 3px 1px rgba(60,64,67,0.15);
        }

        /* Layout */
        .gc-workspace {
            display: flex;
            min-height: calc(100vh - 64px);
        }

        .gc-main-pane {
            flex: 1;
            padding: 24px 32px;
            display: flex;
            justify-content: center;
        }

        .gc-main-container {
            width: 100%;
            max-width: 780px;
        }

        .gc-right-sidebar {
            width: 300px;
            background: #ffffff;
            border-left: 1px solid var(--gc-border);
            padding: 24px;
        }

        @media (max-width: 991.98px) {
            .gc-workspace {
                flex-direction: column;
            }
            .gc-right-sidebar {
                width: 100%;
                border-left: none;
                border-top: 1px solid var(--gc-border);
            }
            .gc-main-pane {
                padding: 16px;
            }
        }

        /* Cards */
        .gc-card {
            background: #ffffff;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            padding: 24px;
            margin-bottom: 20px;
        }

        /* Material Filled Inputs (Google Style) */
        .gc-field-group {
            background-color: var(--gc-input-bg);
            border-top-left-radius: 4px;
            border-top-right-radius: 4px;
            border-bottom: 1px solid #80868b;
            padding: 8px 16px 6px 16px;
            transition: background-color 0.2s, border-color 0.2s;
        }

        .gc-field-group:focus-within {
            background-color: var(--gc-input-focus);
            border-bottom: 2px solid var(--gc-blue);
            padding-bottom: 5px;
        }

        .gc-field-label {
            display: block;
            font-size: 12px;
            color: var(--gc-muted);
            margin-bottom: 2px;
            font-weight: 400;
        }

        .gc-field-group:focus-within .gc-field-label {
            color: var(--gc-blue);
        }

        .gc-input {
            width: 100%;
            border: none;
            background: transparent;
            outline: none;
            color: #202124;
            font-size: 15px;
            padding: 2px 0;
        }

        .gc-textarea {
            width: 100%;
            border: none;
            background: transparent;
            outline: none;
            color: #202124;
            font-size: 14px;
            resize: vertical;
            min-height: 110px;
        }

        /* Attach Action Buttons */
        .gc-attach-btn-wrap {
            display: flex;
            flex-direction: column;
            align-items: center;
            gap: 8px;
            cursor: pointer;
            background: none;
            border: none;
            color: var(--gc-text);
            font-size: 13px;
            font-weight: 500;
            padding: 8px 16px;
            border-radius: 8px;
            transition: background 0.15s;
        }

        .gc-attach-btn-wrap:hover {
            background-color: #f1f3f4;
        }

        .gc-attach-circle {
            width: 48px;
            height: 48px;
            border-radius: 50%;
            border: 1px solid var(--gc-border);
            background: #ffffff;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 20px;
            color: var(--gc-text);
            transition: box-shadow 0.2s;
        }

        .gc-attach-btn-wrap:hover .gc-attach-circle {
            box-shadow: 0 1px 3px rgba(60,64,67,0.2);
        }

        /* Attachment Preview Cards */
        .gc-attachment-item {
            display: flex;
            align-items: center;
            justify-content: space-between;
            border: 1px solid var(--gc-border);
            border-radius: 8px;
            overflow: hidden;
            margin-bottom: 12px;
            background: #fff;
            transition: background 0.15s;
        }

        .gc-attachment-item:hover {
            background: #f8f9fa;
        }

        .gc-attachment-thumb {
            width: 64px;
            height: 60px;
            display: flex;
            align-items: center;
            justify-content: center;
            border-right: 1px solid var(--gc-border);
            background: #f8f9fa;
            font-size: 24px;
            flex-shrink: 0;
        }

        .gc-attachment-info {
            padding: 8px 14px;
            flex: 1;
            min-width: 0;
        }

        .gc-attachment-title {
            font-size: 14px;
            font-weight: 500;
            color: var(--gc-text);
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }

        .gc-attachment-sub {
            font-size: 12px;
            color: var(--gc-muted);
        }

        /* Sidebar Controls */
        .gc-sidebar-label {
            font-size: 14px;
            font-weight: 500;
            color: var(--gc-text);
            margin-bottom: 8px;
            display: block;
        }

        .gc-select {
            background-color: var(--gc-input-bg);
            border: none;
            border-radius: 4px;
            padding: 10px 12px;
            font-size: 14px;
            color: var(--gc-text);
            width: 100%;
            cursor: pointer;
        }

        .gc-select:focus {
            outline: 2px solid var(--gc-blue);
            background-color: #ffffff;
        }

        .gc-readonly-pill {
            background-color: var(--gc-input-bg);
            border-radius: 4px;
            padding: 10px 12px;
            font-size: 14px;
            color: var(--gc-muted);
            display: flex;
            align-items: center;
            justify-content: space-between;
        }
    </style>
</head>
<body>

<form action="${pageContext.request.contextPath}/material/create"
      method="post"
      enctype="multipart/form-data"
      id="materialForm">

    <input type="hidden" name="classroomId" value="${classroom.classroomId}">

    <!-- Top Action Bar (Google Classroom Modal Header) -->
    <header class="gc-topbar d-flex align-items-center justify-content-between">
        <div class="d-flex align-items-center gap-3">
            <a href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/classwork"
               class="gc-close-btn"
               title="Close">
                <i class="bi bi-x-lg fs-5"></i>
            </a>

            <div class="gc-material-icon">
                <i class="bi bi-journal-bookmark-fill"></i>
            </div>

            <span class="fs-5 fw-normal text-dark">Material</span>
        </div>

        <div class="d-flex align-items-center gap-3">
            <button type="submit" class="gc-btn-post">
                Post
            </button>
        </div>
    </header>

    <!-- Main Workspace -->
    <div class="gc-workspace">

        <!-- Left / Main Column -->
        <main class="gc-main-pane">
            <div class="gc-main-container">

                <!-- Error Alert -->
                <c:if test="${not empty error}">
                    <div class="alert alert-danger d-flex align-items-center gap-2 rounded-3 mb-3">
                        <i class="bi bi-exclamation-circle-fill"></i>
                        <div><c:out value="${error}" /></div>
                    </div>
                </c:if>

                <!-- Title & Description Card -->
                <div class="gc-card">
                    <div class="gc-field-group mb-4">
                        <label class="gc-field-label" for="titleInput">Title</label>
                        <input type="text"
                               id="titleInput"
                               class="gc-input"
                               name="title"
                               maxlength="225"
                               required>
                    </div>

                    <div class="gc-field-group">
                        <label class="gc-field-label" for="descInput">Description (optional)</label>
                        <textarea id="descInput"
                                  class="gc-textarea"
                                  name="description"></textarea>
                    </div>
                </div>

                <!-- Attach Card -->
                <div class="gc-card">
                    <div class="fw-medium mb-3" style="font-size: 14px; color: var(--gc-text);">
                        Attach
                    </div>

                    <!-- Hidden Actual Inputs for Backend -->
                    <input type="file"
                           id="realFileInput"
                           name="files"
                           class="d-none"
                           multiple>

                    <!-- Attachment Previews Container -->
                    <div id="attachmentPreviewList"></div>

                    <!-- Inline Input Box for YouTube or Link (Hidden until clicked) -->
                    <div id="urlInputBox" class="border rounded-3 p-3 mb-3 bg-light d-none">
                        <div class="d-flex align-items-center justify-content-between mb-2">
                            <span id="urlBoxTitle" class="small fw-medium text-dark">Add link</span>
                            <button type="button" class="btn-close btn-sm" onclick="closeUrlBox()"></button>
                        </div>
                        <div class="input-group">
                            <input type="url"
                                   id="tempUrlField"
                                   class="form-control form-control-sm"
                                   placeholder="https://...">
                            <button type="button" class="btn btn-primary btn-sm px-3" onclick="confirmUrl()">
                                Add
                            </button>
                        </div>
                    </div>

                    <!-- Hidden Form Fields for YouTube & External Link -->
                    <input type="hidden" name="youtubeUrls" id="youtubeUrlHidden">
                    <input type="hidden" name="linkUrls" id="linkUrlHidden">

                    <!-- Google Classroom Circular Action Buttons -->
                    <div class="d-flex justify-content-center gap-4 pt-2">
                        <button type="button"
                                class="gc-attach-btn-wrap"
                                onclick="document.getElementById('realFileInput').click()">
                            <div class="gc-attach-circle">
                                <i class="bi bi-upload"></i>
                            </div>
                            <span>Upload</span>
                        </button>

                        <button type="button"
                                class="gc-attach-btn-wrap"
                                onclick="openUrlBox('youtube')">
                            <div class="gc-attach-circle text-danger">
                                <i class="bi bi-youtube"></i>
                            </div>
                            <span>YouTube</span>
                        </button>

                        <button type="button"
                                class="gc-attach-btn-wrap"
                                onclick="openUrlBox('link')">
                            <div class="gc-attach-circle">
                                <i class="bi bi-link-45deg fs-4"></i>
                            </div>
                            <span>Link</span>
                        </button>
                    </div>

                    <div class="text-center mt-2" style="font-size: 12px; color: var(--gc-muted);">
                        Maximum 5 MB per file and 10 MB in total.
                    </div>
                </div>

            </div>
        </main>

        <!-- Right Settings Sidebar -->
        <aside class="gc-right-sidebar">
            <!-- For -->
            <div class="mb-4">
                <label class="gc-sidebar-label">For</label>
                <div class="gc-readonly-pill">
                    <span class="text-truncate"><c:out value="${classroom.name}" /></span>
                    <i class="bi bi-caret-down-fill small"></i>
                </div>
            </div>

            <!-- Topic -->
            <div class="mb-4">
                <label class="gc-sidebar-label" for="topicSelect">Topic</label>
                <select class="gc-select" id="topicSelect" name="topicId">
                    <option value="">No topic</option>
                    <c:forEach var="topic" items="${topics}">
                        <option value="${topic.topicId}">
                            <c:out value="${topic.topicName}" />
                        </option>
                    </c:forEach>
                </select>
            </div>
        </aside>

    </div>
</form>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script>
    let currentUrlType = '';

    // Handle File Selection Preview
    const fileInput = document.getElementById('realFileInput');
    fileInput.addEventListener('change', renderPreviews);

    function openUrlBox(type) {
        currentUrlType = type;
        const box = document.getElementById('urlInputBox');
        const title = document.getElementById('urlBoxTitle');
        const field = document.getElementById('tempUrlField');

        box.classList.remove('d-none');
        if (type === 'youtube') {
            title.innerHTML = '<i class="bi bi-youtube text-danger me-1"></i> Paste YouTube URL';
            field.placeholder = 'https://www.youtube.com/watch?v=...';
            field.value = document.getElementById('youtubeUrlHidden').value;
        } else {
            title.innerHTML = '<i class="bi bi-link-45deg me-1"></i> Add external link';
            field.placeholder = 'https://example.com';
            field.value = document.getElementById('linkUrlHidden').value;
        }
        field.focus();
    }

    function closeUrlBox() {
        document.getElementById('urlInputBox').classList.add('d-none');
    }

    function confirmUrl() {
        const val = document.getElementById('tempUrlField').value.trim();
        if (!val) return;

        if (currentUrlType === 'youtube') {
            document.getElementById('youtubeUrlHidden').value = val;
        } else {
            document.getElementById('linkUrlHidden').value = val;
        }
        closeUrlBox();
        renderPreviews();
    }

    function removeUrl(type) {
        if (type === 'youtube') {
            document.getElementById('youtubeUrlHidden').value = '';
        } else {
            document.getElementById('linkUrlHidden').value = '';
        }
        renderPreviews();
    }

    function clearFiles() {
        fileInput.value = '';
        renderPreviews();
    }

    function renderPreviews() {
        const container = document.getElementById('attachmentPreviewList');
        container.innerHTML = '';

        // 1. Uploaded Files Preview
        if (fileInput.files && fileInput.files.length > 0) {
            Array.from(fileInput.files).forEach((file) => {
                const sizeKB = (file.size / 1024).toFixed(1);
                container.innerHTML += `
                    <div class="gc-attachment-item">
                        <div class="gc-attachment-thumb text-primary">
                            <i class="bi bi-file-earmark-text"></i>
                        </div>
                        <div class="gc-attachment-info">
                            <div class="gc-attachment-title">\${escapeHtml(file.name)}</div>
                            <div class="gc-attachment-sub">File • \${sizeKB} KB</div>
                        </div>
                        <button type="button" class="btn btn-link text-muted me-2" onclick="clearFiles()" title="Remove files">
                            <i class="bi bi-x-lg"></i>
                        </button>
                    </div>
                `;
            });
        }

        // 2. YouTube Preview
        const ytVal = document.getElementById('youtubeUrlHidden').value;
        if (ytVal) {
            container.innerHTML += `
                <div class="gc-attachment-item">
                    <div class="gc-attachment-thumb text-danger">
                        <i class="bi bi-youtube"></i>
                    </div>
                    <div class="gc-attachment-info">
                        <div class="gc-attachment-title">\${escapeHtml(ytVal)}</div>
                        <div class="gc-attachment-sub">YouTube video</div>
                    </div>
                    <button type="button" class="btn btn-link text-muted me-2" onclick="removeUrl('youtube')" title="Remove">
                        <i class="bi bi-x-lg"></i>
                    </button>
                </div>
            `;
        }

        // 3. External Link Preview
        const linkVal = document.getElementById('linkUrlHidden').value;
        if (linkVal) {
            container.innerHTML += `
                <div class="gc-attachment-item">
                    <div class="gc-attachment-thumb text-secondary">
                        <i class="bi bi-link-45deg fs-3"></i>
                    </div>
                    <div class="gc-attachment-info">
                        <div class="gc-attachment-title">\${escapeHtml(linkVal)}</div>
                        <div class="gc-attachment-sub">Link</div>
                    </div>
                    <button type="button" class="btn btn-link text-muted me-2" onclick="removeUrl('link')" title="Remove">
                        <i class="bi bi-x-lg"></i>
                    </button>
                </div>
            `;
        }
    }

    function escapeHtml(text) {
        const div = document.createElement('div');
        div.textContent = text;
        return div.innerHTML;
    }
</script>

</body>
</html>