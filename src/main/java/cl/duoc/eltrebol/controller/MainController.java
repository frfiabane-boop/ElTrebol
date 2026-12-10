package cl.duoc.eltrebol.controller;

import cl.duoc.eltrebol.model.Cliente;
import cl.duoc.eltrebol.model.Producto;
import cl.duoc.eltrebol.repository.ClienteRepository;
import cl.duoc.eltrebol.repository.ProductoRepository;
import cl.duoc.eltrebol.dao.PersistenciaException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Modality;

import java.io.IOException;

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

    @FXML
    private void limpiarFiltros() {

        cmbCliente.getSelectionModel().clearSelection();

        txtBuscar.clear();

        cargarProductos();
    }

    @FXML
    private void agregarProducto() {

        Cliente cliente = cmbCliente.getValue();

        if (cliente == null) {

            mostrarError("Debe seleccionar un cliente");
            return;
        }

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/cl/duoc/eltrebol/producto-view.fxml"));

            Scene scene = new Scene(loader.load());

            ProductoController controller = loader.getController();

            controller.setCliente(cliente);

            Stage ventana = new Stage();

            ventana.setTitle("Registro de producto");
            ventana.setScene(scene);

            ventana.initOwner(tablaProductos.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);

            ventana.showAndWait();

            cargarProductos();

        } catch (IOException e) {

            e.printStackTrace();

            mostrarError("Error al abrir el formulario: " + e.getMessage());
        }
    }

    @FXML
    private void actualizarProducto() {

        Producto producto = tablaProductos.getSelectionModel()
                .getSelectedItem();

        if (producto == null) {

            mostrarError("Debe seleccionar un producto");
            return;
        }

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/cl/duoc/eltrebol/producto-view.fxml"));

            Scene scene = new Scene(loader.load());

            ProductoController controller = loader.getController();

            controller.setProducto(producto);

            Stage ventana = new Stage();

            ventana.setTitle("Actualizar producto");
            ventana.setScene(scene);

            ventana.initOwner(tablaProductos.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);

            ventana.showAndWait();

            cargarProductos();

        } catch (IOException e) {

            e.printStackTrace();

            mostrarError("Error al abrir el formulario: " + e.getMessage());
        }
    }

    @FXML
    private void eliminarProducto() {

        Producto producto = tablaProductos.getSelectionModel()
                .getSelectedItem();

        if (producto == null) {

            mostrarError("Debe seleccionar un producto");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar producto");
        confirmacion.setHeaderText(null);

        confirmacion.setContentText(
                "¿Desea eliminar el producto " + producto.getNombre() + "?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                == ButtonType.OK) {

            try {

                productoRepository.eliminar(producto.getCodigo());

                cargarProductos();

            } catch (PersistenciaException e) {

                mostrarError(e.getMessage());
            }
        }
    }

    private void mostrarError(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);

        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    @FXML
    private void gestionarClientes() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/cl/duoc/eltrebol/cliente-view.fxml"));

            Scene scene = new Scene(loader.load());

            Stage ventana = new Stage();

            ventana.setTitle("Gestion de clientes");
            ventana.setScene(scene);

            ventana.initOwner(
                    tablaProductos.getScene().getWindow());

            ventana.initModality(Modality.WINDOW_MODAL);

            ventana.showAndWait();

            cmbCliente.getSelectionModel().clearSelection();

            cargarClientes();
            cargarProductos();

        } catch (IOException e) {

            e.printStackTrace();

            mostrarError("Error al abrir la gestion de clientes: "
                    + e.getMessage());
        }
    }



}// fin clase