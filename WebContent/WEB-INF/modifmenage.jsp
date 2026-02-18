<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion des Ménages</title>
<link  rel="stylesheet" href="style.css" >
</head>
<body>

<h2>Gestion des Ménages</h2>

<form action="ModifierMenage" method="post">
    <fieldset>
        <legend>Nouveau Ménage</legend>

        <p>
            <label>Rue :</label>
            <input type="text" name="idmenage"  id="idmenage" size="30" value="${m.idmenage }"/>
        </p>
        <p>
            <label>Rue :</label>
            <input type="text" name="rue"  id="rue" size="30" value="${m.rue}" />
        </p>

        <p>
            <label>Porte :</label>
            <input type="text" name="porte" id="porte" size="20" value="${m.porte }"/>
        </p>

        <p>
            <label>Type de logement :</label>
            <select name="typelogement" >
                <option value="#">Choisir</option>
                <option value="Maison" ${m.typelogement=='Maisson'?'selected':''}>Maison</option>
                <option value="Appartement"${m.typelogement=='Appartement'?'selected':''}>Appartement</option>
                <option value="Studio" ${m.typelogement=='Studio'?'selected':''}>Studio</option>
                <option value="Autre" ${m.typelogement=='Autre'?'selected':''}>Autre</option>
            </select>
        </p>

        <p>
            <label>Nombre de personnes :</label>
            <input type="text" name="nombrepersonne" id="nombrepersonne" value="${m.nombrepersonne }"/>
        </p>

        <p>
            <label>Nombre de chambres :</label>
            <input type="text" name="nombrechambre" id="nombrechambre" value="${m.nombrechambre }"/>
        </p>

       <p>
				<label>N° agent:</label>
				<select name="idagent">
				<option value="#">Choisissez un agent : </option>
				<c:forEach  items="${lagt}" var="agent">
				<option value="${agent.idagent}">${agent.username} </option>
				</c:forEach>
				</select>
		</p>
        <p>
				<label>N° Quartier:</label>
				<select name="idquartier">
				<option value="#">Choisissez une quartier : </option>
				<c:forEach  items="${lqart}" var="qart">
				<option value="${qart.idquartier}">${qart.nomquartier} </option>
				</c:forEach>
				</select>
		</p>
       
         <input type="submit" name="ok" value="Enregistrer" />
         <input type="reset" name="No_ok" value="Annuler" />
       
       
    </fieldset>
</form>



<c:if test="${!empty lmena}">
    <h3>Liste des Ménages</h3>

    <table border="1" cellpadding="5" cellspacing="0">
        <caption>Liste des Ménages</caption>
        <tr>
            <th>ID</th>
            <th>Rue</th>
            <th>Porte</th>
            <th>Type logement</th>
            <th>Nombres personnes</th>
            <th>Nombres chambres</th>
            <th>ID Agent</th>
            <th>ID Quartier</th>
            <th>Action</th>
        </tr>

       <c:forEach items="${lmena}" var="m">
            <tr>
                <td>${m.idmenage}</td>
                <td>${m.rue}</td>
                <td>${m.porte}</td>
                <td>${m.typelogement}</td>
                <td>${m.nombrepersonne}</td>
                <td>${m.nombrechambre}</td>
                <td>${m.idagent}</td>
                <td>${m.idquartier}</td>
                <td>
                  <a href="ModifierMenage?param=${m.idmenage}">Modifier</a>
                  <a href="SupprimerMenage?param=${m.idmenage}">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</c:if> 

</body>
</html>
