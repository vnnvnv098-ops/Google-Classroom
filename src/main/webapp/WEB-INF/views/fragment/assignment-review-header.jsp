
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<div class="assignment-review-header mb-4">

    <div class="d-flex flex-column flex-md-row
                justify-content-between align-items-md-center
                gap-3 mb-4">

        <div>
            <h4 class="fw-semibold mb-1">
                Student work
            </h4>

            <div class="text-muted small">
                <i class="bi bi-mortarboard me-1"></i>
                <c:out value="${classroom.name}" />

                <c:if test="${not empty classroom.section}">
                    <span class="mx-1">·</span>
                    <c:out value="${classroom.section}" />
                </c:if>
            </div>
        </div>

    </div>

    <ul class="nav nav-tabs assignment-review-tabs">

        <li class="nav-item">
            <a class="nav-link ${activeTab eq 'to-review' ? 'active' : ''}"
               href="${pageContext.request.contextPath}/teacher/assignment-review/${classroom.classroomId}?tab=to-review">

                <i class="bi bi-inbox me-2"></i>
                To review

            </a>
        </li>

        <li class="nav-item">
            <a class="nav-link ${activeTab eq 'reviewed' ? 'active' : ''}"
               href="${pageContext.request.contextPath}/teacher/assignment-review/${classroom.classroomId}?tab=reviewed">

                <i class="bi bi-check2-circle me-2"></i>
                Reviewed

            </a>
        </li>

    </ul>

</div>

<style>
.assignment-review-tabs {
    border-bottom: 1px solid #dee2e6;
    gap: 25px;
}

.assignment-review-tabs .nav-link {
    color: #5f6368;
    font-weight: 500;
    font-size: 14px;
    padding: 12px 4px;
    border: none;
    border-bottom: 3px solid transparent;
    border-radius: 0;
    transition: all 0.2s ease;
}

.assignment-review-tabs .nav-link:hover {
    color: #1a73e8;
}

.assignment-review-tabs .nav-link.active {
    color: #1a73e8;
    background: transparent;
    border: none;
    border-bottom: 3px solid #1a73e8;
}

.assignment-review-header h4 {
    color: #202124;
}
</style>
