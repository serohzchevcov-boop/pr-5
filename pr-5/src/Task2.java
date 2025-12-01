import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть a: ");
        double a = sc.nextDouble();

        System.out.print("Введіть b: ");
        double b = sc.nextDouble();

        System.out.print("Введіть x: ");
        double x = sc.nextDouble();

        double f;

        if (x >= 0 && x < 5) {
            f = Math.cos(x);
        } else if (x == 5) {
            f = 1.0 / Math.sqrt(a * x - b);
        } else if (x > 5 && x < 8) {
            f = b * x * x + 3 * x - 2;
        } else {
            System.out.println("x поза допустимим діапазоном!");
            return;
        }

        System.out.println("f(x) = " + f);
    }
}