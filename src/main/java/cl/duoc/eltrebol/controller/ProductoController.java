package cl.duoc.eltrebol.controller;

import cl.duoc.eltrebol.model.Producto;
import cl.duoc.eltrebol.model.ProductoAseo;
import cl.duoc.eltrebol.model.Bebida;
import cl.duoc.eltrebol.model.Cliente;
import cl.duoc.eltrebol.repository.ProductoRepository;
import cl.duoc.eltrebol.dao.PersistenciaException;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class ProductoController {

    @FXML
    private ComboBox<String> cmbTipoProducto;

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtCostoBase;

    @FXML
    private TextField txtCantidad;

    @FXML
    private ComboBox<String> cmbEstado;

    @FXML
    private ComboBox<String> cmbTipoAseo;

    @FXML
    private ComboBox<String> cmbFormato;

    @FXML
    private ComboBox<Integer> cmbContenidoNeto;

    @FXML
    private ComboBox<String> cmbSabor;

    private final ProductoRepository productoRepository =
            new ProductoRepository();

    private Cliente cliente;

    private Producto productoSeleccionado;

    @FXML
    public void initialize() {

        cmbTipoProducto.getItems().setAll(
                "Producto de aseo", "Bebida");

        cmbEstado.getItems().setAll(
                "En caja", "Pagado", "Retirado");

        cmbEstado.setValue("En caja");
        cmbEstado.setDisable(true);

        cmbTipoAseo.getItems().setAll(
                "Detergente", "Cloro", "Lavalozas",
                "Desinfectante", "Accesorios");

        cmbFormato.getItems().setAll(
                "Liquido", "Polvo", "Barra", "Aerosol");

        cmbContenidoNeto.getItems().setAll(
                500, 1500, 2000, 3000);

        cmbSabor.getItems().setAll(
                "Cola", "Piña", "Limón", "Papaya");

        cmbTipoProducto.valueProperty().addListener(
                (obs, anterior, nuevo) -> cambiarTipoProducto());

        cambiarTipoProducto();
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setProducto(Producto producto) {

        this.productoSeleccionado = producto;

        txtCodigo.setText(producto.getCodigo());
        txtNombre.setText(producto.getNombre());

        txtCostoBase.setText(
                String.valueOf(producto.getCostoBase()));

        txtCantidad.setText(
                String.valueOf(producto.getCantidad()));

        txtCodigo.setDisable(true);

        if (producto instanceof ProductoAseo aseo) {

            cmbTipoProducto.setValue("Producto de aseo");
            cmbTipoAseo.setValue(aseo.getTipo());
            cmbFormato.setValue(aseo.getFormato());

        } else if (producto instanceof Bebida bebida) {

            cmbTipoProducto.setValue("Bebida");
            cmbContenidoNeto.setValue(bebida.getContenidoNeto());
            cmbSabor.setValue(bebida.getSabor());
        }

        cmbTipoProducto.setDisable(true);

        cambiarTipoProducto();

        String estado = producto.getEstado();

        if ("En caja".equals(estado)) {

            cmbEstado.getItems().setAll(
                    "En caja", "Pagado");

            cmbEstado.setDisable(false);

        } else if ("Pagado".equals(estado)) {

            cmbEstado.getItems().setAll(
                    "Pagado", "Retirado");

            cmbEstado.setDisable(false);

        } else {

            cmbEstado.getItems().setAll("Retirado");
            cmbEstado.setDisable(true);
        }

        cmbEstado.setValue(estado);
    }

    private void cambiarTipoProducto() {

        String tipo = cmbTipoProducto.getValue();

        boolean esAseo = "Producto de aseo".equals(tipo);
        boolean esBebida = "Bebida".equals(tipo);

        cmbTipoAseo.setDisable(!esAseo);
        cmbFormato.setDisable(!esAseo);

        cmbContenidoNeto.setDisable(!esBebida);
        cmbSabor.setDisable(!esBebida);
    }

    @FXML
    private void guardarProducto() {

        try {

            if (productoSeleccionado == null && cliente == null) {

                mostrarError("Debe seleccionar un cliente");
                return;
            }

            String tipo = cmbTipoProducto.getValue();

            if (tipo == null) {

                mostrarError("Debe seleccionar un tipo de producto");
                return;
            }

            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();

            int costoBase = Integer.parseInt(
                    txtCostoBase.getText().trim());

            int cantidad = Integer.parseInt(
                    txtCantidad.getText().trim());

            String estado = cmbEstado.getValue();

            Producto producto;

            if ("Producto de aseo".equals(tipo)) {

                if (cmbTipoAseo.getValue() == null
                        || cmbFormato.getValue() == null) {

                    mostrarError("Debe seleccionar el tipo de aseo y formato");
                    return;
                }

                producto = new ProductoAseo(
                        codigo,
                        nombre,
                        costoBase,
                        cantidad,
                        estado,
                        cmbTipoAseo.getValue(),
                        cmbFormato.getValue());

            } else {

                if (cmbContenidoNeto.getValue() == null
                        || cmbSabor.getValue() == null) {

                    mostrarError("Debe seleccionar el contenido neto y sabor");
                    return;
                }

                producto = new Bebida(
                        codigo,
                        nombre,
                        costoBase,
                        cantidad,
                        estado,
                        cmbContenidoNeto.getValue(),
                        cmbSabor.getValue());
            }

            Alert alerta = new Alert(Alert.AlertType.INFORMATION);

            alerta.setHeaderText(null);

            if (productoSeleccionado == null) {

                productoRepository.insertar(
                        producto, cliente.getRut());

                alerta.setTitle("Producto registrado");

                alerta.setContentText(
                        "Producto guardado correctamente");

            } else {

                productoRepository.actualizar(producto);

                alerta.setTitle("Producto actualizado");

                alerta.setContentText(
                        "Producto actualizado correctamente");
            }

            alerta.showAndWait();

            cancelar();

        } catch (NumberFormatException e) {

            mostrarError("El costo base y la cantidad deben ser numeros enteros");

        } catch (IllegalArgumentException | PersistenciaException e) {

            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void cancelar() {

        Stage ventana = (Stage) txtCodigo.getScene().getWindow();

        ventana.close();
    }

    private void mostrarError(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);

        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}