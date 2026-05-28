package libs;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class FileManager {
    
    public static List<String[]> readFile(File url) {
        try {
            List<String[]> filas = new ArrayList<>();
            try (Scanner scanner = new Scanner(url)) {
                // Leer y mostrar cada fila de datos
                while (scanner.hasNextLine()) {
                    String linea = scanner.nextLine();
                    String[] datos = linea.split(",");
                    // Verificar que tenemos 4 columnas
                    if (datos.length == 4) {
                        filas.add(datos);
                    }
                }
                scanner.close();
                return filas;
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("Error: No se encontró el archivo CSV");
            System.out.println("Asegúrate de que 'db.csv' esté en la misma carpeta");
        }
        return null;
    }
}
