package menu;

import dao.ProductoDAO;
import modelo.Producto;
import java.util.Scanner;
import java.util.List;

public class MenuInventario {

    private Scanner scanner = new Scanner(System.in);
    private ProductoDAO productoDAO = new ProductoDAO();

    public void iniciar() {

        int opcion;

        do {

            System.out.println("\n=========================================");
            System.out.println("     SISTEMA DE GESTIÓN DE INVENTARIO");
            System.out.println("=========================================");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto por ID");
            System.out.println("4. Buscar producto por nombre");
            System.out.println("5. Actualizar producto");
            System.out.println("6. Eliminar producto");
            System.out.println("7. Mostrar productos con bajo stock");
            System.out.println("8. Mostrar valor total del inventario");
            System.out.println("0. Salir");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {

                case 1:
                    agregarProducto();
                    break;

                case 2:
                    listarProductos();
                    break;

                case 3:
                    buscarProductoPorId();
                    break;

                case 4:
                    buscarProductoPorNombre();
                    break;

                case 5:
                    actualizarProducto();
                    break;

                case 6:
                    eliminarProducto();
                    break;

                case 7:
                    mostrarProductosBajoStock();
                    break;

                case 8:
                    mostrarValorTotalInventario();
                    break;

                case 0:
                    System.out.println("Hasta pronto 👋");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    private void mostrarProducto(Producto producto) {

        System.out.println("----------------------------------------");
        System.out.println("ID: " + producto.getIdProducto());
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Descripción: " + producto.getDescripcion());
        System.out.println("Precio: $" + producto.getPrecio());
        System.out.println("Stock: " + producto.getStock());
        System.out.println("Categoría: " + producto.getIdCategoria());
        System.out.println("Proveedor: " + producto.getIdProveedor());
        System.out.println("----------------------------------------");

    }

    private void agregarProducto() {

        System.out.println("\n--- AGREGAR NUEVO PRODUCTO ---");

        System.out.print("Ingrese el nombre del producto: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese la descripción: ");
        String descripcion = scanner.nextLine();

        double precio = leerDouble("Ingrese el precio: ");

        int stock = leerEntero("Ingrese el stock disponible: ");

        int idCategoria = leerEntero("Ingrese el ID de la categoría: ");

        int idProveedor = leerEntero("Ingrese el ID del proveedor: ");

        Producto producto = new Producto();

        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setIdCategoria(idCategoria);
        producto.setIdProveedor(idProveedor);

        if (productoDAO.guardarProducto(producto)) {

            System.out.println("✅ ¡El producto '" + nombre + "' se ha guardado exitosamente!");

        } else {

            System.out.println("❌ Ocurrió un error al intentar guardar el producto.");

        }

    }

    private void listarProductos() {

        System.out.println("\n--- LISTA DE PRODUCTOS ---");

        List<Producto> productos = productoDAO.listarProductos();

        if (productos.isEmpty()) {

            System.out.println("No hay productos registrados.");
            return;

        }

        for (Producto producto : productos) {

            mostrarProducto(producto);

        }
    }

    private void buscarProductoPorId() {
        System.out.println("\n--- BUSCAR PRODUCTO POR ID ---");

        int id = leerEntero("Ingrese el ID del producto a buscar: ");

        // Llamamos al DAO y guardamos el resultado en un único objeto
        Producto producto = productoDAO.buscarPorId(id);

        // Validamos si el producto realmente existe (si no es null)
        if (producto == null) {

            System.out.println("❌ No se encontró ningún producto con el ID: " + id);
            return;

        }

        mostrarProducto(producto);
    }

    private void buscarProductoPorNombre() {
        System.out.println("\n--- BUSCAR PRODUCTO POR NOMBRE ---");

        System.out.print("Ingrese el nombre (o parte del nombre) del producto a buscar: ");
        String nombreBuscar = scanner.nextLine();

        // El DAO debería devolver una lista con todas las coincidencias
        List<Producto> productos = productoDAO.buscarPorNombre(nombreBuscar);

        if (productos.isEmpty()) {

            System.out.println("❌ No se encontraron productos.");
            return;
        }

        for (Producto producto : productos) {

            mostrarProducto(producto);

        }
    }

    private void actualizarProducto() {
        System.out.println("\n--- ACTUALIZAR PRODUCTO ---");

        int id = leerEntero("Ingrese el ID del producto que desea actualizar: ");

        // 1. Buscar el producto usando el DAO
        Producto producto = productoDAO.buscarPorId(id);

        // 2. Si devuelve null, mostrar mensaje y terminar el método
        if (producto == null) {
            System.out.println("❌ No se encontró ningún producto con el ID: " + id);
            return;
        }

        // 3. Si existe, mostrar los datos actuales
        System.out.println("\n✅ Producto encontrado. Datos actuales:");
        mostrarProducto(producto);

        // 4. Pedir los nuevos datos
        System.out.println("Ingrese los nuevos valores:");

        System.out.print("Nuevo nombre: ");
        String nuevoNombre = scanner.nextLine();

        System.out.print("Nueva descripción: ");
        String nuevaDescripcion = scanner.nextLine();

        double nuevoPrecio = leerDouble("Nuevo precio: ");

        int nuevoStock = leerEntero("Nuevo stock: ");

        int nuevaCategoria = leerEntero("Nuevo ID de la categoría: ");

        int nuevoProveedor = leerEntero("Nuevo ID del proveedor: ");

        // 5. Actualizar el objeto existente con los setters
        // (El idProducto original se mantiene intacto)
        producto.setNombre(nuevoNombre);
        producto.setDescripcion(nuevaDescripcion);
        producto.setPrecio(nuevoPrecio);
        producto.setStock(nuevoStock);
        producto.setIdCategoria(nuevaCategoria);
        producto.setIdProveedor(nuevoProveedor);

        // 6. Llamar al DAO y mostrar si fue exitoso
        boolean exito = productoDAO.actualizarProducto(producto);

        if (exito) {

            System.out.println("✅ ¡Producto actualizado con éxito!");

        } else {

            System.out.println("❌ Ocurrió un error al intentar actualizar el producto.");

        }
    }

    private void eliminarProducto() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");

        int id = leerEntero("Ingrese el ID del producto que desea eliminar: ");

        // 1. Buscar el producto usando el DAO
        Producto producto = productoDAO.buscarPorId(id);

        // 2. Si no existe, mostrar mensaje y terminar (Early Return)
        if (producto == null) {
            System.out.println("❌ No se encontró ningún producto con el ID: " + id);
            return;
        }

        // 3. Si existe, mostrar la información del producto
        System.out.println("\n⚠️ Se encontró el siguiente producto:");
        mostrarProducto(producto);

        // 4. Preguntar confirmación
        System.out.print("¿Está seguro de eliminar este producto? (S/N): ");
        String confirmacion = scanner.nextLine().trim();

        // 5. Evaluar la respuesta (equalsIgnoreCase acepta 's' y 'S')
        if (confirmacion.equalsIgnoreCase("S")) {

            // 6. Llamar al DAO para eliminar
            boolean exito = productoDAO.eliminarProducto(id);

            // 7. Mostrar si fue exitoso
            if (exito) {
                System.out.println("✅ ¡El producto ha sido eliminado con éxito!");
            } else {
                System.out.println("❌ Ocurrió un error al intentar eliminar el producto.");
            }

        } else {
            // Si responde cualquier otra cosa (como 'N'), se cancela
            System.out.println("🛑 Operación cancelada. El producto no fue eliminado.");
        }
    }

    private int leerEntero(String mensaje) {

        while (true) {

            try {

                System.out.print(mensaje);
                int numero = Integer.parseInt(scanner.nextLine());

                return numero;

            } catch (NumberFormatException e) {

                System.out.println("❌ Debe ingresar un número entero válido.");

            }

        }

    }

    private double leerDouble(String mensaje) {

        while (true) {

            try {

                System.out.print(mensaje);
                double numero = Double.parseDouble(scanner.nextLine());

                return numero;

            } catch (NumberFormatException e) {

                System.out.println("❌ Debe ingresar un número decimal válido.");

            }

        }

    }

    private void mostrarProductosBajoStock() {

        System.out.println("\n--- PRODUCTOS CON BAJO STOCK (<= 5) ---");

        List<Producto> productos = productoDAO.listarProductosBajoStock();

        if (productos.isEmpty()) {

            System.out.println(
                    "✅ Excelente: No hay productos con bajo stock actualmente."
            );

            return;
        }

        System.out.println(
                "⚠️ Atención: Los siguientes productos necesitan ser reabastecidos:"
        );

        for (Producto producto : productos) {

            mostrarProducto(producto);
        }

        System.out.println("----------------------------------------");
    }

    private void mostrarValorTotalInventario() {

        System.out.println("\n--- VALOR TOTAL DEL INVENTARIO ---");

        double total = productoDAO.calcularValorTotalInventario();

        if (total > 0) {

            System.out.println(
                    "💰 El valor total de todos los productos en stock es: $" + total
            );

        } else {

            System.out.println(
                    "ℹ️ El inventario está vacío o todos los productos tienen stock en cero."
            );
        }

        System.out.println("----------------------------------------");
    }
}
