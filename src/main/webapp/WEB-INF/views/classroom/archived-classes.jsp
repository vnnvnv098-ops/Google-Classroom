
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Archived Classes</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/common.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/resources/css/public.css">

    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <style>

        /* Main Content */
        .archived-main {
            flex: 1;
            min-width: 0;
            padding: 30px;
        }

        /* Page Header */
        .archived-page-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 28px;
            gap: 15px;
        }

        .archived-page-header h1 {
            margin: 0 0 8px;
            font-size: 1.7rem;
            font-weight: 600;
            color: #202124;
        }

        .archived-page-header p {
            margin: 0;
            font-size: 0.95rem;
            color: #5f6368;
        }

        .archived-header-icon {
            width: 48px;
            height: 48px;
            display: flex;
            justify-content: center;
            align-items: center;
            border-radius: 12px;
            background: #fff3e0;
            color: #e37400;
            font-size: 1.4rem;
        }

        /* Class List */
        .archived-class-list {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(290px, 1fr));
            gap: 20px;
            align-items: stretch;
        }

        /* Class Card */
        .archived-class-card {
            display: flex;
            flex-direction: column;
            min-height: 250px;
            background: #ffffff;
            border: 1px solid #e0e3e7;
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 1px 4px rgba(0, 0, 0, 0.04);
            transition: transform 0.2s ease,
                        box-shadow 0.2s ease,
                        border-color 0.2s ease;
        }

        .archived-class-card:hover {
            transform: translateY(-3px);
            box-shadow: 0 6px 16px rgba(0, 0, 0, 0.08);
            border-color: #dadce0;
        }

        /* Card Header */
        .archived-card-header {
            padding: 17px 20px;
            background: #5f6368;
            color: #ffffff;
        }

        .archived-card-header h3 {
            margin: 0;
            font-size: 1.1rem;
            font-weight: 600;
            line-height: 1.4;
            color: #ffffff;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }

        /* Card Body */
        .archived-card-body {
            flex: 1;
            display: flex;
            flex-direction: column;
            gap: 11px;
            padding: 18px 20px;
        }

        .archived-card-info {
            display: flex;
            align-items: center;
            gap: 10px;
            font-size: 0.9rem;
            color: #5f6368;
        }

        .archived-card-info i {
            width: 17px;
            color: #80868b;
            font-size: 0.95rem;
        }

        .archived-card-info strong {
            color: #3c4043;
            font-weight: 600;
            margin-right: 4px;
        }

        .archived-status {
            display: inline-flex;
            align-items: center;
            gap: 6px;
            width: fit-content;
            margin-top: 5px;
            padding: 5px 11px;
            border-radius: 20px;
            background: #fff3e0;
            color: #b06000;
            font-size: 0.78rem;
            font-weight: 600;
        }

        /* Card Footer */
        .archived-card-footer {
            display: flex;
            justify-content: flex-end;
            align-items: center;
            min-height: 58px;
            padding: 10px 16px;
            background: #f8f9fa;
            border-top: 1px solid #eceff1;
        }

        .unarchive-class-btn {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            gap: 7px;
            padding: 8px 14px;
            border: 1px solid #c6dafc;
            border-radius: 7px;
            background: #ffffff;
            color: #1967d2;
            font-family: inherit;
            font-size: 0.85rem;
            font-weight: 600;
            cursor: pointer;
            transition: background 0.2s ease,
                        border-color 0.2s ease;
        }

        .unarchive-class-btn:hover {
            background: #e8f0fe;
            border-color: #8ab4f8;
        }

        .unarchive-class-btn i {
            font-size: 0.95rem;
        }

        /* Empty State */
        .archived-empty-state {
            grid-column: 1 / -1;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            padding: 65px 20px;
            background: #ffffff;
            border: 1px dashed #dadce0;
            border-radius: 12px;
            text-align: center;
        }

        .archived-empty-icon {
            width: 70px;
            height: 70px;
            display: flex;
            align-items: center;
            justify-content: center;
            margin-bottom: 18px;
            border-radius: 50%;
            background: #f1f3f4;
            color: #80868b;
            font-size: 2rem;
        }

        .archived-empty-state h3 {
            margin: 0 0 8px;
            color: #202124;
            font-size: 1.15rem;
            font-weight: 600;
        }

        .archived-empty-state p {
            margin: 0;
            color: #80868b;
            font-size: 0.9rem;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .archived-main {
                padding: 20px 15px;
            }

            .archived-page-header h1 {
                font-size: 1.4rem;
            }

            .archived-class-list {
                grid-template-columns: 1fr;
            }
        }
.archived-main {
    flex: 1;
    min-width: 0;
    padding: 30px;
    width: 100%;
    box-sizing: border-box;
}
    </style>
</head>

<body class="dashboard-body">

    <!-- Dashboard Header -->
    <jsp:include page="/WEB-INF/views/fragment/dashboard-header.jsp" />

    <div class="dashboard-layout">

        <!-- Sidebar -->
        <jsp:include page="/WEB-INF/views/fragment/dashboard-sidebar.jsp" />

        <!-- Main Content -->
<main class="dashboard-main archived-main">
            <!-- Page Header -->
            <div class="archived-page-header">

                <div>
                    <h1>Archived Classes</h1>
                    <p>Manage and restore your archived classrooms.</p>
                </div>

                <div class="archived-header-icon">
                    <i class="bi bi-archive"></i>
                </div>

            </div>

            <!-- Archived Class List -->
            <div class="archived-class-list">

                <c:choose>

                    <c:when test="${not empty archivedClassList}">

                        <c:forEach var="classroom" items="${archivedClassList}">

                            <div class="archived-class-card">

                                <!-- Card Header -->
                                <div class="archived-card-header">

                                    <h3>
                                        <c:out value="${classroom.name}" />
                                    </h3>

                                </div>

                                <!-- Card Body -->
                                <div class="archived-card-body">

                                    <div class="archived-card-info">
                                        <i class="bi bi-collection"></i>

                                        <span>
                                            <strong>Section:</strong>
                                            <c:out value="${classroom.section}" />
                                        </span>
                                    </div>

                                    <div class="archived-card-info">
                                        <i class="bi bi-book"></i>

                                        <span>
                                            <strong>Subject:</strong>
                                            <c:out value="${classroom.subject}" />
                                        </span>
                                    </div>

                                    <div class="archived-card-info">
                                        <i class="bi bi-geo-alt"></i>

                                        <span>
                                            <strong>Room:</strong>
                                            <c:out value="${classroom.room}" />
                                        </span>
                                    </div>

                                    <span class="archived-status">
                                        <i class="bi bi-archive-fill"></i>
                                        Archived
                                    </span>

                                </div>

                                <!-- Card Footer -->
                                <c:if test="${classroom.userId == sessionScope.loginUser.userId}">

                                    <div class="archived-card-footer">

                                        <form action="${pageContext.request.contextPath}/unarchive-class/${classroom.classroomId}"
                                              method="post"
                                              onsubmit="return confirm('Are you sure you want to restore this class?');">

                                            <button type="submit"
                                                    class="unarchive-class-btn">

                                                <i class="bi bi-arrow-counterclockwise"></i>
                                                Unarchive

                                            </button>

                                        </form>

                                    </div>

                                </c:if>

                            </div>

                        </c:forEach>

                    </c:when>

                    <c:otherwise>

                        <div class="archived-empty-state">

                            <div class="archived-empty-icon">
                                <i class="bi bi-archive"></i>
                            </div>

                            <h3>No archived classes</h3>

                            <p>
                                Classes you archive will appear here.
                            </p>

                        </div>

                    </c:otherwise>

                </c:choose>

            </div>

        </main>

    </div>

</body>
</html>