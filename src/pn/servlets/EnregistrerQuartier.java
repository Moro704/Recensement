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
 * Servlet implementation class EnregistrerQuartier
 */
@WebServlet("/EnregistrerQuartier")
public class EnregistrerQuartier extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private static final String VUE="/WEB-INF/frmquartier.jsp";  
    
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EnregistrerQuartier() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Quartier> lqrt = new ArrayList<Quartier>();
		Quartier qrt= new Quartier();
		lqrt=qrt.getQuartier();
		request.setAttribute("lquartier", lqrt);
		request.getServletContext().getRequestDispatcher(VUE).forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nomquartier=request.getParameter("nomquartier");
		String commune=request.getParameter("commune");
		String ville=request.getParameter("ville");
		// Redirection pour éviter la duplication
        
		
		Quartier qrt= new Quartier();
		qrt.setNomquartier(nomquartier);
		qrt.setCommune(commune);
		qrt.setVille(ville);
		
		qrt.EnregistrerQuartier(qrt);
		
		doGet(request, response);
	}

}
