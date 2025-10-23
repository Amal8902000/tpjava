import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un entier: ");
        int n = sc.nextInt();
        System.out.println("Vous avez saisi: " + n);
        sc.close();
    }
}