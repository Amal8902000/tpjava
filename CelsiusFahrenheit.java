import java.util.Scanner;

public class CelsiusFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Température en Celsius : ");
        double c = sc.nextDouble();
        double f = c * 9 / 5 + 32;
        System.out.println("Température en Fahrenheit : " + f);
        sc.close();
    }
}