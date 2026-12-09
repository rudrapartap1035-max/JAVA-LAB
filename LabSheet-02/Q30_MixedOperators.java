import java.util.Scanner;

public class Q30_MixedOperators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
            sc.close();
            return;
        }

        // A positive number is a power of 4 if repeated right shifts by 2 reach 1.
        int value = number;
        while (value > 1 && (value & 3) == 0) {
            value >>= 2;
        }
        boolean powerOfFour = (value == 1);

        System.out.println(number + (powerOfFour ? " is" : " is not") + " a power of 4.");

        // Toggle the 3rd bit, counting the rightmost bit as bit 1.
        int toggled = number ^ (1 << 2);
        System.out.println("After toggling the 3rd bit: " + toggled);

        System.out.println("Multiplication table (1 to 10):");
        for (int i = 1; i <= 10; i++) {
            int product = number * i;

            if (product % 48 == 0) {
                System.out.println("Reached a multiple of 48 (" + product + "). Stopping.");
                break;
            }

            if (product % 6 == 0) {
                continue;
            }

            System.out.println(number + " x " + i + " = " + product);
        }
        sc.close();
    }
}
