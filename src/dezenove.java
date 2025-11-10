import java.util.Scanner;

public class dezenove {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número inteiro menor que 1000: ");
        int numero = input.nextInt();

        if (numero < 0 || numero >= 1000) {
            System.out.println("Número fora do intervalo!");
            input.close();
            return;
        }

        int centenas = numero / 100;
        int dezenas = (numero % 100) / 10;
        int unidades = numero % 10;

        String resultado = "";

        if (centenas > 0) {
            resultado += centenas + (centenas == 1 ? " centena" : " centenas");
        }
        if (dezenas > 0) {
            if (!resultado.isEmpty()) resultado += ", ";
            resultado += dezenas + (dezenas == 1 ? " dezena" : " dezenas");
        }
        if (unidades > 0) {
            if (!resultado.isEmpty()) resultado += " e ";
            resultado += unidades + (unidades == 1 ? " unidade" : " unidades");
        }

        if (numero == 0) resultado = "0 unidade";

        System.out.println(resultado);

        input.close();
    }
}