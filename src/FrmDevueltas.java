import javax.swing.AbstractButton;
import javax.swing.ButtonModel;
import javax.swing.DefaultButtonModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class FrmDevueltas extends JFrame {
    JComboBox cmbDenominacion;
    int[] denominaciones = { 100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50 };
    int[] existencias = new int[denominaciones.length];
    JTextField txtDevolver;
    JTextField txtCalcular;
    String[] encabezados = { "Cantidad", "Presentacion", "Denominacion" };
    JTable tblDevuelta;

    // metodo constructor
    public FrmDevueltas() {
        setSize(500, 400);
        setTitle("Formulario Devueltas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblDenominacion = new JLabel("Denominacion");
        lblDenominacion.setBounds(20, 40, 100, 35);
        add(lblDenominacion);

        cmbDenominacion = new JComboBox();
        cmbDenominacion.setBounds(120, 40, 100, 30);
        add(cmbDenominacion);

        for (int denominacion : denominaciones) {
            cmbDenominacion.addItem(denominacion);
        }

        JButton btnDevolver = new JButton("Actualizar Devolver");
        btnDevolver.setBounds(20, 80, 200, 35);
        add(btnDevolver);

        txtDevolver = new JTextField();
        txtDevolver.setBounds(240, 85, 100, 25);
        add(txtDevolver);

        JLabel lblDevolver = new JLabel("Valor a Devolver");
        lblDevolver.setBounds(20, 130, 300, 35);
        add(lblDevolver);

        txtCalcular = new JTextField();
        txtCalcular.setBounds(180, 130, 100, 25);
        add(txtCalcular);

        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(300, 130, 90, 35);
        add(btnCalcular);

        tblDevuelta = new JTable();
        JScrollPane spDevuelta = new JScrollPane(tblDevuelta);
        spDevuelta.setBounds(20, 180, 450, 150);
        add(spDevuelta);

        DefaultTableModel dtm = new DefaultTableModel(null, encabezados);
        tblDevuelta.setModel(dtm);

        // eventos
        btnDevolver.addActionListener(e -> {
            actualizarDevolver();
        });

        btnCalcular.addActionListener(e -> {
            calcularDevuelta();
        });

        cmbDenominacion.addActionListener(e -> {
            consultarDevolver();
        });
    }

    private void consultarDevolver() {
        if (cmbDenominacion.getSelectedIndex() >= 0) {
            // JOptionPane.showMessageDialog(null, denominaciones
            // [cmbDenominacion.getSelectedIndex()]);
            txtDevolver.setText(String.valueOf(existencias[cmbDenominacion.getSelectedIndex()]));
        }
    }

    private void actualizarDevolver() {
       //JOptionPane.showMessageDialog(null, "Hizo clic en ACTUALIZAR DEVOLVER");
       if(cmbDenominacion.getSelectedIndex() >=0){ 
        existencias[cmbDenominacion.getSelectedIndex()] = Integer.parseInt(txtDevolver.getText());
    }   
    }

    private void calcularDevuelta() {
       //obtener el valor a devlver
       int devuelta = Integer.parseInt(txtCalcular.getText());
       int[] cantidadesCalcular = new int[denominaciones.length];

        for (int i = 0; i < denominaciones.length; i++){
            if(devuelta >= denominaciones[i]){;
                 int cantidadNecesaria = (int)(devuelta/denominaciones[i]);
                 /*if(existencias[i] >= cantidadNecesaria) {cantidadesCalcular[i] = cantidadNecesaria;}
                 else  {cantidadesCalcular[i] = existencias[i];} */
                 cantidadesCalcular[i] = existencias[i] >= cantidadNecesaria? cantidadNecesaria : existencias[i];
                 devuelta -= cantidadesCalcular[i] * denominaciones[i];
                 existencias[i] -= cantidadesCalcular[i];
                 if(devuelta == 0){
                    break;
                 }               
              }  
            }

            //contar las denominaciones utilizadas
            int totalDenominaciones = 0;
            for (int i = 0; i < denominaciones.length; i++){
                if (cantidadesCalcular[i] > 0) 
                    totalDenominaciones++;
            }
            
            //calcular matriz de resultados
            String [][] resultado = new String[totalDenominaciones][3];
            int fila = 0;
            for (int i = 0; i < denominaciones.length; i++){
                if (cantidadesCalcular[i] > 0){
                    resultado [fila][0] = String.valueOf(cantidadesCalcular[i]);
                    resultado [fila][1] = denominaciones [i] >= 500? "billete" : "moneda";
                    resultado [fila][2] = String.valueOf(denominaciones[i]);
                    fila++;
                }    

            }

            //mostrar el resultado
             DefaultTableModel dtm = new DefaultTableModel(resultado, encabezados);
             tblDevuelta.setModel(dtm);

            if(devuelta>0){
                 JOptionPane.showMessageDialog(null, "Quedo Pendiente $"+devuelta);
            }   
    }
}
