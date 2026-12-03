package EX01;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Beatriz", 30, 1.7);
        Pessoa pessoa2 = new Pessoa("Aline", 27, 1.55);
        System.out.println(pessoa1.getNome());
        System.out.println(pessoa1.getIdade());
        System.out.println(pessoa1.getAltura());
        System.out.println("*******************************");
        System.out.println(pessoa2.getNome());
        System.out.println(pessoa2.getIdade());
        System.out.println(pessoa2.getAltura());
    }
}
