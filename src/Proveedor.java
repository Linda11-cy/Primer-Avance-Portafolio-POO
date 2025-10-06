//Asociacion con Productos

public class Proveedor {

    private String nombreEmpresa;
    private Producto[] productosCompra;
    private  String numeroProovedor;
    private int contador;

    public Proveedor(String nombreEmpresaObjeto, String numeroProovedorObjeto){
        nombreEmpresa = nombreEmpresaObjeto;
        numeroProovedor = numeroProovedorObjeto;
        productosCompra = new Producto[70];
        contador = 0;

    }
    //Dependencia

    public void agregarProducto(Producto producto){
        if (contador < productosCompra.length){
            productosCompra[contador] = producto;
            contador ++ ;
        }else {
            System.out.println("Inventario de proovedor lleno");
        }
    }
    //Getters

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public String getNumeroProovedor() {
        return numeroProovedor;
    }

    public int getContador() {
        return contador;
    }
    //Setters

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public void setProductosCompra(Producto[] productosCompra) {
        this.productosCompra = productosCompra;
    }

    public void setNumeroProovedor(String numeroProovedor) {
        this.numeroProovedor = numeroProovedor;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }
    public Producto[] getProductosCompra(){
        Producto[] nuevo = new Producto[contador];
        for (int i = 0; i < contador ; i ++){
            nuevo[i] = productosCompra[i];

        }
        return nuevo;
    }
    public String toString(){
        String datos= "";
        for (int i = 0; i < contador ; i ++){
           datos += "-" + productosCompra[i].getNombre() + "\n";
        }
        return  "Proveedor: "+ nombreEmpresa + "\n" +"Productos Suministrados: "+ datos +
                "Número de contacto: " + numeroProovedor + "\n";
    }


}
