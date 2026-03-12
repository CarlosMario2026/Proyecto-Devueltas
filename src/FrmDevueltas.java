import javax.swing.DefaultButtonModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FrmDevueltas extends JFrame {
    // metodo constructor
    public FrmDevueltas() {
        setSize(500, 400);
        setTitle("Formulario Devueltas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblDenominacion = new JLabel("Denominacion");
        lblDenominacion.setBounds(20, 40, 100, 35);
        add(lblDenominacion);

        JComboBox cmbDenominacion = new JComboBox();
        cmbDenominacion.setBounds(120, 40, 100, 30);
        add(cmbDenominacion);

        int[] denominaciones = { 100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50 };
        for (int denominacion : denominaciones) {
            cmbDenominacion.addItem(denominacion);
        }

        JButton btnDevolver = new JButton("Actualizar Devolver");
        btnDevolver.setBounds(20, 80, 200, 35);
        add(btnDevolver);

        JTextField txtDevolver = new JTextField();
        txtDevolver.setBounds(240, 85, 100, 25);
        add(txtDevolver);

        JLabel lblDevolver = new JLabel("Valor a Devolver");
        lblDevolver.setBounds(20, 130, 300, 35);
        add(lblDevolver);

        JTextField txtDevuelta = new JTextField();
        txtDevuelta.setBounds(180, 130, 100, 25);
        add(txtDevuelta);

        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(300, 130, 90, 35);
        add(btnCalcular);

        JTable tblDevuelta = new JTable();
        JScrollPane spDevuelta = new JScrollPane( tblDevuelta);
        spDevuelta.setBounds(20, 180, 450, 150);
        add(spDevuelta);

        String[] encabezados = {"Cantidad", "Presentacion", "Denominacion"};
        DefaultTableModel dtm = new DefaultTableModel(null, encabezados);
        tblDevuelta.setModel(dtm);
    }
}
