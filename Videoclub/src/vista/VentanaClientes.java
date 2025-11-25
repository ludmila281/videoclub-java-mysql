/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import dao.ClienteDAO;
import modelo.Cliente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author Ludmila Villegas
 */

public class VentanaClientes extends JFrame {
    private JTextField txtNombre, txtApellido, txtDni, txtTelefono, txtEmail;
    private JTable tabla;
    private DefaultTableModel modelo;
    private ClienteDAO dao = new ClienteDAO();

    public VentanaClientes() {
        setTitle("Gestión de Clientes");
        setSize(650, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(6, 2, 5, 5));
        form.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        form.add(txtNombre);

        form.add(new JLabel("Apellido:"));
        txtApellido = new JTextField();
        form.add(txtApellido);

        form.add(new JLabel("DNI:"));
        txtDni = new JTextField();
        form.add(txtDni);

        form.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField();
        form.add(txtTelefono);

        form.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        form.add(txtEmail);

        panel.add(form, BorderLayout.NORTH);

        JPanel botones = new JPanel();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnActualizar = new JButton("Actualizar lista");
        botones.add(btnAgregar);
        botones.add(btnEditar);
        botones.add(btnEliminar);
        botones.add(btnActualizar);
        panel.add(botones, BorderLayout.CENTER);

        modelo = new DefaultTableModel(new Object[]{"ID", "Nombre", "Apellido", "DNI", "Teléfono", "Email"}, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        panel.add(scroll, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);

        // BOTONES
        btnAgregar.addActionListener(e -> {
            Cliente c = new Cliente(0,
                    txtNombre.getText(),
                    txtApellido.getText(),
                    txtDni.getText(),
                    txtTelefono.getText(),
                    txtEmail.getText());
            dao.agregarCliente(c);
            actualizarTabla();
            limpiarCampos();
        });

        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                int id = (int) tabla.getValueAt(fila, 0);
                Cliente c = new Cliente(id,
                        txtNombre.getText(),
                        txtApellido.getText(),
                        txtDni.getText(),
                        txtTelefono.getText(),
                        txtEmail.getText());
                dao.actualizarCliente(c);
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná un cliente para editar.");
            }
        });

        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                int id = (int) tabla.getValueAt(fila, 0);
                dao.eliminarCliente(id);
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná un cliente para eliminar.");
            }
        });

        btnActualizar.addActionListener(e -> actualizarTabla());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                txtNombre.setText((String) tabla.getValueAt(fila, 1));
                txtApellido.setText((String) tabla.getValueAt(fila, 2));
                txtDni.setText((String) tabla.getValueAt(fila, 3));
                txtTelefono.setText((String) tabla.getValueAt(fila, 4));
                txtEmail.setText((String) tabla.getValueAt(fila, 5));
            }
        });

        actualizarTabla();
    }

    private void actualizarTabla() {
        modelo.setRowCount(0);
        List<Cliente> lista = dao.listarClientes();
        for (Cliente c : lista) {
            modelo.addRow(new Object[]{
                    c.getId_cliente(),
                    c.getNombre(),
                    c.getApellido(),
                    c.getDni(),
                    c.getTelefono(),
                    c.getEmail()
            });
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtDni.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
    }
}

    

