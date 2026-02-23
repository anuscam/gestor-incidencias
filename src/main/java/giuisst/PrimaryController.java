package giuisst;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Label;

public class PrimaryController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblMensaje;

    @FXML
    private void handleLogin() throws IOException {
        String usuario = txtUsuario.getText();
        String password = txtPassword.getText();

        // Credenciales solicitadas: isst / isst
        if (usuario.equals("isst") && password.equals("isst")) {
            System.out.println("Login correcto - Accediendo al panel");
            App.setRoot("secondary");
        } else {
            lblMensaje.setText("Credenciales inválidas. Use isst/isst");
        }
    }

    @FXML
    private void handleNoDisponible() {
        lblMensaje.setText("Función 'Crear Usuario' no disponible (Sin Base de Datos)");
        lblMensaje.setStyle("-fx-text-fill: #3498db;"); // Cambiamos a azul para aviso informativo
    }
}