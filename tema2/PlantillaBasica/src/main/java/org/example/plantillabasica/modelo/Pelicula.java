package org.example.plantillabasica.modelo;

public class Pelicula {
    public String titulo;
    public String genero;
    public double puntuacion;
    public String url;
    public String imagen;
    public String fecha;


    public Pelicula() {
    }

    public Pelicula(String titulo, String genero, double puntuacion, String urlImdb, String urlPortada, String fechaEstreno) {
        this.titulo = titulo;
        this.genero = genero;
        this.puntuacion = puntuacion;
        this.url = urlImdb;
        this.imagen = urlPortada;
        this.fecha = fechaEstreno;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(double puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String urlImdb) {
        this.url = urlImdb;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String urlPortada) {
        this.imagen = urlPortada;
    }

    public String getFechaEstreno() {
        return fecha;
    }

    public void setFechaEstreno(String fechaEstreno) {
        this.fecha = fechaEstreno;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", puntuacion=" + puntuacion +
                ", urlImdb='" + url+ '\'' +
                ", urlPortada='" + imagen + '\'' +
                ", fechaEstreno=" + fecha +
                '}';
    }
}
