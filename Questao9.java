import java.util.*;

public class Questao9 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int numeros = 10;

        System.out.println("Digite 10 numeros inteiros");

        for (int i = 1; i <= numeros; i++) {
            System.out.println(i + "º numero ");
            int numero = leitor.nextInt();

            if (numero > maior) {
                maior = numero;
            }

            if (numero < menor) {
                menor = numero;

                System.out.println("--------------------------");
                System.out.println("O maior valor é " + maior);
                System.out.println("O menor valor é " + menor);

            }
        }

        leitor.close();

    }

}