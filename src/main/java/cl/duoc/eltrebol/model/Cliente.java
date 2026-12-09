package cl.duoc.eltrebol.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String rut;
    private String nombreCompleto;
    private String telefono;
    private List<Producto> productos = new ArrayList<>();

    public Cliente(String rut, String nombreCompleto, String telefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || !rut.matches("[0-9]{7,8}-[0-9kK]")) {
            throw new IllegalArgumentException("El RUT no tiene formato valido");

        }
        this.rut = rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.isBlank()) {
            throw new IllegalArgumentException("El Nombre No Puede Estar Vacio");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("[0-9]{9}")) {
            throw new IllegalArgumentException("El telefono debe tener 9 digitos ");
        }
        this.telefono = telefono;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void eliminarProducto(Producto producto) {
        productos.remove(producto);
    }
}
