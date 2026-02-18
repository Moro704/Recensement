<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion des RQV</title>
<link rel="stylesheet" href="style.css">
</head>
<body>
	<%@ include file="/WEB-INF/entete.jsp"%>
	<section>
		<article>
			<form action="VoirToutQuartier" method="post">
				<fieldset>
					<legend>Afficher tout les Quartiers</legend>
					<input type="submit" name="ok1" value="Afficher" />
				</fieldset>
			</form>
			<form action="RechercheHabitant" method="post">
				<fieldset>
					<legend>Recherche par Habitant </legend>
					<label>Saisir une date : </label> <input type="nomquartier" name="nomquartier"
						id="nomquartier" /> <input type="submit" name="ok2" value="Go" />
				</fieldset>
			</form>
			<br/> <br/>
			<c:if test="${!empty linfo }">
				<table border=1>
					<caption>LISTE Habitant des Quartier: ${nomquartier}</caption>
					<tr>
						<th>Non du quartier</th>
						<th>Commune</th>
						<th>Rue</th>
						<th>Port</th>
						<th>Nombre de Personne</th>
						<th>Nom</th>
						<th>Prenom</th>
						<th>Sexe</th>
						<th>Lien avec la famille</th>
						
					</tr>
					<c:forEach items="${linfo}" var="info">
						<tr>
							<td>${info.nomquartier}</td>
							<td>${info.commune}</td>
							<td>${info.rue}</td>
							<td>${info.porte}</td>
							<td>${info.nombrepersonne}</td>
							<td>${info.nom}</td>
							<td>${info.prenom}</td>
							<td>${info. sexe}</td>
							<td>${info.lienfamilial}</td>
						</tr>
					</c:forEach>
				</table>
			</c:if>
		</article>
		<aside>
			Nous somme groupe 6
		</aside>
	</section>
	
</body>
</html>