package de.thkoeln.swp.arzt.arztgui.control;


import de.thkoeln.swp.arzt.arztsteuerung.impl.ArztSteuerungImpl;
import de.thkoeln.swp.arzt.grenzklassen.ArztGrenz;
import de.thkoeln.swp.arzt.steuerungapi.IArztSteuerung;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

public class ArztController {

    @FXML
    private TextField nameField;
    @FXML private TextField wohnortField;

    @FXML
    private void handleInsertAction(ActionEvent e) {
        String name = nameField.getText().trim();
        String wohnort = wohnortField.getText().trim();
        if(name.isEmpty() || wohnort.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Bitte Name und Wohnort eingeben.");
            return;
        }
        ArztGrenz arzt = new ArztGrenz(null, name, wohnort);
        IArztSteuerung steuerung = new ArztSteuerungImpl();
        boolean success = steuerung.insertArzt(arzt);
        showAlert(success ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR,
            success ? "Arzt gespeichert." : "Speichern fehlgeschlagen.");
    }

    @FXML
    private void handleCancelAction(ActionEvent e) {
        nameField.clear();
        wohnortField.clear();
    }

    private void showAlert(Alert.AlertType type, String msg) {
        new Alert(type, msg).showAndWait();
    }

}
