package pn.metier;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class BDResencement {
  
	public BDResencement() {
		// TODO Auto-generated constructor stub
	}
	
	   public Connection seconnecter() {
		   String url="jdbc:mysql://localhost:3306/recensement";
		   String user="agentrecensement";
		   String password="ufp@groupe6";
		   Connection cnx=null;
		  try {
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("Driver acceptez");
		} catch (ClassNotFoundException e) {
			System.out.println("Driver non acceptez");
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		   try {
			cnx=DriverManager.getConnection(url, user, password);
			if(cnx!=null) System.out.println("Connexion établie !");
			else System.out.println("Connexion non établie !");
		} catch (SQLException e) {
			System.out.println("Connexion non établie !");
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		   
		   return cnx;
	   }
	   
	   public static void main(String[] args) {
		   BDResencement db= new BDResencement();
		   db.seconnecter();
	}
}
