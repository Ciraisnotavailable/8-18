import java.util.HashMap;
import java.util.Map;

// Практика №17 — журнал успеваемости на HashMap
public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String, Integer> journal = new HashMap<>();
        journal.put("Иван", 85);
        journal.put("Мария", 92);
        journal.put("Пётр", 78);
        journal.put("Анна", 64);
        journal.put("Сергей", 100);

        System.out.println("Оценка студента Мария: " + journal.get("Мария"));
        System.out.println("Есть ли студент Иван: " + journal.containsKey("Иван"));

        journal.remove("Пётр");

        System.out.println("Журнал после удаления Петра:");
        for (Map.Entry<String, Integer> entry : journal.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
