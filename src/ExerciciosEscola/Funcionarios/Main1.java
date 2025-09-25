package ExerciciosEscola.Funcionarios;

public class Main1 {
    public static void main(String[] args) {
        // Funcionário comum
        FuncionarioComum f1 = new FuncionarioComum("Ronaldão faxineiro", 3000);

        // Gerente
        Gerente g1 = new Gerente("Ricardão supervisor", 6000, 1000);

        // Vendedor
        Vendedor v1 = new Vendedor("Carlão atendente", 2000, 25000, 0.10);

        // Exibindo os dados
        f1.exibirDados();
        g1.exibirDados();
        v1.exibirDados();
    }
}