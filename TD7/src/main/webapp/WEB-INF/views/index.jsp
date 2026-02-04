<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Liste des Clients</title>
</head>
<body>
	<div align="center">
		<div style="text-align: right; padding: 10px;">
			Connecté en tant que: <strong>${username}</strong> 
			| <a href="logout">Déconnexion</a>
		</div>
		
		<h2>Liste des Clients</h2>
		<a href="new">Ajouter un nouveau client</a>
		<br/><br/>
		<table border="1">
			<tr>
				<th>ID</th>
				<th>Name</th>
				<th>E-mail</th>
				<th>Address</th>
				<th>Action</th>
			</tr>
			
			<c:forEach items="${listCustomer}" var="customer">
				<tr>
					<td>${customer.id}</td>
					<td>${customer.nom}</td>
					<td>${customer.email}</td>
					<td>${customer.adresse}</td>
					<td>
						<a href="edit?id=${customer.id}">Edit</a>
						&nbsp;&nbsp;&nbsp;
						<a href="delete?id=${customer.id}" 
						   onclick="return confirm('Êtes-vous sûr de vouloir supprimer ce client ?')">
						   Delete
						</a>
					</td>
				</tr>
			</c:forEach>
		</table>
	</div>
</body>
</html>