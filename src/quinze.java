import java.util.Scanner;

public class quinze {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor do lado A: ");
        double a = sc.nextDouble();
        System.out.print("Digite o valor do lado B: ");
        double b = sc.nextDouble();
        System.out.print("Digite o valor do lado C: ");
        double c = sc.nextDouble();

        if ((a + b > c) && (a + c > b) && (b + c > a)) {
            System.out.println("Os valores formam um triângulo!");

            if (a == b && b == c) {
                System.out.println("Triângulo Equilátero");
            } else if (a == b || a == c || b == c) {
                System.out.println("Triângulo Isósceles");
            } else {
                System.out.println("Triângulo Escaleno");
            }
        } else {
            System.out.println("Os valores informados NÃO formam um triângulo.");
        }
        sc.close();
    }
}