<%@ page language="java" session="true" %>
<!DOCTYPE html>
<html>
<body>
<%
	out.println("Session Id: "+session.getId()+"<br>");
	out.println("Is New: "+ session.isNew()+"<br>");
	
	//to set number of times page is visited
	if(session.getAttribute("cntr")==null)
	{
		//this is your firts visit
		out.println("This is your First Visit");
		//set the counter
		session.setAttribute("cntr","1");
	}
	else
	{
		//fetch old value
		Integer cnt = Integer.parseInt(session.getAttribute("cntr").toString());
		//Integer cnt = (Integer)session.getAttribute("cntr"); 
		//update the old value
		int cnt1 = cnt + 1;
		//display the message
		out.println("This is your Visit: " + cnt1);
		//set the new value
		session.setAttribute("cntr",""+cnt1);
	}

	//invalidate the session
	
%>
</body>
</html>