import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ArmaRepository {
    private final AtomicInteger secuencia = new AtomicInteger(1);
    private final List<Arma> almacen = new ArrayList<>();

    public synchronized Arma guardar(String nombre, double precision) {
        Arma arma = new Arma(secuencia.getAndIncrement(), nombre, precision);
        almacen.add(arma);
        return arma;
    }

    public synchronized List<Arma> listar() {
        return Collections.unmodifiableList(new ArrayList<>(almacen));
    }
}
