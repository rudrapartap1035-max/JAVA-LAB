import java.util.Scanner;

public class Q24_ArrayMinMaxForEach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = sc.nextInt();

        if (size <= 0) {
            System.out.println("Array size must be positive.");
        } else {
            int[] numbers = new int[size];
            for (int i = 0; i < size; i++) {
                System.out.print("Enter element " + (i + 1) + ": ");
                numbers[i] = sc.nextInt();
            }

            int minimum = numbers[0];
            int maximum = numbers[0];

            for (int value : numbers) {
                if (value < minimum) minimum = value;
                if (value > maximum) maximum = value;
            }

            System.out.println("Minimum = " + minimum);
            System.out.println("Maximum = " + maximum);
        }
        sc.close();
    }
}
