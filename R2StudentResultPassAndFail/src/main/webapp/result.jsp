<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Student Result</title>
</head>
<body>
	<h2>Student Result</h2>
	<form method="post">
		Enter Marks: <input type="number" name="marks" min="0" max="100"
			required> <input type="submit" value="Check Result">
	</form>
	<c:if test="${not empty param.marks}">
		<h3>Marks Entered: ${param.marks}</h3>
		<c:if test="${param.marks >= 35}">
			<h2 style="color: green;">Result: PASS</h2>
		</c:if>
		<c:if test="${param.marks < 35}">
			<h2 style="color: red;">Result: FAIL</h2>
		</c:if>
	</c:if>
</body>
</html>
