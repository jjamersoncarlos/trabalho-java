import java.util.*;
public class Questao10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numeros;
        int soma = 0;

         System.out.println("Digite valores continuamente (0 para parar): ");

         do {
            numeros = scanner.nextInt();

           if (numeros != 0) {
            soma += numeros; 
           }
         } while (numeros != 0);

            System.out.println("Soma total: " + soma);
        

        scanner.close();
    }
}
