public class OperatorsDemo {
    public static void main(String[] args) {
        int x = 10, y = 5;

        // Arithmetic
        System.out.println("Addition: " + (x + y));
        System.out.println("Subtraction: " + (x - y));
        System.out.println("Multiplication: " + (x * y));
        System.out.println("Division: " + (x / y));
        System.out.println("Modulus: " + (x % y));

        // Relational
        System.out.println("x > y: " + (x > y));
        System.out.println("x < y: " + (x < y));
        System.out.println("x == y: " + (x == y));
        System.out.println("x != y: " + (x != y));

        // Logical
        System.out.println("x > 0 && y > 0: " + (x > 0 && y > 0));
        System.out.println("x > 0 || y < 0: " + (x > 0 || y < 0));
        System.out.println("!(x > y): " + !(x > y));
    }
}
