package cl.duoc.eltrebol.repository;

import cl.duoc.eltrebol.dao.ClienteDAO;
import cl.duoc.eltrebol.dao.ClienteDAOImpl;
import cl.duoc.eltrebol.dao.PersistenciaException;
import cl.duoc.eltrebol.model.Cliente;

import java.util.List;

public class ClienteRepository {

    private final ClienteDAO clienteDAO;

    public ClienteRepository() {
        clienteDAO = new ClienteDAOImpl();
    }

    public List<Cliente> obtenerTodos() throws PersistenciaException {
        return clienteDAO.obtenerTodos();
    }

    public void insertar(Cliente cliente) throws PersistenciaException {
        clienteDAO.insertar(cliente);
    }

    public void actualizar(Cliente cliente) throws PersistenciaException {
        clienteDAO.actualizar(cliente);
    }

    public void eliminar(String rut) throws PersistenciaException {
        clienteDAO.eliminar(rut);
    }
}