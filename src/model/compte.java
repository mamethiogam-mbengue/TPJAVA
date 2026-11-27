package model;

public class compte {
    private String numero;
    private  double solde;
    private int id_propritaire;

    public  compte(String numero, double solde,int id_propritaire){
        this.numero = numero;
        this.solde = solde;
        this.id_propritaire = id_propritaire;

    }
    public String getNumero(){
        return numero;
    }
    public  double getSolde(){
        return solde;
    }
    public int getId_propritaire(){
        return id_propritaire;
    }

}
