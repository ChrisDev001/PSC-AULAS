import java.util.Scanner;
public class vinteetres {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		double numero;

        System.out.print("Digite o número: ");
        numero = entrada.nextDouble();
        
        if (numero % 1 == 0) {
            System.out.println("É inteiro.");
        } else {
            System.out.println("É decimal.");
        }
    }
}