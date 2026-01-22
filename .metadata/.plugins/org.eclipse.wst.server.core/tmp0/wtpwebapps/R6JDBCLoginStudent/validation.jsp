<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<html>
<head>
<title>Login Validation</title>
</head>
<body>


	<sql:setDataSource var="myds" driver="org.postgresql.Driver"
		url="jdbc:postgresql://localhost:5432/postgres?ssl=false"
		user="postgres" password="password" />


	<sql:query var="result" dataSource="${myds}">
    SELECT * FROM student WHERE susername = ? AND spassword = ?
    <sql:param value="${param.username}" />
		<sql:param value="${param.password}" />
	</sql:query>




	<c:choose>
		<c:when test="${result.rowCount > 0}">
			<h3 style="color: green;">Login Successful</h3>
			<p>Welcome, ${param.username}!</p>
		</c:when>
		<c:otherwise>
			<h3 style="color: red;">Invalid Username or Password</h3>
			<a href="login.jsp">Try Again</a>
		</c:otherwise>
	</c:choose>


</body>
</html>