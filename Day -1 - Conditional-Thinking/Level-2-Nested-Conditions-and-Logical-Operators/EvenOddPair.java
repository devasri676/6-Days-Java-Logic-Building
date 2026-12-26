import java.util.Scanner;
public class EvenOddPair {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt(), b = sc.nextInt();

        if (a % 2 == 0 && b % 2 == 0) {
            System.out.println("Both are even");
        } else if (a % 2 != 0 && b % 2 != 0) {
            System.out.println("Both are odd");
        } else {
            System.out.println("One is even and one is odd");
        }
        sc.close();
    }
}
