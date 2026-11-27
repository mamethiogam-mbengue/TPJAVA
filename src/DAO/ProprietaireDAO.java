package DAO;



import config.Connexion;
import model.proprietaire;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProprietaireDAO {
    public ArrayList <proprietaire>getProrietaires() throws SQLException {
        ArrayList<proprietaire> proprietaires = new ArrayList<>();
        String sql = "SELECT id, nom, adresse, FORM proprietaire";
        try (Connection cn = Connexion.ouvrir();
             PreparedStatement PS = cn.prepareStatement(sql);){
            ResultSet rs = PS.executeQuery();
            while (rs.next()){
                int id =rs.getInt("id");
                String nom =rs.getNString("nom");
                String prenom =rs.getNString("prenom");
                String adresse =rs.getNString("adresse");
                proprietaire p= new proprietaire(id,nom,prenom,adresse);
                proprietaires.add(p);

            }


        } catch (SQLException ex) {
            System.out.println("Erreur:"+ex.getLocalizedMessage());
        }
        return  proprietaires;

    }



    public void ajoutre (proprietaire p){
        String sql = "INSER INTO proprietaire(nom,prenom,adresse)VALUES(?,?,?)";
        try(Connection cn = Connexion.ouvrir();
        PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setString(1,p.getNom());
            ps.setString(2,p.getPrenom());
            ps.setString(3,p.getAdresse());
            ps.executeUpdate();
        }catch (SQLException ex){
            System.out.println("Erreur:"+ex.getMessage());}
    }
    public void modifier (proprietaire p){
        String sql = "UPDATE proprietaire SET nom=?,prenom=?,adresse=?WHERE id?";
        try(Connection cn = Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setString(1,p.getNom());
            ps.setString(2,p.getPrenom());
            ps.setString(3,p.getAdresse());
            ps.executeUpdate();
        }catch (SQLException ex){
            System.out.println("Erreur:"+ex.getMessage());}
    }
    public void suppiemer (proprietaire p){
        String sql = "DELETE FROM proprietaire WHERE id?";
        try(Connection cn = Connexion.ouvrir();
            PreparedStatement ps = cn.prepareStatement(sql);){
            ps.setString(1,p.getNom());
            ps.executeUpdate();
        }catch (SQLException ex){
            System.out.println("Erreur:"+ex.getMessage());}
    }

        {






    }

    public proprietaire rechrcheproprietaire(int i){

    }


}

