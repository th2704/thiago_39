package ExerciciosEscola;

public class Aluno extends Pessoa1 {
    private String curso;

    public Aluno(String nome, String curso) {
        super(nome); 
        this.curso = curso;
    }

    @Override
    public String apresentar() {
        return "Olá, eu sou o aluno " + getNome() + " do curso de " + curso;
    }
}