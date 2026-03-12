import java.util.Scanner;

public class Middle1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Сколько дней отработал работний?");
        int day = scanner.nextInt();
        System.out.println("Какая зарплата за день");
        double salary = scanner.nextDouble();
        double res =  day * salary;
        System.out.println("Зарплата за месяц равна: " + res);
    }
}
