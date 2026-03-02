package giuisst;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import java.io.IOException;

public class OperadorController {

    @FXML private Label lblBienvenida;

    @FXML
    public void initialize() {
        lblBienvenida.setText("Panel — Operador Municipal");
    }

    @FXML
    private void validarIncidencia() {
        System.out.println("validarIncidencia()");
    }

    @FXML
    private void clasificarIncidencia() {
        System.out.println("clasificarIncidencia()");
    }

    @FXML
    private void asignarPrioridad() {
        System.out.println("asignarPrioridad()");
    }

    @FXML
    private void asignarEquipo() {
        System.out.println("asignarEquipo()");
    }

    @FXML
    private void cerrarIncidencia() {
        System.out.println("cerrarIncidencia()");
    }

    @FXML
    private void handleLogout() throws IOException {
        App.setPerfil(null);
        App.setRoot("primary");
    }
}