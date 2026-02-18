package pn.metier;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VueHabitantQuartier {
	    private String nomquartier;
	    private String commune;
	    private String rue;
	    private String porte;
	    private int nombrepersonne;
	    private String nom;
	    private String prenom;
	    private String sexe;
	    private String lienfamilial;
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
		public String getRue() {
			return rue;
		}
		public void setRue(String rue) {
			this.rue = rue;
		}
		public String getPorte() {
			return porte;
		}
		public void setPorte(String porte) {
			this.porte = porte;
		}
		public int getNombrepersonne() {
			return nombrepersonne;
		}
		public void setNombrepersonne(int nombrepersonne) {
			this.nombrepersonne = nombrepersonne;
		}
		public String getNom() {
			return nom;
		}
		public void setNom(String nom) {
			this.nom = nom;
		}
		public String getPrenom() {
			return prenom;
		}
		public void setPrenom(String prenom) {
			this.prenom = prenom;
		}
		public String getSexe() {
			return sexe;
		}
		public void setSexe(String sexe) {
			this.sexe = sexe;
		}
		public String getLienfamilial() {
			return lienfamilial;
		}
		public void setLienfamilial(String lienfamilial) {
			this.lienfamilial = lienfamilial;
		}
	    
		public List<VueHabitantQuartier> gevthQ() {

	        List<VueHabitantQuartier> liste = new ArrayList<>();
	        String sql = "SELECT * FROM infoquartier"; // nom de ta VIEW
	        Connection cnx=null;
			BDResencement db= new BDResencement();
			cnx=db.seconnecter();
			Statement st;
			ResultSet rs;
	        try {
	        	st= cnx.createStatement();
	            rs = st.executeQuery(sql);

	            while (rs.next()) {
	                VueHabitantQuartier v = new VueHabitantQuartier();
	                v.setNomquartier(rs.getString("nomquartier"));
	                v.setCommune(rs.getString("commune"));
	                v.setRue(rs.getString("rue"));
	                v.setPorte(rs.getString("porte"));
	                v.setNombrepersonne(rs.getInt("nombrepersonne"));
	                v.setNom(rs.getString("nom"));
	                v.setPrenom(rs.getString("prenom"));
	                v.setSexe(rs.getString("sexe"));
	                v.setLienfamilial(rs.getString("lienfamilial"));

	                liste.add(v);
	            }

	        } catch (SQLException  e) {
	            e.printStackTrace();
	        }

	        return liste;
	    } 
		
		public List<VueHabitantQuartier> getVueByQuartier(String nomQuartier) {

		    List<VueHabitantQuartier> liste = new ArrayList<>();
		    String sql = "SELECT * FROM infoquartier WHERE nomquartier = ?";

		    Connection cnx = null;
		    PreparedStatement pst = null;
		    ResultSet rs = null;

		    try {
		        cnx = new BDResencement().seconnecter();
		        pst = cnx.prepareStatement(sql);
		        pst.setString(1, nomQuartier);

		        rs = pst.executeQuery();

		        while (rs.next()) {
		            VueHabitantQuartier v = new VueHabitantQuartier();

		            v.setNomquartier(rs.getString("nomquartier"));
		            v.setCommune(rs.getString("commune"));
		            v.setRue(rs.getString("rue"));
		            v.setPorte(rs.getString("porte"));
		            v.setNombrepersonne(rs.getInt("nombrepersonne"));
		            v.setNom(rs.getString("nom"));
		            v.setPrenom(rs.getString("prenom"));
		            v.setSexe(rs.getString("sexe"));
		            v.setLienfamilial(rs.getString("lienfamilial"));

		            liste.add(v);
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    } finally {
		        try {
		            if (rs != null) rs.close();
		            if (pst != null) pst.close();
		            if (cnx != null) cnx.close();
		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
		    }

		    return liste;
		}

	    
}
