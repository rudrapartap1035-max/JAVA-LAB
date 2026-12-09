public class Q28_SkipPerfectSquares {
    public static void main(String[] args) {
        System.out.println("Numbers from 1 to 50 excluding perfect squares:");

        for (int number = 1; number <= 50; number++) {
            int root = (int) Math.sqrt(number);
            if (root * root == number) continue;
            System.out.print(number + " ");
        }
        System.out.println();
    }
}
