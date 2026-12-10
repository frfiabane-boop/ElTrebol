package cl.duoc.eltrebol.controller;
import cl.duoc.eltrebol.model.Cliente;
import cl.duoc.eltrebol.repository.ClienteRepository;
import cl.duoc.eltrebol.dao.PersistenciaException;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;
import javafx.stage.Stage;

public class ClienteController {
    @FXML
    private TextField txtRut;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtTelefono;

    @FXML
    private TableView<Cliente> tablaClientes;

    @FXML
    private TableColumn<Cliente, String> colRut;

    @FXML
    private TableColumn<Cliente, String> colNombre;

    @FXML
    private TableColumn<Cliente, String> colTelefono;

    private final ClienteRepository clienteRepository =
            new ClienteRepository();

    private final ObservableList<Cliente> clientes =
            FXCollections.observableArrayList();
    @FXML
    public void initialize() {

        colRut.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getRut()));

        colNombre.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getNombreCompleto()));

        colTelefono.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getTelefono()));

        tablaClientes.setItems(clientes);

        tablaClientes.getSelectionModel()
                .selectedItemProperty().addListener(
                        (obs, anterior, nuevo) -> {

                            if (nuevo != null) {
                                txtRut.setText(nuevo.getRut());
                                txtNombre.setText(nuevo.getNombreCompleto());
                                txtTelefono.setText(nuevo.getTelefono());

                                txtRut.setDisable(true);
                            }
                        });

        cargarClientes();
    }

    private void cargarClientes() {

        try {
            clientes.setAll(clienteRepository.obtenerTodos());

        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }
    @FXML
    private void limpiar() {

        tablaClientes.getSelectionModel().clearSelection();

        txtRut.clear();
        txtNombre.clear();
        txtTelefono.clear();

        txtRut.setDisable(false);
    }

    @FXML
    private void cerrar() {

        Stage ventana =
                (Stage) txtRut.getScene().getWindow();

        ventana.close();
    }

    private void mostrarError(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);

        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void mostrarMensaje(String mensaje) {

        Alert alerta =
                new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Gestion de clientes");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    @FXML
    private void registrarCliente() {

        if (tablaClientes.getSelectionModel()
                .getSelectedItem() != null) {

            mostrarError("Debe limpiar los campos antes de registrar");
            return;
        }

        try {

            Cliente cliente = new Cliente(
                    txtRut.getText().trim(),
                    txtNombre.getText().trim(),
                    txtTelefono.getText().trim());

            clienteRepository.insertar(cliente);

            cargarClientes();
            limpiar();

            mostrarMensaje("Cliente registrado correctamente");

        } catch (IllegalArgumentException |
                 PersistenciaException e) {

            mostrarError(e.getMessage());
        }
    }
    @FXML
    private void actualizarCliente() {

        Cliente seleccionado = tablaClientes
                .getSelectionModel().getSelectedItem();

        if (seleccionado == null) {

            mostrarError("Debe seleccionar un cliente");
            return;
        }

        try {

            Cliente cliente = new Cliente(
                    seleccionado.getRut(),
                    txtNombre.getText().trim(),
                    txtTelefono.getText().trim());

            clienteRepository.actualizar(cliente);

            cargarClientes();
            limpiar();

            mostrarMensaje("Cliente actualizado correctamente");

        } catch (IllegalArgumentException |
                 PersistenciaException e) {

            mostrarError(e.getMessage());
        }
    }
    @FXML
    private void eliminarCliente() {

        Cliente cliente = tablaClientes
                .getSelectionModel().getSelectedItem();

        if (cliente == null) {

            mostrarError("Debe seleccionar un cliente");
            return;
        }

        Alert confirmacion =
                new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar cliente");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Desea eliminar al cliente "
                        + cliente.getNombreCompleto() + "?");

        if (confirmacion.showAndWait()
                .orElse(ButtonType.CANCEL) == ButtonType.OK) {

            try {

                clienteRepository.eliminar(cliente.getRut());

                cargarClientes();
                limpiar();

                mostrarMensaje("Cliente eliminado correctamente");

            } catch (PersistenciaException e) {

                mostrarError(e.getMessage());
            }
        }
    }



}// fin clase
