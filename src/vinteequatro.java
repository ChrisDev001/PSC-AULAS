import java.util.Scanner;

public class vinteequatro {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

        double n1, n2, resultado = 0;
        int opcao;

        System.out.print("Primeiro número: ");
        n1 = entrada.nextDouble();

        System.out.print("Segundo número: ");
        n2 = entrada.nextDouble();

        System.out.println("\nEscolha: ");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.print("Opção: ");
        opcao = entrada.nextInt();

        if (opcao == 1) {
            resultado = n1 + n2;
        } 
         else if (opcao == 2) {
            resultado = n1 - n2;
        } 
         else if (opcao == 3) {
            resultado = n1 * n2;
        } 
         else if (opcao == 4) {
            if (n2 != 0) {
                resultado = n1 / n2;
            } 
            else {
                System.out.println("Erro: não é possível dividir por zero!");
                
            }
        } else {
            System.out.println("Opção inválida!");
            
        }

        System.out.println("\nResultado: " + resultado);

        if (resultado > 0) {
            System.out.println("É positivo.");
        } else if (resultado < 0) {
            System.out.println("É negativo.");
        } else {
            System.out.println("É zero.");
        }

        if (resultado % 1 == 0) {
            System.out.println("É inteiro.");
            
            if (((int) resultado) % 2 == 0) {
                System.out.println("É par.");
            } else {
                System.out.println("É ímpar.");
            }
        } else {
            System.out.println("O número é decimal (não dá pra saber se é par ou ímpar).");
        }

	}

}
