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
 * Servlet implementation class ModifierAgent
 */
@WebServlet("/ModifierAgent")
public class ModifierAgent extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE1="/WEB-INF/frmagent.jsp";  
	private static final String VUE2="/WEB-INF/modifagent.jsp";  
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ModifierAgent() {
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

	        // récupérer l'agent
	        agent = agent.getAgentbyIdagent(idagent);

	        // récupérer la liste
	        List<Agent> lagent = new ArrayList<Agent>();
	        lagent = agent.getAgent();
	        request.setAttribute("agent", agent);
	        request.setAttribute("lgt", lagent);

	        request.getServletContext()
	               .getRequestDispatcher(VUE2)
	               .forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        int idagent = Integer.parseInt(request.getParameter("idagent"));
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        Agent agent = new Agent();
        agent.setUsername(username);
        agent.setPassword(password);
        agent.setRole(role);

        agent.updateAgent(agent, idagent);

        List<Agent> lagent = agent.getAgent();
        request.setAttribute("lgt", lagent);

        request.getServletContext()
               .getRequestDispatcher(VUE1)
               .forward(request, response);
	}

}
