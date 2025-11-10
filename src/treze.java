import java.util.Scanner;

public class treze {

	public static void main(String[] args) {
		
		Scanner inport = new Scanner(System.in);

        System.out.print("Digite um número (1 a 7) para o dia da semana: ");
        int numero = inport.nextInt();

        String dia;

        switch (numero) {
            case 1:
                dia = "Domingo";
                break;
            case 2:
                dia = "Segunda-feira";
                break;
            case 3:
                dia = "Terça-feira";
                break;
            case 4:
                dia = "Quarta-feira";
                break;
            case 5:
                dia = "Quinta-feira";
                break;
            case 6:
                dia = "Sexta-feira";
                break;
            case 7:
                dia = "Sábado";
                break;
            default:
                dia = "Valor inválido!";
                break;
        }

        System.out.println("Resultado: " + dia);

        inport.close();


	}

}
