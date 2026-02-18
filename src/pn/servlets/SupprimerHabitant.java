package pn.servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import pn.metier.Habitant;
import pn.metier.Menage;

/**
 * Servlet implementation class SupprimerHabitant
 */
@WebServlet("/SupprimerHabitant")
public class SupprimerHabitant extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String VUE = "/WEB-INF/frmhabitant.jsp" ;
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SupprimerHabitant() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Habitant hab = new Habitant();
		//Récupérer le paramètre
        String param=request.getParameter("param");
        int idhabitant=Integer.parseInt(param);
        // applique suppression
		hab.deleteHabitant(idhabitant);;
		
	       
	        //Liste des habitants (table)
	        List<Habitant> lhabt= new ArrayList<Habitant>();
	       
	        lhabt= hab.getHabitant();

	        // recupere les donne
	        request.setAttribute("lhab", lhabt);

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
