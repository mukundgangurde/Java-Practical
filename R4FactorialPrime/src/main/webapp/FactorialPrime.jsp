<%@ page language="java"%>
<!DOCTYPE html>
<html>
<head>
<title>Factorial and Prime</title>
</head>
<body>

	<h2>Factorial and Prime Check</h2>

	<form method="post">
		Enter Number: <input type="number" name="num" min="1" required>
		<input type="submit" value="Check">
	</form>

	<%
	String n = request.getParameter("num");

	if (n != null) {
		int num = Integer.parseInt(n);

		// Factorial calculation
		long fact = 1;
		for (int i = 1; i <= num; i++) {
			fact = fact * i;
		}

		// Prime check
		boolean isPrime = true;
		if (num <= 1) {
			isPrime = false;
		} else {
			for (int i = 2; i <= num / 2; i++) {
		if (num % i == 0) {
			isPrime = false;
			break;
		}
			}
		}
	%>

	<h3>
		Factorial of
		<%=num%>
		=
		<%=fact%></h3>

	<h3>
		Number
		<%=num%>
		is
		<%=(isPrime ? "Prime" : "Not Prime")%>
	</h3>
	<%
	}
	%>
</body>
</html>
