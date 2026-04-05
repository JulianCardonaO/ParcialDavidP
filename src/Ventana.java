import javax.swing.*;
import java.awt.event.*;

public class Ventana extends JFrame {

    private JTextField txtCliente, txtCodigo, txtPeso, txtDistancia;
    private JComboBox<String> comboTipo;
    private JTextArea area;
    private SistemaEnvios sistema;

    public Ventana() {
        sistema = new SistemaEnvios();

        setTitle("Sistema de Envíos");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Cliente:");
        l1.setBounds(20, 20, 100, 20);
        add(l1);

        txtCliente = new JTextField();
        txtCliente.setBounds(120, 20, 150, 20);
        add(txtCliente);

        JLabel l2 = new JLabel("Código:");
        l2.setBounds(20, 50, 100, 20);
        add(l2);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(120, 50, 150, 20);
        add(txtCodigo);

        JLabel l3 = new JLabel("Peso:");
        l3.setBounds(20, 80, 100, 20);
        add(l3);

        txtPeso = new JTextField();
        txtPeso.setBounds(120, 80, 150, 20);
        add(txtPeso);

        JLabel l4 = new JLabel("Distancia:");
        l4.setBounds(20, 110, 100, 20);
        add(l4);

        txtDistancia = new JTextField();
        txtDistancia.setBounds(120, 110, 150, 20);
        add(txtDistancia);

        comboTipo = new JComboBox<>(new String[]{"Terrestre", "Aereo", "Maritimo"});
        comboTipo.setBounds(120, 140, 150, 20);
        add(comboTipo);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(20, 180, 100, 30);
        add(btnAgregar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(130, 180, 100, 30);
        add(btnEliminar);

        JButton btnListar = new JButton("Listar");
        btnListar.setBounds(240, 180, 100, 30);
        add(btnListar);

        area = new JTextArea();
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(20, 230, 440, 200);
        add(scroll);

        // BOTÓN AGREGAR
        btnAgregar.addActionListener(e -> {
            try {
                String cliente = txtCliente.getText();
                String codigo = txtCodigo.getText();
                double peso = Double.parseDouble(txtPeso.getText());
                double distancia = Double.parseDouble(txtDistancia.getText());
                String tipo = comboTipo.getSelectedItem().toString();

                Envio envio;

                if (tipo.equals("Terrestre")) {
                    envio = new Terrestre(cliente, codigo, peso, distancia);
                } else if (tipo.equals("Aereo")) {
                    envio = new Aereo(cliente, codigo, peso, distancia);
                } else {
                    envio = new Maritimo(cliente, codigo, peso, distancia);
                }

                sistema.agregarEnvio(envio);
                area.setText("Envío agregado correctamente");

            } catch (Exception ex) {
                area.setText("Error en los datos");
            }
        });

        // BOTÓN ELIMINAR
        btnEliminar.addActionListener(e -> {
            String codigo = txtCodigo.getText();
            sistema.retirarEnvio(codigo);
            area.setText("Envío eliminado (si existía)");
        });

        // BOTÓN LISTAR
        btnListar.addActionListener(e -> {
            area.setText(sistema.listarEnvios());
        });
    }
}