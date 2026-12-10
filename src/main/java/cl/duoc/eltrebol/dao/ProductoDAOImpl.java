package cl.duoc.eltrebol.dao;
import cl.duoc.eltrebol.conexion.ConexionBD;
import cl.duoc.eltrebol.model.Producto;
import cl.duoc.eltrebol.model.ProductoAseo;
import cl.duoc.eltrebol.model.Bebida;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImpl implements  ProductoDAO {
    @Override
    public List<Producto> obtenerTodos() throws PersistenciaException {

        List<Producto> productos = new ArrayList<>();

        String sql = """
            SELECT p.*, a.tipo, a.formato,
                   b.contenido_neto, b.sabor
            FROM producto p
            LEFT JOIN producto_aseo a
                ON p.codigo = a.codigo
            LEFT JOIN bebida b
                ON p.codigo = b.codigo
            """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Producto producto;

                if ("ASEO".equals(rs.getString("tipo_producto"))) {

                    producto = new ProductoAseo(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getInt("costo_base"),
                            rs.getInt("cantidad"),
                            rs.getString("estado"),
                            rs.getString("tipo"),
                            rs.getString("formato")
                    );
                } else if ("BEBIDA".equals(rs.getString("tipo_producto"))) {

                    producto = new Bebida(
                            rs.getString("codigo"),
                            rs.getString("nombre"),
                            rs.getInt("costo_base"),
                            rs.getInt("cantidad"),
                            rs.getString("estado"),
                            rs.getInt("contenido_neto"),
                            rs.getString("sabor")
                    );

                } else {
                    throw new PersistenciaException(
                            "Tipo de producto desconocido"
                    );
                }

                productos.add(producto);
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al obtener los productos", e
            );
        }

        return productos;
    }

    @Override
    public void insertar(Producto producto, String rutCliente)
            throws PersistenciaException {

        String sql = """
            INSERT INTO producto
            (codigo, nombre, costo_base, cantidad,
             estado, tipo_producto, rut_cliente)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        String tipoProducto;

        if (producto instanceof ProductoAseo) {
            tipoProducto = "ASEO";
        } else if (producto instanceof Bebida) {
            tipoProducto = "BEBIDA";
        } else {
            throw new PersistenciaException(
                    "Tipo de producto no valido"
            );
        }

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            conexion.setAutoCommit(false);

            try {

                try (PreparedStatement ps =
                             conexion.prepareStatement(sql)) {

                    ps.setString(1, producto.getCodigo());
                    ps.setString(2, producto.getNombre());
                    ps.setInt(3, producto.getCostoBase());
                    ps.setInt(4, producto.getCantidad());
                    ps.setString(5, producto.getEstado());
                    ps.setString(6, tipoProducto);
                    ps.setString(7, rutCliente);

                    if (ps.executeUpdate() != 1) {
                        throw new SQLException(
                                "No se pudo insertar el producto"
                        );
                    }
                }
                if (producto instanceof ProductoAseo aseo) {

                    String sqlAseo = """
                        INSERT INTO producto_aseo
                        (codigo, tipo, formato)
                        VALUES (?, ?, ?)
                        """;

                    try (PreparedStatement ps =
                                 conexion.prepareStatement(sqlAseo)) {

                        ps.setString(1, aseo.getCodigo());
                        ps.setString(2, aseo.getTipo());
                        ps.setString(3, aseo.getFormato());

                        if (ps.executeUpdate() != 1) {
                            throw new SQLException(
                                    "Error al insertar producto de aseo"
                            );
                        }
                    }

                } else if (producto instanceof Bebida bebida) {

                    String sqlBebida = """
                        INSERT INTO bebida
                        (codigo, contenido_neto, sabor)
                        VALUES (?, ?, ?)
                        """;

                    try (PreparedStatement ps =
                                 conexion.prepareStatement(sqlBebida)) {

                        ps.setString(1, bebida.getCodigo());
                        ps.setInt(2, bebida.getContenidoNeto());
                        ps.setString(3, bebida.getSabor());

                        if (ps.executeUpdate() != 1) {
                            throw new SQLException(
                                    "Error al insertar bebida"
                            );
                        }
                    }
                }

                conexion.commit();

            } catch (SQLException e) {
                conexion.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al insertar el producto", e
            );
        }
    }

    @Override
    public void actualizar(Producto producto)
            throws PersistenciaException {

        String sql = """
            UPDATE producto
            SET nombre = ?, costo_base = ?,
                cantidad = ?, estado = ?
            WHERE codigo = ? AND tipo_producto = ?
            """;

        String tipoProducto;

        if (producto instanceof ProductoAseo) {
            tipoProducto = "ASEO";
        } else if (producto instanceof Bebida) {
            tipoProducto = "BEBIDA";
        } else {
            throw new PersistenciaException(
                    "Tipo de producto no valido"
            );
        }

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            conexion.setAutoCommit(false);

            try {

                try (PreparedStatement ps =
                             conexion.prepareStatement(sql)) {

                    ps.setString(1, producto.getNombre());
                    ps.setInt(2, producto.getCostoBase());
                    ps.setInt(3, producto.getCantidad());
                    ps.setString(4, producto.getEstado());
                    ps.setString(5, producto.getCodigo());
                    ps.setString(6, tipoProducto);

                    if (ps.executeUpdate() != 1) {
                        throw new SQLException(
                                "No se encontro el producto del tipo indicado"
                        );
                    }
                }
                if (producto instanceof ProductoAseo aseo) {

                    String sqlAseo = """
                        UPDATE producto_aseo
                        SET tipo = ?, formato = ?
                        WHERE codigo = ?
                        """;

                    try (PreparedStatement ps =
                                 conexion.prepareStatement(sqlAseo)) {

                        ps.setString(1, aseo.getTipo());
                        ps.setString(2, aseo.getFormato());
                        ps.setString(3, aseo.getCodigo());

                        if (ps.executeUpdate() != 1) {
                            throw new SQLException(
                                    "Error al actualizar producto de aseo"
                            );
                        }
                    }

                } else if (producto instanceof Bebida bebida) {

                    String sqlBebida = """
                        UPDATE bebida
                        SET contenido_neto = ?, sabor = ?
                        WHERE codigo = ?
                        """;

                    try (PreparedStatement ps =
                                 conexion.prepareStatement(sqlBebida)) {

                        ps.setInt(1, bebida.getContenidoNeto());
                        ps.setString(2, bebida.getSabor());
                        ps.setString(3, bebida.getCodigo());

                        if (ps.executeUpdate() != 1) {
                            throw new SQLException(
                                    "Error al actualizar bebida"
                            );
                        }
                    }
                }

                conexion.commit();

            } catch (SQLException e) {
                conexion.rollback();
                throw e;
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al actualizar el producto", e
            );
        }
    }

    @Override
    public void eliminar(String codigo)
            throws PersistenciaException {

        String sql = "DELETE FROM producto WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, codigo);

            int filas = ps.executeUpdate();

            if (filas == 0) {
                throw new PersistenciaException(
                        "No se encontro el producto"
                );
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al eliminar el producto", e
            );
        }
    }
    @Override
    public List<Producto> obtenerPorCliente(String rutCliente)
            throws PersistenciaException {

        List<Producto> productos = new ArrayList<>();

        String sql = """
                SELECT producto.codigo,
                       producto.nombre,
                       producto.costo_base,
                       producto.cantidad,
                       producto.estado,
                       producto.tipo_producto,
                       producto_aseo.tipo,
                       producto_aseo.formato,
                       bebida.contenido_neto,
                       bebida.sabor
                FROM producto
                LEFT JOIN producto_aseo
                    ON producto.codigo = producto_aseo.codigo
                LEFT JOIN bebida
                    ON producto.codigo = bebida.codigo
                WHERE producto.rut_cliente = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, rutCliente);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Producto producto;

                    if ("ASEO".equals(rs.getString("tipo_producto"))) {

                        producto = new ProductoAseo(
                                rs.getString("codigo"),
                                rs.getString("nombre"),
                                rs.getInt("costo_base"),
                                rs.getInt("cantidad"),
                                rs.getString("estado"),
                                rs.getString("tipo"),
                                rs.getString("formato")
                        );

                    } else if ("BEBIDA".equals(rs.getString("tipo_producto"))) {

                        producto = new Bebida(
                                rs.getString("codigo"),
                                rs.getString("nombre"),
                                rs.getInt("costo_base"),
                                rs.getInt("cantidad"),
                                rs.getString("estado"),
                                rs.getInt("contenido_neto"),
                                rs.getString("sabor")
                        );

                    } else {
                        throw new PersistenciaException(
                                "Tipo de producto desconocido"
                        );
                    }

                    productos.add(producto);
                }
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al obtener los productos del cliente", e
            );
        }

        return productos;
    }
}//fin clase
