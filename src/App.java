public class App {
    public static void main(String[] args) throws Exception {
        Cliente pedro = new Cliente();
        pedro.setNome("Pedro");

        Banco bancoDoBrasil = new Banco("Banco do Brasil");

        Conta cc = bancoDoBrasil.criarContaCorrente(pedro);
        Conta poupanca = bancoDoBrasil.criarContaPoupanca(pedro);

        cc.depositar(100);
        cc.transferir(75, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        bancoDoBrasil.listarContas();
    }
}
