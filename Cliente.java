import java.util.Date;
   
   public class Cliente {
        private String rut;
        private String nombre;
        private int edad;
        private Date fechaNacimiento;

        public Cliente(String rut, String nombre, int edad, Date fechaNacimiento) {
            if(nombre == null || nombre.isEmpty()) {
                throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
            }
            if(edad < 18 || edad >= 100) {
                throw new IllegalArgumentException("La edad del cliente debe ser entre 18 y 99 años.");
            }
            this.rut = rut;
            this.nombre = nombre;
            this.edad = edad;
            this.fechaNacimiento = fechaNacimiento;
        }

        public String getRut() { return rut; }
        public String getNombre() { return nombre; }
        public int getEdad() { return edad; }
        public Date getFechaNacimiento() { return fechaNacimiento; }
    }
