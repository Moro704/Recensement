<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion des Habitants</title>
<link  rel="stylesheet" href="style.css" >
</head>
<body>
  <%@ include file="/WEB-INF/entete.jsp" %>
     <section>
        <article>
   
     <form action="EnregistrerHabitant" method="post">
    <fieldset>
        <legend>Nouvel Habitant</legend>

        <p>
            <label>Nom :</label>
            <input type="text" name="nom" id="nom" size="30" />
        </p>

        <p>
            <label>Prénom :</label>
            <input type="text" name="prenom" id="prenom" size="30"  />
        </p>

        <p>
            <label>Sexe :</label>
            <select name="sexe" required>
                <option value="#">Choisir</option>
                <option value="Masculin">Masculin</option>
                <option value="Féminin">Féminin</option>
            </select>
        </p>

        <p>
            <label>Date de naissance :</label>
            <input type="date" name="datenaissance" />
        </p>

        <p>
            <label>Lien familial :</label>
            <input type="text" name="lienfamilial" size="30" />
        </p>

        <p>
            <label>Profession :</label>
            <input type="text" name="profession" size="30" />
        </p>

        <p>
            <label>Téléphone :</label>
            <input type="text" name="telephone" size="20" />
        </p>

        <p>
            <label>Ménage :</label>
            <select name="idmenage" required>
                <option value="#">Choisissez un ménage</option>
                <c:forEach items="${lmena}" var="mena">
                    <option value="${mena.idmenage}">
                        ${mena.rue}&nbsp; ${mena.porte}
                    </option>
                </c:forEach>
            </select>
        </p>

        <input type="submit" name="ok" value="Enregistrer" />
        <input type="reset" name="No_ok" value="Annuler" />

    </fieldset>
</form>


<c:if test="${! empty lhab}">

    <table >
        <caption>Liste des Habitants</caption>
        <thead> 
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Sexe</th>
            <th>Date naissance</th>
            <th>Lien familial</th>
            <th>Profession</th>
            <th>Téléphone</th>
            <th>N° du Ménage</th>
            <th>Actions</th>
        </tr>
        </thead> 
        <c:forEach items="${lhab}" var="hab">
          <tbody> 
            <tr>
                <td>${hab.idhabitant}</td>
                <td>${hab.nom}</td>
                <td>${hab.prenom}</td>
                <td>${hab.sexe}</td>
                <td>${hab.datenaissance}</td>
                <td>${hab.lienfamilial}</td>
                <td>${hab.profession}</td>
                <td>${hab.telephone}</td>
                <td>${hab.idmenage}</td>
                <td>
                 <a href="ModifierHabitant?param=${hab.idhabitant}">Modifier</a>
                 <a href="SupprimerHabitant?param=${hab.idhabitant}">Supprimer</a>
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
