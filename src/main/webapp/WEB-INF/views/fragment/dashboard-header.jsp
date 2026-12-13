<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<style>
    .dashboard-navbar {
        position: fixed !important;
        top: 0;
        left: 0;
        width: 100%;
        height: 64px;
        box-sizing: border-box;
        z-index: 1100;
    }

    .dashboard-navbar,
    .dashboard-navbar * {
        box-sizing: border-box;
    }
</style>

<header class="dashboard-navbar">

    <div class="dashboard-navbar-left">
        <div class="dashboard-brand">
            <span class="dashboard-brand-icon">C</span>
            <span class="dashboard-brand-name">Classroom</span>
        </div>
    </div>

    <div class="dashboard-navbar-right">

        <c:if test="${not empty sessionScope.loginUser}">

            <!-- ADD CLASS DROPDOWN -->
            <div class="add-class-dropdown">

                <button type="button"
                        class="add-class-btn"
                        onclick="toggleAddClassMenu()">
                    +
                </button>

                <div id="addClassMenu" class="add-class-menu">

                    <a href="#"
                       onclick="openJoinClassModal(); toggleAddClassMenu(); return false;">
                        Join class
                    </a>

                    <a href="#"
                       onclick="openCreateClassModal(); toggleAddClassMenu(); return false;">
                        Create class
                    </a>

                </div>
            </div>

            <!-- NOTIFICATION BELL -->
            <a href="${pageContext.request.contextPath}/student/invitations"
               title="Invitations"
               aria-label="View invitations"
               style="position: relative; display: inline-flex; align-items: center; justify-content: center;">

                🔔

                <span id="invitationCountBadge"
                      style="display: none;
                             position: absolute;
                             top: -7px;
                             right: -10px;
                             background: #e53935;
                             color: white;
                             font-size: 11px;
                             min-width: 18px;
                             height: 18px;
                             border-radius: 50%;
                             align-items: center;
                             justify-content: center;
                             padding: 0 4px;">
                </span>

            </a>

            <!-- USER NAME -->
            <span class="dashboard-user-name">
                <c:out value="${sessionScope.loginUser.name}" />
            </span>

            <!-- LOGOUT -->
            <a href="${pageContext.request.contextPath}/logout"
               class="dashboard-logout-btn">
                Logout
            </a>

        </c:if>

    </div>

</header>

<script>

    function toggleAddClassMenu() {

        const menu = document.getElementById("addClassMenu");

        if (menu) {
            menu.classList.toggle("show");
        }
    }

    document.addEventListener("click", function(event) {

        const dropdown = document.querySelector(".add-class-dropdown");
        const menu = document.getElementById("addClassMenu");

        if (dropdown && menu && !dropdown.contains(event.target)) {
            menu.classList.remove("show");
        }

    });

    function openJoinClassModal() {

        const modal = document.getElementById("joinClassModal");

        if (modal) {
            modal.classList.add("show");
        } else {
            console.error("joinClassModal element not found!");
        }
    }

    function closeJoinClassModal() {

        const modal = document.getElementById("joinClassModal");

        if (modal) {
            modal.classList.remove("show");
        }
    }

    document.addEventListener("DOMContentLoaded", function () {

        const badge = document.getElementById("invitationCountBadge");

        if (!badge) {
            return;
        }

        fetch("${pageContext.request.contextPath}/student/invitations/count")
            .then(response => {
                if (!response.ok) {
                    throw new Error("Failed to load invitation count");
                }
                return response.text();
            })
            .then(count => {

                const total = parseInt(count, 10);

                if (total > 0) {
                    badge.textContent = total > 99 ? "99+" : total;
                    badge.style.display = "flex";
                }

            })
            .catch(error => console.error(error));

    });

</script>