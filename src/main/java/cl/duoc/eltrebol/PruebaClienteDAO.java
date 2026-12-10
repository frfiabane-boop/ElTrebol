package cl.duoc.eltrebol;

import cl.duoc.eltrebol.dao.ClienteDAO;
import cl.duoc.eltrebol.dao.ClienteDAOImpl;
import cl.duoc.eltrebol.dao.PersistenciaException;
import cl.duoc.eltrebol.model.Cliente;

public class PruebaClienteDAO {

    public static void main(String[] args) {

        ClienteDAO dao = new ClienteDAOImpl();

        try {

            Cliente cliente = new Cliente(
                    "11111111-1",
                    "Cliente Temporal",
                    "987654321"
            );

            dao.insertar(cliente);
            System.out.println("Cliente insertado correctamente");

            cliente.setNombreCompleto("Cliente Modificado");
            cliente.setTelefono("912345678");

            dao.actualizar(cliente);
            System.out.println("Cliente actualizado correctamente");

            System.out.println("Listado de clientes:");

            for (Cliente c : dao.obtenerTodos()) {
                System.out.println(
                        c.getRut() + " - " +
                                c.getNombreCompleto() + " - " +
                                c.getTelefono()
                );
            }

            dao.eliminar(cliente.getRut());
            System.out.println("Cliente eliminado correctamente");

        } catch (PersistenciaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}