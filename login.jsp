<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
</head>
<body>

<form action="LoginServlet" method="post">

    Username:<br>
     <input type="text" name="username" /><br>
    
    Password:<br>
     <input type="password" name="password" /><br><br>
    
    <input type="submit" value="Login" />
    
    
</form>

</body>
</html>