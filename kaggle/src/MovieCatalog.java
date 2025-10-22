import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MovieCatalog {
    private ArrayList<Movie> movies;
    private String sortedByAttribute;

    public MovieCatalog(ArrayList<Movie> movies) {
        this.movies = movies;
        this.sortedByAttribute = null;
    }

    public void sortByAlgorithm(String algorithm, String attribute) {
        if (algorithm == null || attribute == null) return;

        switch (algorithm.toLowerCase()) {
            case "insertionsort":
                insertionSort(attribute);
                break;
            case "mergesort":
                mergeSort(attribute);
                break;
            case "radixsort":
                if (attribute.equals("year")) radixSortYear();
                else insertionSort(attribute);
                break;
            default:
                Collections.sort(movies, getComparator(attribute));
                sortedByAttribute = attribute;
        }
    }

    private void insertionSort(String attribute) {
        for (int i = 1; i < movies.size(); i++) {
            Movie key = movies.get(i);
            int j = i - 1;
            while (j >= 0 && compare(movies.get(j), key, attribute) > 0) {
                movies.set(j + 1, movies.get(j));
                j--;
            }
            movies.set(j + 1, key);
        }
        sortedByAttribute = attribute;
    }

    private void mergeSort(String attribute) {
        movies = mergeSortRecursive(movies, attribute);
        sortedByAttribute = attribute;
    }

    private ArrayList<Movie> mergeSortRecursive(ArrayList<Movie> list, String attribute) {
        if (list.size() <= 1) return list;

        int mid = list.size() / 2;
        ArrayList<Movie> left = new ArrayList<>(list.subList(0, mid));
        ArrayList<Movie> right = new ArrayList<>(list.subList(mid, list.size()));

        left = mergeSortRecursive(left, attribute);
        right = mergeSortRecursive(right, attribute);

        return merge(left, right, attribute);
    }

    private ArrayList<Movie> merge(ArrayList<Movie> left, ArrayList<Movie> right, String attribute) {
        ArrayList<Movie> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (compare(left.get(i), right.get(j), attribute) <= 0)
                result.add(left.get(i++));
            else
                result.add(right.get(j++));
        }

        while (i < left.size()) result.add(left.get(i++));
        while (j < right.size()) result.add(right.get(j++));
        return result;
    }

    private void radixSortYear() {
        int maxYear = getMaxYear();
        for (int exp = 1; maxYear / exp > 0; exp *= 10)
            countingSortByYear(exp);
        sortedByAttribute = "year";
    }

    private int getMaxYear() {
        int max = movies.get(0).getReleaseYear();
        for (Movie m : movies)
            if (m.getReleaseYear() > max) max = m.getReleaseYear();
        return max;
    }

    private void countingSortByYear(int exp) {
        int n = movies.size();
        ArrayList<Movie> output = new ArrayList<>(Collections.nCopies(n, (Movie) null));
        int[] count = new int[10];

        for (int i = 0; i < n; i++)
            count[(movies.get(i).getReleaseYear() / exp) % 10]++;

        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = n - 1; i >= 0; i--) {
            int index = (movies.get(i).getReleaseYear() / exp) % 10;
            output.set(count[index] - 1, movies.get(i));
            count[index]--;
        }

        for (int i = 0; i < n; i++)
            movies.set(i, output.get(i));
    }


    public ArrayList<Movie> getMoviesByRating(double rating) {
        ArrayList<Movie> result = new ArrayList<>();
        if ("rating".equals(sortedByAttribute))
            result = binarySearchRating(rating);
        else
            for (Movie m : movies)
                if (Math.abs(m.getRating() - rating) <= 0.001)
                    result.add(m);
        return result;
    }

    public ArrayList<Movie> getMoviesByRatingRange(double low, double high) {
        ArrayList<Movie> result = new ArrayList<>();
        for (Movie m : movies)
            if (m.getRating() >= low && m.getRating() <= high)
                result.add(m);
        return result;
    }

    public ArrayList<Movie> getMoviesByGenre(String genre) {
        ArrayList<Movie> result = new ArrayList<>();
        for (Movie m : movies)
            if (m.getGenre().equalsIgnoreCase(genre))
                result.add(m);
        return result;
    }

    public ArrayList<Movie> getMoviesByDirector(String director) {
        ArrayList<Movie> result = new ArrayList<>();
        for (Movie m : movies)
            if (m.getDirector().equalsIgnoreCase(director))
                result.add(m);
        return result;
    }

    public ArrayList<Movie> getMoviesByYear(int year) {
        ArrayList<Movie> result = new ArrayList<>();
        for (Movie m : movies)
            if (m.getReleaseYear() == year)
                result.add(m);
        return result;
    }

    private ArrayList<Movie> binarySearchRating(double rating) {
        ArrayList<Movie> result = new ArrayList<>();
        int left = 0, right = movies.size() - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            double midRating = movies.get(mid).getRating();
            if (Math.abs(midRating - rating) <= 0.001) {
                result.add(movies.get(mid));
                break;
            } else if (midRating < rating)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return result;
    }

    private int compare(Movie a, Movie b, String attribute) {
        switch (attribute) {
            case "year": return a.getReleaseYear() - b.getReleaseYear();
            case "genre": return a.getGenre().compareToIgnoreCase(b.getGenre());
            case "director": return a.getDirector().compareToIgnoreCase(b.getDirector());
            default: return Double.compare(a.getRating(), b.getRating());
        }
    }

    private Comparator<Movie> getComparator(String attribute) {
        return (a, b) -> compare(a, b, attribute);
    }

    public ArrayList<Movie> getMovies() { return movies; }
}


