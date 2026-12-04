package EX04;

public class Circulo {

    private String cor;
    private double raio;


    //consultor, o q vou consultar
    public Circulo(String cor, double raio) {
        this.cor = cor;
        this.raio = raio;
    }

    //metodo de acesso no main GET VER, retorna sempre alguma coisa, normalmente o que foi definido
    public String getCor() {
        return this.cor;
    }

    //controle passa para o nosso lado SET MODIFICAR
    public void setCor(String cor) {
        this.cor = cor;
    }

    public double carcularArea() {
        return 3.14 * this.raio * this.raio;//retorna esse valor
    }

    public double carcularPerimetro() {
        return 3.14 * 3.14 * this.raio;
    }
}
