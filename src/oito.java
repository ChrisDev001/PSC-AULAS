import java.util.Scanner;

public class oito {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);

        System.out.print("Digite o preço do primeiro produto: ");
        double preco1 = input.nextDouble();

        System.out.print("Digite o preço do segundo produto: ");
        double preco2 = input.nextDouble();

        System.out.print("Digite o preço do terceiro produto: ");
        double preco3 = input.nextDouble();

        if (preco1 < preco2 && preco1 < preco3) {
            System.out.println("Você deve comprar o primeiro produto, pois é o mais barato.");
        } else if (preco2 < preco1 && preco2 < preco3) {
            System.out.println("Você deve comprar o segundo produto, pois é o mais barato.");
        } else if (preco3 < preco1 && preco3 < preco2) {
            System.out.println("Você deve comprar o terceiro produto, pois é o mais barato.");
        } else {
            System.out.println("Há dois ou mais produtos com o mesmo preço mais baixo.");
        }

        input.close();
    }
}

