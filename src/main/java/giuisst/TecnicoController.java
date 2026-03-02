package giuisst;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import java.io.IOException;

public class TecnicoController {

    @FXML private Label lblBienvenida;

    @FXML
    public void initialize() {
        lblBienvenida.setText("Panel — Técnico / Brigada");
    }

    @FXML
    private void aceptarTarea() {
        System.out.println("aceptarTarea()");
    }

    @FXML
    private void actualizarProgreso() {
        System.out.println("actualizarProgreso()");
    }

    @FXML
    private void marcarComoResuelta() {
        System.out.println("marcarComoResuelta()");
    }

    @FXML
    private void handleLogout() throws IOException {
        App.setPerfil(null);
        App.setRoot("primary");
    }
}