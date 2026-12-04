package EX10;

import java.util.EventListener;

public class ContaBancaria {
    private String iban;
    private  String titular;
    private double saldo=0;

    public ContaBancaria (String iban, String titular){
        this.iban=iban;
        this.titular=titular;
    }

    public String getIban() {
        return iban;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void depositar(double valorDep){
        System.out.println( valorDep+" € depositados na conta do/a: " + this.titular);
        this.saldo += valorDep;
    }

    public void levantar(double valorLev){
      if (valorLev<=this.saldo){
          System.out.println( valorLev+" € levantado na conta do/a: " + this.titular);
          this.saldo -= valorLev;
      }else {
          System.out.println("Saldo insuficiente na conta "+this.titular+", levantamento de "+valorLev+" foi recusado");
      }
    }
                             // chama valor, contaDestino é a q foi chamada ou seja variavel que estava dentro
    public void tranferencia(ContaBancaria contaDestino, double valor){
        if (this.saldo >= valor){
            System.out.println(+valor + "transferidos da conta " + this.titular + " para " + contaDestino.titular);
            this.saldo-=valor;
            contaDestino.saldo+=valor;
        } else {
            System.out.println("Saldo insuficiente para transferir " + valor + " € da conta do/a: " + this.titular + " para " + contaDestino.titular );
        }

    }

    public void exibirDetalhes() {
        System.out.println(this.iban + " | " + this.titular + " | Saldo: " + this.saldo + " €");
    }
}
