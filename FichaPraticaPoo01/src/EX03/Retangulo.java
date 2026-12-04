package EX03;

public class Retangulo {
   //variaveis de instancia (atributos)

    private String cor;
    private int largura;
    private int altura;

    //construtor
    public Retangulo(String cor, int largura, int altura){
        this.cor=cor;
        this.largura=largura;
        this.altura=altura;
    }

    //metodo de acesso (getters e setters)
    public String getCor(){
        return this.cor;
    }

    public void setCor(String cor){
        this.cor=cor;
    }

    //metodos normais

    public int calcularArea(){
        int area=this.largura*this.altura;
        return area;
    }

    public int calcularPerimetro(){
        int perimetro = this.largura + this.largura + this.altura + this.altura;
        return perimetro;
    }
}
