// src/main/java/Person.java
import java.time.LocalDate;

public class Person {
    private String name;
    private LocalDate birthday;

    public Person() {}

    public Person(String name, LocalDate birthday) {
        this.name = name;
        this.birthday = birthday;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthday() { return birthday; }
    public void setBirthday(LocalDate birthday) { this.birthday = birthday; }

    @Override
    public String toString() {
        return name + " (" + birthday.format(java.time.format.DateTimeFormatter.ofPattern("dd.MM")) + ")";
    }
}