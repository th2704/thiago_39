package ExerciciosEscola.Funcionarios;

public class Vendedor extends Funcionario {
    double totalVendas;
    double percentualComissao;

    public Vendedor(String nome, double salarioBase, double totalVendas, double percentualComissao) {
        super(nome, salarioBase);
        this.totalVendas = totalVendas;
        this.percentualComissao = percentualComissao;
    }

    @Override
    public double calcularSalarioFinal() {
        return salarioBase + (totalVendas * percentualComissao);
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: Vendedor");
        System.out.println("Salário Final: R$ " + calcularSalarioFinal());
    }
}
