import java.util.Scanner;

public class quatro {
	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);

	        System.out.print("Digite uma letra: ");
	        char letra = input.next().toUpperCase().charAt(0);

	        switch (letra) {
	            case 'A':
	            case 'E':
	            case 'I':
	            case 'O':
	            case 'U':
	                System.out.println("A letra '" + letra + "' é uma VOGAL.");
	                break;
	            default:
	                    System.out.println("A letra é uma Consoante ou um caractere inválido que não é uma letra.");
	                }
	        }

	}