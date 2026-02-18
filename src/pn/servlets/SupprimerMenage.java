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
 * Servlet implementation class SupprimerMenage
 */
@WebServlet("/SupprimerMenage")
public class SupprimerMenage extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE="/WEB-INF/frmmenage.jsp";
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SupprimerMenage() {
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
		 // applique methode supprimer
		 menage.deleteMenage(idmenage);;
		// liste des agent
	
			
				// liste menage 
				    List<Menage> lmenage=new ArrayList<Menage>();
				   
				    lmenage=menage.getMenage();
				 
				    
				 // Placer les données dans le Request
				
				     request.setAttribute("lmena", lmenage);
				     
				  

				 request.getServletContext().getRequestDispatcher(VUE).forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
