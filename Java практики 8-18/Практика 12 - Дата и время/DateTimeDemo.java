import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeFormatter;

// Практика №12 — анализ даты рождения через java.time
public class DateTimeDemo {
    public static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        LocalDate today = LocalDate.now();
        LocalDate birthDate = LocalDate.of(1995, 3, 15);

        Period age = Period.between(birthDate, today);

        System.out.println("Сегодня:       " + today.format(formatter));
        System.out.println("Дата рождения: " + birthDate.format(formatter));
        System.out.println("Возраст:       " + age.getYears() + " лет");

        LocalDate nextBirthday = birthDate.withYear(today.getYear());
        if (!nextBirthday.isAfter(today)) {
            nextBirthday = nextBirthday.plusYears(1);
        }
        long daysLeft = ChronoUnit.DAYS.between(today, nextBirthday);

        System.out.println("Следующий ДР:  " + nextBirthday.format(formatter));
        System.out.println("Дней до ДР:    " + daysLeft);
    }
}
