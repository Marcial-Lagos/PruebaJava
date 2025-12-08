import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.DecimalFormat;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class ArmaView extends JFrame {
    private final JTextField nombreField = new JTextField(20);
    private final JTextField precisionField = new JTextField(10);
    private final DefaultTableModel tablaModel = new DefaultTableModel(new Object[]{"ID", "Nombre", "Precisión"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabla = new JTable(tablaModel);
    private final JButton guardarButton = new JButton("Guardar");
    private final JButton limpiarButton = new JButton("Limpiar");
    private final JButton listarButton = new JButton("Listar todo");

    public ArmaView() {
        super("Inventario de armas de la Academia de Guardianes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        JPanel formulario = construirFormulario();
        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private JPanel construirFormulario() {
        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formulario.add(new JLabel("Nombre del arma:"), gbc);

        gbc.gridx = 1;
        formulario.add(nombreField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formulario.add(new JLabel("Precisión (0 a 1):"), gbc);

        gbc.gridx = 1;
        formulario.add(precisionField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formulario.add(guardarButton, gbc);

        gbc.gridx = 1;
        formulario.add(limpiarButton, gbc);

        gbc.gridx = 2;
        formulario.add(listarButton, gbc);

        return formulario;
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void mostrarInformacion(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public String getNombreIngresado() {
        return nombreField.getText();
    }

    public String getPrecisionIngresada() {
        return precisionField.getText();
    }

    public void limpiarCampos() {
        nombreField.setText("");
        precisionField.setText("");
        nombreField.requestFocus();
    }

    public void actualizarTabla(java.util.List<Arma> armas) {
        tablaModel.setRowCount(0);
        DecimalFormat df = new DecimalFormat("0.00");
        for (Arma arma : armas) {
            tablaModel.addRow(new Object[]{arma.getId(), arma.getNombre(), df.format(arma.getPrecision())});
        }
    }

    public JButton getGuardarButton() {
        return guardarButton;
    }

    public JButton getLimpiarButton() {
        return limpiarButton;
    }

    public JButton getListarButton() {
        return listarButton;
    }
}
