package cl.duoc.eltrebol.repository;

import cl.duoc.eltrebol.dao.ClienteDAO;
import cl.duoc.eltrebol.dao.ClienteDAOImpl;
import cl.duoc.eltrebol.dao.PersistenciaException;
import cl.duoc.eltrebol.model.Cliente;
import cl.duoc.eltrebol.model.Producto;

import java.util.List;

public class ClienteRepository {

    private final ClienteDAO clienteDAO;
    private final ProductoRepository productoRepository;

    public ClienteRepository() {
        clienteDAO = new ClienteDAOImpl();
        productoRepository = new ProductoRepository();
    }

    public List<Cliente> obtenerTodos()
            throws PersistenciaException {

        List<Cliente> clientes = clienteDAO.obtenerTodos();

        for (Cliente cliente : clientes) {

            List<Producto> productos =
                    productoRepository.obtenerPorCliente(cliente.getRut());

            for (Producto producto : productos) {
                cliente.agregarProducto(producto);
            }
        }

        return clientes;
    }

    public void insertar(Cliente cliente)
            throws PersistenciaException {

        clienteDAO.insertar(cliente);
    }

    public void actualizar(Cliente cliente)
            throws PersistenciaException {

        clienteDAO.actualizar(cliente);
    }

    public void eliminar(String rut)
            throws PersistenciaException {

        clienteDAO.eliminar(rut);
    }
}