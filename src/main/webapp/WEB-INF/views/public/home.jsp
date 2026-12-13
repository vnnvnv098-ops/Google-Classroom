
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Classroom - Learning Together</title>
    
    <link rel="stylesheet"
    href="${pageContext.request.contextPath}/resources/css/common.css">

<link rel="stylesheet"
    href="${pageContext.request.contextPath}/resources/css/public.css">

</head>
<body>

    <!-- Navigation Bar -->
    
  <!--  Header --> 
   <%@ include file="/WEB-INF/views/fragment/public-header.jsp" %>


    <!-- Hero Section -->
    <main>

        <section class="hero" id="home">

            <div class="hero-content">

                <h1>
                    Teaching and Learning
                    <span>Made Simple</span>
                </h1>

                <p>
                    A simple and organized learning platform
                    where teachers and students can connect,
                    share knowledge and grow together.
                </p>

                <div class="hero-actions">
                    <a href="${pageContext.request.contextPath}/register"
                       class="primary-btn">
                        Get Started
                    </a>

                    <a href="#features" class="secondary-btn">
                        Explore Features
                    </a>
                </div>

            </div>

           
<div class="hero-image">
    <div class="classroom-preview">

        <div class="preview-header">
            <div class="preview-brand">
                <span class="brand-dot"></span>
                My Classroom
            </div>
            <div class="preview-avatar">S</div>
        </div>

        <div class="preview-content">
            <div class="preview-welcome">
                <span>Welcome back!</span>
                <h3>Your Classes</h3>
                <p>Learn, share and grow together.</p>
            </div>

            <div class="preview-courses">
                <div class="course-card course-blue">
                    <div class="course-icon">📘</div>
                    <h4>Web Development</h4>
                    <p>12 Students</p>
                    <div class="course-footer">View Class →</div>
                </div>

                <div class="course-card course-green">
                    <div class="course-icon">💻</div>
                    <h4>Programming</h4>
                    <p>18 Students</p>
                    <div class="course-footer">View Class →</div>
                </div>

                <div class="course-card course-yellow">
                    <div class="course-icon">📝</div>
                    <h4>Assignments</h4>
                    <p>3 New Tasks</p>
                    <div class="course-footer">View Tasks →</div>
                </div>

                <div class="course-card course-purple">
                    <div class="course-icon">🎓</div>
                    <h4>My Learning</h4>
                    <p>Track Progress</p>
                    <div class="course-footer">View Progress →</div>
                </div>
            </div>
        </div>

        <div class="preview-notification">
            <span>✓</span>
            Assignment submitted successfully!
        </div>

    </div>
</div>

        </section>


        <!-- Features Section -->
        <section class="features" id="features">

            <div class="section-heading">
                <h2>Everything You Need</h2>
                <p>Simple tools for better teaching and learning.</p>
            </div>

            <div class="feature-container">

                <div class="feature-card">
                    <h3>Manage Classes</h3>
                    <p>
                        Create classes, invite students
                        and organize learning activities.
                    </p>
                </div>

                <div class="feature-card">
                    <h3>Assignments</h3>
                    <p>
                        Share assignments, submit work
                        and manage student progress.
                    </p>
                </div>

                <div class="feature-card">
                    <h3>Track Progress</h3>
                    <p>
                        Review grades and follow
                        student learning progress.
                    </p>
                </div>

            </div>

        </section>


        <!-- About Section -->
        <section class="about" id="about">

            <h2>Learning Together</h2>

            <p>
                Our classroom platform helps teachers
                and students work together in one place.
            </p>

        </section>

    </main>


    <!-- Footer -->
   <%@ include file="/WEB-INF/views/fragment/public-footer.jsp" %>
</body>
</html>
