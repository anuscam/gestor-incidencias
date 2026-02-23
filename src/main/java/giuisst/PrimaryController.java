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

        // Actualizado con tus nuevas credenciales
        if (usuario.equals("isst") && password.equals("isst")) {
            System.out.println("¡Acceso concedido para el equipo ISST!");
            App.setRoot("secondary");
        } else {
            lblMensaje.setText("Usuario o contraseña incorrectos");
        }
    }
}