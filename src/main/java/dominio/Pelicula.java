package dominio;

public class Pelicula {
    private String titulo;
    private String director;
    private String genero;
    private int anio;
    private int precio;

    public Pelicula(String titulo, String director, String genero, int anio, int precio) {
        this.titulo = titulo;
        this.director = director;
        this.genero = genero;
        this.anio = anio;
        this.precio = precio;
    }

    public Pelicula(String titulo, String director, int anio) {
        this(titulo, director, "", anio, 0);
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return titulo + " " + director + " (" + anio + ")";
    }
}