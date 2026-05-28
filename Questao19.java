import java.util.Scanner;

public class Questao19 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero;
        int soma = 0;
        int quantidade = 0;

        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        System.out.println("Digite números inteiros.");
        System.out.println("Digite 0 para encerrar.");

        do {
            System.out.print("Número: ");
            numero = sc.nextInt();

            // Não considera o 0 nos cálculos
            if (numero != 0) {

                soma += numero;
                quantidade++;

                // Verifica maior número
                if (numero > maior) {
                    maior = numero;
                }

                // Verifica menor número
                if (numero < menor) {
                    menor = numero;
                }
            }

        } while (numero != 0);

        // Verifica se algum número foi digitado
        if (quantidade > 0) {

            double media = (double) soma / quantidade;

            System.out.println("\nMédia: " + media);
            System.out.println("Maior valor: " + maior);
            System.out.println("Menor valor: " + menor);

        } else {
            System.out.println("Nenhum número válido foi digitado.");
        }

        sc.close();
    }
}
