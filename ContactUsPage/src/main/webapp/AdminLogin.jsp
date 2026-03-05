<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Login</title>
</head>
<body>

	<h3>Admin Login</h3>

	<form action="validateAdmin" method="post">
		name: <input type="text" name="adminName"><br><br>
		password: <input type="password" name="adminPassword"><br><br>
		<input type="submit" value="login">
	</form>
</body>

<style>
body {
    font-family: Arial, sans-serif;
    background: #f8f9fa;
    text-align: center;
}

h3 {
    margin-top: 60px;
    color: #333;
}

form {
    background: white;
    padding: 25px;
    margin: 30px auto;
    width: 300px;
    border-radius: 8px;
    box-shadow: 0 4px 10px rgba(0,0,0,0.1);
}

input[type="text"],
input[type="password"] {
    width: 90%;
    padding: 8px;
    margin-top: 5px;
    border-radius: 4px;
    border: 1px solid #ccc;
}

input[type="submit"] {
    margin-top: 15px;
    padding: 8px 20px;
    background: #343a40;
    color: white;
    border: none;
    border-radius: 4px;
    cursor: pointer;
}

input[type="submit"]:hover {
    background: #000;
}
</style>


</html>