<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link  rel="stylesheet" href="style.css" >
</head>
<body>
  <%@ include file="/WEB-INF/entete.jsp" %>
     <section>
        <article>
<form action="EnregistrerQuartier" method="post">
<fieldset>
     <legend>les information sur le quartier</legend>
     <p>
      <label>Nom du quartier:</label>
      <input type="text"  name="nomquartier" id="nomquartier" size="30" />
    </p>
     <p>
      <label>Commune :</label>
      <input type="text"  name="commune" id="commune" size="30" />
     </p>
     <p>
      <label>Ville :</label>
      <input type="text"  name="ville" id="ville" size="30" />
     </p>
      
      <input type="submit" name="ok" value="Enregistrer" />
      <input type="reset" name="No_ok" value="Annuler" />
    
</fieldset>
</form>
   <c:if test="${!empty lquartier}">
      <table >
      <caption>La liste des quartier</caption>
   <thead> 
  <tr>
    <th>N° du quartier</th>
    <th>NomQuarier </th>
    <th>commune </th>
    <th>Ville </th>
    <th>Actions</th>
  </tr>
  </thead> 
  <c:forEach items="${lquartier}" var="quartier">
  <tbody> 
    <tr>
    <td>${quartier.idquartier}</td>
    <td>${quartier.nomquartier}</td>
    <td>${quartier.commune}</td>
    <td>${quartier.ville}</td>
    <td>
    <a href="ModifierQuartier?param=${quartier.idquartier }">Modifier</a>
    <a href="SupprimerQuartier?param=${quartier.idquartier }">Supprimer</a>
    </td>
  </tr>
  </tbody> 
  </c:forEach>
  
</table>
   </c:if>
 
        </article>
     </section>
   


</body>
</html>