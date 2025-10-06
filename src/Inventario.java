//Agregacion con producto

public class Inventario {
    private Producto[] productos;
    private int contador;

    public Inventario(int capacidad){
        productos = new Producto[capacidad];
    }
    public void agregarProducto(Producto producto){
        if (contador < productos.length){
            productos[contador] = producto;
            contador ++ ;
        }else {
            System.out.println("Inventario lleno");
        }
    }
    public void actualizarStock(String codigoProducto, int cantidad){
        for (int i = 0; i < contador ; i ++){
            if (productos [i].getCodigo().equals(codigoProducto)){
                productos [i].actualizarCantidad(cantidad);
                break;
            }

        }
    }
    public void listaProductos(){
        System.out.println("______Inventario______");
        for (int i = 0; i < contador ; i ++){
            System.out.println(productos[i]);
        }
    }
}
