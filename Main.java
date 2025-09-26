import java.util.Scanner;
import java.util.*;

public class Main {
        private static Scanner sc = new Scanner(System.in);
    private static Cliente cliente;
    private static Vendedor vendedor;
    private static Producto producto;
    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE PEDIDOS DE COSMÉTICOS ===");
            System.out.println("1. Ingresar Cliente");
            System.out.println("2. Ingresar Vendedor");
            System.out.println("3. Ingresar Producto");
            System.out.println("4. Generar Pedido");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion) {
                case 1: ingresarCliente(); break;
                case 2: ingresarVendedor(); break;
                case 3: ingresarProducto(); break;
                case 4: generarPedido(); break;
                case 5: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida."); break;
            }
        } while(opcion != 5);
    }
        private static void ingresarCliente() {
        System.out.print("Ingrese RUT: ");
        String rut = sc.nextLine();
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese edad: ");
        int edad = sc.nextInt(); sc.nextLine();
        System.out.print("Ingrese fecha de nacimiento (dd/MM/yyyy): ");
        String fechaStr = sc.nextLine();
        Date fecha = new Date(); 
        cliente = new Cliente(rut, nombre, edad, fecha);
        System.out.println("Cliente registrado con éxito.");
    }

    private static void ingresarVendedor() {
        System.out.print("Ingrese RUT vendedor: ");
        String rut = sc.nextLine();
        System.out.print("Ingrese número vendedor: ");
        int nro = sc.nextInt(); sc.nextLine();
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();
        Date fechaIngreso = new Date(); 
        System.out.print("Ingrese nro región: ");
        int nroR = sc.nextInt(); sc.nextLine();
        System.out.print("Ingrese nombre región: ");
        String nomR = sc.nextLine();
        System.out.print("Ingrese ciudad principal: ");
        String ciudad = sc.nextLine();
        Region region = new Region(nroR, nomR, ciudad);
        vendedor = new Vendedor(rut, nro, nombre, fechaIngreso, region);
        System.out.println("Vendedor registrado con éxito.");
    }

    private static void ingresarProducto() {
        System.out.print("Ingrese código: ");
        int codigo = sc.nextInt(); sc.nextLine();
        System.out.print("Ingrese nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese tipo (Crema/Perfume): ");
        String tipo = sc.nextLine();
        System.out.print("Ingrese precio unitario: ");
        double precio = sc.nextDouble(); sc.nextLine();
        producto = new Producto(codigo, nombre, tipo, precio);
        System.out.println("Producto registrado con éxito.");
    }

    private static void generarPedido() {
        if(cliente == null || vendedor == null || producto == null) {
            System.out.println("Debe ingresar cliente, vendedor y producto primero.");
            return;
        }
        System.out.print("Ingrese cantidad: ");
        int cantidad = sc.nextInt(); sc.nextLine();
        Pedido pedido = new Pedido(cliente, producto, vendedor, cantidad, new Date());
        System.out.println("\n=== DETALLE PEDIDO ===");
        System.out.println("Cliente: " + cliente.getNombre() + " (" + cliente.getRut() + ")");
        System.out.println("Vendedor: " + vendedor.getNombre() + " - Región: " + vendedor.getRegion().getNombre());
        System.out.println("Producto: " + producto.getNombre() + " (" + producto.getTipo() + ")");
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: $" + producto.getPrecioUnitario());
        System.out.println("Total bruto: $" + pedido.calcularTotalBruto());
        System.out.println("Descuento: $" + pedido.calcularDescuento());
        System.out.println("Total neto: $" + pedido.calcularTotalNeto());
        System.out.println("Estado: " + pedido.estadoPedido());
    }
}
 