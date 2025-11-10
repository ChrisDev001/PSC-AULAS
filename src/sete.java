import java.util.Scanner;
public class sete {
		    public static void main(String[] args) {
		        Scanner input = new Scanner(System.in);

		        double n1, n2, n3, maior, menor;
		        
		        System.out.print("Digite primeiro número: ");
		        n1 = input.nextDouble();
		        System.out.print("Digite segundo número: ");
		        n2 = input.nextDouble();
		        System.out.print("Digite terceiro número: ");
		        n3 = input.nextDouble();

		        maior = n1;

		        if (n2 > maior) {
		            maior = n2;
		        }
		        if (n3 > maior) {
		            maior = n3;
		        }
		        
		        menor = n1;
		          if (n2 < menor) {
		            menor = n2;
		        }
		        if (n3 < menor) {
		            menor = n3;
		        }

		        System.out.println("O maior número é: " + maior);
		        System.out.println("O menor número é: " + menor);
		    }
		}