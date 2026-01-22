<!-- Pending -->

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<body>
	<!-- 1. Configure the datasource -->
	<sql:setDataSource 
	var="myds" driver="org.postgresql.Driver" 
	url="jdbc:postgresql://localhost:5432/postgres" 
	user="postgres" password="password" scope="application"/>
	
	<!-- 2. Fetch the data from index.jsp using jstl -->
	<fmt:parseNumber var="id" value="${param.tid}"/>
	
	<!-- 3. Configure the Query -->
	<sql:update dataSource="${myds}" var="delq">
		DELETE FROM TEACHERS WHERE tid=?
		<sql:param value="${id}" />	
	</sql:update>
	
	<c:if test="${delq>0}">
		<c:out value="Deleted Successfully"/>
	</c:if>
	
</body>
</html>