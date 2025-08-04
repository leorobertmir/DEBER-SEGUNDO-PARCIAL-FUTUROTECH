package com.relojmarcador.futurotech;

import com.relojmarcador.futurotech.relojmarcadorDAO; // ¡Importa el nuevo DAO!
import com.relojmarcador.futurotech.relojmarcadorEntity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert.AlertType;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class relojmarcadorController {

    @FXML private Button btnRegistrar;
    @FXML private ComboBox<String> cbxTipoMarcacion;
    @FXML private TableView<relojmarcadorEntity> tblmarcacion;
    @FXML private TableColumn<relojmarcadorEntity, String> tcNombre;
    @FXML private TableColumn<relojmarcadorEntity, String> tcMarcacion;
    @FXML private TableColumn<relojmarcadorEntity, LocalDateTime> tcFeRegistro;
    @FXML private TextField txtNombre;

    private relojmarcadorDAO marcadorDAO; // ¡Ahora usa relojmarcadorDAO!
    private ObservableList<relojmarcadorEntity> listaMarcaciones;

    @FXML
    public void initialize() {
        marcadorDAO = new relojmarcadorDAO(); // Instancia el nuevo DAO
        listaMarcaciones = FXCollections.observableArrayList();

        cbxTipoMarcacion.getItems().addAll("Entrada", "Salida");
        cbxTipoMarcacion.getSelectionModel().selectFirst();

        tcNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        tcMarcacion.setCellValueFactory(new PropertyValueFactory<>("tipoMarcacion"));
        tcFeRegistro.setCellValueFactory(new PropertyValueFactory<>("fechaHora"));
        
        tcFeRegistro.setCellFactory(column -> {
            return new TableCell<relojmarcadorEntity, LocalDateTime>() {
                private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

                @Override
                protected void updateItem(LocalDateTime item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                    } else {
                        setText(formatter.format(item));
                    }
                }
            };
        });

        tblmarcacion.setItems(listaMarcaciones);
        cargarMarcacionesDesdeDB();
    }

    private void cargarMarcacionesDesdeDB() {
        try {
            listaMarcaciones.clear();
            listaMarcaciones.addAll(marcadorDAO.getAllMarcaciones()); // Usa el DAO
        } catch (SQLException e) {
            mostrarAlerta(AlertType.ERROR, "Error de Base de Datos", "No se pudieron cargar las marcaciones.", "Detalle: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    void registrar(ActionEvent event) {
        String nombreEmpleado = txtNombre.getText().trim();
        String tipoMarcacion = cbxTipoMarcacion.getSelectionModel().getSelectedItem();

        if (nombreEmpleado.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Datos Incompletos", "Por favor, ingrese el nombre del empleado.", null);
            return;
        }

        if (tipoMarcacion == null || tipoMarcacion.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Datos Incompletos", "Por favor, seleccione el tipo de marcación (Entrada/Salida).", null);
            return;
        }

        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Confirmar Registro");
        alert.setHeaderText("¿Desea registrar la marcación?");
        alert.setContentText("Empleado: " + nombreEmpleado + "\nTipo: " + tipoMarcacion + "\nFecha/Hora Actual: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

        ButtonType buttonTypeAceptar = new ButtonType("Aceptar", ButtonBar.ButtonData.OK_DONE);
        ButtonType buttonTypeCancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);
        alert.getButtonTypes().setAll(buttonTypeAceptar, buttonTypeCancelar);

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == buttonTypeAceptar) {
            LocalDateTime ahora = LocalDateTime.now();
            relojmarcadorEntity nuevaMarcacion = new relojmarcadorEntity(nombreEmpleado, tipoMarcacion, ahora);

            try {
                marcadorDAO.insertMarcacion(nuevaMarcacion); // Usa el DAO para insertar
                cargarMarcacionesDesdeDB(); // Recarga la tabla
                txtNombre.clear();
                cbxTipoMarcacion.getSelectionModel().selectFirst();
                mostrarAlerta(AlertType.INFORMATION, "Registro Exitoso", "La marcación se ha guardado correctamente.", null);
            } catch (SQLException e) {
                mostrarAlerta(AlertType.ERROR, "Error de Base de Datos", "Ocurrió un error al guardar la marcación.", "Detalle: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Registro cancelado por el usuario.");
        }
    }

    @FXML
    void seleccionar(ActionEvent event) {
        // No necesita lógica adicional.
    }

    private void mostrarAlerta(AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }
}