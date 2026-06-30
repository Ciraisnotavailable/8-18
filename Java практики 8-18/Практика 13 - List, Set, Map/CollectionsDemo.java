import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;

// Практика №13 — List, Set и Map на примере группы студентов
public class CollectionsDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Анна");
        names.add("Борис");
        names.add("Виктор");
        names.add("Анна");
        names.add("Галина");
        System.out.println("Список (ArrayList): " + names);

        Set<String> uniqueNames = new HashSet<>(names);
        System.out.println("Множество (HashSet, без дубликатов): " + uniqueNames);

        Map<String, Integer> scores = new HashMap<>();
        int score = 80;
        for (String name : uniqueNames) {
            scores.put(name, score);
            score += 5;
        }

        System.out.println("Словарь (HashMap) с баллами:");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}
