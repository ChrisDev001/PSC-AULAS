import java.util.Scanner;

public class onze {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);

        System.out.print("Digite o salário atual do colaborador: R$ ");
        double salario = input.nextDouble();

        double percentualAumento = 0;

        if (salario <= 280.00) {
            percentualAumento = 20;
        } else if (salario > 280.00 && salario <= 700.00) {
            percentualAumento = 15;
        } else if (salario > 700.00 && salario <= 1500.00) {
            percentualAumento = 10;
        } else {
            percentualAumento = 5;
        }

        double valorAumento = salario * (percentualAumento / 100);
        double novoSalario = salario + valorAumento;

        System.out.println("Resultado do Reajuste: ");
        System.out.println("Salário antes do reajuste: R$ " + String.format("%.2f", salario));
        System.out.println("Percentual de aumento aplicado: " + percentualAumento + "%");
        System.out.println("Valor do aumento: R$ " + String.format("%.2f", valorAumento));
        System.out.println("Novo salário, após o aumento: R$ " + String.format("%.2f", novoSalario));

        input.close();


	}

}
