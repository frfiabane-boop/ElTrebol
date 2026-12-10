package cl.duoc.eltrebol.model;

public abstract class  Producto {
    public double calcularTotal(boolean incluirIVA) {

        double total = calcularTotal();
        if (incluirIVA) {
            total = total * 1.19;
        }
        return total;
    }
    private  String codigo;
    private String nombre;
    private int costoBase;
    private int cantidad;
    private String estado;

    public Producto(String codigo,String nombre,int costoBase, int cantidad,String estado){
        setCodigo(codigo);
        setNombre(nombre);
        setCostoBase(costoBase);
        setCantidad(cantidad);
        setEstado(estado);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo==null||!codigo.matches("[A-Z]{3}[0-9]{3}")){
            throw new IllegalArgumentException(
                    "El codigo debe tener 3 letras Mayusculas y 3 numeros");
        }
        this.codigo=codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre==null||nombre.isBlank()){
            throw new IllegalArgumentException(
                    "El nombre no puede estar vacio");
        }
        this.nombre=nombre;
    }

    public int getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(int costoBase) {
        if(costoBase<100||costoBase>50000){
            throw new IllegalArgumentException("El costo base debe estar entre 100 y 50000");
        }
        this.costoBase=costoBase;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if(cantidad<1||cantidad>100){
            throw new IllegalArgumentException("La cantidad debe estar entre 1 y 100");
        }
        this.cantidad=cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if(!"En caja".equals(estado)
            &&!"Pagado".equals(estado)
            &&!"Retirado".equals(estado)){
            throw new IllegalArgumentException("El estado del producto no es valido");
        }
        this.estado=estado;
    }









    public abstract double calcularTotal();

}//fin clase
