    public class Producto {
        private int codigo;
        private String nombre;
        private String tipo; // "Crema" o "Perfume"
        private double precioUnitario;

        public Producto(int codigo, String nombre, String tipo, double precioUnitario) {
            if(!tipo.equalsIgnoreCase("Crema") && !tipo.equalsIgnoreCase("Perfume")) {
                throw new IllegalArgumentException("El tipo de producto debe ser Crema o Perfume.");
            }
            this.codigo = codigo;
            this.nombre = nombre;
            this.tipo = tipo;
            this.precioUnitario = precioUnitario;
        }

        public int getCodigo() { return codigo; }
        public String getNombre() { return nombre; }
        public String getTipo() { return tipo; }
        public double getPrecioUnitario() { return precioUnitario; }
    }