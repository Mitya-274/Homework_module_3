import java.util.Scanner;

public class Easy2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите три числа");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        System.out.println("Сумма этих чисел: " + (a + b + c));
        System.out.println("Произведение этих чисел: " + a * b * c);
    }
}
