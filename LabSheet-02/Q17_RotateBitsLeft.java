import java.util.Scanner;

public class Q17_RotateBitsLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        int rotated = (number << 2) | (number >>> 30);
        System.out.println("Original bits: " + String.format("%32s", Integer.toBinaryString(number)).replace(' ', '0'));
        System.out.println("After left rotation by 2: " + String.format("%32s", Integer.toBinaryString(rotated)).replace(' ', '0'));
        System.out.println("Rotated integer = " + rotated);
        sc.close();
    }
}
