package ExerciciosEscola;
public class mecanico {
    public static void main(String[] args) {
        Carro cl = new Carro();
        cl.modelo = "Fusca";
        cl.ano = 1972;
        cl.cor = "Arul";

        cl.buzinar();
        cl.exibirInfo();

    }
}