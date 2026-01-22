<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>
	<h2>Numbers from 1 to 10</h2>
	<c:forEach var="i" begin="1" end="10">
		<p>${i}</p>
	</c:forEach>
</body>
</html>
