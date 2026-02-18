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
 * Servlet implementation class SupprimerQuartier
 */
@WebServlet("/SupprimerQuartier")
public class SupprimerQuartier extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE="/WEB-INF/frmquartier.jsp";   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SupprimerQuartier() {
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
		
		quartier.deleteQuartier(idquartier);
		// récupérer la liste
		List<Quartier> lqrt=new ArrayList<Quartier>();
		lqrt=quartier.getQuartier();
	
		request.setAttribute("lquartier", lqrt);
		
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
