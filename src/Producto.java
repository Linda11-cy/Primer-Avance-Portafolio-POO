public class Producto {

    private String codigo;
    private String nombre;
    private int cantidad;
    private double precio;

    //Abstraccion

    public Producto(String codigoObjeto,String nombreObjeto, int cantidadObjeto, double precioObjeto){
        codigo = codigoObjeto;
        nombre = nombreObjeto;
        cantidad = cantidadObjeto;
        precio = precioObjeto;
    }
    public void actualizarCantidad(int cantidadObjeto){
        cantidad += cantidadObjeto;
    }
    //Getters
    //Encapsulamiento

    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecio() {
        return precio;
    }
    //Setters



    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String toString(){
        return "Codigo: " + codigo + "\n"+"Nombre: " + nombre + "\n"+ "Cantidad: " + cantidad + "\n" +"Precio: " + precio + "\n";

    }
}
