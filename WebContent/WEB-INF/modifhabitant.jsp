<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion des Habitants</title>
<link  rel="stylesheet" href="style.css" >
</head>
<body>

<h2>Gestion des Habitants</h2>

<form action="ModifierHabitant" method="post">
    <fieldset>
        <legend>Mise à jour Utilisateur</legend>
           <p>
            <label>N° habitant :</label>
            <input type="text" name="idhabitant" id="idhabitant" size="30" value="${hab.idhabitant}" readonly="readonly" />
        </p>

        <p>
            <label>Nom :</label>
            <input type="text" name="nom" id="nom" size="30" value="${hab.nom}" />
        </p>

        <p>
            <label>Prénom :</label>
            <input type="text" name="prenom" id="prenom" size="30" value="${hab.prenom}"  />
        </p>

        <p>
            <label>Sexe :</label>
            <select name="sexe" >
               <option value="Masculin" ${hab.sexe=='Masculin'?'selected':''}>Masculin</option>
               <option value="Feminin" ${hab.sexe=='Feminin'?'selected':''}>Feminin</option>

            </select>
        </p>

    <p>
    <label>Date de naissance :</label>
    <input type="date" name="datenaissance"
           value="<fmt:formatDate value='${hab.datenaissance}' pattern='yyyy-MM-dd'/>" />
</p>

        <p>
            <label>Lien familial :</label>
            <input type="text" name="lienfamilial" size="30" value="${hab.lienfamilial}" />
        </p>

        <p>
            <label>Profession :</label>
            <input type="text" name="profession" size="30" value="${hab.profession}" />
        </p>

        <p>
            <label>Téléphone :</label>
           <input type="text" name="telephone" value="${hab.telephone}" />

        </p>

        <p>
            <label>Ménage :</label>
            <select name="idmenage">
                <option value="#">Choisissez un ménage</option>
                <c:forEach items="${lmena}" var="mena">
                    <option value="${mena.idmenage}">
                       ${mena.rue} ${mena.porte}

                    </option>
                </c:forEach>
            </select>
        </p>

        <input type="submit" name="ok" value="Valider" />
        <input type="reset" name="No_ok" value="Annuler" />

    </fieldset>
</form>


<c:if test="${!empty lhab}">
    <h3>Liste des Habitants</h3>

    <table border="1" cellpadding="5" cellspacing="0">
        <caption>Liste des Habitants</caption>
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

        <c:forEach items="${lhab}" var="hab">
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
                 <a href="ModifierHabitant?param=${hab.idhabitant}">Moidfier</a>
                 <a href="SupprimerHabitant?param=${hab.idhabitant}">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</c:if>

</body>
</html>
