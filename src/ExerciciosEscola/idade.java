package ExerciciosEscola;
import java.util.Scanner;
public class idade {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int ANO_ATUAL = 2025;

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite seu ano de nascimento: ");
        int anoNascimento = scanner.nextInt();

        int idade = ANO_ATUAL - anoNascimento;

        System.out.println("Olá, " + nome + "! Você tem " + idade + " anos.");

        scanner.close();
    }
}
