package cl.duoc.eltrebol.model;

public abstract class  Producto {

    private  String codigo;
    private String nombre;
    private int costoBase;
    private int cantidad;
    private String estado;

    public Producto(String codigo,String nombre,int costoBase, int cantidad,String estado){
        this.codigo=codigo;
        this.nombre=nombre;
        this.costoBase=costoBase;
        this.cantidad=cantidad;
        this.estado=estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(int costoBase) {
        this.costoBase = costoBase;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }









    public abstract double calcularTotal();

}//fin clase
