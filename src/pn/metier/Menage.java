package pn.metier;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class Menage {

    private int idmenage;
    private String rue;
    private String porte;
    private String typelogement;
    private int nombrepersonne;
    private int nombrechambre;
    private int idagent;
    private int idquartier;
	public Menage() {
		// TODO Auto-generated constructor stub
	}
	public int getIdmenage() {
		return idmenage;
	}
	public void setIdmenage(int idmenage) {
		this.idmenage = idmenage;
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
	public String getTypelogement() {
		return typelogement;
	}
	public void setTypelogement(String typelogement) {
		this.typelogement = typelogement;
	}
	public int getNombrepersonne() {
		return nombrepersonne;
	}
	public void setNombrepersonne(int nombrepersonne) {
		this.nombrepersonne = nombrepersonne;
	}
	public int getNombrechambre() {
		return nombrechambre;
	}
	public void setNombrechambre(int nombrechambre) {
		this.nombrechambre = nombrechambre;
	}
	public int getIdagent() {
		return idagent;
	}
	public void setIdagent(int idagent) {
		this.idagent = idagent;
	}
	public int getIdquartier() {
		return idquartier;
	}
	public void setIdquartier(int idquartier) {
		this.idquartier = idquartier;
	}
	 public void enregistrerMenage(Menage m) {
	        String sql = "INSERT INTO menage(rue, porte, typelogement, nombrepersonne, nombrechambre, idagent, idquartier) "
	                   + "VALUES (?,?,?,?,?,?,?)";

	        BDResencement bd = new BDResencement();
	        Connection cnx =null;
	         cnx= bd.seconnecter();

	        try {
	            PreparedStatement pst = cnx.prepareStatement(sql);
	            pst.setString(1, m.getRue());
	            pst.setString(2, m.getPorte());
	            pst.setString(3, m.getTypelogement());
	            pst.setInt(4, m.getNombrepersonne());
	            pst.setInt(5, m.getNombrechambre());
	            pst.setInt(6, m.getIdagent());
	            pst.setInt(7, m.getIdquartier());

	            int i = pst.executeUpdate();
	            if (i != 0)
	                System.out.println("Ménage enregistré avec succès !");
	            else
	                System.out.println("Échec de l'enregistrement du ménage");

	            pst.close();
	            cnx.close();

	        } catch (SQLException e) {
	            System.out.println("Problème lors de l'enregistrement du ménage");
	            e.printStackTrace();
	        }
	    }// fint enregistrement

	    

	    public List<Menage> getMenage() {
	        List<Menage> liste = new ArrayList<>();
	        String sql = "SELECT * FROM menage";

	        BDResencement bd = new BDResencement();
	        Connection cnx = null;
            cnx=bd.seconnecter();
	        try {
	            Statement st = cnx.createStatement();
	            ResultSet rs = st.executeQuery(sql);

	            while (rs.next()) {
	                Menage m = new Menage();
	                m.setIdmenage(rs.getInt(1));
	                m.setRue(rs.getString(2));
	                m.setPorte(rs.getString(3));
	                m.setTypelogement(rs.getString(4));
	                m.setNombrepersonne(rs.getInt(5));
	                m.setNombrechambre(rs.getInt(6));
	                m.setIdagent(rs.getInt(7));
	                m.setIdquartier(rs.getInt(8));

	                liste.add(m);
	            }

	            rs.close();
	            st.close();
	            cnx.close();

	            System.out.println("Récupération des ménages effectuée");

	        } catch (SQLException e) {
	            System.out.println("Erreur de récupération des ménages");
	            e.printStackTrace();
	        }

	        return liste;
	    }// fin recuperation

	   

	    public void updateMenage(Menage m, int idmenage) {
	        String sql = "UPDATE menage SET rue=?, porte=?, typelogement=?, nombrepersonne=?, "
	                   + "nombrechambre=?, idagent=?, idquartier=? WHERE idmenage=?";

	        BDResencement bd = new BDResencement();
	        Connection cnx = bd.seconnecter();

	        try {
	            PreparedStatement pst = cnx.prepareStatement(sql);
	            pst.setString(1, m.getRue());
	            pst.setString(2, m.getPorte());
	            pst.setString(3, m.getTypelogement());
	            pst.setInt(4, m.getNombrepersonne());
	            pst.setInt(5, m.getNombrechambre());
	            pst.setInt(6, m.getIdagent());
	            pst.setInt(7, m.getIdquartier());
	            pst.setInt(8, idmenage);

	            int i = pst.executeUpdate();
	            if (i != 0)
	                System.out.println("Ménage mis à jour !");
	            else
	                System.out.println("Aucune modification effectuée");

	            pst.close();
	            cnx.close();

	        } catch (SQLException e) {
	            System.out.println("Problème de mise à jour du ménage");
	            e.printStackTrace();
	        }
	    }// fin modification

	    

	    public void deleteMenage(int idmenage) {
	        String sql = "DELETE FROM menage WHERE idmenage=?";

	        BDResencement bd = new BDResencement();
	        Connection cnx = null;
             cnx=bd.seconnecter();
	        try {
	            PreparedStatement pst = cnx.prepareStatement(sql);
	            pst.setInt(1, idmenage);

	            int i = pst.executeUpdate();
	            if (i != 0)
	                System.out.println("Ménage supprimé !");
	            else
	                System.out.println("Ménage non trouvé");

	            pst.close();
	            cnx.close();

	        } catch (SQLException e) {
	            System.out.println("Erreur lors de la suppression du ménage");
	            e.printStackTrace();
	        }
	    }// fin suppression

	    

	    public Menage getMenageById(int idmenage) {
	        String sql = "SELECT * FROM menage WHERE idmenage=?";
	        Menage m = new Menage();

	        BDResencement bd = new BDResencement();
	        Connection cnx = null;
            cnx=bd.seconnecter();
	        try {
	            PreparedStatement pst = cnx.prepareStatement(sql);
	            pst.setInt(1, idmenage);
	            ResultSet rs = pst.executeQuery();

	            if (rs.next()) {
	                m.setIdmenage(rs.getInt(1));
	                m.setRue(rs.getString(2));
	                m.setPorte(rs.getString(3));
	                m.setTypelogement(rs.getString(4));
	                m.setNombrepersonne(rs.getInt(5));
	                m.setNombrechambre(rs.getInt(6));
	                m.setIdagent(rs.getInt(7));
	                m.setIdquartier(rs.getInt(8));
	            }

	            rs.close();
	            pst.close();
	            cnx.close();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return m;
	    }
}
