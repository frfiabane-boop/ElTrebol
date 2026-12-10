package cl.duoc.eltrebol.controller;

import cl.duoc.eltrebol.model.Cliente;
import cl.duoc.eltrebol.model.Producto;
import cl.duoc.eltrebol.repository.ClienteRepository;
import cl.duoc.eltrebol.repository.ProductoRepository;
import cl.duoc.eltrebol.dao.PersistenciaException;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class MainController {
    @FXML
    private ComboBox<Cliente> cmbCliente;

    @FXML
    private TextField txtBuscar;

    @FXML
    private TableView<Producto> tablaProductos;

    @FXML
    private TableColumn<Producto, String> colCodigo;

    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, Integer> colCantidad;

    @FXML
    private TableColumn<Producto, String> colEstado;

    @FXML
    private TableColumn<Producto, Double> colTotal;

    private final ClienteRepository clienteRepository =
            new ClienteRepository();

    private final ProductoRepository productoRepository =
            new ProductoRepository();

    private final ObservableList<Producto> productos =
            FXCollections.observableArrayList();
    @FXML
    public void initialize() {

        colCodigo.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getCodigo()));

        colNombre.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getNombre()));

        colCantidad.setCellValueFactory(dato ->
                new SimpleIntegerProperty(
                        dato.getValue().getCantidad()).asObject());

        colEstado.setCellValueFactory(dato ->
                new SimpleStringProperty(
                        dato.getValue().getEstado()));

        colTotal.setCellValueFactory(dato ->
                new SimpleDoubleProperty(
                        dato.getValue().calcularTotal()).asObject());

        tablaProductos.setItems(productos);

        cmbCliente.setConverter(
                new javafx.util.StringConverter<Cliente>() {
                    @Override
                    public String toString(Cliente cliente) {
                        return cliente == null ? "" :
                                cliente.getNombreCompleto();
                    }

                    @Override
                    public Cliente fromString(String texto) {
                        return null;
                    }
                });

        cmbCliente.valueProperty().addListener(
                (obs, anterior, nuevo) -> cargarProductos());

        txtBuscar.textProperty().addListener(
                (obs, anterior, nuevo) -> filtrarProductos());

        cargarClientes();
        cargarProductos();
    }
    private void cargarClientes() {

        try {
            cmbCliente.getItems().setAll(
                    clienteRepository.obtenerTodos());

        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private void cargarProductos() {
        filtrarProductos();
    }

    private void filtrarProductos() {

        try {
            Cliente cliente = cmbCliente.getValue();

            java.util.List<Producto> lista;

            if (cliente == null) {
                lista = productoRepository.obtenerTodos();
            } else {
                lista = productoRepository.obtenerPorCliente(
                        cliente.getRut());
            }

            String texto = txtBuscar.getText().toLowerCase();

            productos.clear();

            for (Producto producto : lista) {

                if (producto.getNombre().toLowerCase().contains(texto)
                        || producto.getCodigo().toLowerCase().contains(texto)) {

                    productos.add(producto);
                }
            }

        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}

