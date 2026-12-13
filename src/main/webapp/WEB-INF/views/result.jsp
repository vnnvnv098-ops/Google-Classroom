<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
     <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h3>Student Information</h3>
<c:forEach items="${studList}" var="obj">
<p>Name :${obj.name}
<a href="${pageContext.request.contextPath}/student/getbyid/${obj.id}">edit</a>
<a href="">remove</a>
</p>
</c:forEach>



</body>
</html>