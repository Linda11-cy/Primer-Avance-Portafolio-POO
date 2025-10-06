//Composicion con producto

public class OrdenDeCompra {

    private Producto[] productos;
    private int[] cantidad;
    private Proveedor proveedor;
    private String fecha;
    private String estadoDeOrden;
    private int contador;


    public OrdenDeCompra(Proveedor proveedorObjeto, String fechaObjeto){
        proveedor = proveedorObjeto;
        fecha = fechaObjeto;
        estadoDeOrden = "En curso";
        productos = new Producto[70];
        cantidad = new int[70];
        contador = 0;


    }
    public void agregarProducto(Producto producto, int cantidad){
        if (contador < productos.length){
            productos[contador] = producto;
            this.cantidad[contador] = cantidad;
            contador ++ ;
        }else {
            System.out.println("Inventario de proovedor lleno");
        }
    }
    //Getters

    public Proveedor getProveedor() {
        return proveedor;
    }

    public String getFecha() {
        return fecha;
    }

    public String getEstadoDeOrden() {
        return estadoDeOrden;
    }

    public int getContador() {
        return contador;
    }
    //Setters

    public void setProovedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setEstadoDeOrden(String estadoDeOrden) {
        this.estadoDeOrden = estadoDeOrden;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }

    public Producto[] getProductos() {
        Producto[] total = new Producto[contador];
        for (int i = 0; i < contador; i++) {
            total[i] = productos[i];

        }
        return total;
    }

    public int[] getCantidad() {
        int[] total = new int[contador];
        for (int i = 0; i < contador; i++) {
            total[i] = cantidad[i];

        }
        return total;
    }
    public String toString(){
        String orden = "_______Orden De Compra_______" +"\n"+ "Proveedor: "+ proveedor.getNombreEmpresa() +
                "\n" + "Fecha de Solicitud: " + fecha + "\n"+ "Estado De Compra: "+ estadoDeOrden + "\n"+
                "Productos solicitados: ";
        for (int i = 0; i < contador; i++) {
            orden += productos[i].getNombre() + cantidad[i] + "\n";

        }
        return orden;
    }

}
