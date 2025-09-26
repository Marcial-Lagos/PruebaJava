    public class Region {
        private int nroRegion;
        private String nombre;
        private String ciudadPrincipal;

        public Region(int nroRegion, String nombre, String ciudadPrincipal) {
            this.nroRegion = nroRegion;
            this.nombre = nombre;
            this.ciudadPrincipal = ciudadPrincipal;
        }

        public int getNroRegion() { return nroRegion; }
        public String getNombre() { return nombre; }
        public String getCiudadPrincipal() { return ciudadPrincipal; }
    }