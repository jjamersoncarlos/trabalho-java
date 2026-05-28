import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Questao16 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Estrutura que não permite valores repetidos
        Set<Integer> numeros = new HashSet<>();

        System.out.print("Quantos números deseja inserir? ");
        int quantidade = sc.nextInt();

        // Leitura dos números
        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite um número: ");
            int num = sc.nextInt();

            numeros.add(num); // adiciona apenas se for único
        }

        // Exibição dos valores únicos
        System.out.println("\nValores armazenados sem repetição:");

        for (Integer numero : numeros) {
            System.out.println(numero);
        }

        sc.close();
    }
}