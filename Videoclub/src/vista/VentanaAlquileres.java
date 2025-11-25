package vista;

import dao.AlquilerDAO;
import modelo.Alquiler;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class VentanaAlquileres extends JFrame {

    private JTable tablaAlquileres;
    private DefaultTableModel modelo;
    private AlquilerDAO dao;

    private JTextField txtIdCliente;
    private JTextField txtIdPelicula;
    private JTextField txtFechaAlquiler;
    private JTextField txtFechaDevolucion;
    private JButton btnAgregar;
    private JButton btnEliminar;

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public VentanaAlquileres() {
        super("Gestión de Alquileres");
        dao = new AlquilerDAO();

        setLayout(new BorderLayout());

        // Panel de formulario para agregar
        JPanel panelFormulario = new JPanel(new GridLayout(2, 5, 10, 10));

        panelFormulario.add(new JLabel("ID Cliente:"));
        panelFormulario.add(new JLabel("ID Película:"));
        panelFormulario.add(new JLabel("Fecha Alquiler (YYYY-MM-DD):"));
        panelFormulario.add(new JLabel("Fecha Devolución (YYYY-MM-DD):"));
        panelFormulario.add(new JLabel("")); // espacio para botones

        txtIdCliente = new JTextField();
        txtIdPelicula = new JTextField();
        txtFechaAlquiler = new JTextField();
        txtFechaDevolucion = new JTextField();
        btnAgregar = new JButton("Agregar");

        panelFormulario.add(txtIdCliente);
        panelFormulario.add(txtIdPelicula);
        panelFormulario.add(txtFechaAlquiler);
        panelFormulario.add(txtFechaDevolucion);
        panelFormulario.add(btnAgregar);

        add(panelFormulario, BorderLayout.NORTH);

        // Tabla de alquileres
        modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tabla solo lectura
            }
        };
        modelo.setColumnIdentifiers(new String[]{"ID", "Cliente", "Película", "Fecha Alquiler", "Fecha Devolución"});
        tablaAlquileres = new JTable(modelo);
        add(new JScrollPane(tablaAlquileres), BorderLayout.CENTER);

        // Panel de botones inferior
        JPanel panelBotones = new JPanel();
        btnEliminar = new JButton("Eliminar");
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.SOUTH);

        // Cargar datos
        cargarAlquileres();

        // Acción del botón Agregar
        btnAgregar.addActionListener(e -> agregarAlquiler());

        // Acción del botón Eliminar
        btnEliminar.addActionListener(e -> eliminarAlquiler());

        setSize(750, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private void cargarAlquileres() {
        modelo.setRowCount(0); // limpiar tabla
        List<Alquiler> lista = dao.listarAlquileres();
        for (Alquiler a : lista) {
            modelo.addRow(new Object[]{
                    a.getIdAlquiler(),
                    a.getIdCliente(),
                    a.getIdPelicula(),
                    sdf.format(a.getFechaAlquiler()),
                    a.getFechaDevolucion() != null ? sdf.format(a.getFechaDevolucion()) : ""
            });
        }
    }

    private void agregarAlquiler() {
        try {
            int idCliente = Integer.parseInt(txtIdCliente.getText());
            int idPelicula = Integer.parseInt(txtIdPelicula.getText());
            Date fechaAlq = sdf.parse(txtFechaAlquiler.getText());
            Date fechaDev = null;
            if (!txtFechaDevolucion.getText().isEmpty()) {
                fechaDev = sdf.parse(txtFechaDevolucion.getText());
            }

            Alquiler nuevo = new Alquiler(0, idCliente, idPelicula, fechaAlq, fechaDev);
            boolean ok = dao.agregarAlquiler(nuevo);

            if (ok) {
                JOptionPane.showMessageDialog(this, "Alquiler agregado correctamente");
                cargarAlquileres();
                // Limpiar campos
                txtIdCliente.setText("");
                txtIdPelicula.setText("");
                txtFechaAlquiler.setText("");
                txtFechaDevolucion.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Error al agregar el alquiler");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID Cliente y ID Película deben ser números");
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato de fecha incorrecto. Use YYYY-MM-DD");
        }
    }

    private void eliminarAlquiler() {
        int filaSeleccionada = tablaAlquileres.getSelectedRow();
        if (filaSeleccionada != -1) {
            int idAlquiler = (int) modelo.getValueAt(filaSeleccionada, 0); // columna 0 = ID
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar este alquiler?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                boolean ok = dao.eliminarAlquiler(idAlquiler);
                if (ok) {
                    JOptionPane.showMessageDialog(this, "Alquiler eliminado correctamente");
                    cargarAlquileres(); // refresca tabla
                } else {
                    JOptionPane.showMessageDialog(this, "Error al eliminar el alquiler");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccioná un alquiler para eliminar");
        }
    }

    // Para probar la ventana de forma independiente
    public static void main(String[] args) {
        SwingUtilities.invokeLater(VentanaAlquileres::new);
    }
}


   
    

