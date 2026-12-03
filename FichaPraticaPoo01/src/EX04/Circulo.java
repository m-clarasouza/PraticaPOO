package EX04;

public class Circulo {

    private String cor;
    private double raio;


    //consultor
    public Circulo(String cor, double raio) {
        this.cor = cor;
        this.raio = raio;
    }

    public String getCor() {
        return this.cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public double carcularArea(){
        return 3.14*(this.raio*this.raio);//retorna esse valor
    }

    public double carcularPerimetro(){
        return 3.14*3.14*this.raio;
    }
}
