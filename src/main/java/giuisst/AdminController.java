package giuisst;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import java.io.IOException;

public class AdminController {

    @FXML private Label lblBienvenida;

    @FXML
    public void initialize() {
        lblBienvenida.setText("Panel — Administrador");
    }

    @FXML
    private void gestionarCategorias() {
        System.out.println("gestionarCategorías()");
    }

    @FXML
    private void gestionarPrioridades() {
        System.out.println("gestionarPrioridades()");
    }

    @FXML
    private void gestionarEquipos() {
        System.out.println("gestionarEquipos()");
    }

    @FXML
    private void handleLogout() throws IOException {
        App.setPerfil(null);
        App.setRoot("primary");
    }
}