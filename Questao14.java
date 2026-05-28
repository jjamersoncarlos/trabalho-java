import java.util.*;

public class Questao14 {
    public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(10);
        numeros.add(20);
        numeros.add(30);
        numeros.add(20);
        numeros.add(30);

        ArrayList<Integer> unicos = new ArrayList<>();

        for (int i = 0; i < numeros.size(); i++) {
            int valor = numeros.get(i);

            boolean repetido = false;

            for (int j = 0; j < unicos.size(); j++) {

                if (valor == unicos.get(j)) {
                    repetido = true;
                    break;
                }
            }

            if(!repetido) {
                unicos.add(valor);
            }
        }

        System.out.println("Lista original: ");
        System.out.println(numeros);

        System.out.println("\nLista sem duplicatas: ");
        System.out.println(unicos);
    }

}
