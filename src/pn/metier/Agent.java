package pn.metier;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;



public class Agent {
	private int idagent;
	private String username;
	private String password;
	private String role;
    private Timestamp datecreation;
	public Agent() {
		// TODO Auto-generated constructor stub
	}
	
    
	public int getIdagent() { 
		return idagent;
	}


	public void setIdagent(int idagent) {
		this.idagent = idagent;
	}


	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
    
	public Timestamp getDatecreation() {
		return datecreation;
	}


 	public void setDatecreation(Timestamp datecreation) {
		this.datecreation = datecreation;
	}


	public void EnregistAgent(Agent agent) {
		String sql="insert into agent(username, password,role) values(?,?,?)";
		Connection cnx=null;
		BDResencement db= new BDResencement();
		cnx=db.seconnecter();
		PreparedStatement pst=null;
		int i=0;
		try {
		
			pst=cnx.prepareStatement(sql);
			pst.setString(1, agent.getUsername());
			pst.setString(2, agent.getPassword());
			pst.setString(3, agent.getRole());
			i=pst.executeUpdate();
			if(i!=0) System.out.println("Enregistrement effectué !!");
			else System.out.println("Enregistrement nom  effectué !!");
			pst.close();
			cnx.close();
		} catch (SQLException e) {
			System.out.println("Problème sur Enregistrement !!");
			e.printStackTrace();
		}
		 
	} //fin enregistrement 
	
	public List<Agent> getAgent(){
		List<Agent> lagent = new ArrayList<Agent>();
		String sql="select * from agent";
		Connection cnx=null;
		BDResencement db= new BDResencement();
		cnx=db.seconnecter();
		Statement st;
		ResultSet rs;
		try {
			
			st=cnx.createStatement();
			rs=st.executeQuery(sql);
			while (rs.next()) {
			  Agent agent=new Agent();
			  agent.setIdagent(rs.getInt(1));
			  agent.setUsername(rs.getString(2));
			  agent.setPassword(rs.getString(3));
			  agent.setRole((rs.getString(4)));
			  agent.setDatecreation(rs.getTimestamp(5));
			  lagent.add(agent);
			}
			rs.close();
			st.close();
			cnx.close();
		 System.out.println("Recuperation effectué !!");
		} catch (SQLException e) {
			 System.out.println("Problème de Recuperation   !!");
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return lagent;
	}//fin récuperation
public void updateAgent(Agent agent,int idagent) {
     String sql="update agent set  username=?,password=?,role=? where (idagent=?)";
     Connection cnx=null;
     BDResencement bd=new BDResencement();
     cnx=bd.seconnecter();
     PreparedStatement pst=null; 
     int i=0;
     try {
		pst=cnx.prepareStatement(sql);
		pst.setString(1, agent.getUsername());
		pst.setString(2, agent.getPassword());
		pst.setString(3, agent.getRole());
		pst.setInt(4, idagent);
		i=pst.executeUpdate();
		if(i!=0) System.out.println("Enregistrement modifié!!!");
		else System.out.println("Enregistrement non modifié !!!");
		pst.close(); cnx.close();
	} catch (SQLException e) {
		System.out.println("Problème  modification !!!");
		e.printStackTrace();
	}
     
}//fin modification 
public void deleteAgent(int idagent) {
	String sql = "DELETE FROM agent WHERE idagent=?";
     Connection cnx=null;
     BDResencement bd=new BDResencement();
     cnx=bd.seconnecter();
     PreparedStatement pst=null;
     
     int i=0;
     try {
		pst=cnx.prepareStatement(sql);
		pst.setInt(1, idagent);
		i=pst.executeUpdate();
		if(i!=0) System.out.println("agent Supprimer!!!");
		else System.out.println("agent non supprimer!!!");
		pst.close(); cnx.close();
	} catch (SQLException e) {
		System.out.println("Problème pour supprimer agent !!!");
		e.printStackTrace();
	}
}//fin suppressions
public Agent getAgentbyIdagent(int idagent) {
	Agent agent = new Agent();
	 String sql="select * from agent where (idagent=?)";
     Connection cnx=null;
     BDResencement bd=new BDResencement();
     cnx=bd.seconnecter();
     PreparedStatement pst=null;
     ResultSet rs=null;
     
      try {
		pst=cnx.prepareStatement(sql);
		pst.setInt(1, idagent);
		rs=pst.executeQuery();
		while(rs.next()) {
			agent.setIdagent(rs.getInt(1));
			agent.setUsername(rs.getString(2));
			agent.setPassword(rs.getString(3));
			agent.setRole(rs.getString(4));
		}
		rs.close();
		pst.close();
		cnx.close();
		System.out.println(" pour idexe quartier !!!");
	} catch (SQLException e) {
		System.out.println("Problème pour idexe quartier !!!");
		e.printStackTrace();
	}
    return agent;	
}
}
