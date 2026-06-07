
import java.util.Scanner;
public class Main {
    //Matrizes com capacidade maxima de 300, podendo aumentar conforme o número de produtos!!!!!
    static String[] nome = new String[300];
    static String[] marca = new String[300];
    static String[] categoria = new String[300];
    static double[] preco = new double[300];
    static int[] quantidade = new int[300];
    static int total = 0;
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        while (true) {
            exibirMenu();
            int opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    atualizar();
                    break;
                case 4:
                    System.out.println("Sistema encerrado...");
                    return;
                default:
                    System.out.println("Opção inválida!!");
                    break;
            }
        }
    }
    public static void exibirMenu() {
        System.out.println("\n=====>OPÇÕES DO ESTOQUE<=====");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar");
        System.out.println("3 - Atualizar");
        System.out.println("4 - Sair");
        System.out.print("Escolha sua opção: ");
    }
    public static void cadastrar() {
        System.out.println("Informe o tipo do produto: ");
        nome[total] = sc.nextLine();
        System.out.println("Informe também a marca do produto:");
        marca[total] = sc.nextLine();
        System.out.println("Informe a quantidade do produto: ");
        quantidade[total] = sc.nextInt();
        sc.nextLine();
        cadastrarPreco(total);
        cadastrarCategoria(total);
        System.out.println("Seu produto foi cadastrado com sucesso! ID: " + total);
        total++;
    }
    public static void cadastrarPreco(int index){
        System.out.println("Informe o valor do produto: ");
        preco[index] = sc.nextDouble();
        sc.nextLine(); //serve para limpar o buffer..
    }
    public static void cadastrarCategoria(int index){
        System.out.println("Informe o tipo do produto de acordo com as opções abaixo: ");
        System.out.println("1 - Alimentos");
        System.out.println("2 - Eletrônicos");
        System.out.println("3 - Vestuário");
        System.out.println("4 - Móveis");
        System.out.println("5 - Esportes");
        System.out.println("6 - Farmácia");
        System.out.println("7 - Papelaria");
        System.out.println("8 - Outros..");
        int op = sc.nextInt();
        sc.nextLine();
        switch (op){
            case 1: categoria[index] = "Alimentos"; break;
            case 2 : categoria[index] = "Eletrônicos"; break;
            case 3: categoria[index] = "Vestuário"; break;
            case 4: categoria[index] = "Móveis"; break;
            case 5: categoria[index] = "Esportes"; break;
            case 6: categoria[index] = "Farmácia"; break;
            case 7: categoria[index] = "Papelaria"; break;
            case 8: categoria[index] = "Outros"; break;
        }
    }
    public static void listar() {
        if (total == 0) {
            System.out.println("O estoque se encontra vazio!");
            return;
        }
        System.out.println("\n--- ITENS NO ESTOQUE ---");
        for (int i = 0; i < total; i++) {
            System.out.println("ID: " + i + " | " + nome[i] + " (" + marca[i] + ")" +
                    " | Categoria: " + categoria[i] +
                    " | Qtd: " + quantidade[i] + " un" +
                    " | Preço: R$ " + String.format("%.2f", preco[i]));
        }
    }
    public static void atualizar() {
        System.out.println("Informe o ID do produto:");
        int id = sc.nextInt();
        sc.nextLine();
        if (id < 0 || id >= total) {
            System.out.println("ID inválido!");
            return;
        }
        System.out.print("Nova quantidade para " + nome[id] + ": ");
        quantidade[id] = sc.nextInt();
        sc.nextLine();
        System.out.println("Nova marca para: " + nome[id] + "atual: " + marca[id] + "atual: " + quantidade[id]);
        marca[id] = sc.nextLine();
        System.out.println("Se houver alguma mudança no preço, digite o valor atualizado: " + nome[id] + " (atual: R$ " + String.format("%.2f", preco[id]) + "): R$ ");
        preco[id] = sc.nextDouble();
        sc.nextLine();
        System.out.println("Estoque atualizado!");
    }
}