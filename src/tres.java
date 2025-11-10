import java.util.Scanner;

public class tres {
	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);

	        System.out.print("Digite o sexo (F ou M): ");
	        
	        char sexo = input.next().toUpperCase().charAt(0);

	        if (sexo == 'F') {
	            System.out.println("Feminino");
	        } else if (sexo == 'M') {
	            System.out.println("Masculino");
	        } else {
	            System.out.println("Sexo Inválido.");
	        }
	    }
	}
