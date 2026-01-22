<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Teacher Details</title>

<style>
    body {
        font-family: Arial, Helvetica, sans-serif;
        background-color: #f4f6f9;
        margin: 0;
        padding: 0;
    }

    .container {
        width: 400px;
        margin: 80px auto;
        background: #ffffff;
        padding: 25px 30px;
        border-radius: 8px;
        box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
    }

    .container h2 {
        text-align: center;
        margin-bottom: 20px;
        color: #333;
    }

    .form-group {
        margin-bottom: 15px;
    }

    .form-group label {
        display: block;
        margin-bottom: 5px;
        font-weight: bold;
        color: #555;
    }

    .form-group input {
        width: 100%;
        padding: 10px;
        font-size: 14px;
        border: 1px solid #ccc;
        border-radius: 4px;
        box-sizing: border-box;
    }

    .form-group input:focus {
        border-color: #007bff;
        outline: none;
    }

    .btn-submit {
        width: 100%;
        padding: 10px;
        background-color: #007bff;
        border: none;
        border-radius: 4px;
        color: #ffffff;
        font-size: 16px;
        cursor: pointer;
        transition: background-color 0.3s ease;
    }

    .btn-submit:hover {
        background-color: #0056b3;
    }
</style>
</head>

<body>

<div class="container">
    <h2>Add New Teacher</h2>

    <form action="AddRecord.jsp" method="post">

        <div class="form-group">
            <label for="tid">Teacher ID</label>
            <input type="number" id="tid" name="tid" required>
        </div>

        <div class="form-group">
            <label for="tname">Teacher Name</label>
            <input type="text" id="tname" name="tname" required>
        </div>

        <div class="form-group">
            <label for="expr">Experience (Years)</label>
            <input type="number" id="expr" name="expr" required>
        </div>

        <div class="form-group">
            <label for="specialization">Specialization</label>
            <input type="text" id="specialization" name="specialization" required>
        </div>

        <input type="submit" class="btn-submit" value="Add Teacher">

    </form>
</div>
<div class="container">
    <h2>Delete Teacher</h2>

    <form action="Delete.jsp" method="post">

        <div class="form-group">
            <label for="tid">Teacher ID</label>
            <input type="number" id="tid" name="tid" required>
        </div>

        <input type="submit" class="btn-submit" value="Delete Teacher">

    </form>
</div>

<div class="container">
    <h2>View Teacher</h2>

    <form action="TeacherDetails.jsp" method="post">

        <input type="submit" class="btn-submit" value="View Teacher">

    </form>
</div>
</body>
</html>
