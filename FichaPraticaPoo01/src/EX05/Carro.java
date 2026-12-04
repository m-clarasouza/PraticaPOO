package EX05;

//marca, modelo, cor e ano de fabrico
public class Carro {
    private String marca;
    private String modelo;
    private String cor;
    private int anoF;


    public Carro(String marca, String modelo, String cor, int anoF) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.anoF = anoF;
    }

    public void ligar() {
        System.out.println("O " + this.marca + " " + this.modelo + " " + this.cor + " " + this.anoF + " está ligado.");
    }
}
