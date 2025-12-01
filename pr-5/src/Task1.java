public class Task1 {
    public static void main(String[] args) {
        double a = 15.123;
        double b = 9.563;
        double z = 0.717;

        // x = 4 корінь
        double x = Math.pow(b + Math.cbrt(a) - 1, 1.0 / 4.0);

        // y = |a - b|(sin^2 z + tg(z))
        double y = Math.abs(a - b) * (Math.pow(Math.sin(z), 2) + Math.tan(z));

        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}