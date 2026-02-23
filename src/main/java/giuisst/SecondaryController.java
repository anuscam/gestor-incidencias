package giuisst;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.control.ListView;

public class SecondaryController {

    @FXML private TextField txtTitulo;
    @FXML private TextArea txtDescripcion;
    @FXML private ListView<String> listaIncidencias;

    @FXML
    private void handleRegistrar() {
        String titulo = txtTitulo.getText();
        String desc = txtDescripcion.getText();

        if (!titulo.isEmpty()) {
            // Añadimos a la lista visual
            String item = "📍 " + titulo + " - " + desc;
            listaIncidencias.getItems().add(item);

            // Limpiamos los campos para la siguiente
            txtTitulo.clear();
            txtDescripcion.clear();
        }
    }

    @FXML
    private void switchToPrimary() throws IOException {
        App.setRoot("primary");
    }
}