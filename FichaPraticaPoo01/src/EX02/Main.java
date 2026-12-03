
package EX02;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Edificio edificioSol = new Edificio("Edifico Sol", "Rua das Oliveiras", "Porto", "Cinza", 10, true);
        System.out.println(edificioSol.getNome());
        System.out.println(edificioSol.getRua());
        System.out.println(edificioSol.getCidade());
        System.out.println(edificioSol.getCorFachada());
        System.out.println("Andares: " + edificioSol.getAndares());
        edificioSol.setCorFachada("Verde");
        System.out.println("****************************");
        System.out.println(edificioSol.getNome());
        System.out.println(edificioSol.getRua());
        System.out.println(edificioSol.getCidade());
        System.out.println(edificioSol.getCorFachada());
        System.out.println("Andares: " + edificioSol.getAndares());
        if (edificioSol.getGaragem()) {
            System.out.println("Tem caragem");
        } else {
            System.out.println("Não tem garagem");
        }

    }
}
