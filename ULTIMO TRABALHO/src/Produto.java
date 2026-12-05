
public class Produto {
    private int codigo;
    private String nome;
    private double preco;
    private int estoque;
    private boolean ativo;

    public Produto(int codigo, String nome, double preco, int estoque) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.ativo = true;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public void exibir() {
        System.out.printf(
                "Codigo: %d | Nome: %s | Preco: R$ %.2f | Estoque: %d%n",
                codigo, nome, preco, estoque
        );
    }
}
