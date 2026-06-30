import java.util.ArrayList;
import java.util.Collections;

// Практика №8 — ArrayList: управление списком задач
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        tasks.add("Сделать домашнее задание");
        tasks.add("Купить продукты");
        tasks.add("Позвонить другу");
        System.out.println("Все задачи: " + tasks);

        tasks.remove(1);
        System.out.println("После удаления второй задачи: " + tasks);

        System.out.println("Есть задача 'Сделать домашнее задание': "
                + tasks.contains("Сделать домашнее задание"));

        Collections.sort(tasks);
        System.out.println("После сортировки по алфавиту: " + tasks);
    }
}
