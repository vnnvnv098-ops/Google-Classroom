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
<h3>User Information</h3>

<p>ID :${obj.id}</p>

<p>UserName :${obj.userName}</p>

<p>Password :${obj.password}</p>
<p>Address :${obj.address}</p>
<p>NewsLetter :${obj.newLetter}</p>

<p>Frameworks:</p>

<c:forEach items="${obj.frameworks}" var="frame">
<p>${frame}</p>

</c:forEach>
<p>Gender: ${obj.gender}


<p>Favourite Number :"${obj.favNumber}"</p>
<p>country :"${obj.country}"</p>


<p>Skill:</p>

<c:forEach items="${obj.skills}" var="skill">
<p>${skill}</p>
</c:forEach>

</body>
</html>