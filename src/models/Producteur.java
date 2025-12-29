package models;

public class Producteur extends Employe {

    protected int unite;

    public Producteur(int id, String nom, int age, String dateEntree, int unite) {
        super(id, nom, age, dateEntree);
        this.unite = unite;
    }

    public Producteur(String nom, int age, String dateEntree, int unite) {
        super(nom, age, dateEntree);
        this.unite = unite;
    }

    @Override
    public double calculerSalaire() {
        return unite * 5;
    }
}