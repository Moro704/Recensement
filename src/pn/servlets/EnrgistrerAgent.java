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
 * Servlet implementation class EnrgistrerAgent
 */
@WebServlet("/EnrgistrerAgent")
public class EnrgistrerAgent extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE="/WEB-INF/frmagent.jsp";
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EnrgistrerAgent() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		Agent agent= new  Agent();
		List<Agent> lagent=new ArrayList<Agent>();
	    
	    lagent=agent.getAgent();
	  

	    request.setAttribute("lgt", lagent);
	    System.out.println("Nombre d'agents = " + lagent.size());
	    request.getServletContext().getRequestDispatcher(VUE).forward(request, response);
	    
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 
       
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String role = request.getParameter("role");
            
            Agent agent = new Agent();
            agent.setUsername(username);
            agent.setPassword(password);
            agent.setRole(role);
            
            // Enregistrement
            agent.EnregistAgent(agent);
            
            // Redirection pour éviter la duplication
           
            doGet(request, response);
        
    }
	

}
