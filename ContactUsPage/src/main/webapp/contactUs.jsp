<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Contact Us</title>
</head>
<body>

<h3>Contact Us</h3>
<p>Please fill this form in a decent manner</p>

<form action="addData" method="get">
	Full Name : <input type="text" name="name" required><br><br>
	E-Mail: <input type="email" name ="email" required><br><br>
	Message: <input type="text" name="message" required><br><br>
	<input type="submit">
</form>

<form action="AdminLogin.jsp">
	<input type="submit" value="Admin Login">
</form>

</body>


<style>
body {
    font-family: Arial, sans-serif;
    background: #f4f6f9;
    text-align: center;
}

h3 {
    color: #333;
    margin-top: 40px;
}

p {
    color: #555;
}

form {
    background: white;
    padding: 20px;
    margin: 20px auto;
    width: 350px;
    border-radius: 8px;
    box-shadow: 0 4px 8px rgba(0,0,0,0.1);
}

input[type="text"],
input[type="email"] {
    width: 90%;
    padding: 8px;
    margin-top: 5px;
    border: 1px solid #ccc;
    border-radius: 4px;
}

input[type="submit"] {
    background: #007bff;
    color: white;
    border: none;
    padding: 8px 15px;
    cursor: pointer;
    border-radius: 4px;
}

input[type="submit"]:hover {
    background: #0056b3;
}
</style>


</html>