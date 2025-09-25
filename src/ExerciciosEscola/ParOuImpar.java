package ExerciciosEscola;
import java.util.Scanner;
import java.util.Random;

public class ParOuImpar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite 1 se você será Ímpar ou 2 se você será Par:");
        int parImparp1 = entrada.nextInt();

        System.out.println("Escolha um número de 0 a 5");
        int numeroEscolhido = entrada.nextInt();

        Random rand = new Random();
        int numeroComputador = rand.nextInt(6);

        System.out.println("O computador escolheu o número: " + numeroComputador);

        int somaNmrs = (numeroEscolhido + numeroComputador);
        System.out.println("O resultado da soma foi: " + somaNmrs);

        boolean resultSoma = (somaNmrs % 2 == 0);

        if (resultSoma && parImparp1 == 2) {
            System.out.println("Você venceu!");
        } else if (!resultSoma && parImparp1 == 1) {
            System.out.println("Você venceu!");
        } else {
            System.out.println("O computador venceu!");
        }

        entrada.close();
    }
}