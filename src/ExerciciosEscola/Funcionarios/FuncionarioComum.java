package ExerciciosEscola.Funcionarios;

public class FuncionarioComum extends Funcionario {

    public FuncionarioComum(String nome, double salarioBase) {
        super(nome, salarioBase);
    }

    @Override
    public double calcularSalarioFinal() {
        return salarioBase; // Igual ao base
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: Funcionário Comum");
        System.out.println("Salário Final: R$ " + calcularSalarioFinal());
    }
}
