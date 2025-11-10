import java.util.Scanner;
public class vinteecinco {
	public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int cont = 0;
        String resposta;
        
        System.out.println("Responda so com s/n ");
        System.out.print("Telefonou para a vítima? ");
        resposta = entrada.next();
        if (resposta.equalsIgnoreCase("s")) cont++;

        System.out.print("Esteve no local do crime? ");
        resposta = entrada.next();
        if (resposta.equalsIgnoreCase("s")) cont++;

        System.out.print("Mora perto da vítima? ");
        resposta = entrada.next();
        if (resposta.equalsIgnoreCase("s")) cont++;

        System.out.print("Devia para a vítima? ");
        resposta = entrada.next();
        if (resposta.equalsIgnoreCase("s")) cont++;

        System.out.print("Já trabalhou com a vítima? ");
        resposta = entrada.next();
        if (resposta.equalsIgnoreCase("s")) cont++;

        System.out.println();
        if (cont == 2) {
            System.out.println("Suspeito");
        } else if (cont >= 3 && cont <= 4) {
            System.out.println("Cúmplice");
        } else if (cont == 5) {
            System.out.println("Assassino");
        } else {
            System.out.println("Inocente");
        }

    }
}


