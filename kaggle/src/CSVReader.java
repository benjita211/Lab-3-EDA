import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class CSVReader {

    public static ArrayList<Movie> cargarPeliculas(String rutaCSV) {
        ArrayList<Movie> lista = new ArrayList<>();

        System.out.println(" lee archivo desde: " + rutaCSV);

        try (BufferedReader br = new BufferedReader(new FileReader(rutaCSV))) {
            String linea;
            br.readLine();

            while ((linea = br.readLine()) != null) {

                boolean dentroComillas = false;
                StringBuilder sb = new StringBuilder();

                for (char c : linea.toCharArray()) {
                    if (c == '"') dentroComillas = !dentroComillas;
                    if (c == ',' && dentroComillas)
                        sb.append(';');
                    else
                        sb.append(c);
                }


                String[] datos = sb.toString().split(",");


                if (datos.length < 15) continue;

                try {
                    String titulo = datos[1].replace("\"", "").trim();
                    String yearStr = datos[2].replace("\"", "").trim();
                    String genero = datos[5].replace("\"", "").trim();
                    String ratingStr = datos[6].replace("\"", "").trim();
                    String director = datos[9].replace("\"", "").trim();

                    int year = 0;
                    double rating = 0.0;

                    try {
                        year = Integer.parseInt(yearStr);
                    } catch (NumberFormatException e) {
                        continue;
                    }

                    try {
                        rating = Double.parseDouble(ratingStr);
                    } catch (NumberFormatException e) {
                        rating = 0.0;
                    }

                    lista.add(new Movie(titulo, director, genero, year, rating));
                } catch (Exception e) {

                }
            }

        } catch (IOException e) {
            System.out.println("error al leer el archivo: " + e.getMessage());
            e.printStackTrace();
        }

        return lista;
    }
}
