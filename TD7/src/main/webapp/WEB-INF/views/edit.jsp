<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modifier Client</title>
</head>
<body>
	<div align="center">
		<h2>Modifier Client</h2>
		<form:form action="update" method="post" modelAttribute="customer">
			<form:hidden path="id"/>
			
			<table border="1">
				<tr>
					<td>ID:</td>
					<td>${customer.id}</td>
				</tr>
				<tr>
					<td>Name:</td>
					<td><form:input path="nom" /></td>
				</tr>
				<tr>
					<td>Email:</td>
					<td><form:input path="email" /></td>
				</tr>
				<tr>
					<td>Address:</td>
					<td><form:input path="adresse" /></td>
				</tr>
				<tr>
					<td colspan="2">
						<input type="submit" value="Mettre à jour">
						&nbsp;&nbsp;
						<a href="${pageContext.request.contextPath}/list">Annuler</a>
					</td>
				</tr>
			</table>
		</form:form>
	</div>
</body>
</html>