package application;

import java.util.List;

import connection.DBConnection;
import implementation.GestionEmployeDB;
import models.*;

public class TestConsole {

    public static void main(String[] args) {

        //------ 1. Ouverture de la connexion
        DBConnection.getConnection();

        //------ 2. Création d’un objet Employé (Vendeur)
        Employe e = new Vendeur(1, "Aicha", 30, "2020-05-10", 50000);

        //------ 3. Insertion dans la base de données
        GestionEmployeDB.addEmployee(e, "VENDEUR", 50000, false);

        //------ 4. Récupération des employés
        List<Employe> list = GestionEmployeDB.getAllEmployees();

        //------ 5. Affichage
        for (Employe emp : list) {
            System.out.println(
                "ID: " + emp.getId() +
                " | Nom: " + emp.getNom() +
                " | Age: " + emp.getAge() +
                " | Date entrée: " + emp.getDateEntree() +
                " | Salaire: " + emp.calculerSalaire()
            );
        }
    }
}
