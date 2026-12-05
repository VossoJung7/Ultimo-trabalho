
import java.util.ArrayList;

public class Pedido {
    private int codigo;
    private Cliente cliente;
    private ArrayList<ItemPedido> itens;
    private boolean ativo;

    public Pedido(int codigo, Cliente cliente) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.ativo = true;
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public int getCodigo() {
        return codigo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }

    public void exibir() {
        System.out.println("\nPedido: " + codigo);
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("--------------------------");

        double total = 0;

        for (ItemPedido item : itens) {
            item.exibir();
            total += item.calcularSubtotal();
        }

        System.out.printf("TOTAL: R$ %.2f%n", total);
    }
}
