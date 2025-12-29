package models;

public class Representant extends Employe {

    protected double chiffreAffaire;

    public Representant(int id, String nom, int age, String dateEntree, double chiffreAffaire) {
        super(id, nom, age, dateEntree);
        this.chiffreAffaire = chiffreAffaire;
    }

    public Representant(String nom, int age, String dateEntree, double chiffreAffaire) {
        super(nom, age, dateEntree);
        this.chiffreAffaire = chiffreAffaire;
    }

    @Override
    public double calculerSalaire() {
        return 0.2 * chiffreAffaire + 8000;
    }
}