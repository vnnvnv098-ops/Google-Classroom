<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h3>Student Edit Form</h3>
<form:form  method="post" action="${pageContext.request.contextPath}/student/update" modelAttribute="obj">


<form:hidden path="id"/>

<form:label path="name">Name</form:label>
<form:input path="name"/><br>


<input type="submit" value="update">

</form:form>

</body>
</html>