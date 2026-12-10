package cl.duoc.eltrebol;

import cl.duoc.eltrebol.repository.ProductoRepository;
import cl.duoc.eltrebol.dao.PersistenciaException;
import cl.duoc.eltrebol.model.Producto;

public class PruebaProductoCliente {

    public static void main(String[] args) {

        ProductoRepository repository = new ProductoRepository();

        try {

            String rut = "12345678-5";

            System.out.println("Productos del cliente: " + rut);

            for (Producto producto : repository.obtenerPorCliente(rut)) {

                System.out.println(
                        producto.getCodigo() + " - " +
                                producto.getNombre() + " - " +
                                producto.calcularTotal()
                );
            }

        } catch (PersistenciaException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}