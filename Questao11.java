public class Questao11 {
    public static int somarArray(int[] numeros) {
        
        int soma = 0;

        for(int i = 0; i < numeros.length; i++) {
           soma += numeros[i];
        }

        return soma;
    }

    public static void main(String[] args) {
        
        int[] numeros = {10, 20, 30, 40, 50};
   
        int resultado = somarArray(numeros);

        System.out.println("A soma dos elementos é: " + resultado);
    }
}
