public class Main{
    public static void main(String[] args){
        Producto producto01 = new Producto("001","Alimento para perro",4,2800);
        Producto producto02 = new Producto("002", "Alimento para gato",4,2300);
        Producto producto03 = new Producto("003","Correa azul",4,2800);

        Inventario inventario = new Inventario(10);
        inventario.agregarProducto(producto01);
        inventario.agregarProducto(producto02);
        inventario.agregarProducto(producto03);

        Proveedor proveedor = new Proveedor("Veterinaria", "123 456");
        proveedor.agregarProducto(producto01);
        proveedor.agregarProducto(producto02);

        System.out.println("\n" + proveedor);

        OrdenDeCompra orden = new OrdenDeCompra(proveedor, "2025-10-05");
        orden.agregarProducto(producto01, 23);
        orden.agregarProducto(producto02, 22);

        inventario.actualizarStock("001", 14);
        inventario.actualizarStock("002", 12);

        System.out.println("\nInventario actualizado:");
        inventario.listaProductos();
    }
}


