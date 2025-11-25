package modelo;

import java.util.Date;

public class Alquiler {
    private int idAlquiler;
    private int idCliente;
    private int idPelicula;
    private Date fechaAlquiler;
    private Date fechaDevolucion;

    public Alquiler() {}

    public Alquiler(int idAlquiler, int idCliente, int idPelicula, Date fechaAlquiler, Date fechaDevolucion) {
        this.idAlquiler = idAlquiler;
        this.idCliente = idCliente;
        this.idPelicula = idPelicula;
        this.fechaAlquiler = fechaAlquiler;
        this.fechaDevolucion = fechaDevolucion;
    }

    // Getters y setters
    public int getIdAlquiler() { return idAlquiler; }
    public void setIdAlquiler(int idAlquiler) { this.idAlquiler = idAlquiler; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdPelicula() { return idPelicula; }
    public void setIdPelicula(int idPelicula) { this.idPelicula = idPelicula; }

    public Date getFechaAlquiler() { return fechaAlquiler; }
    public void setFechaAlquiler(Date fechaAlquiler) { this.fechaAlquiler = fechaAlquiler; }

    public Date getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(Date fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }
}
