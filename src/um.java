import java.util.Scanner;

public class um {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int num, num2;

		System.out.println("Digite os números:");
		num = input.nextInt();
		num2 = input.nextInt();

		if (num > num2) {
			System.out.println("O número maior é:" + num);
		} else if (num < num2)
			System.out.println("O número maior é:" + num2);
		else
			System.out.println("Os números são iguais.");
	}
}