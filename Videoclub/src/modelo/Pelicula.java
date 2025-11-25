/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Ludmila Villegas
 */
public class Pelicula {
 
    private int id_pelicula;
    private String titulo;
    private String genero;
    private int anio;
    private boolean disponible;

    public Pelicula() {}

    public Pelicula(int id_pelicula, String titulo, String genero, int anio, boolean disponible) {
        this.id_pelicula = id_pelicula;
        this.titulo = titulo;
        this.genero = genero;
        this.anio = anio;
        this.disponible = disponible;
    }

    public int getId_pelicula() { return id_pelicula; }
    public void setId_pelicula(int id_pelicula) { this.id_pelicula = id_pelicula; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}

    
