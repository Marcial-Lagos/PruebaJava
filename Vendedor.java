    import java.util.Date;
    public class Vendedor {
        private String rut;
        private int nroVendedor;
        private String nombre;
        private Date fechaIngreso;
        private Region region;

        public Vendedor(String rut, int nroVendedor, String nombre, Date fechaIngreso, Region region) {
            if(nombre == null || nombre.isEmpty()) {
                throw new IllegalArgumentException("El nombre del vendedor no puede estar vacío.");
            }
            if(fechaIngreso.after(new Date())) {
                throw new IllegalArgumentException("La fecha de ingreso no puede ser posterior a hoy.");
            }
            this.rut = rut;
            this.nroVendedor = nroVendedor;
            this.nombre = nombre;
            this.fechaIngreso = fechaIngreso;
            this.region = region;
        }

        public String getRut() { return rut; }
        public int getNroVendedor() { return nroVendedor; }
        public String getNombre() { return nombre; }
        public Date getFechaIngreso() { return fechaIngreso; }
        public Region getRegion() { return region; }
    }