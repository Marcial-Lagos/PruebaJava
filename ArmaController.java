import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ArmaController {
    private final ArmaRepository repository;
    private final ArmaView view;

    public ArmaController(ArmaRepository repository, ArmaView view) {
        this.repository = repository;
        this.view = view;
        enlazarEventos();
    }

    private void enlazarEventos() {
        view.getGuardarButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarArma();
            }
        });

        view.getLimpiarButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.limpiarCampos();
            }
        });

        view.getListarButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.actualizarTabla(repository.listar());
            }
        });
    }

    private void guardarArma() {
        String nombre = view.getNombreIngresado();
        String precisionTexto = view.getPrecisionIngresada();

        if (nombre == null || nombre.trim().isEmpty()) {
            view.mostrarError("Debe ingresar el nombre del arma.");
            return;
        }

        double precision;
        try {
            precision = Double.parseDouble(precisionTexto);
        } catch (NumberFormatException ex) {
            view.mostrarError("La precisión debe ser un número decimal.");
            return;
        }

        try {
            repository.guardar(nombre, precision);
            view.mostrarInformacion("Arma registrada exitosamente.");
            view.limpiarCampos();
            view.actualizarTabla(repository.listar());
        } catch (IllegalArgumentException ex) {
            view.mostrarError(ex.getMessage());
        }
    }
}
