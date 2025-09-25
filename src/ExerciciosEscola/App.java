package ExerciciosEscola;
public class App {
    public static void main(String[]args){
    Pessoa p1 = new Pessoa("Larissa", 15);
    Pessoa p2 = new Pessoa("", -5);
    p1.apresentar();
    p2.apresentar();
    p1.aniversario();
    p1.apresentar();
    }
}