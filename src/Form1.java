import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Form1 extends JFrame{
    private JPanel contentPane;
    private JTextField txtNombre;
    private JButton btnAgregar;
    private JPanel fechaNac;
    private JButton btnForm2;

    private JDateChooser fechaNacChooser;

    public Form1(){
        setContentPane(contentPane);
        setVisible(true);
        setSize(500,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String nombre = txtNombre.getText();
                Date fecha = fechaNacChooser.getDate();
                String fechaFormateada = new SimpleDateFormat("dd/MM/yyyy").format(fecha);

                List<Persona> personas = ArchivoPersona.leer();
                personas.add(new Persona(nombre,fechaFormateada));
                ArchivoPersona.guardar(personas);

                JOptionPane.showMessageDialog(null, "Persona agregado con éxito");

            }
        });
        btnForm2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Form2 form2 = new Form2();
                dispose();
            }
        });
    }

    private void createUIComponents() {
        fechaNacChooser = new JDateChooser();
        fechaNac = fechaNacChooser;
    }

    public static void main(String[] args) {
        Form1 principal = new Form1();
    }
}
