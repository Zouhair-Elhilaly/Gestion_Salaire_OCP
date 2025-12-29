package models;

public abstract class Employe {

    protected int id;
    private String nom;
    private int age;
    private String dateEntree;

    public Employe(int id, String nom, int age, String dateEntree) {
        this.id = id;
        this.nom = nom;
        this.age = age;
        this.dateEntree = dateEntree;
    }

    public Employe(String nom, int age, String dateEntree) {
        this.nom = nom;
        this.age = age;
        this.dateEntree = dateEntree;
    }

    // Méthode abstraite
    public abstract double calculerSalaire();

    // Getters
    public String getNom() { return nom; }
    public int getAge() { return age; }
    public String getDateEntree() { return dateEntree; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
}