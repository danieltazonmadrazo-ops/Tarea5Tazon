package dominio;

import java.util.ArrayList;
import java.util.List;

public class Cine {
    private String nombre;
    private String direccion;
    private boolean premium;
    private List<Pelicula> peliculas;

    public Cine(String nombre, String direccion, boolean premium) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.premium = premium;
        this.peliculas = new ArrayList<>();
    }

    public Cine(String nombre, String direccion) {
        this(nombre, direccion, false);
    }

    public Cine(String direccion) {
        this("", direccion, false);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public boolean isPremium() {
        return premium;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }

    public void anadirPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
    }

    public List<Pelicula> buscarPorDirector(String director) {
        List<Pelicula> resultado = new ArrayList<>();
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getDirector().equalsIgnoreCase(director)) {
                resultado.add(pelicula);
            }
        }
        return resultado;
    }

    public int contarPeliculas() {
        return peliculas.size();
    }
}