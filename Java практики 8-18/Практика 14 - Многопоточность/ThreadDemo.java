// Практика №14 — параллельное выполнение двух задач (Runnable)
public class ThreadDemo {
    public static void main(String[] args) {
        Thread t1 = new Thread(new NumberTask());
        Thread t2 = new Thread(new LetterTask());
        t1.start();
        t2.start();
        System.out.println("Основной поток запустил обе задачи.");
    }
}

class NumberTask implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Число: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Поток чисел был прерван");
            }
        }
    }
}

class LetterTask implements Runnable {
    @Override
    public void run() {
        for (char c = 'A'; c <= 'E'; c++) {
            System.out.println("Буква: " + c);
            try {
                Thread.sleep(700);
            } catch (InterruptedException e) {
                System.out.println("Поток букв был прерван");
            }
        }
    }
}
