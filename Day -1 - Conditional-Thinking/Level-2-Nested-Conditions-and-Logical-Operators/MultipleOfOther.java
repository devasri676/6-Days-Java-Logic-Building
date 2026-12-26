import java.util.Scanner;
public class MultipleOfOther {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        int a = sc.nextInt(), b = sc.nextInt();

        if (a == 0 && b == 0) {
            System.out.println("Cannot determine when both numbers are zero.");
        } else if (a == 0 || b == 0) {
            System.out.println("One number is a multiple of the other.");
        } else if (a % b == 0 || b % a == 0) {
            System.out.println("One number is a multiple of the other.");
        } else {
            System.out.println("Neither number is a multiple of the other.");
        }
        sc.close();
    }
}
