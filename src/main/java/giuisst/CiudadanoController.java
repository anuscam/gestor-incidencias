package giuisst;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CiudadanoController implements Initializable {

    @FXML private ComboBox<String> comboCategoria;
    @FXML private TextField txtUbicacion;
    @FXML private TextArea txtDescripcion;
    @FXML private Label lblArchivo;
    @FXML private VBox contenedorIncidencias;
    @FXML private Label lblUsuario;
    @FXML private Label lblPerfil;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        comboCategoria.getItems().addAll(
            "Iluminación", "Limpieza", "Mobiliario Urbano", "Vía Pública", "Otros"
        );

        // Mostrar el usuario actual desde App
        String perfil = App.getPerfil();
        if (lblPerfil != null) lblPerfil.setText(perfil != null ? perfil : "Ciudadano");
        if (lblUsuario != null) lblUsuario.setText("isst");
    }

    @FXML
    private void handleRegistrar() {
        String cat  = comboCategoria.getValue();
        String ubi  = txtUbicacion.getText().trim();
        String desc = txtDescripcion.getText().trim();

        if (cat == null || ubi.isEmpty() || desc.isEmpty()) {
            mostrarAlerta("Campos incompletos", "Por favor rellena categoría, ubicación y descripción.");
            return;
        }

        crearTarjeta(cat, ubi, desc);
        limpiarCampos();
    }

    private void crearTarjeta(String cat, String ubi, String desc) {
        VBox tarjeta = new VBox(10);
        tarjeta.setStyle(
            "-fx-background-color: #ffffff; " +
            "-fx-border-color: #dcdde1; " +
            "-fx-border-radius: 8; " +
            "-fx-background-radius: 8; " +
            "-fx-padding: 15; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 5, 0, 0, 2);"
        );

        // Fila 1: categoría + badge estado
        HBox fila1 = new HBox();
        Label lblCat = new Label(cat.toUpperCase());
        lblCat.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label lblEstado = new Label("EN ESPERA");
        lblEstado.setStyle(
            "-fx-background-color: #f1c40f; -fx-text-fill: white; " +
            "-fx-padding: 3 10; -fx-background-radius: 10; " +
            "-fx-font-size: 9px; -fx-font-weight: bold;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        fila1.getChildren().addAll(lblCat, spacer, lblEstado);

        // Fila 2: ubicación
        Label lblUbi = new Label("📍 " + ubi);
        lblUbi.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");

        // Fila 3: descripción
        Label lblDesc = new Label(desc);
        lblDesc.setWrapText(true);
        lblDesc.setStyle("-fx-text-fill: #7f8c8d;");

        // Fila 4: archivo adjunto si existe
        String archivo = lblArchivo.getText();
        if (!archivo.equals("Ningún archivo")) {
            Label lblAdj = new Label("📎 " + archivo);
            lblAdj.setStyle("-fx-font-size: 11px; -fx-text-fill: #3498db;");
            tarjeta.getChildren().addAll(fila1, lblUbi, lblDesc, lblAdj);
        } else {
            tarjeta.getChildren().addAll(fila1, lblUbi, lblDesc);
        }

        // Fila 5: botones editar / eliminar
        HBox filaBotones = new HBox(10);
        Button btnEditar   = new Button("✏️ Editar");
        Button btnEliminar = new Button("🗑️ Eliminar");

        btnEditar.setStyle(
            "-fx-background-color: #3498db; -fx-text-fill: white; " +
            "-fx-font-size: 11px; -fx-cursor: hand; -fx-background-radius: 6;"
        );
        btnEliminar.setStyle(
            "-fx-background-color: #ff7675; -fx-text-fill: white; " +
            "-fx-font-size: 11px; -fx-cursor: hand; -fx-background-radius: 6;"
        );

        btnEditar.setOnAction(e -> {
            comboCategoria.setValue(cat);
            txtUbicacion.setText(ubi);
            txtDescripcion.setText(desc);
            contenedorIncidencias.getChildren().remove(tarjeta);
            txtUbicacion.requestFocus();
        });

        btnEliminar.setOnAction(e -> {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar esta incidencia?", ButtonType.YES, ButtonType.NO);
            confirm.setHeaderText(null);
            confirm.showAndWait().ifPresent(resp -> {
                if (resp == ButtonType.YES)
                    contenedorIncidencias.getChildren().remove(tarjeta);
            });
        });

        filaBotones.getChildren().addAll(btnEditar, btnEliminar);
        tarjeta.getChildren().add(filaBotones);

        contenedorIncidencias.getChildren().add(0, tarjeta);
    }

    @FXML
    private void handleAdjuntar() {
        lblArchivo.setText("evidencia_foto.jpg (Adjuntada)");
        lblArchivo.setStyle("-fx-font-size: 11px; -fx-text-fill: #2ecc71;");
    }

    private void limpiarCampos() {
        txtUbicacion.clear();
        txtDescripcion.clear();
        comboCategoria.setValue(null);
        lblArchivo.setText("Ningún archivo");
        lblArchivo.setStyle("-fx-font-size: 11px; -fx-text-fill: #95a5a6;");
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    @FXML
    private void switchToPrimary() throws IOException {
        App.setPerfil(null);
        App.setRoot("primary");
    }
}