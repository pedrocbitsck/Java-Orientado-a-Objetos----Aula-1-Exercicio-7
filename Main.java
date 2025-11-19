package Exercicio_7;
public class Main {
        public static void main(String[] args) {
        Livro livro = new Livro();
        livro.titulo = "Livro X";
        livro.autor = "Autor Y";
        livro.anoPublicacao = 2020;
        livro.disponivel = true;
        livro.emprestar();
        livro.devolver();
   }
}