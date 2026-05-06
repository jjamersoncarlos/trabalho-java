import java.util.*;

public class Questao4 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("digite sua idade");
        int idade = leitor.nextInt();
        leitor.nextLine();

        if (idade >= 18) {
            System.out.println("maior de idade");
        } else {
            System.out.println("menor de idade");

        }

        leitor.close();

    }

}
