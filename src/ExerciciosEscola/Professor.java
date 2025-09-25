package ExerciciosEscola;

public class Professor extends Pessoa1 {
    private String disciplina;

    public Professor(String nome, String disciplina) {
        super(nome);
        this.disciplina = disciplina;
    }

    @Override
    public String apresentar() {
        return "Olá, eu sou o professor " + getNome() + " de " + disciplina;
    }
}