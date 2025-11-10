import java.util.Scanner;

public class vinte {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double n1 = input.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double n2 = input.nextDouble();

        System.out.print("Digite a terceira nota: ");
        double n3 = input.nextDouble();

        double media = (n1 + n2 + n3) / 3;

        System.out.printf("Média: %.2f%n", media);

        if (media == 10) {
            System.out.println("Aprovado com Distinção!");
        } else if (media >= 7) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado!");
        }
        input.close();
    }
}