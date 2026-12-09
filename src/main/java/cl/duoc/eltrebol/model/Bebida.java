package cl.duoc.eltrebol.model;

public class Bebida extends Producto implements IVendible {
    private int contenidoNeto;
    private String sabor;

    public Bebida(String codigo,String nombre, int costoBase,
                  int cantidad, String estado, int contenidoNeto,String sabor){

        super(codigo,nombre,costoBase,cantidad,estado);
        this.contenidoNeto=contenidoNeto;
        this.sabor=sabor;
    }

    public int getContenidoNeto() {
        return contenidoNeto;
    }

    public void setContenidoNeto(int contenidoNeto) {
        if(contenidoNeto!=500
            &&contenidoNeto!=1500
            &&contenidoNeto!=2000
            &&contenidoNeto!=3000){
            throw new IllegalArgumentException("El contenido neto no es valido");
        }
            this.contenidoNeto=contenidoNeto;
    }

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        if (!"Cola".equals(sabor)
            &&!"Piña".equals(sabor)
            &&!"Limon".equals(sabor)
            &&!"Papaya".equals(sabor)){
            throw new IllegalArgumentException("El sabor de la bebida no es valido");
        }
        this.sabor=sabor;
    }

    @Override
    public boolean aplicaDescuentoMayorista() {
        return getCantidad()>=6;
    }

    @Override
    public double calcularIVA() {
        return calcularTotal()*0.19;
    }

    @Override
    public double calcularTotal() {
        double precio = getCostoBase()*1.30;

        if("Cola".equalsIgnoreCase(sabor)){
            precio=precio+200;
        }
        return precio*getCantidad();
    }


}// fin clase
