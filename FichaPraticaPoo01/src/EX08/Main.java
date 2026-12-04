package EX08;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Livro", 20.5);
        Produto p2 = new Produto("Caderno", 10.5);
        Produto p3 = new Produto("Bola", 8);


        System.out.println("\n***** STOCK *****");
        p1.adquirirStock(10);
        p2.adquirirStock(5);
        p3.adquirirStock(8);

        System.out.println("\n***** COMPRA VÁLIDA *****");
        p1.venderProduto(2);

        System.out.println("\n***** COMPRA INVÁLIDA *****");
        p2.venderProduto(6);

        System.out.println("\n***** ALTERAÇÃO DE PREÇO *****");
        p3.setPreco(45.0);

        System.out.println("Novo preço: " + p3.getNome() + " " +p3.getPreco());

        System.out.println("\n***** NOVA COMPRA *****");
        p3.venderProduto(3);

        System.out.println("\n***** STOCK FINAL *****");
        System.out.println(p1.getNome() + ": " + p1.getQuantidadeStock());

        System.out.println(p2.getNome() + ": " + p2.getQuantidadeStock());

        System.out.println(p3.getNome() + ": " + p3.getQuantidadeStock());
    }
}
