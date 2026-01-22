<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<body>
	<%
	//Fetch all variables
		int low = Integer.parseInt(request.getParameter("low"));
		int high = Integer.parseInt(request.getParameter("high"));
		int cnt = Integer.parseInt(request.getParameter("cnt"));
		int guess = (low+high) / 2;
		
		//Get the value of radio button
		String check = request.getParameter("guesser");
		if(check.equals("perfect"))
		{
	%>
			<jsp:forward page="Winner.jsp">
				<jsp:param value="<%=cnt %>" name="cnt"/>
			</jsp:forward>
	<%
		}
		else if(low>=high)
		{
	%>
			<jsp:forward page="Cheater.jsp"/>
	<%
		}
		else
		{
			if(check.equals("too_low"))
			{
				low = guess;
			}
			else
			{
				high = guess;
			}
	%>
		<jsp:forward page="NextGuess.jsp">
			<jsp:param value="<%=low %>" name="low"/>
			<jsp:param value="<%=high %>" name="high"/>
			<jsp:param value="<%=cnt %>" name="cnt"/>	
		</jsp:forward>
	<%
		}
	%>
</body>
</html>