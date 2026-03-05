<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib prefix="sql" uri="http://java.sun.com/jsp/jstl/sql" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Contact Us</title>
</head>
<body>
	


	<h2>Active Requests</h2>
	
	<c:forEach var="c" items="${activeList}">
    <div class="request-box">
        ${c.name} - ${c.email} - ${c.message} - ${c.createdAt} - ${c.updatedAt}
        
        <form action="archiveRequest" method="post">
            <input type="hidden" name="id" value="${c.id}">
            <input type="submit" value="Archive">
        </form>
    </div>
</c:forEach>
	
	<h2>Archived Requests</h2>
	
	<c:forEach var="c" items="${archivedList}">
	<div class="request-box">
	    ${c.name} - ${c.email} - ${c.message} - ${c.createdAt} - ${c.updatedAt}
	    
	    <form action="activeRequest" method="post">
	    	<input type="hidden" name="id" value="${c.id}">
	    	<input type="submit" value="Active">
	    </form>
    </div>
	</c:forEach>
</body>


<style>
body {
    font-family: Arial, sans-serif;
    background: #f4f6f9;
    padding: 50px;
    text-align: center;
}

h2 {
    color: #333;
    border-bottom: 1px solid #007bff;
    padding-bottom: 5px;
}

.request-box {
    background: white;
    padding: 15px;
    margin: 10px 600px 0px 600px;
    border-radius: 6px;
    box-shadow: 0 2px 6px rgba(0,0,0,0.1);
    
    display: flex;
    justify-content: space-between;
    align-items: center; 
}

form {
    display: inline;
}

input[type="submit"] {
    background: #dc3545;
    color: white;
    border: none;
    padding: 5px 10px;
    border-radius: 4px;
    cursor: pointer;
}

input[type="submit"]:hover {
    background: #a71d2a;
}
</style>


</html>