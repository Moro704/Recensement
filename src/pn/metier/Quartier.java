package pn.metier;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Quartier {
	private int idquartier;
	private String  nomquartier;
	private String  commune;
	private String  ville;

	public Quartier() {
		// TODO Auto-generated constructor stub
	}

	public int getIdquartier() {
		return idquartier;
	}

	public void setIdquartier(int idquartier) {
		this.idquartier = idquartier;
	}

	public String getNomquartier() {
		return nomquartier;
	}

	public void setNomquartier(String nomquartier) {
		this.nomquartier = nomquartier;
	}

	public String getCommune() {
		return commune;
	}

	public void setCommune(String commune) {
		this.commune = commune;
	}

	public String getVille() {
		return ville;
	}

	public void setVille(String ville) {
		this.ville = ville;
	}
   public void EnregistrerQuartier(Quartier qrt) {
	   String sql="insert into quartier(nomquartier,commune, ville) values(?,?,?)";
	   Connection cnx=null;
	   BDResencement bd = new BDResencement();
	   cnx=bd.seconnecter();
	   PreparedStatement pst=null;
	   int i=0;
	   try {
		pst=cnx.prepareStatement(sql);
		pst.setString(1, qrt.getNomquartier());
		pst.setString(2, qrt.getCommune());
		pst.setString(3, qrt.getVille());
		i=pst.executeUpdate();
		if(i!=0) System.out.println("quartier Enregistre ");
		else System.out.println("quartier nom Enregistre ");
	} catch (SQLException e) {
		System.out.println(" problème d'Enregistre  quartier");
		e.printStackTrace();
	}
	   
	   
   }// fin enregistrement;
   public List<Quartier> getQuartier(){
	   List<Quartier> lqrt=new ArrayList<Quartier>();
	   String sql="select * from quartier";
	   Connection cnx=null;
	   BDResencement bd=new BDResencement();
	   cnx=bd.seconnecter();
	   Statement st=null;
	   ResultSet rs=null;
	   try {
		st=cnx.createStatement();
		rs=st.executeQuery(sql);
		while (rs.next()) {
		 Quartier qrt=new Quartier();
		 qrt.setIdquartier(rs.getInt(1));
		 qrt.setNomquartier(rs.getString(2));
		 qrt.setCommune(rs.getString(3));
		 qrt.setVille(rs.getString(4));
		 lqrt.add(qrt);
		 
		}
		rs.close();
		st.close();
		cnx.close();
	    System.out.println("Recuperation quatier effectué !!");
	
	} catch (SQLException e) {
		System.out.println("quartier non Récupere !! ");
		e.printStackTrace();
	}
	   return lqrt;
   }// fin récuperation
 
 public void updateQuartier(Quartier qrt,int idquartier) {
	 String sql="update quartier set nomquartier=?,commune=?,ville=? where ( idquartier=?)";
	   Connection cnx=null;
	   BDResencement bd=new BDResencement();
	   cnx=bd.seconnecter();
	   PreparedStatement pst;
	   int i=0;
	   try {
		pst=cnx.prepareStatement(sql);
		pst.setString(1, qrt.getNomquartier());
		pst.setString(2, qrt.getCommune());
		pst.setString(3, qrt.getVille());
		pst.setInt(4, idquartier);
		i=pst.executeUpdate();
		pst.close();
		cnx.close();
		 
		if(i!=0) System.out.println("Mis à jour Effectuer !!");
		else  System.out.println("Mis à jour Effectuer !!");
	} catch (SQLException e) {
		 System.out.println("problème de Mis à jour Effectuer !!");
		e.printStackTrace();
	}
 }// fin mis à jours
 public void deleteQuartier(int idquartier) {
	 String sql="delete from quartier where (idquartier=?)";
	   Connection cnx=null;
	   BDResencement bd=new BDResencement();
	   cnx=bd.seconnecter();
	   PreparedStatement pst;
	   int i=0;
	   try {
		pst=cnx.prepareStatement(sql);
		pst.setInt(1, idquartier);	
		i=pst.executeUpdate();
		pst.close();
		cnx.close();	 
		if(i!=0) System.out.println("Quartier supprimer !!");
		else  System.out.println("quartier nom supprimer  !!");
	} catch (SQLException e) {
		 System.out.println("problème pour supprimer quartier !!");
		e.printStackTrace();
	}
 }// fin mis à jours
 
 public Quartier getQuartierbyIdquartier(int idquartier) {
	    String sql = "select * from quartier where idquartier=?";
	    Quartier qrt = new Quartier();

	    try (Connection cnx = new BDResencement().seconnecter();
	         PreparedStatement pst = cnx.prepareStatement(sql)) {

	        pst.setInt(1, idquartier);
	        ResultSet rs = pst.executeQuery();

	        if (rs.next()) {
	            qrt.setIdquartier(rs.getInt(1));
	            qrt.setNomquartier(rs.getString(2));
	            qrt.setCommune(rs.getString(3));
	            qrt.setVille(rs.getString(4));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return qrt;
	}

}
