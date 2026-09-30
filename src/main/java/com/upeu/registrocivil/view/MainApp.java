package com.upeu.registrocivil.view;

import com.upeu.registrocivil.controller.ActaController;
import com.upeu.registrocivil.model.ActaNacimiento;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.format.DateTimeFormatter;

public class MainApp extends Application {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final ActaController controller = new ActaController();
    private final ObservableList<ActaNacimiento> datos = FXCollections.observableArrayList();

    private TableView<ActaNacimiento> tabla;
    private TextField txtNombre, txtLugar, txtPadre, txtMadre, txtBuscar;
    private DatePicker dpFecha;
    private Label lblMensaje;

    @Override
    public void start(Stage stage) {
        Label titulo = new Label("Padrón de Nacimientos - Registro Civil");
        titulo.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: white;");
        HBox cabecera = new HBox(titulo);
        cabecera.setPadding(new Insets(14));
        cabecera.setStyle("-fx-background-color: #003f7d;");

        BorderPane raiz = new BorderPane();
        raiz.setTop(cabecera);
        raiz.setLeft(crearFormulario());
        raiz.setCenter(crearTabla());
        lblMensaje = new Label(" ");
        lblMensaje.setPadding(new Insets(6, 12, 6, 12));
        raiz.setBottom(lblMensaje);

        recargar();

        stage.setTitle("Padrón de Nacimientos");
        stage.setScene(new Scene(raiz, 1000, 540));
        stage.show();
    }

    // ---------- Formulario ----------
    private VBox crearFormulario() {
        txtNombre = new TextField();
        txtNombre.setPromptText("Nombre del recién nacido");
        dpFecha = new DatePicker();
        dpFecha.setEditable(false);
        txtLugar = new TextField();
        txtLugar.setPromptText("Hospital o lugar");
        txtPadre = new TextField();
        txtPadre.setPromptText("Nombre del padre");
        txtMadre = new TextField();
        txtMadre.setPromptText("Nombre de la madre");

        Button btnNuevo = new Button("Nuevo");
        Button btnGuardar = new Button("Guardar");
        Button btnModificar = new Button("Modificar");
        Button btnEliminar = new Button("Eliminar");
        btnGuardar.setStyle("-fx-background-color: #2e7d32; -fx-text-fill: white;");
        btnModificar.setStyle("-fx-background-color: #ef6c00; -fx-text-fill: white;");
        btnEliminar.setStyle("-fx-background-color: #c62828; -fx-text-fill: white;");

        btnNuevo.setOnAction(e -> limpiar());
        btnGuardar.setOnAction(e -> guardar());
        btnModificar.setOnAction(e -> modificar());
        btnEliminar.setOnAction(e -> eliminar());

        HBox fila1 = new HBox(8, btnNuevo, btnGuardar);
        HBox fila2 = new HBox(8, btnModificar, btnEliminar);

        VBox form = new VBox(8,
                new Label("Recién nacido"), txtNombre,
                new Label("Fecha de nacimiento"), dpFecha,
                new Label("Hospital / lugar"), txtLugar,
                new Label("Padre"), txtPadre,
                new Label("Madre"), txtMadre,
                fila1, fila2);
        form.setPadding(new Insets(14));
        form.setPrefWidth(280);
        form.setAlignment(Pos.TOP_LEFT);
        return form;
    }

    // ---------- Tabla + búsqueda ----------
    private VBox crearTabla() {
        txtBuscar = new TextField();
        txtBuscar.setPromptText("Buscar por nombre, padres o lugar...");
        txtBuscar.textProperty().addListener((obs, viejo, nuevo) -> recargar());

        tabla = new TableView<>(datos);
        tabla.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<ActaNacimiento, String> cId = new TableColumn<>("N°");
        cId.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getId())));
        cId.setMaxWidth(50);

        TableColumn<ActaNacimiento, String> cNombre = new TableColumn<>("Recién nacido");
        cNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getRecienNacido().getNombre()));

        TableColumn<ActaNacimiento, String> cFecha = new TableColumn<>("Fecha");
        cFecha.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getRecienNacido().getFechaNacimiento().format(FMT)));

        TableColumn<ActaNacimiento, String> cLugar = new TableColumn<>("Lugar");
        cLugar.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getRecienNacido().getLugarNacimiento()));

        TableColumn<ActaNacimiento, String> cPadre = new TableColumn<>("Padre");
        cPadre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPadre().getNombre()));

        TableColumn<ActaNacimiento, String> cMadre = new TableColumn<>("Madre");
        cMadre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMadre().getNombre()));

        tabla.getColumns().addAll(cId, cNombre, cFecha, cLugar, cPadre, cMadre);

        // Al seleccionar una fila, se cargan los datos en el formulario
        tabla.getSelectionModel().selectedItemProperty().addListener((obs, viejo, a) -> {
            if (a != null) {
                txtNombre.setText(a.getRecienNacido().getNombre());
                dpFecha.setValue(a.getRecienNacido().getFechaNacimiento());
                txtLugar.setText(a.getRecienNacido().getLugarNacimiento());
                txtPadre.setText(a.getPadre().getNombre());
                txtMadre.setText(a.getMadre().getNombre());
            }
        });

        VBox caja = new VBox(8, txtBuscar, tabla);
        caja.setPadding(new Insets(14));
        VBox.setVgrow(tabla, Priority.ALWAYS);
        return caja;
    }

    // ---------- Acciones CRUD ----------
    private void guardar() {
        try {
            controller.crear(txtNombre.getText(), dpFecha.getValue(), txtLugar.getText(),
                    txtPadre.getText(), txtMadre.getText());
            mensaje("Registro creado correctamente.", false);
            limpiar();
            recargar();
        } catch (IllegalArgumentException ex) {
            mensaje(ex.getMessage(), true);
        }
    }

    private void modificar() {
        ActaNacimiento sel = tabla.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mensaje("Seleccione un registro de la tabla.", true);
            return;
        }
        try {
            controller.modificar(sel.getId(), txtNombre.getText(), dpFecha.getValue(),
                    txtLugar.getText(), txtPadre.getText(), txtMadre.getText());
            mensaje("Registro modificado correctamente.", false);
            recargar();
        } catch (IllegalArgumentException ex) {
            mensaje(ex.getMessage(), true);
        }
    }

    private void eliminar() {
        ActaNacimiento sel = tabla.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mensaje("Seleccione un registro de la tabla.", true);
            return;
        }
        Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar el acta de " + sel.getRecienNacido().getNombre() + "?",
                ButtonType.YES, ButtonType.NO);
        confirmar.setHeaderText(null);
        confirmar.showAndWait().ifPresent(b -> {
            if (b == ButtonType.YES) {
                controller.eliminar(sel.getId());
                mensaje("Registro eliminado.", false);
                limpiar();
                recargar();
            }
        });
    }

    // ---------- Auxiliares de UI ----------
    private void recargar() {
        datos.setAll(controller.buscar(txtBuscar == null ? "" : txtBuscar.getText()));
    }

    private void limpiar() {
        txtNombre.clear();
        txtLugar.clear();
        txtPadre.clear();
        txtMadre.clear();
        dpFecha.setValue(null);
        tabla.getSelectionModel().clearSelection();
    }

    private void mensaje(String texto, boolean error) {
        lblMensaje.setText(texto);
        lblMensaje.setStyle("-fx-text-fill: " + (error ? "#c62828" : "#2e7d32") + ";");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
