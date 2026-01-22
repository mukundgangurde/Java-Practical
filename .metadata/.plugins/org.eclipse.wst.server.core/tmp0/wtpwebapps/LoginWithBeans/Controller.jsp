<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<body>

<%
	//get the username & password
	String un = request.getParameter("txtUn");
	String pwd = request.getParameter("txtPwd");
%>

<!-- use the LoginBean -->
<jsp:useBean id="login" class="edu.met.p1.LoginBean" scope="page">
	<jsp:setProperty property="userName" name="login" value="<%=un %>"/>
	<jsp:setProperty property="password" name="login" value="<%=pwd %>"/>
</jsp:useBean>

<%
	if(login.authenticate())
	{
%>
	<jsp:forward page="Success.jsp">
		<jsp:param value="<%=un %>" name="userName"/>
	</jsp:forward>
<%
	}
	else
	{
%>
	<jsp:forward page="Failure.jsp"/>
<%
	}
%>
</body>
</html>