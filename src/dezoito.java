import java.util.Scanner;

public class dezoito {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite uma data no formato dd/mm/aaaa: ");
        String data = input.nextLine();

        String[] partes = data.split("/");
        if (partes.length != 3) {
            System.out.println("Formato inválido!");
            input.close();
            return;
        }

        int dia = Integer.parseInt(partes[0]);
        int mes = Integer.parseInt(partes[1]);
        int ano = Integer.parseInt(partes[2]);

        boolean dataValida = true;

        if (mes < 1 || mes > 12 || dia < 1) {
            dataValida = false;
        } else {
            int[] diasMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            // Verifica se é ano bissexto
            if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
                diasMes[1] = 29;
            }
            if (dia > diasMes[mes - 1]) {
                dataValida = false;
            }
        }

        if (dataValida) {
            System.out.println("Data válida!");
        } else {
            System.out.println("Data inválida!");
        }

        input.close();
    }
}