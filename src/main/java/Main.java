import dominio.Cine;
import dominio.Pelicula;
import java.util.List;

void main() {
    Cine cine = getCine();

    String directorBuscado = "James Cameron";
    List<Pelicula> resultados = cine.buscarPorDirector(directorBuscado);

    System.out.println("Peliculas dirigidas por " + directorBuscado + ":");
    for (Pelicula pelicula : resultados) {
        System.out.println(pelicula);
    }

    System.out.println("Número total de peliculas: " + cine.contarPeliculas());
}

private static Cine getCine() {
    Cine cine = new Cine("Cine Yelmo", "Santander", true);

    Pelicula pelicula1 = new Pelicula("Titanic", "James Cameron", 1997);
    Pelicula pelicula2 = new Pelicula("Avatar", "James Cameron", 2009);
    Pelicula pelicula3 = new Pelicula("Origen", "Christopher Nolan", 2010);
    Pelicula pelicula4 = new Pelicula("Interstellar", "Christopher Nolan", 2014);

    cine.anadirPelicula(pelicula1);
    cine.anadirPelicula(pelicula2);
    cine.anadirPelicula(pelicula3);
    cine.anadirPelicula(pelicula4);
    return cine;
}