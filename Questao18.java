import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Questao18 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, Double> alunos = new HashMap<>();

        System.out.print("Quantos alunos deseja cadastrar? ");
        int quantidade = sc.nextInt();
        sc.nextLine(); 

        for (int i = 0; i < quantidade; i++) {

            System.out.print("Digite o nome do aluno: ");
            String nome = sc.nextLine();

            System.out.print("Digite a nota do aluno: ");
            double nota = sc.nextDouble();
            sc.nextLine(); 

            alunos.put(nome, nota);
        }

        System.out.println("\nAlunos e suas notas:");

        for (Map.Entry<String, Double> aluno : alunos.entrySet()) {
            System.out.println(aluno.getKey() + " -> " + aluno.getValue());
        }

        sc.close();
    }
}