package cl.duoc.eltrebol.model;

public class ProductoAseo extends Producto implements IVendible{

    private String tipo;
    private String formato;

    public ProductoAseo(String codigo, String nombre, int costoBase, int cantidad, String estado, String tipo, String formato ){

        super (codigo, nombre, costoBase, cantidad, estado);
        this.tipo = (tipo);
        this.formato = (formato);
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (!"Detergente".equals(tipo)
            &&!"Cloro".equals(tipo)
            &&!"Lavaloza".equals(tipo)
            &&!"Desinfectante".equals(tipo)
            &&!"Accesorios".equals(tipo)){
            throw new IllegalArgumentException("El tipo de producto de aseo no es valido");
        }
        this.tipo=tipo;

    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        if(!"Liquido".equals(formato)
            &&!"Polvo".equals(formato)
            &&!"Barra".equals(formato)
            &&!"Aerosol".equals(formato)){
            throw new IllegalArgumentException("El formato del producto no es valido");
        }
        this.formato=formato;
    }

    @Override
    public boolean aplicaDescuentoMayorista() {
        return getCantidad() >= 6;
    }

    @Override
    public double calcularIVA() {
        return calcularTotal() * 0.19;
    }

    @Override
    public double calcularTotal() {
        double precio = getCostoBase() * 1.35;

        if (formato.equalsIgnoreCase("Aerosol")){
            precio = precio + 300;
        }
        return precio * getCantidad();
    }
}
