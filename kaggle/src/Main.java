import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        String ruta = "imdb-dataset-of-top-1000-movies-and-tv-shows.csv";
        ArrayList<Movie> lista = CSVReader.cargarPeliculas(ruta);

        System.out.println("películas cargadas: " + lista.size());
        if (lista.isEmpty()) return;

        MovieCatalog catalogo = new MovieCatalog(lista);

        System.out.println("ordenar por rating");
        catalogo.sortByAlgorithm("insertionSort", "rating");
        catalogo.getMovies().stream().limit(5).forEach(System.out::println);

        System.out.println("ordenar por año:");
        catalogo.sortByAlgorithm("mergeSort", "year");
        catalogo.getMovies().stream().limit(5).forEach(System.out::println);

        System.out.println("buscar por director:");
        ArrayList<Movie> nolan = catalogo.getMoviesByDirector("Christopher Nolan");
        nolan.stream().limit(5).forEach(System.out::println);

        System.out.println("buscar por rango:");
        ArrayList<Movie> rango = catalogo.getMoviesByRatingRange(8.0, 9.0);
        rango.stream().limit(5).forEach(System.out::println);

        System.out.println("pruebas finalizadas");
    }
}