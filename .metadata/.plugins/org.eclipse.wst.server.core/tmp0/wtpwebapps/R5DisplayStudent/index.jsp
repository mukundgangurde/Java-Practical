<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<html>
<head>
<title>Student Records</title>
<style>
table {
	border-collapse: collapse;
	width: 60%;
}

th, td {
	border: 1px solid black;
	padding: 8px;
	text-align: center;
}

th {
	background-color: #f2f2f2;
}
</style>
</head>
<body>

	<h2>All Student Records</h2>

	<sql:setDataSource var="myds" driver="org.postgresql.Driver"
		url="jdbc:postgresql://localhost:5432/postgres" user="postgres"
		password="password" scope="application" />

	<sql:query var="student" dataSource="${myds}">
    SELECT * FROM student
</sql:query>

	<table>
		<tr>
			<th>Student ID</th>
			<th>Username</th>
			<th>Password</th>
			<th>Email</th>
		</tr>
		<c:forEach var="row" items="${student.rows}">
			<tr>
				<td>${row.sid}</td>
				<td>${row.susername}</td>
				<td>${row.spassword}</td>
				<td>${row.semail}</td>
			</tr>
		</c:forEach>
	</table>

</body>
</html>
