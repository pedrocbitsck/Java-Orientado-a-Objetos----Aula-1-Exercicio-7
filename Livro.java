package Exercicio_7;
public class Livro {
    
    String titulo;
    String autor;
    int anoPublicacao;
    boolean disponivel;
    
    void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Livro emprestado com sucesso.");
        } else {
            System.out.println("Livro indisponível para empréstimo.");
        }
    }
    
    void devolver() {
        if (!disponivel) {
            disponivel = true;
            System.out.println("Livro devolvido. Obrigado!");
        } else {
            System.out.println("O livro já está disponível.");
        }
    }
}
