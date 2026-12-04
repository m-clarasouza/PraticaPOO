package EX07;

public class Aluno {
    //nome, idade, email, curso e média.

    private String nome;
    private int idade;
    private String email;
    private String curso;
    private double media;

    public Aluno(String nome, int idade, String email, String curso, double media) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.curso = curso;
        this.media = media;
    }

    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public String getEmail() {
        return this.email;
    }

    public String getCurso() {
        return this.curso;
    }

    public double getMedia() {
        return this.media;
    }

    //curso e para a média
    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void setMedia(int media) {
        this.media = media;
    }

    public void felizAnv() {
        this.idade++;
    }

    public void exibirDetalhes() {
        System.out.println("\n***********************************************************************");
        System.out.println("O aluno(a) " + this.nome + " com a idade " + this.idade);
        System.out.println("Com o email " + this.email + " cursa nesta instituição " + this.curso);
        System.out.println("Média de: " + this.media);
        System.out.println("*************************************************************************");
    }

    public boolean situacaoAprovacao() {
        if (media >= 9.5) {
            System.out.println("Aprovado.");
        } else {
            System.out.println("Reprovado.");
        }
        return false;
    }
}
