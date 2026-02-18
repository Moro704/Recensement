<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion des Agents</title>
<link  rel="stylesheet" href="style.css" >
</head>
<body>
    <%@ include file="/WEB-INF/entete.jsp" %>
     <section>
        <article>
           
   
   <form action="EnrgistrerAgent" method="post">
     <fieldset>
     <legend>Nouveau Agent</legend>
      <p>
      <label>Nom Utilisateur:</label> 
      <input type="text" name="username" id="username" size="30" />
      </p>
       <p>
      <label>Mot de passe:</label> 
      <input type="password" name="password" id="password" size="30" />
      </p>
       <p>
      <label>Role:</label>
         <select name="role" > 
          <option value="">choisir le role</option>
          <option value="Agent">Agent</option>
          <option value="Administrateur">Administrateur</option>
       </select>
      </p>
      <input type="submit" name="ok" value="Valider" />
      <input type="reset" name="No_ok" value="Annuler" />
     </fieldset>
   </form>
   
  <c:if test="${not empty lgt}">

     <table>
     <caption>Liste des Agents</caption>
     <thead> 
     <tr>
       <th>N° Agent</th>
       <th>Nom Utilisateur</th>
       <th>Mot de passe</th>
       <th>Role</th>
       <th>Date création</th>
       <th>Actions</th>
       
     </tr>
    
     </thead>
     <c:forEach items="${lgt}" var="agent"> 
      <tbody>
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
     </tbody>
     </c:forEach>
   </table>
   </c:if>
  
        </article>
     </section>
   
</body>
</html>