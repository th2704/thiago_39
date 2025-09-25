package ExerciciosEscola;
public class produto {
    public String nome;

    private double preco;

    protected int quantidadeEstoque;

    public produto(String nome,double preco, int quantidadeEstoque){
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;

    }
    

    public double getPreco() {
        return preco;

    }

    public void setPreco(double preco){
        if(preco >= 0){
            this.preco = preco;
        } else{
            System.out.println("Preço não pode ser negativo");
        }
    }

    public int getQuantidadeEstoque(){
        return quantidadeEstoque;
    }


    public void setQuantidadeEstoque(int quantidadeEstoque) {
        if(quantidadeEstoque >= 0){
            this.quantidadeEstoque = quantidadeEstoque;
        } else{
            System.out.println("Quantidade em estoque não pode ser negativa");
        }
        
    }

}