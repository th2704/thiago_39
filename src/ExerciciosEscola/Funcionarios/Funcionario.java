package ExerciciosEscola.Funcionarios;

public class Funcionario {
    String nome;
    double salarioBase;

    public Funcionario(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    // Método genérico (vai ser sobrescrito nas subclasses)
    public double calcularSalarioFinal() {
        return salarioBase;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário Final: R$ " + calcularSalarioFinal());
    }
}
