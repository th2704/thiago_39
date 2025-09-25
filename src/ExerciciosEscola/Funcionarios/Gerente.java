package ExerciciosEscola.Funcionarios;

public class Gerente extends Funcionario {
    double bonusMensal;

    public Gerente(String nome, double salarioBase, double bonusMensal) {
        super(nome, salarioBase);
        this.bonusMensal = bonusMensal;
    }

    @Override
    public double calcularSalarioFinal() {
        return salarioBase + bonusMensal;
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: Gerente");
        System.out.println("Salário Final: R$ " + calcularSalarioFinal());
    }
}
