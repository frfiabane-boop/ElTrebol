package cl.duoc.eltrebol;
import cl.duoc.eltrebol.dao.ProductoDAO;
import cl.duoc.eltrebol.dao.ProductoDAOImpl;
import cl.duoc.eltrebol.dao.PersistenciaException;
import cl.duoc.eltrebol.model.Producto;
import cl.duoc.eltrebol.model.ProductoAseo;
import cl.duoc.eltrebol.model.Bebida;

public class PruebaProductoDAO {
    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAOImpl();

        try {

            ProductoAseo aseo = new ProductoAseo(
                    "ASE999", "Detergente temporal",
                    1000, 6, "En caja",
                    "Detergente", "Liquido"
            );

            Bebida bebida = new Bebida(
                    "BEB999", "Bebida temporal",
                    1000, 2, "En caja",
                    1500, "Cola"
            );

            dao.insertar(aseo, "12345678-5");
            dao.insertar(bebida, "12345678-5");

            System.out.println("Productos insertados");

            aseo.setCantidad(8);
            bebida.setCantidad(4);

            dao.actualizar(aseo);
            dao.actualizar(bebida);

            System.out.println("Productos actualizados");

            for (Producto p : dao.obtenerTodos()) {
                System.out.println(
                        p.getCodigo() + " - " +
                                p.getNombre() + " - " +
                                p.getCantidad() + " - " +
                                p.calcularTotal()
                );
            }

            dao.eliminar("ASE999");
            dao.eliminar("BEB999");

            System.out.println("Productos eliminados");

        } catch (PersistenciaException e) {
            e.printStackTrace();
        }
    }

}//fin clase
