
import java.util.ArrayList;
import java.util.Scanner;

public class Sistema {

    private ArrayList<Produto> produtos = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ArrayList<Pedido> pedidos = new ArrayList<>();

    private int proximoProduto = 1;
    private int proximoCliente = 1;
    private int proximoPedido = 1;

    private Scanner entrada = new Scanner(System.in);

    // LEITURA DE DADOS
    private int lerInt(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(entrada.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido!");
            }
        }
    }

    private double lerDouble(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);

                double valor = Double.parseDouble(
                        entrada.nextLine().replace(",", ".")
                );

                if (valor >= 0) {
                    return valor;
                }

                System.out.println("Valor negativo nao permitido!");

            } catch (NumberFormatException e) {
                System.out.println("Digite um valor valido!");
            }
        }
    }

    private String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = entrada.nextLine().trim();

            if (!texto.isEmpty()) {
                return texto;
            }

            System.out.println("Campo obrigatorio!");
        }
    }

    // BUSCAR PRODUTO
    private Produto buscarProduto(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo && p.isAtivo()) {
                return p;
            }
        }
        return null;
    }

    // BUSCAR CLIENTE
    private Cliente buscarCliente(int codigo) {
        for (Cliente c : clientes) {
            if (c.getCodigo() == codigo && c.isAtivo()) {
                return c;
            }
        }
        return null;
    }

    // CADASTRAR PRODUTO
    private void cadastrarProduto() {
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preco: ");
        int estoque = lerInt("Estoque: ");

        if (estoque < 0) {
            System.out.println("Estoque invalido!");
            return;
        }

        produtos.add(new Produto(
                proximoProduto++, nome, preco, estoque
        ));

        System.out.println("Produto cadastrado!");
    }

    // LISTAR PRODUTOS
    private void listarProdutos() {
        for (Produto p : produtos) {
            if (p.isAtivo()) {
                p.exibir();
            }
        }
    }

    // BUSCAR PRODUTO
    private void consultarProduto() {
        int codigo = lerInt("Codigo: ");
        Produto p = buscarProduto(codigo);

        if (p != null) {
            p.exibir();
        } else {
            System.out.println("Produto nao encontrado!");
        }
    }

    // ATUALIZAR PRODUTO
    private void atualizarProduto() {
        int codigo = lerInt("Codigo: ");
        Produto p = buscarProduto(codigo);

        if (p == null) {
            System.out.println("Produto nao encontrado!");
            return;
        }

        String nome = lerTexto("Novo nome: ");
        double preco = lerDouble("Novo preco: ");
        int estoque = lerInt("Novo estoque: ");

        if (estoque < 0) {
            System.out.println("Estoque invalido!");
            return;
        }

        p.setNome(nome);
        p.setPreco(preco);
        p.setEstoque(estoque);

        System.out.println("Produto atualizado!");
    }

    // REMOVER PRODUTO
    private void removerProduto() {
        int codigo = lerInt("Codigo: ");
        Produto p = buscarProduto(codigo);

        if (p != null) {
            p.setAtivo(false);
            System.out.println("Produto removido!");
        } else {
            System.out.println("Produto nao encontrado!");
        }
    }

    // MENU DE PRODUTOS
    private void menuProdutos() {
        int opcao;

        do {
            System.out.println("\n--- PRODUTOS ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Buscar");
            System.out.println("4 - Atualizar");
            System.out.println("5 - Remover");
            System.out.println("0 - Voltar");

            opcao = lerInt("Opcao: ");

            switch (opcao) {
                case 1: cadastrarProduto(); break;
                case 2: listarProdutos(); break;
                case 3: consultarProduto(); break;
                case 4: atualizarProduto(); break;
                case 5: removerProduto(); break;
                case 0: break;
                default: System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    // CADASTRAR CLIENTE
    private void cadastrarCliente() {
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");

        for (Cliente c : clientes) {
            if (c.isAtivo() && c.getCpf().equals(cpf)) {
                System.out.println("CPF ja cadastrado!");
                return;
            }
        }

        String email = lerTexto("Email: ");

        clientes.add(new Cliente(
                proximoCliente++, nome, cpf, email
        ));

        System.out.println("Cliente cadastrado!");
    }

    // LISTAR CLIENTES
    private void listarClientes() {
        for (Cliente c : clientes) {
            if (c.isAtivo()) {
                c.exibir();
            }
        }
    }

    // BUSCAR CLIENTE
    private void consultarCliente() {
        int codigo = lerInt("Codigo: ");
        Cliente c = buscarCliente(codigo);

        if (c != null) {
            c.exibir();
        } else {
            System.out.println("Cliente nao encontrado!");
        }
    }

    // ATUALIZAR CLIENTE
    private void atualizarCliente() {
        int codigo = lerInt("Codigo: ");
        Cliente c = buscarCliente(codigo);

        if (c == null) {
            System.out.println("Cliente nao encontrado!");
            return;
        }

        c.setNome(lerTexto("Novo nome: "));
        String cpf = lerTexto("Novo CPF: ");

        for (Cliente outro : clientes) {
            if (outro != c && outro.isAtivo()
                    && outro.getCpf().equals(cpf)) {
                System.out.println("CPF ja cadastrado!");
                return;
            }
        }

        c.setCpf(cpf);
        c.setEmail(lerTexto("Novo email: "));

        System.out.println("Cliente atualizado!");
    }

    // REMOVER CLIENTE
    private void removerCliente() {
        int codigo = lerInt("Codigo: ");
        Cliente c = buscarCliente(codigo);

        if (c != null) {
            c.setAtivo(false);
            System.out.println("Cliente removido!");
        } else {
            System.out.println("Cliente nao encontrado!");
        }
    }

    // MENU DE CLIENTES
    private void menuClientes() {
        int opcao;

        do {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Buscar");
            System.out.println("4 - Atualizar");
            System.out.println("5 - Remover");
            System.out.println("0 - Voltar");

            opcao = lerInt("Opcao: ");

            switch (opcao) {
                case 1: cadastrarCliente(); break;
                case 2: listarClientes(); break;
                case 3: consultarCliente(); break;
                case 4: atualizarCliente(); break;
                case 5: removerCliente(); break;
                case 0: break;
                default: System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    // CRIAR PEDIDO
    private void criarPedido() {
        int codigo = lerInt("Codigo do cliente: ");
        Cliente cliente = buscarCliente(codigo);

        if (cliente == null) {
            System.out.println("Cliente nao encontrado!");
            return;
        }

        Pedido pedido = new Pedido(proximoPedido, cliente);

        while (true) {
            System.out.println("\n--- PRODUTOS DISPONIVEIS ---");
            listarProdutos();

            int codProduto = lerInt("Codigo (0 para finalizar): ");

            if (codProduto == 0) {
                break;
            }

            Produto produto = buscarProduto(codProduto);

            if (produto == null) {
                System.out.println("Produto nao encontrado!");
                continue;
            }

            int quantidade = lerInt("Quantidade: ");

            if (quantidade <= 0 ||
                    quantidade > produto.getEstoque()) {
                System.out.println("Quantidade ou estoque invalido!");
                continue;
            }

            produto.setEstoque(
                    produto.getEstoque() - quantidade
            );

            pedido.adicionarItem(
                    new ItemPedido(produto, quantidade)
            );

            System.out.println("Produto adicionado!");
        }

        if (pedido.estaVazio()) {
            System.out.println("Pedido cancelado!");
            return;
        }

        pedidos.add(pedido);
        proximoPedido++;

        System.out.println("\nPedido realizado!");
        pedido.exibir();
    }

    // LISTAR PEDIDOS
    private void listarPedidos() {
        for (Pedido p : pedidos) {
            if (p.isAtivo()) {
                p.exibir();
            }
        }
    }

    // BUSCAR E CANCELAR PEDIDO
    private void cancelarPedido() {
        int codigo = lerInt("Codigo do pedido: ");

        for (Pedido p : pedidos) {
            if (p.getCodigo() == codigo && p.isAtivo()) {
                p.setAtivo(false);
                System.out.println("Pedido cancelado!");
                return;
            }
        }

        System.out.println("Pedido nao encontrado!");
    }

    // MENU PRINCIPAL
    public void iniciar() {
        int opcao;

        do {
            System.out.println("\n==========================");
            System.out.println(" SISTEMA DE GESTAO PEDIDOS");
            System.out.println("==========================");
            System.out.println("1 - Produtos");
            System.out.println("2 - Clientes");
            System.out.println("3 - Criar pedido");
            System.out.println("4 - Listar pedidos");
            System.out.println("5 - Cancelar pedido");
            System.out.println("0 - Sair");

            opcao = lerInt("Escolha: ");

            switch (opcao) {
                case 1: menuProdutos(); break;
                case 2: menuClientes(); break;
                case 3: criarPedido(); break;
                case 4: listarPedidos(); break;
                case 5: cancelarPedido(); break;
                case 0:
                    System.out.println("Sistema encerrado!");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }
}
