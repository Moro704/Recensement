package pn.metier;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Habitant {
	    private int idhabitant;
	    private String nom;
	    private String prenom;
	    private String sexe;
	    private Date datenaissance;
	    private String lienfamilial;
	    private String profession;
	    private String telephone;
	    private int idmenage;
	public Habitant() {
		// TODO Auto-generated constructor stub
	}
	public int getIdhabitant() {
		return idhabitant;
	}
	public void setIdhabitant(int idhabitant) {
		this.idhabitant = idhabitant;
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
	public Date getDatenaissance() {
		return datenaissance;
	}
	public void setDatenaissance(Date datenaissance) {
		this.datenaissance = datenaissance;
	}
	public String getLienfamilial() {
		return lienfamilial;
	}
	public void setLienfamilial(String lienfamilial) {
		this.lienfamilial = lienfamilial;
	}
	public String getProfession() {
		return profession;
	}
	public void setProfession(String profession) {
		this.profession = profession;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public int getIdmenage() {
		return idmenage;
	}
	public void setIdmenage(int idmenage) {
		this.idmenage = idmenage;
	}
	

    public void enregistrerHabitant(Habitant h) {

        String sql = "INSERT INTO habitant(nom, prenom, sexe, datenaissance, lienfamilial, profession, telephone, idmenage) "
                   + "VALUES (?,?,?,?,?,?,?,?)";

        BDResencement bd = new BDResencement();
        Connection cnx = null;
        cnx = bd.seconnecter();

        try {
            PreparedStatement pst = cnx.prepareStatement(sql);
            pst.setString(1, h.getNom());
            pst.setString(2, h.getPrenom());
            pst.setString(3, h.getSexe());
            pst.setDate(4,new java.sql.Date( h.getDatenaissance().getTime()));
            pst.setString(5, h.getLienfamilial());
            pst.setString(6, h.getProfession());
            pst.setString(7, h.getTelephone());
            pst.setInt(8, h.getIdmenage());

            int i = pst.executeUpdate();
            if (i != 0)
                System.out.println("Habitant enregistré avec succès !");
            else
                System.out.println("Échec d'enregistrement habitant");

            pst.close();
            cnx.close();

        } catch (SQLException e) {
            System.out.println("Problème lors de l'enregistrement habitant");
            e.printStackTrace();
        }
    }// fin enregistrement

   
    public List<Habitant> getHabitant() {

        List<Habitant> liste = new ArrayList<>();
        String sql = "SELECT * FROM habitant";

        BDResencement bd = new BDResencement();
        Connection cnx = null;
        cnx = bd.seconnecter();

        try {
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                Habitant h = new Habitant();
                h.setIdhabitant(rs.getInt(1));
                h.setNom(rs.getString(2));
                h.setPrenom(rs.getString(3));
                h.setSexe(rs.getString(4));
                h.setDatenaissance(rs.getDate(5));
                h.setLienfamilial(rs.getString(6));
                h.setProfession(rs.getString(7));
                h.setTelephone(rs.getString(8));
                h.setIdmenage(rs.getInt(11));

                liste.add(h);
            }

            rs.close();
            st.close();
            cnx.close();

            System.out.println("Récupération des habitants effectuée");

        } catch (SQLException e) {
            System.out.println("Erreur récupération habitant");
            e.printStackTrace();
        }

        return liste;
    }// fin récupération

    

    public void updateHabitant(Habitant h, int idhabitant) {

        String sql = "UPDATE habitant SET nom=?, prenom=?, sexe=?, datenaissance=?, "
                   + "lienfamilial=?, profession=?, telephone=?, idmenage=? WHERE idhabitant=?";

        BDResencement bd = new BDResencement();
        Connection cnx = null;
        cnx = bd.seconnecter();

        try {
            PreparedStatement pst = cnx.prepareStatement(sql);
            pst.setString(1, h.getNom());
            pst.setString(2, h.getPrenom());
            pst.setString(3, h.getSexe());
            pst.setDate(4,new java.sql.Date(h.getDatenaissance().getTime()) );
            pst.setString(5, h.getLienfamilial());
            pst.setString(6, h.getProfession());
            pst.setString(7, h.getTelephone());
            pst.setInt(8, h.getIdmenage());
            pst.setInt(9, idhabitant);

            int i = pst.executeUpdate();
            if (i != 0)
                System.out.println("Habitant mis à jour !");
            else
                System.out.println("Aucune modification");

            pst.close();
            cnx.close();

        } catch (SQLException e) {
            System.out.println("Erreur mise à jour habitant");
            e.printStackTrace();
        }
    }// fin mis à jours

  
    public void deleteHabitant(int idhabitant) {

        String sql = "DELETE FROM habitant WHERE idhabitant=?";

        BDResencement bd = new BDResencement();
        Connection cnx = null;
        cnx = bd.seconnecter();

        try {
            PreparedStatement pst = cnx.prepareStatement(sql);
            pst.setInt(1, idhabitant);

            int i = pst.executeUpdate();
            if (i != 0)
                System.out.println("Habitant supprimé !");
            else
                System.out.println("Habitant non trouvé");

            pst.close();
            cnx.close();

        } catch (SQLException e) {
            System.out.println("Erreur suppression habitant");
            e.printStackTrace();
        }
    }// fin suppression
     

    public Habitant getHabitantById(int idhabitant) {

        String sql = "SELECT * FROM habitant WHERE idhabitant=?";
        Habitant h = new Habitant();

        BDResencement bd = new BDResencement();
        Connection cnx = null;
        cnx = bd.seconnecter();

        try {
            PreparedStatement pst = cnx.prepareStatement(sql);
            pst.setInt(1, idhabitant);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                h.setIdhabitant(rs.getInt(1));
                h.setNom(rs.getString(2));
                h.setPrenom(rs.getString(3));
                h.setSexe(rs.getString(4));
                h.setDatenaissance(rs.getDate(5));
                h.setLienfamilial(rs.getString(6));
                h.setProfession(rs.getString(7));
                h.setTelephone(rs.getString(8));
                h.setIdmenage(rs.getInt(11));
            }

            rs.close();
            pst.close();
            cnx.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return h;
    }

}
