package cl.duoc.eltrebol;

import cl.duoc.eltrebol.repository.ClienteRepository;
import cl.duoc.eltrebol.dao.PersistenciaException;
import cl.duoc.eltrebol.model.Cliente;
import cl.duoc.eltrebol.model.Producto;

public class PruebaClienteRepository {

    public static void main(String[] args) {

        ClienteRepository repository = new ClienteRepository();

        try {

            for (Cliente cliente : repository.obtenerTodos()) {

                System.out.println("Cliente: " + cliente.getNombreCompleto());
                System.out.println("RUT: " + cliente.getRut());

                double total = 0;

                for (Producto producto : cliente.getProductos()) {

                    System.out.println(
                            producto.getNombre() + " - $" +
                                    producto.calcularTotal()
                    );

                    total += producto.calcularTotal();
                }

                System.out.println("Total: $" + total);
            }

        } catch (PersistenciaException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}