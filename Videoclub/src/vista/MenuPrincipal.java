/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.*;


/**
 *
 * @author Ludmila Villegas
 */


public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Gestión de Alquiler de Películas");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
    Color colorFondo = new Color(155, 89, 182); // violeta

    // Fondo del JFrame
    getContentPane().setBackground(colorFondo);

    JPanel panel = new JPanel();
    panel.setLayout(new GridLayout(3, 1, 10, 10));

    // Fondo del panel
    panel.setBackground(colorFondo);

        
       

        JButton btnPeliculas = new JButton("Películas");
        JButton btnClientes = new JButton("Clientes");
        JButton btnAlquileres = new JButton("Alquileres");

        panel.add(btnPeliculas);
        panel.add(btnClientes);
        panel.add(btnAlquileres);

        add(panel);

        btnPeliculas.addActionListener(e -> new VentanaPeliculas());
        btnClientes.addActionListener(e -> new VentanaClientes());

        btnAlquileres.addActionListener(e -> new VentanaAlquileres());


        setVisible(true);
    }

    public static void main(String[] args) {
        new MenuPrincipal();
        

    }
}

    
