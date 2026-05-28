import java.util.*;
     public class Questao20 {
       public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Double> produtos = new HashMap<>();

        while (true) {
        System.out.println("\nMenu");
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Consultar produto");
        System.out.println("0 - sair");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 0) 
            break;

        switch (choice) {
            case 1:
                System.out.println("\nInserir o nome do produto: ");
                    String itemName = scanner.nextLine();

                    System.out.println("Inserir o valor do produto: ");
                    double valor = scanner.nextDouble();

                    produtos.put(itemName, valor);

                    case 2: 
                    for(String key: produtos.keySet()) {
                        System.out.println("\nNome do produto: " + key + ", valor do produto: R$ " +                                                           produtos.get(key));
                    }
                break;                       
            default:             
                break;     
        }
        }
       }
     }