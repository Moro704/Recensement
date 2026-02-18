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

/**
 * Servlet implementation class SupprimerAgent
 */
@WebServlet("/SupprimerAgent")
public class SupprimerAgent extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE="/WEB-INF/frmagent.jsp";  
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SupprimerAgent() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 Agent agent = new Agent();

	        // récupérer l'id
	        String param = request.getParameter("param");
	        int idagent = Integer.parseInt(param);
            agent.deleteAgent(idagent);
	        // récupérer la liste
	        List<Agent> lagent = new ArrayList<Agent>();
	        lagent = agent.getAgent();
	    
	        request.setAttribute("lgt", lagent);

	        request.getServletContext()
	               .getRequestDispatcher(VUE)
	               .forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
