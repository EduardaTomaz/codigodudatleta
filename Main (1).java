import java.util.Scanner;


class Atleta {
    String nome;
    int medalhas;

    
    public Atleta(String nome, int medalhas) {
        this.nome = nome;
        this.medalhas = medalhas;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        int numeroDeAtletas = 5;
        Atleta[] atletas = new Atleta[numeroDeAtletas];

        System.out.println("--- Cadastro de Atletas ---");
        System.out.println("Por favor, insira os dados de " + numeroDeAtletas + " atletas.");

        
        for (int i = 0; i < numeroDeAtletas; i++) {
            System.out.println("\nAtleta #" + (i + 1));
            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();

            System.out.print("Digite a quantidade de medalhas: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                scanner.next(); 
                System.out.print("Digite a quantidade de medalhas: ");
            }
            int medalhas = scanner.nextInt();
            scanner.nextLine(); 

           
            atletas[i] = new Atleta(nome, medalhas);
        }

        System.out.println("\n--- Atletas com Mais de 5 Medalhas ---");
        
        for (int i = 0; i < atletas.length; i++) {
            if (atletas[i].medalhas > 5) {
                System.out.println("Nome: " + atletas[i].nome + " | Medalhas: " + atletas[i].medalhas);
            }
        }

        
        int somaMedalhas = 0;
        
        int i = 0;
        while (i < atletas.length) {
            somaMedalhas += atletas[i].medalhas;
            i++;
        }

        double mediaMedalhas = (double) somaMedalhas / atletas.length;
        System.out.println("\n--- Média de Medalhas ---");
        System.out.printf("A média de medalhas de todos os atletas é: %.2f%n", mediaMedalhas);

        scanner.close();
    }
}