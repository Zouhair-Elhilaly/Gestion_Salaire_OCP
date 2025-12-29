package controlleur;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.scene.control.cell.PropertyValueFactory;

import implementation.GestionEmployeDB;
import models.*;

import java.util.List;

public class Controller {

    // ===== Champs du formulaire =====
    @FXML private TextField txtName;
    @FXML private TextField txtAge;
    @FXML private TextField txtDate;
    @FXML private TextField txtValue;

    @FXML private ComboBox<String> comboProducteur;

    // ===== TableView =====
    @FXML private TableView<Employe> table;
    @FXML private TableColumn<Employe, Integer> colId;
    @FXML private TableColumn<Employe, String> colName;
    @FXML private TableColumn<Employe, Integer> colAge;
    @FXML private TableColumn<Employe, String> colDate;
    @FXML private TableColumn<Employe, Double> colSalary;

    // ===== Salaire moyen =====
    @FXML private Label lblSalaireMoyen;

    private ObservableList<Employe> employeeList = FXCollections.observableArrayList();

    // =====================================================
    // INITIALISATION (comme dans le TP)
    // =====================================================
    @FXML
    public void initialize() {

        comboProducteur.getItems().addAll(
            "VENDEUR",
            "REPRESENTANT",
            "PRODUCTEUR",
            "MANUTENTIONNAIRE"
        );

        // Liaison colonnes <-> classe Employe
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateEntree"));

        colSalary.setCellValueFactory(param ->
            new SimpleDoubleProperty(
                param.getValue().calculerSalaire()
            ).asObject()
        );

        table.setItems(employeeList);
        afficherAction();
    }

    // =====================================================
    // AJOUT
    // =====================================================
    @FXML
    private void ajouterAction() {
        try {
            if (txtName.getText().isEmpty() ||
                txtAge.getText().isEmpty() ||
                txtDate.getText().isEmpty() ||
                txtValue.getText().isEmpty() ||
                comboProducteur.getValue() == null) {

                showAlert("Erreur", "Veuillez remplir tous les champs");
                return;
            }

            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String date = txtDate.getText();
            String type = comboProducteur.getValue();
            double value = Double.parseDouble(txtValue.getText());

            Employe emp = switch (type) {
                case "VENDEUR" -> new Vendeur(name, age, date, value);
                case "REPRESENTANT" -> new Representant(name, age, date, value);
                case "PRODUCTEUR" -> new Producteur(name, age, date, (int) value);
                case "MANUTENTIONNAIRE" -> new Manutentionnaire(name, age, date, (int) value);
                default -> throw new IllegalArgumentException("Type invalide");
            };

            GestionEmployeDB.addEmployee(emp, type, value, false);
            afficherAction();
            clearFields();

        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    // =====================================================
    // AFFICHER
    // =====================================================
    @FXML
    private void afficherAction() {
        List<Employe> list = GestionEmployeDB.getAllEmployees();
        employeeList.setAll(list);
    }

    // =====================================================
    // MODIFIER
    // =====================================================
    @FXML
    private void modifierAction() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Modifier");
        dialog.setHeaderText("Entrer l'ID de l'employé à modifier");
        dialog.setContentText("ID :");

        dialog.showAndWait().ifPresent(idStr -> {
            try {
                int id = Integer.parseInt(idStr);

                GestionEmployeDB.updateEmployee(
                    id,
                    txtName.getText(),
                    Integer.parseInt(txtAge.getText()),
                    txtDate.getText(),
                    Double.parseDouble(txtValue.getText()),
                    false
                );

                afficherAction();
                clearFields();

            } catch (Exception e) {
                showAlert("Erreur", "Données invalides");
            }
        });
    }

    // =====================================================
    // SUPPRIMER
    // =====================================================
    @FXML
    private void supprimerAction() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Supprimer");
        dialog.setHeaderText("Entrer l'ID de l'employé à supprimer");
        dialog.setContentText("ID :");

        dialog.showAndWait().ifPresent(idStr -> {
            try {
                GestionEmployeDB.deleteEmployee(Integer.parseInt(idStr));
                afficherAction();
            } catch (Exception e) {
                showAlert("Erreur", "ID invalide");
            }
        });
    }

    // =====================================================
    // SALAIRE MOYEN (comme dans le TP)
    // =====================================================
    @FXML
    private void salaireMoyenAction() {
        double avg = GestionEmployeDB.getAverageSalary();
        lblSalaireMoyen.setText(
            String.format("Salaire moyen : %.2f Dhs", avg)
        );
    }

    // =====================================================
    // UTILITAIRES
    // =====================================================
    private void clearFields() {
        txtName.clear();
        txtAge.clear();
        txtDate.clear();
        txtValue.clear();
        comboProducteur.setValue(null);
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}

