package EX08;

public class Produto {
    //nome, preço e quantidade em stock

    private String nome;
    private double preco;
    private int quantidadeStock;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public double getQuantidadeStock() {
        return quantidadeStock;
    }

    public void setPreco(double preco){
        this.preco=preco;
    }

    public void adquirirStock(int quantidade){

        if (quantidade>0){
            quantidadeStock+=quantidade;
            System.out.println("Stock adquirido: " + nome + ". Stock atual: "+quantidadeStock);
        }else {
            System.out.println("A quantidade a adquirir deve ser positiva.");
        }
    }

    public void venderProduto(int quantidade){
        if (this.quantidadeStock <= 0){
            System.out.println("A quantidade a vender deve ser positiva.");
        }else if ( quantidadeStock >= quantidade){
            double total = preco * quantidade;
            quantidadeStock-=quantidade;

            System.out.println("Venda realizada com sucesso!");
            System.out.println("Produto: " + nome);
            System.out.println("Quantidade: " + quantidade);
            System.out.println("Total da compra: " + total + " €");
            System.out.println("Stock restante: " + quantidadeStock);

        }else {
            System.out.println("Stock indisponível para o produto " + nome);
            System.out.println("Stock disponível: " + quantidadeStock);
        }
    }

}
