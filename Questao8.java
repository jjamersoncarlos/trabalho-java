import java.util.*;

public class Questao8 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        int soma = 0;
        for (int i = 1; i <= 10; i++) {
            soma = i; // falta o sinal de + antes do sinal de = entre a soma e o "i"
        }

        soma = 0;
        for (int i = 1; i <= 10; i++) {
            soma+=i;
        }

        System.out.println(soma);

        leitor.close();
    }

}
