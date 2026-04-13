import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal extends JFrame {

    private JTextField txtNombre = new JTextField(20);
    private JTextField txtSintomas = new JTextField(20);
    private JTextField txtTransmision = new JTextField(20);
    private JTextField txtPrevencion = new JTextField(20);

    private JTextArea areaResultado = new JTextArea(10, 30);

    private GestorEnfermedades gestor = new GestorEnfermedades();

    public VentanaPrincipal() {

        setTitle("Sistema de Prevención de Enfermedades");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 100, 20);
        add(lblNombre);
        txtNombre.setBounds(120, 20, 200, 20);
        add(txtNombre);

        JLabel lblSintomas = new JLabel("Síntomas:");
        lblSintomas.setBounds(20, 60, 100, 20);
        add(lblSintomas);
        txtSintomas.setBounds(120, 60, 200, 20);
        add(txtSintomas);

        JLabel lblTransmision = new JLabel("Transmisión:");
        lblTransmision.setBounds(20, 100, 100, 20);
        add(lblTransmision);
        txtTransmision.setBounds(120, 100, 200, 20);
        add(txtTransmision);

        JLabel lblPrevencion = new JLabel("Prevención:");
        lblPrevencion.setBounds(20, 140, 100, 20);
        add(lblPrevencion);
        txtPrevencion.setBounds(120, 140, 200, 20);
        add(txtPrevencion);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(120, 180, 100, 30);
        add(btnGuardar);

        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBounds(20, 230, 340, 200);
        add(scroll);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                Enfermedad enfermedad = new Enfermedad(
                        txtNombre.getText(),
                        txtSintomas.getText(),
                        txtTransmision.getText(),
                        txtPrevencion.getText()
                );

                gestor.agregarEnfermedad(enfermedad);

                areaResultado.setText(gestor.listarEnfermedades());

                txtNombre.setText("");
                txtSintomas.setText("");
                txtTransmision.setText("");
                txtPrevencion.setText("");
            }
        });
    }
}