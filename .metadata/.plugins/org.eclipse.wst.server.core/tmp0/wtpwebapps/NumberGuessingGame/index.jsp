<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<body>
<form action="NextGuess.jsp">
	<h1>Number Guesser</h1>
	<h2>Select a Number between 0 and 100</h2>
	<input type="submit" name="btnSub" value="Start"/>
	<input type="hidden" name="low" value="0"/>
	<input type="hidden" name="high" value="100"/>
	<input type="hidden" name="cnt" value="0">
</form>
</body>
</html>