
import java.util.Scanner;

public class TemperatureCategory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();

        if (temp < 20) {
            System.out.println("Cold");
        } else if (temp <= 30) {
            System.out.println("Warm");
        } else {
            System.out.println("Hot");
        }

        sc.close();
    }
}
