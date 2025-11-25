/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import dao.PeliculaDAO;
import modelo.Pelicula;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 *
 * @author Ludmila Villegas
 */

public class VentanaPeliculas extends JFrame {
    private JTextField txtTitulo, txtGenero, txtAnio;
    private JCheckBox chkDisponible;
    private JTable tabla;
    private DefaultTableModel modelo;
    private PeliculaDAO dao = new PeliculaDAO();

    public VentanaPeliculas() {
        setTitle("Gestión de Películas");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.add(new JLabel("Título:"));
        txtTitulo = new JTextField();
        form.add(txtTitulo);

        form.add(new JLabel("Género:"));
        txtGenero = new JTextField();
        form.add(txtGenero);

        form.add(new JLabel("Año:"));
        txtAnio = new JTextField();
        form.add(txtAnio);

        form.add(new JLabel("Disponible:"));
        chkDisponible = new JCheckBox();
        chkDisponible.setSelected(true);
        form.add(chkDisponible);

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

        modelo = new DefaultTableModel(new Object[]{"ID", "Título", "Género", "Año", "Disponible"}, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        panel.add(scroll, BorderLayout.SOUTH);

        add(panel);
        setVisible(true);

        btnAgregar.addActionListener(e -> {
            try {
                Pelicula p = new Pelicula(0, txtTitulo.getText(), txtGenero.getText(),
                        Integer.parseInt(txtAnio.getText()), chkDisponible.isSelected());
                dao.agregarPelicula(p);
                actualizarTabla();
                limpiarCampos();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Año inválido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                try {
                    int id = (int) tabla.getValueAt(fila, 0);
                    Pelicula p = new Pelicula(id, txtTitulo.getText(), txtGenero.getText(),
                            Integer.parseInt(txtAnio.getText()), chkDisponible.isSelected());
                    dao.actualizarPelicula(p);
                    actualizarTabla();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Año inválido.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná una fila para editar.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                int id = (int) tabla.getValueAt(fila, 0);
                dao.eliminarPelicula(id);
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Seleccioná una fila para eliminar.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnActualizar.addActionListener(e -> actualizarTabla());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                txtTitulo.setText((String) tabla.getValueAt(fila, 1));
                txtGenero.setText((String) tabla.getValueAt(fila, 2));
                txtAnio.setText(String.valueOf(tabla.getValueAt(fila, 3)));
                chkDisponible.setSelected(Boolean.parseBoolean(String.valueOf(tabla.getValueAt(fila, 4))));
            }
        });

        actualizarTabla();
    }

    private void actualizarTabla() {
        modelo.setRowCount(0);
        List<Pelicula> lista = dao.listarPeliculas();
        for (Pelicula p : lista) {
            modelo.addRow(new Object[]{p.getId_pelicula(), p.getTitulo(), p.getGenero(), p.getAnio(), p.isDisponible()});
        }
    }

    private void limpiarCampos() {
        txtTitulo.setText("");
        txtGenero.setText("");
        txtAnio.setText("");
        chkDisponible.setSelected(true);
    }
}

    

