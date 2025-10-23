import java.util.Scanner;

public class TypeTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a = ");
        int a = sc.nextInt();
        System.out.print("b = ");
        int b = sc.nextInt();
        System.out.print("c = ");
        int c = sc.nextInt();

        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c) {
                System.out.println("Triangle équilatéral");
            } else if (a == b || b == c || a == c) {
                System.out.println("Triangle isocèle");
            } else {
                System.out.println("Triangle scalène");
            }
        } else {
            System.out.println("Ce n’est pas un triangle valide.");
        }
        sc.close();
    }
}
