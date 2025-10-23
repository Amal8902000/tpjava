import java.util.Scanner;

public class Bissextile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Année : ");
        int annee = sc.nextInt();

        boolean estBissextile = (annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0);
        System.out.println(estBissextile ? "Année bissextile" : "Année non bissextile");
        sc.close();
    }
}
