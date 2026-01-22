<%@ taglib uri = "http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/sql" prefix="sql" %>
<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Teacher Details</title>
</head>
<body>
	<sql:setDataSource var="myds" driver="org.postgresql.Driver" url="jdbc:postgresql://localhost:5432/postgres" user="postgres" password="password" scope="application"/>
	<sql:query var="myque" dataSource="${myds}">select * from teachers</sql:query>
	<table border=1>
		<tr>
			<th>Teacher ID</th>
			<th>Teacher Name</th>
			<th>Experience</th>
			<th>Specialization</th>
		</tr>
		<c:forEach var="result" items ="${myque.rows}">
			<tr>
				<td><c:out value="${result.tid}"/></td>
				<td><c:out value="${result.tname}"/></td>
				<td><c:out value="${result.expr}"/></td>
				<td><c:out value="${result.specialization}"/></td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>