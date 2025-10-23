import java.util.Scanner;

public class Collatz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("n = ");
        int n = sc.nextInt();
        int steps = 0;

        System.out.print("Suite : ");
        while (n != 1) {
            System.out.print(n + " → ");
            if (n % 2 == 0) n /= 2;
            else n = 3 * n + 1;
            steps++;
        }
        System.out.println("1");
        System.out.println("Nombre d'étapes : " + steps);
        sc.close();
    }
}
