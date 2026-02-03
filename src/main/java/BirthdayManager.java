import java.time.LocalDate;
import java.time.MonthDay;
import java.util.*;
import java.util.stream.Collectors;

public class BirthdayManager {
    private List<Person> people;

    public BirthdayManager(List<Person> people) {
        this.people = new ArrayList<>(people);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public boolean removePerson(String name) {
        return people.removeIf(p -> p.getName().equalsIgnoreCase(name));
    }

    public boolean updatePerson(String oldName, String newName, LocalDate newBirthday) {
        for (int i = 0; i < people.size(); i++) {
            if (people.get(i).getName().equalsIgnoreCase(oldName)) {
                people.set(i, new Person(newName, newBirthday));
                return true;
            }
        }
        return false;
    }

    public List<Person> getAllBirthdays() {
        return new ArrayList<>(people);
    }

    public List<Person> getUpcomingBirthdays() {
        LocalDate today = LocalDate.now();
        MonthDay todayMd = MonthDay.from(today);

        return people.stream()
            .filter(p -> {
                MonthDay bdayMd = MonthDay.from(p.getBirthday());
                int daysUntil = daysBetween(todayMd, bdayMd);
                return daysUntil >= 0 && daysUntil <= 7;
            })
            .sorted(Comparator.comparing(p -> MonthDay.from(p.getBirthday())))
            .collect(Collectors.toList());
    }

    private int daysBetween(MonthDay start, MonthDay end) {
        LocalDate now = LocalDate.now();
        LocalDate thisYear = end.atYear(now.getYear());
        if (thisYear.isBefore(now)) {
            thisYear = end.atYear(now.getYear() + 1);
        }
        return (int) java.time.temporal.ChronoUnit.DAYS.between(now, thisYear);
    }
}