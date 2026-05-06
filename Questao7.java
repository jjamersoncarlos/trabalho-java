import java.util.*;

public class Questao7 {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite seu numero");
        int N = leitor.nextInt();
        leitor.nextLine();
        
        int soma=0;

        for (int i = 1; i <= N; i++) {
            soma +=i;
        }

        System.out.println("soma dos numeros de 1 a " +N+"=" + soma);

        leitor.close();

    }

}
