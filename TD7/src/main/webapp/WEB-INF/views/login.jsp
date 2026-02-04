<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Connexion</title>
</head>
<body>
	<div align="center">
		<h2>Connexion</h2>
		
		<c:if test="${not empty error}">
			<p style="color: red;">${error}</p>
		</c:if>
		
		<form action="login" method="post">
			<table border="1">
				<tr>
					<td>Nom d'utilisateur:</td>
					<td><input type="text" name="username" required autofocus/></td>
				</tr>
				<tr>
					<td>Mot de passe:</td>
					<td><input type="password" name="password" required/></td>
				</tr>
				<tr>
					<td colspan="2" align="center">
						<input type="submit" value="Se connecter"/>
					</td>
				</tr>
			</table>
		</form>
	</div>
</body>
</html>