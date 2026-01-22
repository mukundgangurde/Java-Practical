<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Counter Cookies</title>
</head>
<body>
	<%
		//1. get all the cookiew form client for this domain
		Cookie[] cooks = request.getCookies();
		//2. check is the first visit	
		if(cooks==null)
		{
			//This is first visit
			out.println("This is the First Visit");
			//craete a cookie
			Cookie c1= new Cookie("counter","1");
			c1.setMaxAge(60*60*24);
			//add cookie to response
			response.addCookie(c1);
		}
		else
		{
			//this is not first visit
			//traverse through the cooks array
			for(Cookie temp:cooks)
			{
				if(temp.getName().equals("counter"))
				{
					//fetch the old valu eof cookie
					int cnt = Integer.parseInt(temp.getValue());
					//update and display
					cnt++;
					out.println("This is visit No.: "+ cnt);
					//update the repsonse
					temp.setValue(""+cnt);
					response.addCookie(temp);
					break;
				}
			}
		}
	%>
</body>
</html>