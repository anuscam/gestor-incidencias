    package giuisst;

    import java.io.IOException;
    import javafx.fxml.FXML;
    import javafx.scene.control.TextField;
    import javafx.scene.control.PasswordField;
    import javafx.scene.control.Label;
    import javafx.scene.control.ComboBox;

    public class PrimaryController {

        @FXML private TextField txtUsuario;
        @FXML private PasswordField txtPassword;
        @FXML private Label lblMensaje;
        @FXML private ComboBox<String> cmbPerfil; // añadir esto al FXML también
        @FXML
        private void handleNoDisponible() {
            lblMensaje.setText("Función no disponible (Sin Base de Datos)");
            lblMensaje.setStyle("-fx-text-fill: #3498db;");
        }
        @FXML
        private void handleLogin() throws IOException {
            String usuario = txtUsuario.getText();
            String password = txtPassword.getText();
            String perfil = cmbPerfil.getValue();

            if (usuario.equals("isst") && password.equals("isst") && perfil != null) {
                App.setPerfil(perfil); // guardar perfil seleccionado
                switch (perfil) {
        case "Ciudadano":
            App.setRoot("ciudadano");
            break;
        case "Operador Municipal":
            App.setRoot("operador");
            break;
        case "Técnico":
            App.setRoot("tecnico");
            break;
        case "Administrador":
            App.setRoot("admin");
            break;
                }
            } else {
                lblMensaje.setText("Credenciales inválidas o perfil no seleccionado.");
            }
        }
    }

    