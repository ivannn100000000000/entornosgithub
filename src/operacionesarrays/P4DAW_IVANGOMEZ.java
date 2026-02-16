package operacionesarrays;
import java.util.Scanner;
import java.util.Arrays;

public class P4DAW_IVANGOMEZ {
	// Utilizado para la redimensión dinámica de Arrays (Tema 5)

	

	    // --- Arrays para almacenar la información de los productos (Tema 5: Arrays) ---
	    private static String[] nombres;
	    private static double[] precios;
	    private static int[] stock;

	    // --- Clase interna para el carrito ---
	    private static class ProductoCarrito {
	        String nombreComprado;
	        int cantidadComprada;
	        double precioUnidad; 
	        
	        public ProductoCarrito(String nom, int cant, double precio) {
	            nombreComprado = nom;
	            cantidadComprada = cant;
	            precioUnidad = precio;
	        }
	    }

	    // --- Constantes y Scanner ---
	    private static final double IVA = 0.21;
	    private static Scanner scanner = new Scanner(System.in);

	    // =================================================================
	    // FUNCIÓN PRINCIPAL Y ESTRUCTURA (Tema 4)
	    // =================================================================

	    public static void main(String[] args) {
	        inicializarStockInicial();
	        menuPrincipal();
	    }
	    
	    /**
	     * Inicializa los 10 productos requeridos (Tema 5).
	     */
	    private static void inicializarStockInicial() {
	        nombres = new String[] {
	            "Laptop i7", "Smartphone X", "Teclado Mecánico", "Monitor 4K", 
	            "Mouse Inalámbrico", "Impresora Láser", "Disco SSD 1TB", 
	            "Cámara Web HD", "Router WiFi 6", "Auriculares BT"
	        };
	        precios = new double[] {
	            1200.00, 650.00, 75.00, 350.00, 25.00, 180.00, 99.00, 
	            35.00, 80.00, 60.00
	        };
	        stock = new int[] {
	            15, 22, 50, 18, 100, 10, 30, 70, 45, 60
	        };
	        
	        System.out.println("✅ Tienda inicializada con " + nombres.length + " productos.");
	    }
	    
	    /**
	     * Muestra el menú principal. Lee la opción como String y la convierte.
	     */
	    private static void menuPrincipal() {
	        int opcion = 0;
	        String entrada;

	        do {
	            System.out.println("\n--- 🛒 Menú Principal Tienda Online ---");
	            System.out.println("1. Alta de producto");
	            System.out.println("2. Consulta de productos"); // Opción que quieres probar
	            System.out.println("3. Modificación de producto");
	            System.out.println("4. Baja de un producto");
	            System.out.println("5. Compra");
	            System.out.println("6. Salir");
	            System.out.print("Seleccione una opción: ");
	            
	            // --- LECTURA DE ENTRADA SIN CHEQUEOS (Solo lectura de String) ---
	            entrada = scanner.nextLine().trim(); 

	            // Asumimos que el usuario introduce un número (Si mete letras, Fallará aquí).
	            try {
	                // Usamos Integer.parseInt() para convertir la cadena leída a número.
	      
	                opcion = Integer.parseInt(entrada); 
	            } catch (NumberFormatException e) {
	                // Si la conversión falla (porque metió texto), forzamos un valor no válido.
	                // NOTA: Esto simula un control de error para poder reanudar el bucle. 
	                // Si tienes prohibido usar try/catch, elimina este bloque y usa la versión que está comentada abajo.
	                opcion = 0; 
	            }

	            // Llamada a funciones (Tema 4)
	            switch (opcion) {
	                case 1: altaProducto(); break;
	                case 2: consultaProductos(); break;
	                case 3: modificacionProducto(); break;
	                case 4: bajaProducto(); break;
	                case 5: compra(); break;
	                case 6: salir(); break;
	                default: 
	                    if (opcion != 0) { // Mostrar mensaje solo si fue un número no válido, no si fue un texto.
	                        System.out.println("⚠️ Opción no válida. Inténtelo de nuevo.");
	                    } else {
	                         System.out.println("❌ Error: La entrada no es un número. Inténtelo de nuevo.");
	                    }
	            }
	        } while (opcion != 6);
	    }
	    
	  
	    /*
	      Alta de producto. Aumenta el tamaño de los arrays (Tema 5).
	     */
	    private static void altaProducto() {
	        System.out.println("\n--- Alta de Producto ---");
	        System.out.print("Introduzca el nombre del nuevo producto: ");
	        String nuevoNombre = scanner.nextLine().trim();

	        if (buscarIndiceProducto(nuevoNombre) != -1) {
	            System.out.println(" Aviso: El producto '" + nuevoNombre + "' ya existe en el sistema. No se guardará.");
	            return;
	        }

	        double nuevoPrecio = obtenerDatoNumerico("Introduzca el precio por unidad: ", "precio", 0.01);
	        int nuevaCantidad = (int) obtenerDatoNumerico("Introduzca la cantidad disponible (stock): ", "cantidad", 1);
	        
	        //  Aumentar el tamaño del array 
	        nombres = Arrays.copyOf(nombres, nombres.length + 1);
	        precios = Arrays.copyOf(precios, precios.length + 1);
	        stock = Arrays.copyOf(stock, stock.length + 1);
	        
	        int nuevoIndice = nombres.length - 1;
	        nombres[nuevoIndice] = nuevoNombre;
	        precios[nuevoIndice] = nuevoPrecio;
	        stock[nuevoIndice] = nuevaCantidad;
	        
	        System.out.println("Producto '" + nuevoNombre + "' dado de alta correctamente.");
	    }

	    /*
	      Muestra los 10 productos iniciales (Tema 5).
	     */
	    private static void consultaProductos() {
	        System.out.println("\n---  Consulta de Productos Disponibles ---");
	        if (nombres.length == 0) {
	            System.out.println("No hay productos dados de alta.");
	            return;
	        }
	        
	    
	        System.out.printf("| %-3s | %-20s | %-10s | %-10s |\n", "ID", "Nombre", "Precio (€)", "Stock");
	       
	        for (int i = 0; i < nombres.length; i++) {
	            System.out.printf("| %-3d | %-20s | %-10.2f | %-10d |\n", 
	                (i + 1), nombres[i], precios[i], stock[i]);
	        }
	        System.out.println("-------------------------------------------------------");
	    }

	    /**
	     * Modificación de precio o stock.
	     */
	    private static void modificacionProducto() {
	        System.out.println("\n--- ✏️ Modificación de Producto ---");
	        if (nombres.length == 0) {
	            System.out.println("No hay productos para modificar.");
	            return;
	        }
	        
	        consultaProductos();
	        System.out.print("Introduzca el nombre del producto a modificar: ");
	        String nombreModificar = scanner.nextLine().trim();
	        int indice = buscarIndiceProducto(nombreModificar);

	        if (indice == -1) {
	            System.out.println("❌ Error: Producto no encontrado.");
	            return;
	        }

	        System.out.println("Producto actual: " + nombres[indice] + " | Precio: " + precios[indice] + " | Stock: " + stock[indice]);

	        int opcionModificacion = 0;
	        
	        // Bucle para repetir si la opción no es válida
	        while (opcionModificacion != 1 && opcionModificacion != 2) {
	            System.out.println("¿Qué desea modificar? (1. Precio / 2. Stock): ");
	            
	            // Lectura directa de entero (vulnerable, pero sin chequeos)
	            opcionModificacion = scanner.nextInt();
	            scanner.nextLine(); 
	            
	            switch (opcionModificacion) {
	                case 1:
	                    double nuevoPrecio = obtenerDatoNumerico("Introduzca el nuevo precio: ", "precio", 0.01);
	                    precios[indice] = nuevoPrecio; 
	                    System.out.println("✅ Precio actualizado.");
	                    break;
	                case 2:
	                    int nuevaCantidad = (int) obtenerDatoNumerico("Introduzca la nueva cantidad (stock): ", "cantidad", 0);
	                    stock[indice] = nuevaCantidad; 
	                    System.out.println("✅ Stock actualizado.");
	                    break;
	                default:
	                    System.out.println("⚠️ Opción de modificación no válida. Inténtelo de nuevo.");
	                    opcionModificacion = 0; 
	            }
	        }
	    }
	    
	    /**
	     * Baja de un producto.
	     */
	    private static void bajaProducto() {
	        System.out.println("\n--- ➖ Baja de Producto ---");
	        if (nombres.length == 0) {
	            System.out.println("No hay productos para dar de baja.");
	            return;
	        }
	        
	        consultaProductos();
	        System.out.print("Introduzca el nombre del producto a dar de baja: ");
	        String nombreBaja = scanner.nextLine().trim();
	        int indice = buscarIndiceProducto(nombreBaja);

	        if (indice == -1) {
	            System.out.println("❌ Error: Producto no encontrado.");
	            return;
	        }
	        
	        // Arrays dinámicos: Reducción de tamaño (Tema 5)
	        String[] nuevosNombres = new String[nombres.length - 1];
	        double[] nuevosPrecios = new double[precios.length - 1];
	        int[] nuevosStock = new int[stock.length - 1];
	        
	        for (int i = 0, j = 0; i < nombres.length; i++) {
	            if (i != indice) {
	                nuevosNombres[j] = nombres[i];
	                nuevosPrecios[j] = precios[i];
	                nuevosStock[j] = stock[i];
	                j++;
	            }
	        }
	        
	        nombres = nuevosNombres;
	        precios = nuevosPrecios;
	        stock = nuevosStock;
	        
	        System.out.println("✅ Producto '" + nombreBaja + "' dado de baja correctamente.");
	    }
	    
	    /**
	     * Proceso de compra.
	     */
	    private static void compra() {
	        System.out.println("\n--- 🛍️ Proceso de Compra ---");
	        if (nombres.length == 0) {
	            System.out.println("No hay productos disponibles para la compra.");
	            return;
	        }

	        ProductoCarrito[] carrito = new ProductoCarrito[0];
	        
	        boolean seguirComprando = true;
	        while (seguirComprando) {
	            consultaProductos();
	            
	            System.out.print("Introduzca el nombre del producto a comprar (o 'FIN' para terminar): ");
	            String nombreCompra = scanner.nextLine().trim();

	            if (nombreCompra.equalsIgnoreCase("FIN")) {
	                seguirComprando = false;
	                break;
	            }
	            
	            int indice = buscarIndiceProducto(nombreCompra);
	            if (indice == -1 || stock[indice] == 0) {
	                System.out.println("❌ Producto no disponible o agotado.");
	                continue;
	            }
	            
	            System.out.println("Stock disponible: " + stock[indice] + " unidades.");
	            int cantidadComprar = (int) obtenerDatoNumerico("Introduzca la cantidad a comprar: ", "cantidad", 1);
	            
	            if (cantidadComprar > stock[indice]) {
	                System.out.println("❌ Error: No puede comprar más de la cantidad disponible (" + stock[indice] + ").");
	                continue;
	            }
	            
	            stock[indice] -= cantidadComprar;

	            ProductoCarrito nuevoItem = new ProductoCarrito(nombres[indice], cantidadComprar, precios[indice]);
	            carrito = Arrays.copyOf(carrito, carrito.length + 1);
	            carrito[carrito.length - 1] = nuevoItem;
	            
	            System.out.println("✅ " + cantidadComprar + " unidades de '" + nombres[indice] + "' añadidas al carrito.");
	            
	            System.out.print("¿Desea seguir comprando? (s/n): ");
	            String respuesta = scanner.nextLine().trim();
	            if (!respuesta.equalsIgnoreCase("s")) {
	                seguirComprando = false;
	            }
	        }
	        
	        if (carrito.length > 0) {
	            mostrarDesgloseCompra(carrito);
	        } else {
	            System.out.println("El carrito de compras está vacío. Vuelva pronto.");
	        }
	    }

	    /**
	     * Finaliza la aplicación.
	     */
	    private static void salir() {
	        System.out.println("\n👋 Gracias por utilizar la Tienda Online. ¡Hasta pronto!");
	    }

	
	    /*
	     Busca un producto por nombre y retorna su índice.
	     */
	    private static int buscarIndiceProducto(String nombre) {
	        for (int i = 0; i < nombres.length; i++) {
	            if (nombres[i].equalsIgnoreCase(nombre)) {
	                return i;
	            }
	        }
	        return -1;
	    }
	    
	    /*
	     Controla la entrada de datos numéricos (precios o cantidades), leyendo directamente.
	      */
	    private static double obtenerDatoNumerico(String mensaje, String tipo, double valorMinimo) {
	        double valor = 0;
	        boolean datoValido = false;
	        
	        while (!datoValido) {
	            System.out.print(mensaje);
	            
	            // Lectura directa (vulnerable a fallo si el tipo no es correcto)
	            valor = scanner.nextDouble();
	            scanner.nextLine(); // Consumir salto de línea
	                
	            if (valor < valorMinimo) {
	                System.out.println(" Error: El " + tipo + " debe ser al menos " + valorMinimo + ".");
	            } else {
	                datoValido = true;
	            }
	        }
	        return valor;
	    }

	    /**
	     * Muestra el desglose detallado de la compra.
	     */
	    private static void mostrarDesgloseCompra(ProductoCarrito[] carrito) {
	        double subtotal = 0.0;

	        System.out.println("\n\n=============== 📄 Desglose de Compra =================");
	        System.out.printf("| %-20s | %-10s | %-10s | %-10s |\n", 
	            "Producto", "Cantidad", "Precio Unit.", "Total Item");
	        System.out.println("------------------------------------------------------------------");

	        for (ProductoCarrito item : carrito) {
	            double totalItem = item.cantidadComprada * item.precioUnidad;
	            subtotal += totalItem;
	            System.out.printf("| %-20s | %-10d | %-10.2f | %-10.2f |\n", 
	                item.nombreComprado, item.cantidadComprada, item.precioUnidad, totalItem);
	        }
	        
	        double ivaCalculado = subtotal * IVA;
	        double totalFinal = subtotal + ivaCalculado;

	        System.out.println("==================================================================");
	        System.out.printf("SUBTOTAL (sin IVA): .................................... %10.2f €\n", subtotal);
	        System.out.printf("IVA (%.0f%%): ............................................ %10.2f €\n", IVA * 100, ivaCalculado);
	        System.out.println("------------------------------------------------------------------");
	        System.out.printf("TOTAL FINAL: ........................................... %10.2f €\n", totalFinal);
	        System.out.println("==================================================================");
	    }
	}

	 	