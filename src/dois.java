import java.util.Scanner;

public class dois {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int num;

		System.out.println("Digite o número:");
		num = input.nextInt();

		if (num > 0) {
			System.out.println("O número é positivo: " + num);
		} else if (num < 0)
			System.out.println("O número é negativo: " + num);
		else
			System.out.println("Os números é igual a zero.");
	}
}