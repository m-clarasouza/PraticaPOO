package EX06;

public class Main {
    public static void main(String[] args) {

        Livro livro1 = new Livro("Thone of Glass","Sarah J.maas","Fantasia",350,"1234-1235-1236");
        Livro livro2=new Livro("É tempo de Morangos","Bruna Martiolli","Biografia",215,"2525-3693-2582");

        livro1.exibirDetalhes();
        livro2.exibirDetalhes();
    }
}
