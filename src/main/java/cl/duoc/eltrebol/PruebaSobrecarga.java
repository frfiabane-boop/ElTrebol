package cl.duoc.eltrebol;

import cl.duoc.eltrebol.model.Producto;
import cl.duoc.eltrebol.model.ProductoAseo;

public class PruebaSobrecarga {

    public static void main(String[] args) {

        Producto producto = new ProductoAseo(
                "ASE105",
                "Desinfectante",
                1000,
                6,
                "En caja",
                "Desinfectante",
                "Aerosol"
        );

        System.out.println("Total normal: "
                + producto.calcularTotal());

        System.out.println("Total sin IVA: "
                + producto.calcularTotal(false));

        System.out.println("Total con IVA: "
                + producto.calcularTotal(true));
    }
}