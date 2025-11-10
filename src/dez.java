import java.util.Scanner;

public class dez {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);

        System.out.print("Em que turno você estuda? (M - Matutino, V - Vespertino, N - Noturno): ");
        String turno = input.nextLine();

        turno = turno.toUpperCase();

        switch (turno) {
            case "M":
                System.out.println("Bom Dia!");
                break;
            case "V":
                System.out.println("Boa Tarde!");
                break;
            case "N":
                System.out.println("Boa Noite!");
                break;
            default:
                System.out.println("Valor Inválido!");
                break;
        }

        input.close();


	}

}
