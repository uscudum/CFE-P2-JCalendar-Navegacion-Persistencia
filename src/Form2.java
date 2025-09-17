import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Form2 extends JFrame{
    private JTable table1;
    private JPanel contentPane;
    private JButton btnRegresar;
    private JButton btnCargar;
    private DefaultTableModel modeloTabla;

    public Form2(){
        setContentPane(contentPane);
        setVisible(true);
        setSize(500,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        modeloTabla = new DefaultTableModel(new Object[]{"Nombre", "Fecha Nacimiento"} , 0);

        table1.setModel(modeloTabla);

        btnRegresar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Form1 form1 = new Form1();
                dispose();
            }
        });
        btnCargar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                modeloTabla.setRowCount(0);

                List<Persona> personas = ArchivoPersona.leer();

                for (Persona p : personas){

                    modeloTabla.addRow(new Object[]{p.getNombre(), p.getFechaNac()});

                }

            }
        });
    }
}
