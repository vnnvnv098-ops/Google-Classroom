
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<style>
    /* Student Classroom Tabs */
    .classroom-tabs {
        background-color: #ffffff;
        padding: 0 24px;
        border-bottom: 1px solid #dadce0;
    }

    .classroom-tabs .nav {
        display: flex;
        align-items: center;
        gap: 8px;
        margin: 0;
    }

    .classroom-tabs .nav-link {
        color: #5f6368;
        font-weight: 500;
        padding: 12px 16px;
        position: relative;
        text-decoration: none;
        border: none;
        border-bottom: 3px solid transparent;
        transition: color 0.2s ease;
    }

    .classroom-tabs .nav-link:hover {
        color: #202124;
    }

    .classroom-tabs .nav-link.active {
        color: #1a73e8;
        border-bottom: 3px solid #1a73e8;
        font-weight: 600;
    }

    @media (max-width: 576px) {
        .classroom-tabs {
            padding: 0 12px;
            overflow-x: auto;
        }

        .classroom-tabs .nav {
            flex-wrap: nowrap;
            min-width: max-content;
        }

        .classroom-tabs .nav-link {
            padding: 12px;
            font-size: 13px;
        }
    }
    .classroom-tabs {
    background-color: #ffffff;
    padding: 16px 32px 0;
    border-bottom: 1px solid #dadce0;

    position: sticky;
    top: 60px;
    z-index: 120;
}
.classroom-tabs {
    margin-left: -20px;
    margin-right: -20px;
}
</style>

<!-- Student Classroom Tabs -->
<div class="classroom-tabs">
    <ul class="nav nav-underline">

        <li class="nav-item">
            <a class="nav-link ${param.activeTab eq 'stream' ? 'active' : ''}"
               href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}">
                Stream
            </a>
        </li>

        <li class="nav-item">
            <a class="nav-link ${param.activeTab eq 'classwork' ? 'active' : ''}"
               href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/classwork">
                Classwork
            </a>
        </li>

        <li class="nav-item">
            <a class="nav-link ${param.activeTab eq 'people' ? 'active' : ''}"
               href="${pageContext.request.contextPath}/classroom/${classroom.classroomId}/people">
                People
            </a>
        </li>
        
          <!-- Quiz -->
        <li class="nav-item">
            <a class="nav-link ${param.activeTab eq 'quiz' ? 'active' : ''}"
               href="${pageContext.request.contextPath}/quiz/student/classroom/${classroom.classroomId}">
                Quiz
            </a>
        </li>

    </ul>
</div>
