import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.println("===== CADASTRO DE LIVROS =====");

        Livro livro1 = new Livro();
        System.out.println("Livro 1:");
        System.out.print("Título: ");
        livro1.titulo = scanner.nextLine();
        System.out.print("Autor: ");
        livro1.autor = scanner.nextLine();
        System.out.print("Ano de publicação: ");
        livro1.anoPublicacao = scanner.nextInt();
        System.out.print("Quantidade de exemplares: ");
        livro1.exemplaresDisponiveis = scanner.nextInt();
        scanner.nextLine(); 

        Livro livro2 = new Livro();
        System.out.println("\nLivro 2:");
        System.out.print("Título: ");
        livro2.titulo = scanner.nextLine();
        System.out.print("Autor: ");
        livro2.autor = scanner.nextLine();
        System.out.print("Ano de publicação: ");
        livro2.anoPublicacao = scanner.nextInt();
        System.out.print("Quantidade de exemplares: ");
        livro2.exemplaresDisponiveis = scanner.nextInt();
        scanner.nextLine();

        Livro livro3 = new Livro();
        System.out.println("\nLivro 3:");
        System.out.print("Título: ");
        livro3.titulo = scanner.nextLine();
        System.out.print("Autor: ");
        livro3.autor = scanner.nextLine();
        System.out.print("Ano de publicação: ");
        livro3.anoPublicacao = scanner.nextInt();
        System.out.print("Quantidade de exemplares: ");
        livro3.exemplaresDisponiveis = scanner.nextInt();
        scanner.nextLine();

        
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1 - Consultar livros");
            System.out.println("2 - Registrar empréstimo");
            System.out.println("3 - Registrar devolução");
            System.out.println("4 - Consultar disponibilidade");
            System.out.println("5 - Consultar total de exemplares");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            if (opcao == 1) {
                
                System.out.println("\n===== CONSULTA DE LIVROS =====");
                livro1.exibirDados();
                livro2.exibirDados();
                livro3.exibirDados();

            } else if (opcao == 2) {
                
                System.out.print("Selecione o livro (1, 2 ou 3): ");
                int selecao = scanner.nextInt();
                System.out.print("Quantidade para empréstimo: ");
                int quantidade = scanner.nextInt();

                if (selecao == 1) {
                    livro1.emprestar(quantidade);
                } else if (selecao == 2) {
                    livro2.emprestar(quantidade);
                } else if (selecao == 3) {
                    livro3.emprestar(quantidade);
                } else {
                    System.out.println("Livro inválido.");
                }

            } else if (opcao == 3) {
                
                System.out.print("Selecione o livro (1, 2 ou 3): ");
                int selecao = scanner.nextInt();
                System.out.print("Quantidade para devolução: ");
                int quantidade = scanner.nextInt();

                if (selecao == 1) {
                    livro1.devolver(quantidade);
                } else if (selecao == 2) {
                    livro2.devolver(quantidade);
                } else if (selecao == 3) {
                    livro3.devolver(quantidade);
                } else {
                    System.out.println("Livro inválido.");
                }

            } else if (opcao == 4) {
                
                System.out.print("Selecione o livro (1, 2 ou 3): ");
                int selecao = scanner.nextInt();

                Livro livroSelecionado = null;
                if (selecao == 1) {
                    livroSelecionado = livro1;
                } else if (selecao == 2) {
                    livroSelecionado = livro2;
                } else if (selecao == 3) {
                    livroSelecionado = livro3;
                }

                if (livroSelecionado != null) {
                    
                    if (livroSelecionado.possuiExemplares()) {
                        System.out.println("O livro \"" + livroSelecionado.titulo + "\" possui exemplares disponíveis.");
                    } else {
                        System.out.println("O livro \"" + livroSelecionado.titulo + "\" NÃO possui exemplares disponíveis.");
                    }

                    
                    if (livroSelecionado.estaComPoucosExemplares()) {
                        System.out.println("⚠ ALERTA: este livro possui menos de 2 exemplares disponíveis!");
                    }
                } else {
                    System.out.println("Livro inválido.");
                }

            } else if (opcao == 5) {
                
                int total = livro1.obterQuantidadeDisponivel()
                          + livro2.obterQuantidadeDisponivel()
                          + livro3.obterQuantidadeDisponivel();

                System.out.println("\n===== TOTAL DE EXEMPLARES =====");
                System.out.println("Total de exemplares disponíveis na biblioteca: " + total);

            } else if (opcao == 0) {
                System.out.println("Encerrando o sistema. Até logo!");

            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }
}