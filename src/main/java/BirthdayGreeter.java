import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class BirthdayGreeter {
    private final BirthdayManager manager;
    private final FileStorage storage;
    private final Scanner scanner;

    public BirthdayGreeter() {
        this.storage = new FileStorage();
        this.manager = new BirthdayManager(storage.load());
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("🎉 Поздравлятор запущен!");
        showUpcoming();

        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addPerson();
                case "2" -> removePerson();
                case "3" -> updatePerson();
                case "4" -> showAll();
                case "5" -> showUpcoming();
                case "0" -> {
                    storage.save(manager.getAllBirthdays());
                    System.out.println("Данные сохранены. До свидания!");
                    return;
                }
                default -> System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\n--- Меню ---");
        System.out.println("1. Добавить день рождения");
        System.out.println("2. Удалить день рождения");
        System.out.println("3. Редактировать запись");
        System.out.println("4. Показать все");
        System.out.println("5. Показать ближайшие");
        System.out.println("0. Выйти и сохранить");
        System.out.print("Выберите действие: ");
    }

    private void addPerson() {
        System.out.print("Имя: ");
        String name = scanner.nextLine().trim();
        System.out.print("Дата рождения (ГГГГ-ММ-ДД): ");
        try {
            LocalDate bday = LocalDate.parse(scanner.nextLine().trim());
            manager.addPerson(new Person(name, bday));
            System.out.println("✅ Добавлено!");
        } catch (DateTimeParseException e) {
            System.out.println("❌ Неверный формат даты. Используйте ГГГГ-ММ-ДД.");
        }
    }

    private void removePerson() {
        System.out.print("Имя для удаления: ");
        String name = scanner.nextLine().trim();
        if (manager.removePerson(name)) {
            System.out.println("✅ Удалено!");
        } else {
            System.out.println("❌ Не найдено.");
        }
    }

    private void updatePerson() {
        System.out.print("Имя для изменения: ");
        String oldName = scanner.nextLine().trim();
        System.out.print("Новое имя: ");
        String newName = scanner.nextLine().trim();
        System.out.print("Новая дата (ГГГГ-ММ-ДД): ");
        try {
            LocalDate newBday = LocalDate.parse(scanner.nextLine().trim());
            if (manager.updatePerson(oldName, newName, newBday)) {
                System.out.println("✅ Обновлено!");
            } else {
                System.out.println("❌ Не найдено.");
            }
        } catch (DateTimeParseException e) {
            System.out.println("❌ Неверный формат даты.");
        }
    }

    private void showAll() {
        var list = manager.getAllBirthdays();
        if (list.isEmpty()) {
            System.out.println("📭 Список пуст.");
        } else {
            System.out.println("\n--- Все дни рождения ---");
            list.forEach(System.out::println);
        }
    }

    private void showUpcoming() {
        var list = manager.getUpcomingBirthdays();
        if (list.isEmpty()) {
            System.out.println("\n📅 Ближайших дней рождения нет.");
        } else {
            System.out.println("\n🎂 Ближайшие дни рождения:");
            list.forEach(System.out::println);
        }
    }

    public static void main(String[] args) {
        new BirthdayGreeter().run();
    }
}
