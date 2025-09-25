package ExerciciosEscola;

public class Pessoa1 {
    private String nome;

    public Pessoa1(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String apresentar() {
        return "Olá, eu sou uma pessoa chamada " + nome;
    }
}