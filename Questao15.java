import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Questao15 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numeros = new ArrayList<>();
        HashMap<Integer, Integer> contagem = new HashMap<>();

        System.out.print("Quantos números deseja digitar? ");
        int quantidade = sc.nextInt();

        // Leitura dos números
        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite um número: ");
            int numero = sc.nextInt();

            numeros.add(numero);

            // Conta quantas vezes o número aparece
            if (contagem.containsKey(numero)) {
                contagem.put(numero, contagem.get(numero) + 1);
            } else {
                contagem.put(numero, 1);
            }
        }

        // Exibição do resultado
        System.out.println("\nQuantidade de ocorrências:");

        for (Map.Entry<Integer, Integer> entrada : contagem.entrySet()) {
            System.out.println(
                entrada.getKey() + " aparece " +
                entrada.getValue() + " vez(es)"
            );
        }

        sc.close();
    }
}