package EX10;

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria("PT50 0022 2233","Clara");
        ContaBancaria conta2 = new ContaBancaria("PT50 2233 5566","Beatriz");
        ContaBancaria conta3 = new ContaBancaria("PT50 8855 3332 4457","Aline");

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();

        System.out.println("*****************************************************");

        conta1.depositar(100);
        conta2.depositar(200);

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();

        System.out.println("*****************************************************");

        conta1.tranferencia(conta3,150);
        conta2.tranferencia(conta3,3.5);

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();

        System.out.println("*****************************************************");

        conta1.levantar(20);
        conta3.levantar(10);

        conta1.exibirDetalhes();
        conta2.exibirDetalhes();
        conta3.exibirDetalhes();
        System.out.println("*****************************************************");
    }
}
