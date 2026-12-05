
public class Cliente {
    private int codigo;
    private String nome;
    private String cpf;
    private String email;
    private boolean ativo;

    public Cliente(int codigo, String nome, String cpf, String email) {
        this.codigo = codigo;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.ativo = true;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public void exibir() {
        System.out.println(
                "Codigo: " + codigo +
                        " | Nome: " + nome +
                        " | CPF: " + cpf +
                        " | Email: " + email
        );
    }
}
