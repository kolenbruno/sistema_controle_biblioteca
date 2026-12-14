public class Livro {

    
    String titulo;
    String autor;
    int anoPublicacao;
    int exemplaresDisponiveis;

    
    public void exibirDados() {
        System.out.println("Livro: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano: " + anoPublicacao);
        System.out.println("Disponíveis: " + exemplaresDisponiveis);
        System.out.println("------------------------------");
    }

    
    public void emprestar(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Erro: a quantidade para empréstimo deve ser maior que zero.");
        } else if (quantidade > exemplaresDisponiveis) {
            System.out.println("Erro: não há exemplares suficientes. Disponível: " + exemplaresDisponiveis);
        } else {
            exemplaresDisponiveis = exemplaresDisponiveis - quantidade;
            System.out.println("Empréstimo realizado com sucesso!");
        }
    }

    
    public void devolver(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Erro: a quantidade para devolução deve ser maior que zero.");
        } else {
            exemplaresDisponiveis = exemplaresDisponiveis + quantidade;
            System.out.println("Devolução registrada com sucesso!");
        }
    }

    
    public boolean possuiExemplares() {
        return exemplaresDisponiveis > 0;
    }

    
    public int obterQuantidadeDisponivel() {
        return exemplaresDisponiveis;
    }

    
    public boolean estaComPoucosExemplares() {
        return exemplaresDisponiveis < 2;
    }
}