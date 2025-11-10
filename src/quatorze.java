import java.util.Scanner;

public class quatorze {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double nota1 = input.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = input.nextDouble();

        double media = (nota1 + nota2) / 2;
        char conceito;
        String situacao;

        if (media >= 9.0 && media <= 10.0) {
            conceito = 'A';
        } else if (media >= 7.5 && media < 9.0) {
            conceito = 'B';
        } else if (media >= 6.0 && media < 7.5) {
            conceito = 'C';
        } else if (media >= 4.0 && media < 6.0) {
            conceito = 'D';
        } else {
            conceito = 'E';
        }

        if (conceito == 'A' || conceito == 'B' || conceito == 'C') {
            situacao = "APROVADO";
        } else {
            situacao = "REPROVADO";
        }

        System.out.println("\n--- Resultado ---");
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Média: " + String.format("%.2f", media));
        System.out.println("Conceito: " + conceito);
        System.out.println("Situação: " + situacao);

        input.close();

	}

}
