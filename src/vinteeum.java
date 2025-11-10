import java.util.Scanner;

public class vinteeum {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int valor;

        System.out.print("Digite o valor para retirar (de 10 a 600): ");
        valor = entrada.nextInt();

        if (valor < 10 || valor > 600) {
            System.out.println("Quantidade indisponivel. A retirada deve ser entre 10 e 600 reais.");
        } else {
            int n100 = valor / 100;
            valor = valor % 100;

            int n50 = valor / 50;
            valor = valor % 50;

            int n10 = valor / 10;
            valor = valor % 10;

            int n5 = valor / 5;
            valor = valor % 5;

            int n1 = valor;

            System.out.println("\nNotas: ");
            System.out.println("100: " + n100);
            System.out.println("50 : " + n50);
            System.out.println("10 : " + n10);
            System.out.println("5  : " + n5);
            System.out.println("1  : " + n1);
        }

    }
}