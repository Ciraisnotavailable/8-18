import java.util.InputMismatchException;
import java.util.Scanner;

// Практика №9 — обработка исключений при делении чисел
public class ExceptionDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Введите первое число (делимое): ");
            int a = scanner.nextInt();
            System.out.print("Введите второе число (делитель): ");
            int b = scanner.nextInt();
            System.out.println("Результат деления: " + (a / b));
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: введено не целое число.");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль невозможно.");
        } finally {
            System.out.println("Программа завершена.");
            scanner.close();
        }
    }
}
