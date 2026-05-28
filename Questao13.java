import java.util.*;
public class Questao13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> numeros = new ArrayList<>();

        for (int i = 0; i < 5; i++); {
            System.out.println("Digite um numero: ");
            numeros.add(sc.nextInt());
        }

        for (int i = 0; i < 5; i++); {
            System.out.println("Digite um numero: ");
            numeros.add(sc.nextInt());
        }

        for (int i = 0; i < 5; i++); {
            System.out.println("Digite um numero: ");
            numeros.add(sc.nextInt());
        }

        for (int i = 0; i < 5; i++); {
            System.out.println("Digite um numero: ");
            numeros.add(sc.nextInt());
        }

        for (int i = 0; i < 5; i++); {
            System.out.println("Digite um numero: ");
            numeros.add(sc.nextInt());
        }

        for (int i = 0; i < numeros.size(); i++) {

          if (numeros.get(i) < 0) {
              numeros.remove(i);

              i--;
          }
        }

        System.out.println("\nNumeros restantes: ");
        System.out.println(numeros);

        sc.close();
    }
}
