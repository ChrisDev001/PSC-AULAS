import java.util.Scanner;

public class cinco {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite primeira nota: ");
        double nota1 = input.nextDouble();
        System.out.print("Digite segunda nota: ");
        double nota2 = input.nextDouble();

        double media = (nota1 + nota2) / 2;

        System.out.println("A média do aluno é: " + media);

        if (media == 10) {
            System.out.println("Aprovado com Distinção"); } 
        else if (media >= 7) {
            System.out.println("Aprovado"); }
        else {
            System.out.println("Reprovado"); }
}
}
