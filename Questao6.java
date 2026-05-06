import java.util.*;

public class Questao6 {

    public static void main(String[] args) {
        
        Scanner leitor = new Scanner(System.in);

        System.out.println("digite seu numero");
            int N = leitor.nextInt();
            leitor.nextLine();

        for (int i = 1; i <= N; i++) {
            System.out.print(i+" ");
        }

        leitor.close();


    }

    
}
