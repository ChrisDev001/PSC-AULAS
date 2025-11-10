import java.util.Scanner;

public class vinteedois {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int n1;
		
		
		System.out.println("Digite o número: ");
		n1 = entrada.nextInt();
		
		if (n1 % 2 == 0) {
		System.out.println("O Número é par. ");
		}
		else {
			System.out.println("O número é impar. ");
		}
		 
		
	}

}
