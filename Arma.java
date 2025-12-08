public class Arma {
    private final int id;
    private final String nombre;
    private final double precision;

    public Arma(int id, String nombre, double precision) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del arma es obligatorio.");
        }
        if (precision < 0 || precision > 1) {
            throw new IllegalArgumentException("La precisión debe estar entre 0 y 1.");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.precision = precision;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecision() {
        return precision;
    }
}
