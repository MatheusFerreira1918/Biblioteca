import java.util.Scanner;

public class Biblioteca {

    // Classe Livro
    static class Livro {
        private String titulo;
        private String autor;
        private int anoPublicacao;
        private double preco;
        private boolean disponivel;

        public Livro(String titulo, String autor, int anoPublicacao, double preco) {
            this.titulo = titulo;
            this.autor = autor;
            this.anoPublicacao = anoPublicacao;
            this.preco = preco;
            this.disponivel = true;
        }

        public String getTitulo() { return titulo; }
        public String getAutor() { return autor; }
        public int getAnoPublicacao() { return anoPublicacao; }
        public double getPreco() { return preco; }
        public boolean isDisponivel() { return disponivel; }

        public void setTitulo(String titulo) {
            if (titulo != null && !titulo.trim().isEmpty()) {
                this.titulo = titulo;
            }
        }

        public void setPreco(double preco) {
            if (preco >= 0) {
                this.preco = preco;
            }
        }

        public void emprestar() {
            if (disponivel) {
                disponivel = false;
                System.out.println("Livro '" + titulo + "' emprestado com sucesso!");
            } else {
                System.out.println("Livro '" + titulo + "' não está disponível.");
            }
        }

        public void devolver() {
            disponivel = true;
            System.out.println("Livro '" + titulo + "' devolvido com sucesso!");
        }

        public int obterIdade(int anoAtual) {
            return anoAtual - anoPublicacao;
        }

        public void aplicarDesconto(double percentual) {
            if (percentual > 0 && percentual <= 100) {
                preco = preco * (1 - percentual / 100);
                System.out.println("Desconto aplicado! Novo preço: R$ " + preco);
            }
        }
    }

    // Classe GerenciadorBiblioteca
    static class GerenciadorBiblioteca {
        private Livro[] livros;
        private int quantidadeLivros;
        private static final int CAPACIDADE_MAXIMA = 10;

        public GerenciadorBiblioteca() {
            livros = new Livro[CAPACIDADE_MAXIMA];
            quantidadeLivros = 0;
        }

        public boolean adicionarLivro(Livro livro) {
            if (quantidadeLivros < CAPACIDADE_MAXIMA && livro != null) {
                livros[quantidadeLivros] = livro;
                quantidadeLivros++;
                System.out.println("Livro '" + livro.getTitulo() + "' adicionado à biblioteca!");
                return true;
            } else {
                System.out.println("Não foi possível adicionar o livro. Biblioteca cheia ou livro inválido.");
                return false;
            }
        }

        public Livro buscarLivroPorTitulo(String titulo) {
            for (int i = 0; i < quantidadeLivros; i++) {
                if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                    return livros[i];
                }
            }
            return null;
        }

        public void listarLivrosDisponiveis() {
            System.out.println("=== LIVROS DISPONÍVEIS ===");
            boolean encontrouDisponivel = false;
            for (int i = 0; i < quantidadeLivros; i++) {
                if (livros[i].isDisponivel()) {
                    System.out.println("- " + livros[i].getTitulo() +
                            " por " + livros[i].getAutor() +
                            " (R$ " + livros[i].getPreco() + ")");
                    encontrouDisponivel = true;
                }
            }
            if (!encontrouDisponivel) {
                System.out.println("Nenhum livro disponível no momento.");
            }
        }

        public double calcularValorTotal() {
            double valorTotal = 0.0;
            for (int i = 0; i < quantidadeLivros; i++) {
                valorTotal += livros[i].getPreco();
            }
            return valorTotal;
        }

        public int getQuantidadeLivros() {
            return quantidadeLivros;
        }
    }

    // Método main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorBiblioteca biblioteca = new GerenciadorBiblioteca();

        // Criando livros
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 1899, 45.00);
        Livro livro2 = new Livro("1984", "George Orwell", 1949, 60.00);
        Livro livro3 = new Livro("O Hobbit", "J.R.R. Tolkien", 1937, 55.50);

        // Adicionando livros à biblioteca
        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        System.out.println("\nListando livros disponíveis:");
        biblioteca.listarLivrosDisponiveis();

        System.out.println("\nEmprestando livro '1984':");
        Livro encontrado = biblioteca.buscarLivroPorTitulo("1984");
        if (encontrado != null) {
            encontrado.emprestar();
        }

        System.out.println("\nListando livros disponíveis após empréstimo:");
        biblioteca.listarLivrosDisponiveis();

        System.out.println("\nDevolvendo livro '1984':");
        if (encontrado != null) {
            encontrado.devolver();
        }

        System.out.println("\nListando livros disponíveis após devolução:");
        biblioteca.listarLivrosDisponiveis();

        System.out.println("\nValor total dos livros: R$ " + biblioteca.calcularValorTotal());

        scanner.close();
    }
}
