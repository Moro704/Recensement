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
 * Servlet implementation class VoirToutQuartier
 */
@WebServlet("/VoirToutQuartier")
public class VoirToutQuartier extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE="/WEB-INF/ToutQuartier.jsp";    
    /**
     * @see HttpServlet#HttpServlet()
     */
    public VoirToutQuartier() {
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
		VueHabitantQuartier vhq=new VueHabitantQuartier();
		List<VueHabitantQuartier> lvhq=new ArrayList<VueHabitantQuartier>();
		lvhq= vhq.gevthQ();
		request.setAttribute("linfo", lvhq);
		request.getServletContext().getRequestDispatcher(VUE).forward(request, response);
	}

}
