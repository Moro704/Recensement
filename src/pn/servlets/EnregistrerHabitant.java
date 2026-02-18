package pn.servlets;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import pn.metier.Habitant;
import pn.metier.Menage;

/**
 * Servlet implementation class EnregistrerHabitant
 */
@WebServlet("/EnregistrerHabitant")
public class EnregistrerHabitant extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE = "/WEB-INF/frmhabitant.jsp";
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EnregistrerHabitant() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
        List<Menage> lmenage = new ArrayList<Menage>();
		Menage menage = new Menage();
	        lmenage = menage.getMenage();

	        //Liste des habitants (table)
	        List<Habitant> lhabt= new ArrayList<>();
	        Habitant habt = new Habitant();
	        lhabt= habt.getHabitant();

	        // Envoi vers JSP
	        request.setAttribute("lmena", lmenage);
	        request.setAttribute("lhab", lhabt);

	        request.getServletContext()
	               .getRequestDispatcher(VUE)
	               .forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  // ===== Récupération des données du formulaire
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String sexe = request.getParameter("sexe");
        String DateNaissance = request.getParameter("datenaissance");
        String lienfamilial = request.getParameter("lienfamilial");
        String profession = request.getParameter("profession");
        String telephone = request.getParameter("telephone");
        String Idmenage = request.getParameter("idmenage");

        //Convertir String en date  
        java.util.Date  datenaissance = stringtoDate(DateNaissance); 
      //Convertir String en entier 
        int idmenage = Integer.parseInt(Idmenage);

        // Création objet Habitant
        Habitant hab = new Habitant();
                hab.setNom(nom);
        hab.setPrenom(prenom);
        hab.setSexe(sexe);
        hab.setDatenaissance(datenaissance);
        hab.setLienfamilial(lienfamilial);
        hab.setProfession(profession);
        hab.setTelephone(telephone);
        hab.setIdmenage(idmenage);

        //  Enregistrement dans la base de donne
        hab.enregistrerHabitant(hab);
        doGet(request, response);
	}
	public java.util.Date stringtoDate(String st){
		java.util.Date unedate =new java.util.Date();
		SimpleDateFormat sdf_fr=new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sdf_en=new SimpleDateFormat("yyyy-MM-dd");
		
		if(st.contains("/")) {
			try {
				unedate=sdf_fr.parse(st);
			} catch (ParseException e) {
				
				e.printStackTrace();
			}
		}
		else {
			try {
				unedate=sdf_en.parse(st);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		return unedate;
	}
}
