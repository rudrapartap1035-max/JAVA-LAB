import java.util.Scanner;

public class Q13_CharacterTypeTernary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        String type = (ch >= '0' && ch <= '9') ? "Digit"
                : ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z'))
                    ? ("aeiouAEIOU".indexOf(ch) >= 0 ? "Vowel" : "Consonant")
                    : "Special symbol";

        System.out.println("Character type = " + type);
        sc.close();
    }
}
