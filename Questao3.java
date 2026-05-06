import java.util.*;

public class Questao3 {

    public static void main(String[] args) {

    Scanner leitor = new Scanner(System.in);
    
    System.out.println("digite o valor a");
    int a = leitor.nextInt();
    leitor.nextLine();

    System.out.println("digite o valor b");
    int b = leitor.nextInt();
    leitor.nextLine();

    int soma = a + b;
    int subtracao = a - b;
    int multiplicacao = a * b;
    int divisao = a / b;
    
    System.out.println(soma);
    System.out.println(subtracao);
    System.out.println(multiplicacao);
    System.out.println(divisao);





    leitor.close();

     

    }

    
}
