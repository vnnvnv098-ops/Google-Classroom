<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
      <%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
       <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
      
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style type="text/css">
.error{
color:red;
}

</style>
<link href="<c:url value='/resources/css/style.css'></c:url>
" rel="stylesheet">

<script type="text/javascript" src="<c:url value='/resources/js/test.js'></c:url>"> </script>

</head>
<body>
<h3>User Create form </h3>
<form:form modelAttribute="userObj" method="post" action="${pageContext.request.contextPath}/user/create">

<form:hidden path="id"/>



<form:label path="userName">UserName</form:label>
<form:input path="userName"/>
<form:errors path="userName" cssClass="error"></form:errors>
<br>

<form:label path="password">Password</form:label>
<form:input path="password"/>
<form:errors path="password" cssClass="error"></form:errors>
<br>

<form:label path="address">Address</form:label>
<form:textarea path="address"/>
<form:errors path="address" cssClass="error"></form:errors>



<br>

<form:label path="newLetter">NewsLetter</form:label>
<form:checkbox path="newLetter"/>
<form:errors path="newLetter" cssClass="error"></form:errors>
<br>



<form:label path="frameworks">Framework List</form:label>
<form:checkboxes items="${frameworklist}" path="frameworks"/>
<form:errors path="frameworks" cssClass="error"></form:errors>

<br>

<form:label path="gender">Gender</form:label>
<form:radiobutton path="gender" value="Male"/>
<label>Male</label>

<form:radiobutton path="gender" value="Female"/>
<label>female</label>
<form:errors path="gender" cssClass="error"></form:errors>

<br>

<form:label path="favNumber">Favourite Number</form:label>

<form:radiobuttons path="favNumber" items="${numberList}"/>
<form:errors path="favNumber" cssClass="error"></form:errors>


<br>

<form:label path="country">Country</form:label>
<form:select path="country">

<form:option value="">Select</form:option>
<form:options items="${countrylist }"/>

</form:select>
<form:errors path="country" cssClass="error"></form:errors>

<br>
<form:label path="skills">Skills</form:label>
<form:select path="skills" multiple="multiple">

<form:option value="NONE">Select</form:option>
<form:options items="${skilllist}"/>
</form:select>
<form:errors path="skills" cssClass="error"></form:errors>

<br>



<input type="submit" value="create">

<button onclick="test()"> click</button>


</form:form>
</body>
</html>