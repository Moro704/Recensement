package pn.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import pn.metier.VueHabitantQuartier;


/**
 * Servlet implementation class RechercheHabitant
 */
@WebServlet("/RechercheHabitant")
public class RechercheHabitant extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE="/WEB-INF/ToutQuartier.jsp";   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RechercheHabitant() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getServletContext().getRequestDispatcher(VUE).forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
String nomquartier=request.getParameter("nomquartier");
		
		// Récupérer les données du formulaires
		VueHabitantQuartier vhq=new VueHabitantQuartier();
		List<VueHabitantQuartier> lvhq=new ArrayList<VueHabitantQuartier>();
		lvhq= vhq.getVueByQuartier(nomquartier);
		request.setAttribute("linfo", lvhq);
		request.setAttribute("nomquartier", nomquartier);
		request.getServletContext().getRequestDispatcher(VUE).forward(request, response);
		//doGet(request, response);
	}

}
