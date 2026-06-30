import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

// Практика №10 — запись и чтение списка студентов в файл
public class FileDemo {
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        List<String> students = Arrays.asList("Иван Иванов", "Пётр Петров", "Анна Сидорова");

        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            for (String name : students) {
                writer.write(name + System.lineSeparator());
            }
            System.out.println("Список записан в файл " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("Ошибка записи: " + e.getMessage());
        }

        try {
            List<String> lines = Files.readAllLines(Paths.get(FILE_NAME));
            System.out.println("Содержимое файла:");
            for (String line : lines) {
                System.out.println("  " + line);
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения: " + e.getMessage());
        }
    }
}
