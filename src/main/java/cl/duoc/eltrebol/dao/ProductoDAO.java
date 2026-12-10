package cl.duoc.eltrebol.dao;

import cl.duoc.eltrebol.model.Producto;
import java.util.List;

public interface ProductoDAO {

    List<Producto> obtenerTodos()
            throws PersistenciaException;

    List<Producto> obtenerPorCliente(String rutCliente)
            throws PersistenciaException;

    void insertar(Producto producto, String rutCliente)
            throws PersistenciaException;

    void actualizar(Producto producto)
            throws PersistenciaException;

    void eliminar(String codigo)
            throws PersistenciaException;
}