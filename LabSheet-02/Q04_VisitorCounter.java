public class Q04_VisitorCounter {
    public static void main(String[] args) {
        int visitors = 0;

        System.out.println("Initial visitors: " + visitors);
        System.out.println("After one visitor enters (prefix): " + (++visitors));
        System.out.println("Displayed before next entry (postfix): " + (visitors++));
        System.out.println("Current visitors: " + visitors);
        System.out.println("One visitor leaves (prefix decrement): " + (--visitors));
        System.out.println("One more visitor leaves (postfix decrement): " + (visitors--));
        System.out.println("Final visitors: " + visitors);
    }
}
