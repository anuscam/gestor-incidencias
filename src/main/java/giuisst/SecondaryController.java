package giuisst;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SecondaryController implements Initializable {

    @FXML private ComboBox<String> comboCategoria;
    @FXML private TextField txtUbicacion;
    @FXML private TextArea txtDescripcion;
    @FXML private Label lblArchivo;
    @FXML private VBox contenedorIncidencias;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Rellenamos las categorías al iniciar la pantalla
        comboCategoria.getItems().addAll("Iluminación", "Limpieza", "Mobiliario Urbano", "Vía Pública", "Otros");
    }

    @FXML
    private void handleRegistrar() {
        String cat = comboCategoria.getValue();
        String ubi = txtUbicacion.getText();
        String desc = txtDescripcion.getText();

        if (cat != null && !ubi.isEmpty() && !desc.isEmpty()) {
            crearTarjetaIncidencia(cat, ubi, desc);
            limpiarCampos();
        }
    }

    /**
     * Crea una tarjeta visual para cada incidencia con botones de Editar y Eliminar
     */
    private void crearTarjetaIncidencia(String cat, String ubi, String desc) {
        // Contenedor principal de la tarjeta (diseño visual)
        VBox tarjeta = new VBox(10);
        tarjeta.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dcdde1; -fx-border-radius: 8; " +
                         "-fx-background-radius: 8; -fx-padding: 15; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 2);");

        // Fila 1: Categoría y Estado (Etiqueta de color)
        HBox fila1 = new HBox();
        Label lblCat = new Label(cat.toUpperCase());
        lblCat.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        
        Label lblEstado = new Label("EN ESPERA");
        lblEstado.setStyle("-fx-background-color: #f1c40f; -fx-text-fill: white; -fx-padding: 3 10; " +
                           "-fx-background-radius: 10; -fx-font-size: 9px; -fx-font-weight: bold;");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        fila1.getChildren().addAll(lblCat, spacer, lblEstado);

        // Fila 2: Ubicación
        Label lblUbi = new Label("📍 " + ubi);
        lblUbi.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");

        // Fila 3: Descripción
        Label lblDesc = new Label(desc);
        lblDesc.setWrapText(true);
        lblDesc.setStyle("-fx-text-fill: #7f8c8d;");

        // Fila 4: Botones de Acción (Editar y Eliminar)
        HBox filaBotones = new HBox(10);
        Button btnEditar = new Button("Editar");
        Button btnEliminar = new Button("Eliminar");
        
        // Estilos de los botones
        btnEditar.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-size: 11px; -fx-cursor: hand;");
        btnEliminar.setStyle("-fx-background-color: #ff7675; -fx-text-fill: white; -fx-font-size: 11px; -fx-cursor: hand;");

        // --- Lógica del botón EDITAR ---
        btnEditar.setOnAction(e -> {
            // Devolvemos los datos actuales al formulario de la izquierda
            comboCategoria.setValue(cat);
            txtUbicacion.setText(ubi);
            txtDescripcion.setText(desc);
            
            // Eliminamos la tarjeta de la lista para que al "Registrar" se cree la nueva versión
            contenedorIncidencias.getChildren().remove(tarjeta);
            
            // Ponemos el foco en la ubicación para facilitar la edición rápida
            txtUbicacion.requestFocus();
        });

        // --- Lógica del botón ELIMINAR ---
        btnEliminar.setOnAction(e -> contenedorIncidencias.getChildren().remove(tarjeta));

        filaBotones.getChildren().addAll(btnEditar, btnEliminar);

        // Montamos todas las filas en la tarjeta principal
        tarjeta.getChildren().addAll(fila1, lblUbi, lblDesc, filaBotones);
        
        // Añadimos la tarjeta al principio de la lista (arriba del todo)
        contenedorIncidencias.getChildren().add(0, tarjeta);
    }

    @FXML
    private void handleAdjuntar() {
        // Simulación de adjuntar archivo (opcional)
        lblArchivo.setText("evidencia_foto.jpg (Adjuntada)");
    }

    private void limpiarCampos() {
        txtUbicacion.clear();
        txtDescripcion.clear();
        comboCategoria.setValue(null);
        lblArchivo.setText("Ningún archivo");
    }

    @FXML
    private void switchToPrimary() throws IOException {
        // Vuelve a la pantalla de login (primary.fxml)
        App.setRoot("primary");
    }
}