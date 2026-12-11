package cl.duoc.gympower.controller;

import cl.duoc.gympower.model.Cliente;
import cl.duoc.gympower.model.Inscripcion;
import cl.duoc.gympower.model.Plan;
import cl.duoc.gympower.repository.GymRepository;
import cl.duoc.gympower.repository.IGymRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.List;

public class MainController {

    @FXML private Label lblTotalClientes;
    @FXML private Label lblInscripcionesActivas;
    @FXML private Label lblConDescuentoR4;
    @FXML private Label lblRecaudacionActiva;

    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCorreo;

    @FXML private ComboBox<Cliente> cmbCliente;
    @FXML private ComboBox<Plan> cmbPlan;
    @FXML private Label lblVistaPreviaR4;

    @FXML private TableView<Inscripcion> tblInscripciones;
    @FXML private TableColumn<Inscripcion, String> colId;
    @FXML private TableColumn<Inscripcion, String> colCliente;
    @FXML private TableColumn<Inscripcion, String> colPlan;
    @FXML private TableColumn<Inscripcion, String> colBase;
    @FXML private TableColumn<Inscripcion, String> colDescuento;
    @FXML private TableColumn<Inscripcion, String> colFinal;
    @FXML private TableColumn<Inscripcion, String> colEstado;

    private final IGymRepository repo = new GymRepository();

    @FXML
    public void initialize() {
        configurarTabla();
        cargarTodo();

        cmbCliente.setOnAction(e -> actualizarVistaPreviaR4());
        cmbPlan.setOnAction(e -> actualizarVistaPreviaR4());
    }

    private void configurarTabla() {
        colId.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getIdInscripcion())));
        colCliente.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombreCliente()));
        colPlan.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombrePlan()));
        colBase.setCellValueFactory(d -> new SimpleStringProperty("$" + d.getValue().getValorBase()));
        colDescuento.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getPorcentajeDesc() + "%"));
        colFinal.setCellValueFactory(d -> new SimpleStringProperty("$" + d.getValue().getValorFinal()));
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado()));
    }

    private void cargarTodo() {
        try {
            List<Cliente> clientes = repo.obtenerClientes();
            List<Plan> planes = repo.obtenerPlanes();
            List<Inscripcion> inscripciones = repo.obtenerInscripciones();

            cmbCliente.setItems(FXCollections.observableArrayList(clientes));
            cmbPlan.setItems(FXCollections.observableArrayList(planes));
            tblInscripciones.setItems(FXCollections.observableArrayList(inscripciones));

            actualizarIndicadoresI4(clientes, inscripciones);
        } catch (Exception e) {
            mostrarAlerta("Error de conexión", "No se pudo cargar datos desde Oracle: " + e.getMessage());
        }
    }

    private void actualizarIndicadoresI4(List<Cliente> clientes, List<Inscripcion> inscripciones) {
        int totalClientes = clientes.size();
        int activas = 0;
        int conDescuentoR4 = 0;
        int recaudacionActiva = 0;

        for (Inscripcion i : inscripciones) {
            if ("ACTIVO".equalsIgnoreCase(i.getEstado())) {
                activas++;
                recaudacionActiva += i.getValorFinal();
            }
            if (i.getPorcentajeDesc() > 0) {
                conDescuentoR4++;
            }
        }

        lblTotalClientes.setText(String.valueOf(totalClientes));
        lblInscripcionesActivas.setText(String.valueOf(activas));
        lblConDescuentoR4.setText(String.valueOf(conDescuentoR4));
        lblRecaudacionActiva.setText("$" + recaudacionActiva);
    }

    private void actualizarVistaPreviaR4() {
        Cliente c = cmbCliente.getValue();
        Plan p = cmbPlan.getValue();
        if (c == null || p == null) {
            lblVistaPreviaR4.setText("Seleccione cliente y plan.");
            return;
        }

        long activosPrevios = tblInscripciones.getItems().stream()
                .filter(i -> c.getRutCliente().equalsIgnoreCase(i.getRutCliente()))
                .filter(i -> "ACTIVO".equalsIgnoreCase(i.getEstado()))
                .count();

        if (activosPrevios >= 2) {
            int finalConDcto = (int) Math.round(p.getValorBase() * 0.90);
            lblVistaPreviaR4.setText("¡Aplica Regla R4 (10% dcto)! Total a pagar: $" + finalConDcto);
        } else {
            lblVistaPreviaR4.setText("Precio normal (sin dcto R4): $" + p.getValorBase());
        }
    }

    @FXML
    private void onRegistrarCliente() {
        try {
            Cliente nuevo = new Cliente(
                    txtRut.getText().trim(),
                    txtNombre.getText().trim(),
                    txtTelefono.getText().trim(),
                    txtCorreo.getText().trim(),
                    LocalDate.now()
            );
            repo.registrarCliente(nuevo);
            txtRut.clear();
            txtNombre.clear();
            txtTelefono.clear();
            txtCorreo.clear();
            cargarTodo();
        } catch (Exception e) {
            mostrarAlerta("Error al guardar cliente", e.getMessage());
        }
    }

    @FXML
    private void onInscribirPlan() {
        Cliente c = cmbCliente.getValue();
        Plan p = cmbPlan.getValue();
        try {
            Inscripcion creada = repo.registrarInscripcionConReglaR4(c, p);
            cmbCliente.getSelectionModel().clearSelection();
            cmbPlan.getSelectionModel().clearSelection();
            if (creada.getPorcentajeDesc() > 0) {
                lblVistaPreviaR4.setText("Inscripción registrada con 10% dcto R4 ($" + creada.getValorFinal() + ").");
            } else {
                lblVistaPreviaR4.setText("Inscripción registrada ($" + creada.getValorFinal() + ").");
            }
            cargarTodo();
        } catch (Exception e) {
            mostrarAlerta("Error al inscribir", e.getMessage());
        }
    }

    @FXML
    private void onMarcarVencido() {
        Inscripcion sel = tblInscripciones.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta("Sin selección", "Selecciona una inscripción de la tabla primero.");
            return;
        }
        try {
            repo.cambiarEstadoInscripcion(sel.getIdInscripcion(), "VENCIDO");
            cargarTodo();
        } catch (Exception e) {
            mostrarAlerta("Error al actualizar estado", e.getMessage());
        }
    }

    @FXML
    private void onEliminarInscripcion() {
        Inscripcion sel = tblInscripciones.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostrarAlerta("Sin selección", "Selecciona una inscripción de la tabla para eliminar.");
            return;
        }
        try {
            repo.eliminarInscripcion(sel.getIdInscripcion());
            cargarTodo();
        } catch (Exception e) {
            mostrarAlerta("Error al eliminar", e.getMessage());
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}