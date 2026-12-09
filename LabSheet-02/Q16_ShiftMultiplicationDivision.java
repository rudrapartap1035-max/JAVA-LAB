import java.util.Scanner;

public class Q16_ShiftMultiplicationDivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer and a shift count (0 to 30): ");
        int number = sc.nextInt();
        int shift = sc.nextInt();

        if (shift < 0 || shift > 30) {
            System.out.println("Shift count must be between 0 and 30.");
        } else {
            System.out.println("Multiplication by 2^" + shift + " = " + (number << shift));
            System.out.println("Division by 2^" + shift + " = " + (number >> shift));
        }
        sc.close();
    }
}
