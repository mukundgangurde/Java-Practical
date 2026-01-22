<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<body>
	<%-- <1> Declare Guess variable --%>
	<%! int guess; %>
	
	<%-- <2> Fetch all variables --%>
	<%
		int low = Integer.parseInt(request.getParameter("low"));
		int high = Integer.parseInt(request.getParameter("high"));
		int cnt = Integer.parseInt(request.getParameter("cnt"));

	// <3> Compute Guess
	guess = (low+high) / 2;
	%>
	<form action="CheckResult.jsp">
		<h2>My Guess no. <%=++cnt %> is <%=guess %></h2>
		<input type="radio" name="guesser" value="too_low" onclick="submit()"> Too Low
		<input type="radio" name="guesser" value="too_high" onclick="submit()"> Too High
		<input type="radio" name="guesser" value="perfect" onclick="submit()"> Perfect
		
		<input type="hidden" name="low" value="<%=low %>"/>
		<input type="hidden" name="high" value="<%=high %>"/>
		<input type="hidden" name="cnt" value="<%=cnt %>"/>
	</form>
</body>
</html>