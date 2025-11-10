import java.util.Scanner;
public class vinteeseis {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

        System.out.print("Digite o tipo de combustível (A - álcool, G - gasolina): ");
        String tipo = in.next();

        System.out.print("Digite a quantidade de litros: ");
        double litros = in.nextDouble();

        double preco = 0;
        double total = 0;

        if (tipo.equalsIgnoreCase("A")) {
            preco = 1.90;
            if (litros <= 20) {
                total = litros * (preco - (preco * 0.03));
            } else {
                total = litros * (preco - (preco * 0.05));
            }
        } 
        else if (tipo.equalsIgnoreCase("G")) { 
            preco = 2.50;
            if (litros <= 20) {
                total = litros * (preco - (preco * 0.04));
            } else {
                total = litros * (preco - (preco * 0.06));
            }
        } 
        else {
            System.out.println("Sem combustível");
        }

        System.out.println("Valor: R$ " + total);
    }
}