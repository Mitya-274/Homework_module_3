import java.util.Scanner;

public class Easy1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите часло а");
        int a = scanner.nextInt();

        System.out.println("Теперь введите число b");
        int b = scanner.nextInt();

        int c = a;
        a = b;
        b = c;
        System.out.printf("Пользователь ввел значение для a: " + a + " и b: " +b);
    }
}
