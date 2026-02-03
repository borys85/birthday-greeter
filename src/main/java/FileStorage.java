import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private static final String FILE_NAME = "birthdays.csv";

    public List<Person> load() {
        List<Person> people = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return people;
        }
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",", 2);
                if (parts.length == 2) {
                    String name = parts[0];
                    try {
                        LocalDate birthday = LocalDate.parse(parts[1]);
                        people.add(new Person(name, birthday));
                    } catch (DateTimeParseException e) {
                        System.err.println("Пропущена некорректная дата: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка загрузки: " + e.getMessage());
        }
        return people;
    }

    public void save(List<Person> people) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(FILE_NAME), StandardCharsets.UTF_8))) {
            for (Person p : people) {
                writer.write(p.getName() + "," + p.getBirthday());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }
}