    import java.util.Date;
    
    public class Pedido {
        private Cliente cliente;
        private Producto producto;
        private Vendedor vendedor;
        private int cantidad;
        private Date fechaPedido;

        public Pedido(Cliente cliente, Producto producto, Vendedor vendedor, int cantidad, Date fechaPedido) {
            this.cliente = cliente;
            this.producto = producto;
            this.vendedor = vendedor;
            this.cantidad = cantidad;
            this.fechaPedido = fechaPedido;
        }

        public double calcularTotalBruto() {
            return cantidad * producto.getPrecioUnitario();
        }

        public double calcularDescuento() {
            double totalBruto = calcularTotalBruto();
            if(totalBruto > 100000) return totalBruto * 0.20;
            if(totalBruto > 50000) return totalBruto * 0.10;
            return 0;
        }

        public double calcularTotalNeto() {
            return calcularTotalBruto() - calcularDescuento();
        }

        public String estadoPedido() {
            if(cliente.getEdad() >= 18 && cliente.getEdad() < 100 &&
               cliente.getNombre() != null && !cliente.getNombre().isEmpty() &&
               vendedor.getNombre() != null && !vendedor.getNombre().isEmpty()) {
                return "Confirmado";
            }
            return "Pendiente";
        }
    }