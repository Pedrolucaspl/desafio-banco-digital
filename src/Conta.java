public abstract class Conta implements IConta {

    private static final int AGENCIA_PADRAO = 1;

    private static int SEQUENCIAL = 1;

    private Cliente cliente;
    private Banco banco;

    public Cliente getCliente() {
        return cliente;
    }

    public Banco getBanco() {
        return banco;
    }

    public Conta(Cliente cliente, Banco banco) {
        this.cliente = cliente;
        this.banco = banco;
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;

    }

    @Override
    public void sacar(double valor) {
        saldo -= valor;

    }

    @Override
    public void transferir(double valor, IConta contaDestino) {
        this.sacar(valor);
        contaDestino.depositar(valor);
    }

    protected int agencia;

    public int getAgencia() {
        return agencia;
    }

    protected int numero;

    public int getNumero() {
        return numero;
    }

    protected double saldo;

    public double getSaldo() {
        return saldo;
    }

    protected void imprimirInfosComuns() {
        System.out.println(String.format("Agencia: %d", this.agencia));
        System.out.println(String.format("Número: %d", this.numero));
        System.out.println(String.format("Titular: %s", this.cliente.getNome()));
        System.out.println(String.format("Saldo: %.2f", this.saldo));
    }

}
