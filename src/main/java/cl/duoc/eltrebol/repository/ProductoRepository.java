package cl.duoc.eltrebol.repository;

import cl.duoc.eltrebol.dao.ProductoDAO;
import cl.duoc.eltrebol.dao.ProductoDAOImpl;
import cl.duoc.eltrebol.dao.PersistenciaException;
import cl.duoc.eltrebol.model.Producto;

import java.util.List;

public class ProductoRepository {

    private final ProductoDAO productoDAO;

    public ProductoRepository() {
        productoDAO = new ProductoDAOImpl();
    }

    public List<Producto> obtenerTodos()
            throws PersistenciaException {

        return productoDAO.obtenerTodos();
    }

    public List<Producto> obtenerPorCliente(String rutCliente)
            throws PersistenciaException {

        return productoDAO.obtenerPorCliente(rutCliente);
    }

    public void insertar(Producto producto, String rutCliente)
            throws PersistenciaException {

        productoDAO.insertar(producto, rutCliente);
    }

    public void actualizar(Producto producto)
            throws PersistenciaException {

        productoDAO.actualizar(producto);
    }

    public void eliminar(String codigo)
            throws PersistenciaException {

        productoDAO.eliminar(codigo);
    }
}