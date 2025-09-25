package ExerciciosEscola;

public class Main {
    public static void main(String[] args) {
        Pessoa1 p1 = new Pessoa1("João");
        Aluno a1 = new Aluno("Maria", "Informática");
        Professor prof1 = new Professor("Carlos", "Matemática");

        // polimorfismo
        Pessoa1[] pessoas = { p1, a1, prof1 };

        for (Pessoa1 p : pessoas) {
            System.out.println(p.apresentar());
        }
    }
}