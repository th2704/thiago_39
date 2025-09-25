package ExerciciosEscola;
public class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        if (nome == null || nome.isBlank()) {
            this.nome = "Sem nome";
        } else {
            this.nome = nome;
        }

        if (idade < 0) {
            System.out.println("Idade inválida. Definindo como 0.");
            this.idade = 0;
        } else {
            this.idade = idade;
        }
    }

    public void apresentar() {
        System.out.println("Olá, meu nome é " + nome + " e tenho " + idade + " anos.");
    }

    public void alterarNome(String novo) {
        if (novo != null && !novo.isBlank()) {
            this.nome = novo;
        }
    }

    public void aniversario() {
        this.idade++;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade >= 0) {
            this.idade = idade;
        } else {
            System.out.println("Idade inválida. Não foi alterada.");
        }
    }

    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("João", 25);
        p1.apresentar();

        p1.aniversario();
        p1.apresentar();

        p1.alterarNome("Carlos");
        p1.apresentar();

        Pessoa p2 = new Pessoa("", -5);
        p2.apresentar();
    }
}

