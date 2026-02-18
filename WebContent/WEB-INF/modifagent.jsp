<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion des Agents</title>
  <link  rel="stylesheet" href="style.css" >
</head>
<body>
   <h2>Gestion des Agents</h2>
   
  <form action="ModifierAgent" method="post">
 <fieldset>
  <legend>Modifier Agent</legend>

  <input type="hidden" name="idagent" value="${agent.idagent}" readOnly />

  <p>
    <label>Username :</label>
    <input type="text" name="username" value="${agent.username}" />
  </p>

  <p>
    <label>Password :</label>
    <input type="password" name="password" value="${agent.password}" />
  </p>

  <p>
    <label>Role :</label>
    <select name="role">
      <option value="Agent" ${agent.role=='Agent'?'selected':''}>Agent</option>
      <option value="Administrateur" ${agent.role=='Administrateur'?'selected':''}>Administrateur</option>
    </select>
  </p>

  <input type="submit" value="Modifier" />
 </fieldset>
</form>

   
  <c:if test="${not empty lgt}">

     <h3>Liste des Agents</h3>
     <table border="1" cellpadding="5" cellspacing="0">
     <caption>Liste des Agents</caption>
     <tr>
       <th>N° Agent</th>
       <th>Nom Utilisateur</th>
       <th>Mot de passe</th>
       <th>Role</th>
       <th>Date création</th>
       <th>Action</th>
     </tr>
     <c:forEach items="${lgt}" var="agent"> 
     <tr>
       <td>${agent.idagent}</td>
       <td>${agent.username}</td>
       <td>${agent.password}</td>
       <td>${agent.role}</td>
       <td>${agent.datecreation}</td>
       <td>
       <a href="ModifierAgent?param=${agent.idagent}">Modifier</a>
		  <a href="SupprimerAgent?param=${agent.idagent}">Supprimer</a>
	   </td>
     </tr>
     </c:forEach>
   </table>
   </c:if>
  
</body>
</html>