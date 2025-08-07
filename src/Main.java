import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {

        if (args.length > 0) {
            String filePath = args[0];

            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = reader.readLine()) != null) {

                    line = line.trim();

                    if (line.isEmpty()) continue;

                    int commentIndex = line.indexOf("//");

                    if (commentIndex >= 0) {
                        line = line.substring(0, commentIndex).trim();
                    }

                    if (line.isEmpty()) continue;

                    line = line.replaceAll("\\s+", "");

                    System.out.println(line);
                }
            } catch (IOException e) {
                System.err.println("Error reading file: " + e.getMessage());
            }

        }
    }
}