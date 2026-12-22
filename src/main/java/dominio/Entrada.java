package dominio;

import java.time.LocalDateTime;
import java.util.Objects;

public class Entrada {
    private String codigo;
    private Cine cine;
    private Pelicula pelicula;
    private int sala;
    private String asiento;
    private double precio;
    private LocalDateTime fechaVenta;
    private boolean cancelada;

    public Entrada(String codigo, Cine cine, Pelicula pelicula, int sala, String asiento, double precio) {
        if (cine == null || pelicula == null) {
            throw new IllegalArgumentException("El cine y la película son obligatorios.");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.codigo = codigo;
        this.cine = cine;
        this.pelicula = pelicula;
        this.sala = sala;
        this.asiento = asiento;
        this.precio = precio;
        this.fechaVenta = LocalDateTime.now();
        this.cancelada = false;
    }

    public String getCodigo() {
        return codigo;
    }

    public Cine getCine() {
        return cine;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public int getSala() {
        return sala;
    }

    public String getAsiento() {
        return asiento;
    }

    public double getPrecio() {
        return precio;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public boolean isCancelada() {
        return cancelada;
    }

    public void cancelar() {
        this.cancelada = true;
    }

    @Override
    public String toString() {
        return "Entrada{" +
                "codigo='" + codigo + '\'' +
                ", cine=" + cine.getNombre() +
                ", pelicula=" + pelicula.getTitulo() +
                ", sala=" + sala +
                ", asiento='" + asiento + '\'' +
                ", precio=" + precio +
                ", cancelada=" + cancelada +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Entrada entrada)) return false;
        return Objects.equals(codigo, entrada.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}