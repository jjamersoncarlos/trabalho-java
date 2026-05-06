import java.util.*;

public class Questao5 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("digite sua nota");
        int nota1 = leitor.nextInt();
        leitor.nextLine();

        int nota2 = leitor.nextInt();
        leitor.nextLine();

        int nota3 = leitor.nextInt();
        leitor.nextLine();

        int soma = nota1 + nota2 + nota3;

        int media = soma / 3;

        if (media >= 7) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");

        }

        leitor.close();

    }

}
