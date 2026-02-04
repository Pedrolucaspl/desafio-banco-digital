import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
    private List<Conta> contas = new ArrayList<>();

    public List<Conta> getContas() {
        return contas;

    }

    public Banco(String nome) {
        this.nome = nome;
    }

    public void setContas(List<Conta> contas) {
        this.contas = contas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;

    }

    public ContaCorrente criarContaCorrente(Cliente cliente) {
        ContaCorrente cc = new ContaCorrente(cliente, this);
        contas.add(cc);
        return cc;
    }

    public ContaPoupanca criarContaPoupanca(Cliente cliente) {
        ContaPoupanca cp = new ContaPoupanca(cliente, this);
        contas.add(cp);
        return cp;
    }

    public void listarContas() {
        System.out.println("=== Contas do banco: " + nome + " ===");
        for (Conta conta : contas) {
            System.out.println(conta.getCliente().getNome() + " - " + conta.getNumero());
        }

    }
}
