import java.util.ArrayList;

public class Experimentos {
    public static void main(String[] args) {
        String ruta = "imdb-dataset-of-top-1000-movies-and-tv-shows.csv";

        ArrayList<Movie> lista = CSVReader.cargarPeliculas(ruta);

        System.out.println("películas cargadas: " + lista.size());
        if (lista.isEmpty()) return;

        experimentoOrdenamiento(lista);
        experimentoBusqueda(lista);
    }

    public static void experimentoOrdenamiento(ArrayList<Movie> lista) {
        int[] tamanos = {100, 200, 400, 600, 800, 999};
        System.out.println("\nTamaño\tInsertionSort(ns)\tMergeSort(ns)\tRadixSort(ns)");

        for (int n : tamanos) {
            ArrayList<Movie> sub1 = new ArrayList<>(lista.subList(0, n));
            ArrayList<Movie> sub2 = new ArrayList<>(lista.subList(0, n));
            ArrayList<Movie> sub3 = new ArrayList<>(lista.subList(0, n));

            MovieCatalog c1 = new MovieCatalog(sub1);
            long start1 = System.nanoTime();
            c1.sortByAlgorithm("insertionSort", "rating");
            long time1 = System.nanoTime() - start1;

            MovieCatalog c2 = new MovieCatalog(sub2);
            long start2 = System.nanoTime();
            c2.sortByAlgorithm("mergeSort", "rating");
            long time2 = System.nanoTime() - start2;

            MovieCatalog catalogRadix = new MovieCatalog(new ArrayList<>(sub3));
            long start3 = System.nanoTime();
            catalogRadix.sortByAlgorithm("radixSort", "year");
            long time3 = System.nanoTime() - start3;

            System.out.println(n + "\t" + time1 + "\t\t" + time2 + "\t\t" + time3);
        }
    }

    public static void experimentoBusqueda(ArrayList<Movie> lista) {
        String[] directores = {"Christopher Nolan", "Quentin Tarantino", "Steven Spielberg", "Ridley Scott"};
        int[] tamanos = {100, 200, 400, 600, 800, 999};
        System.out.println("\nTamaño\tPromedio Lineal(ns)\tPromedio Binaria(ns)");

        for (int n : tamanos) {
            ArrayList<Movie> subset = new ArrayList<>(lista.subList(0, n));
            MovieCatalog catalogo = new MovieCatalog(subset);

            long totalLineal = 0, totalBinaria = 0;

            for (String d : directores) {
                long t1 = System.nanoTime();
                catalogo.getMoviesByDirector(d);
                totalLineal += (System.nanoTime() - t1);

                catalogo.sortByAlgorithm("mergeSort", "director");
                long t2 = System.nanoTime();
                catalogo.getMoviesByDirector(d);
                totalBinaria += (System.nanoTime() - t2);
            }

            System.out.println(n + "\t" + (totalLineal / directores.length) + "\t\t" + (totalBinaria / directores.length));
        }
    }
}