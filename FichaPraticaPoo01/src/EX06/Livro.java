package EX06;

// título, autor, categoria, número de páginas e ISBN
public class Livro {

    private String titulo;
    private String autor;
    private String categoria;
    private int numeroP;
    private String isbn;   //número meramente informativo, pode ficar armazanedo em uma variavel String

    public Livro(String titulo, String autor, String categoria, int numeroP, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.numeroP = numeroP;
        this.isbn = isbn;
    }

    public void exibirDetalhes() {
        System.out.println("\n**********************************************************");
        System.out.println(this.titulo + " | " + this.autor + " | " + this.categoria);
        System.out.println("Número de página: " + this.numeroP+" | ISBN "+  this.isbn);
        System.out.println("**********************************************************");
    }

}
