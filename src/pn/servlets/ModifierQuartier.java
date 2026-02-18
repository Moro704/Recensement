package pn.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import pn.metier.Quartier;

/**
 * Servlet implementation class ModifierQuartier
 */
@WebServlet("/ModifierQuartier")
public class ModifierQuartier extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE1="/WEB-INF/frmquartier.jsp";   
	private static final String VUE2="/WEB-INF/modifquartier.jsp";   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ModifierQuartier() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Quartier quartier=new Quartier();
		// récupérer l'id
		
		String param=request.getParameter("param");
		int idquartier=Integer.parseInt(param);
		// récupérer l'agent
		
		quartier=quartier.getQuartierbyIdquartier(idquartier);
		// récupérer la liste
		List<Quartier> lqrt=new ArrayList<Quartier>();
		lqrt=quartier.getQuartier();
		request.setAttribute("quartier", quartier);
		request.setAttribute("lquartier", lqrt);
		
		request.getServletContext().getRequestDispatcher(VUE2).forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int idquartier=Integer.parseInt(request.getParameter("idquartier"));
		String nomquartier=request.getParameter("nomquartier");
		String commune=request.getParameter("commune");
		String ville=request.getParameter("ville");
		// Redirection pour éviter la duplication
        
		
		Quartier qrt= new Quartier();
		qrt.setNomquartier(nomquartier);
		qrt.setCommune(commune);
		qrt.setVille(ville);
		
		qrt.updateQuartier(qrt, idquartier);
		
		List<Quartier> lqrt=new ArrayList<Quartier>();
		lqrt = qrt.getQuartier();
		request.setAttribute("lquartier", lqrt);

		request.getServletContext().getRequestDispatcher(VUE1).forward(request, response);
		
	}

}
