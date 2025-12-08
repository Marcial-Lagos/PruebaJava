import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ArmaRepository repository = new ArmaRepository();
                ArmaView view = new ArmaView();
                new ArmaController(repository, view);
                view.setVisible(true);
            }
        });
    }
}
