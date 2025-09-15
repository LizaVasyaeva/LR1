import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Запуск трех процессов ===");

        try {
            // Запускаем три процесса
            Process notepad = Runtime.getRuntime().exec("notepad.exe");
            Process calc = Runtime.getRuntime().exec("calc.exe");
            Process mspaint = Runtime.getRuntime().exec("mspaint.exe");

            System.out.println("Процессы запущены:");
            System.out.println("1. Блокнот (PID: " + notepad.pid() + ")");
            System.out.println("2. Калькулятор (PID: " + calc.pid() + ")");
            System.out.println("3. Paint (PID: " + mspaint.pid() + ")");

            // Запрос на завершение
            System.out.print("\nЗавершить процессы? (д/н): ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("д") || answer.equals("да")) {
                notepad.destroy();
                calc.destroy();
                mspaint.destroy();
                System.out.println("Все процессы завершены.");
            } else {
                System.out.println("Процессы остаются активными.");
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
            System.out.println("Возможно, некоторые программы недоступны в вашей системе.");
        }

        scanner.close();
    }
}