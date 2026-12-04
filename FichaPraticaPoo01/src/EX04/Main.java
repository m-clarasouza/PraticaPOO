package EX04;
//onde tudo acontece
public class Main {
    public static void main(String[] args) {

        Circulo c1= new Circulo("Rosa",10);
        Circulo c2 = new Circulo("Roxo",40);

        System.out.println(" ");

        // informações c1
        System.out.println("Área C1: " + c1.carcularArea());
        System.out.println("Perímetro C1: " + c1.carcularPerimetro());

        //informações c2
        System.out.println("\nÁrea C2: "+c2.carcularArea());
        System.out.println("Perímetro C2: " + c2.carcularPerimetro());

        System.out.println("\n******* IMPRESSÃO *******");

        //> perimetro
        if (c1.carcularPerimetro()> c2.carcularPerimetro()){
            System.out.println("Maior perímetro: " + c1.carcularPerimetro());
        } else if (c1.carcularPerimetro()< c2.carcularPerimetro()) {
            System.out.println("Maior perímetro: " + c2.carcularPerimetro());
        }else {
            System.out.println("Não foi encontrado o resultado que procura.");
        }

        //< area
        if (c1.carcularArea()> c2.carcularArea()){
            System.out.println("Maior Área: " + c1.carcularArea());
        } else if (c1.carcularArea()< c2.carcularArea()) {
            System.out.println("Maior Área: " + c2.carcularArea());
        }else {
            System.out.println("Não foi encontrado o resultado que procura.");
        }
    }
    }

