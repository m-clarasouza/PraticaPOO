package EX07;

public class Main {
    public static void main(String[] args) {

        Aluno aluno1=new Aluno("Aline",27,"aline@gmail.com","Turismo",15);
        Aluno aluno2= new Aluno("Beatriz",30,"bea@gmail.com","Artes",7.5);

        aluno1.exibirDetalhes();
        aluno1.situacaoAprovacao();

        aluno2.exibirDetalhes();
        aluno2.situacaoAprovacao();
    }
}
