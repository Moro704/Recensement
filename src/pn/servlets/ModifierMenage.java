package pn.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import pn.metier.Agent;
import pn.metier.Menage;
import pn.metier.Quartier;

/**
 * Servlet implementation class ModifierMenage
 */
@WebServlet("/ModifierMenage")
public class ModifierMenage extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE1="/WEB-INF/frmmenage.jsp";   
	private static final String VUE2="/WEB-INF/modifmenage.jsp";   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ModifierMenage() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 Menage menage= new Menage();
		 String param=request.getParameter("param");
		 int idmenage=Integer.parseInt(param);
		 menage=menage.getMenageById(idmenage);
		// liste des agent
				 List<Agent> lagent=new ArrayList<Agent>();
				    Agent agent= new  Agent();
				    lagent=agent.getAgent();
				    
				//liste des quartier
				List<Quartier> lqrt = new ArrayList<Quartier>();
				Quartier qrt= new Quartier();
				lqrt=qrt.getQuartier();
				
			
				// liste menage 
				    List<Menage> lmenage=new ArrayList<Menage>();
				   
				    lmenage=menage.getMenage();
				 
				    
				 // Placer les données dans le Request
				    request.setAttribute("lagt", lagent);
				     request.setAttribute("lqart", lqrt);
				     request.setAttribute("m", menage);
				     request.setAttribute("lmena", lmenage);
				     
				  System.out.println("Nombre de menage!!!  = " + lagent.size());

				 request.getServletContext().getRequestDispatcher(VUE2).forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		// Récupérer les données du formulaires
		int idmenage=Integer.parseInt(request.getParameter("idmenage"));
		String rue=request.getParameter("rue");
		String porte=request.getParameter("porte");
		String typelogement=request.getParameter("typelogement");
		String Nombrepersonne=request.getParameter("nombrepersonne");
		String Nombrechambre=request.getParameter("nombrechambre");
		String Idagent=request.getParameter("idagent");
		String Idquartier=request.getParameter("idquartier");
		
		//Convertir un String en entier
		int nombrepersonne=Integer.parseInt(Nombrepersonne);
		int nombrechambre=Integer.parseInt(Nombrechambre);
		int idagent=Integer.parseInt(Idagent);
		int idquartier=Integer.parseInt(Idquartier);
		
		// declaration du menage 
	 
	   Menage mena = new Menage();
	    mena.setRue(rue);
	    mena.setPorte(porte);
	    mena.setTypelogement(typelogement);
	    mena.setNombrepersonne(nombrepersonne);
	    mena.setNombrechambre(nombrechambre);
	    mena.setIdagent(idagent);
	    mena.setIdquartier(idquartier);
	 // Appliquer les modifications
	    mena.updateMenage(mena, idmenage);

	    //récupere mis à jour du menage 
	    List<Menage> lmenage=new ArrayList<Menage>();
	    
	    lmenage=mena.getMenage();
	    
	    request.setAttribute("lmena", lmenage);
	    
	    
       
        request.getServletContext().getRequestDispatcher(VUE1).forward(request, response);
	
	}

}
