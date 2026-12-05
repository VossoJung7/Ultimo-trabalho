
public class ItemPedido {
    private Produto produto;
    private int quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public double calcularSubtotal() {
        return produto.getPreco() * quantidade;
    }

    public void exibir() {
        System.out.printf(
                "%s | Quantidade: %d | Subtotal: R$ %.2f%n",
                produto.getNome(),
                quantidade,
                calcularSubtotal()
        );
    }
}
