import java.util.Scanner;
public class AlphabetRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an alphabet: ");
        char ch = Character.toLowerCase(sc.next().charAt(0));

        if (ch < 'a' || ch > 'z') {
            System.out.println("Invalid alphabet");
        } else if (ch >= 'a' && ch <= 'm') {
            System.out.println("The alphabet is between a and m");
        } else {
            System.out.println("The alphabet is between n and z");
        }
        sc.close();
    }
}
