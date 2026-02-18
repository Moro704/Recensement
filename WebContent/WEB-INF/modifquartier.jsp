<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link  rel="stylesheet" href="style.css" >
</head>
<body>
<form action="ModifierQuartier" method="post">
<fieldset>
     <legend>les information sur le quartier</legend>
     <p>
      <label>N° quartier:</label>
       <input type="text" name="idquartier" value="${quartier.idquartier}" readOnly />
     </p>
     <p>
      <label>Nom du quartier:</label>
      <input type="text"  name="nomquartier" id="nomquartier" size="30"  value="${quartier.nomquartier}" />
     </p>
     <p>
      <label>Commune :</label>
      <input type="text"  name="commune" id="commune" size="30" value="${quartier.commune}" />
     </p>
     <p>
      <label>Ville :</label>
      <input type="text"  name="ville" id="ville" size="30" value="${quartier.ville}" />
     </p>
      
      <input type="submit" name="ok" value="modifier" />
      <input type="reset" name="No_ok" value="Annuler" />
    
</fieldset>
</form>
   <c:if test="${!empty lquartier}">
      <table border="1" cellpadding="5" cellspacing="0">
      <caption>La liste des quartier</caption>
  <tr>
    <th>N° du quartier</th>
    <th>NomQuarier </th>
    <th>commune </th>
    <th>Ville </th>
    <th>Action</th>
  </tr>
  <c:forEach items="${lquartier}" var="quartier">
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
  </c:forEach>
  
</table>
   </c:if>



</body>
</html>