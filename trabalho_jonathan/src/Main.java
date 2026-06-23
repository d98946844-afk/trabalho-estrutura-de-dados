import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArvoreLivros arvore = new ArvoreLivros();

        arvore.inserir(new Livro("Clean Code", "Robert Martin", 2008));
        arvore.inserir(new Livro("Java Como Programar", "Deitel", 2017));
        arvore.inserir(new Livro("O Senhor dos Aneis", "Tolkien", 1954));
        arvore.inserir(new Livro("Percy Jackson", "Rick Riordan", 2005));
        arvore.inserir(new Livro("Pai Rico Pai Pobre", "Robert Kiyosaki", 1997));
        arvore.inserir(new Livro("Harry Potter", "J. K. Rowling", 1997));
        arvore.inserir(new Livro("O Codigo Da Vinci", "Dan Brown", 2003));
        arvore.inserir(new Livro("Entendendo Algoritmos", "Aditya Bhargava", 2017));

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== CATALOGO DE LIVROS =====");
            System.out.println("1 - Inserir livro");
            System.out.println("2 - Buscar por titulo");
            System.out.println("3 - Remover livro");
            System.out.println("4 - Exibir em ordem");
            System.out.println("5 - Exibir pre-ordem");
            System.out.println("6 - Exibir pos-ordem");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {

                System.out.print("Titulo: ");
                String titulo = sc.nextLine();

                System.out.print("Autor: ");
                String autor = sc.nextLine();

                System.out.print("Ano: ");
                int ano = sc.nextInt();
                sc.nextLine();

                Livro livro = new Livro(titulo, autor, ano);
                arvore.inserir(livro);

                System.out.println("Livro inserido com sucesso!");

            } else if (opcao == 2) {

                System.out.print("Digite o titulo: ");
                String titulo = sc.nextLine();

                Livro livro = arvore.buscar(titulo);

                if (livro != null) {
                    System.out.println("Livro encontrado:");
                    System.out.println(livro);
                } else {
                    System.out.println("Livro nao encontrado.");
                }

            } else if (opcao == 3) {

                System.out.print("Digite o titulo do livro que deseja remover: ");
                String titulo = sc.nextLine();

                arvore.remover(titulo);

                System.out.println("Operacao realizada.");

            } else if (opcao == 4) {

                System.out.println("\n--- EM ORDEM ---");
                arvore.emOrdem();

            } else if (opcao == 5) {

                System.out.println("\n--- PRE ORDEM ---");
                arvore.preOrdem();

            } else if (opcao == 6) {

                System.out.println("\n--- POS ORDEM ---");
                arvore.posOrdem();

            } else if (opcao == 0) {

                System.out.println("Programa encerrado.");

            } else {

                System.out.println("Opcao invalida.");

            }
        }

        sc.close();
    }
}