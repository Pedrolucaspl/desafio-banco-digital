## Desafio Banco Digital (POO)

Projeto de exemplo em Java que implementa um pequeno sistema bancário (contas, clientes, operações básicas).

Estrutura principal:
- `src/` — código-fonte Java.
- `bin/` — saída de compilação (gerada pelo `javac`).

Pré-requisitos
- Java JDK 17+ instalado (o projeto foi testado com JDK 21).

Compilar
```bash
javac -d bin src/*.java
```

Executar
```bash
## Desafio Banco Digital (POO)

Projeto de exemplo em Java que implementa um pequeno sistema bancário (contas, clientes, operações básicas).

Estrutura principal:
- `src/` — código-fonte Java.
- `bin/` — saída de compilação (gerada pelo `javac`).

Pré-requisitos
- Java JDK 17+ instalado (o projeto foi testado com JDK 21).

Compilar
```bash
javac -d bin src/*.java
```

Executar
```bash
java -cp bin App
```

Como listar todos os clientes (exemplo)

Se a classe `Banco` implementar um método `listarTodosClientes()` ou `imprimirTodosClientes()`, você pode usá-lo para obter a lista de clientes do banco. Exemplo de uso em `App` (simplificado):

```java
Banco banco = new Banco("Banco do Brasil");
// criar contas via banco.criarContaCorrente(...) / criarContaPoupanca(...)
banco.imprimirTodosClientes(); // imprime nomes dos clientes
List<Cliente> clientes = banco.listarTodosClientes();
```

Notas e recomendações
- Evite expor a lista interna de contas diretamente: prefira retornar cópias defensivas ou listas imutáveis.
- Para deduplicação de clientes, use um `LinkedHashSet` para preservar ordem e evitar repetição.
- Adicionar `toString()` em `Cliente` facilita impressão e logs.

Contribuição
- Edite os arquivos em `src/` e recompile com os comandos acima.

Licença
- Uso educacional / exemplo.

---

Documentação das classes e uso de POO
===================================

Este projeto foi organizado com foco em princípios básicos de Programação Orientada a Objetos (POO). Abaixo há uma visão por classe, responsabilidades, métodos principais e onde cada pilar da POO foi aplicado.

Arquivos principais
- [src/App.java](src/App.java) — programa principal (entry point). Instancia objetos, executa operações e demonstra o fluxo.
- [src/Banco.java](src/Banco.java) — repositório/gerenciador de contas do banco.
- [src/Cliente.java](src/Cliente.java) — modelo simples de cliente (nome).
- [src/IConta.java](src/IConta.java) — interface que define operações comuns a contas.
- [src/Conta.java](src/Conta.java) — classe abstrata que implementa `IConta` e fornece comportamento comum.
- [src/ContaCorrente.java](src/ContaCorrente.java) — conta corrente (especialização).
- [src/ContaPoupanca.java](src/ContaPoupanca.java) — conta poupança (especialização).

Resumo por classe
-----------------

**src/Cliente.java**
- Responsabilidade: guardar dados do cliente (atualmente `nome`).
- Principais métodos: `public String getNome()`, `public void setNome(String nome)`.
- POO aplicado: encapsulamento — campo `nome` é `private` e acessado por getters/setters.

**src/IConta.java**
- Responsabilidade: definir o contrato mínimo de uma conta.
- Métodos (assinaturas): `void sacar(double valor)`, `void depositar(double valor)`, `void transferir(double valor, IConta contaDestino)`, `void imprimirExtrato()`.
- POO aplicado: abstração — separa o que uma conta deve fazer (contrato), sem expor a implementação.

**src/Conta.java**
- Responsabilidade: implementar comportamento comum das contas e manter atributos compartilhados.
- Campos principais: `private static final int AGENCIA_PADRAO`, `private static int SEQUENCIAL`, `private Cliente cliente`, `private Banco banco`, `protected int agencia`, `protected int numero`, `protected double saldo`.
- Principais métodos: construtor `Conta(Cliente cliente, Banco banco)`, `public double getSaldo()`, `public int getNumero()`, `public int getAgencia()`, `public Cliente getCliente()`, `public Banco getBanco()`, implementações de `depositar`, `sacar`, `transferir` e `protected void imprimirInfosComuns()`.
- POO aplicado:
	- Herança/Abstração: `Conta` é abstrata e provê a base para contas concretas.
	- Encapsulamento: campos privados/protected com getters públicos.
	- Reuso de código: métodos comuns (depositar/sacar/transferir) são definidos aqui para evitar duplicação.

**src/ContaCorrente.java** e **src/ContaPoupanca.java**
- Responsabilidade: especializar `Conta` com comportamento próprio de extrato/impressão.
- Construtores: `ContaCorrente(Cliente cliente, Banco banco)`, `ContaPoupanca(Cliente cliente, Banco banco)` que chamam `super(...)`.
- Método sobrescrito: `public void imprimirExtrato()` que imprime um cabeçalho específico e chama `super.imprimirInfosComuns()`.
- POO aplicado:
	- Herança: estendem `Conta` e herdam comportamento/base.
	- Polimorfismo: sobrescrevem `imprimirExtrato()` para alterar comportamento específico.

**src/Banco.java**
- Responsabilidade: agrupar e gerenciar contas do banco.
- Campos: `private String nome`, `private List<Conta> contas = new ArrayList<>()`.
- Principais métodos:
	- `public ContaCorrente criarContaCorrente(Cliente cliente)` — cria e registra `ContaCorrente` no banco.
	- `public ContaPoupanca criarContaPoupanca(Cliente cliente)` — cria e registra `ContaPoupanca`.
	- `public List<Conta> getContas()` / setters/getters de `nome`.
	- `public void listarContas()` — imprime as contas registradas.
- POO aplicado:
	- Composição/Agregação: `Banco` contém uma lista de `Conta` (agregação).
	- Encapsulamento: listas e nome são campos privados, acessados por métodos.

Exemplo de fluxo (o que acontece em `App`)
------------------------------------------------
1. `App` cria um `Cliente` e um `Banco`.
2. `App` chama `banco.criarContaCorrente(cliente)` e `banco.criarContaPoupanca(cliente)` — o `Banco` cria contas e as adiciona à sua lista interna.
3. Operações são chamadas sobre as contas (ex.: `depositar`, `transferir`).
4. `imprimirExtrato()` nas contas usa polimorfismo (cada subtipo imprime cabeçalho próprio, em seguida chama `imprimirInfosComuns()` da superclasse).
5. `banco.listarContas()` percorre as contas e imprime informações resumidas.

Onde cada pilar de POO foi aplicado
----------------------------------
- Encapsulamento: campos `private`/`protected` com getters/setters em `Cliente`, `Conta` e `Banco`.
- Abstração: `IConta` define um contrato claro; `Conta` abstrai comportamentos comuns e esconde detalhes de implementação.
- Herança: `ContaCorrente` e `ContaPoupanca` estendem `Conta` (reaproveitamento de código e especialização).
- Polimorfismo: código que usa referências de tipo `Conta` ou `IConta` pode operar com instâncias de `ContaCorrente` ou `ContaPoupanca` sem precisar conhecer a classe concreta (ex.: `transferir` aceita `IConta` como destino; `imprimirExtrato()` é resolvido dinamicamente).
- Composição/Agregação: `Conta` tem um `Cliente`; `Banco` agrega `Conta`.

Boas práticas e sugestões de melhorias
-------------------------------------
- Validar entradas: impedir depósitos/saques com valores negativos e lançar exceções (ex.: `IllegalArgumentException` ou custom `SaldoInsuficienteException`).
- Histórico de transações: criar uma classe `Transacao` e manter uma lista de lançamentos em `Conta` para extratos detalhados.
- Não expor coleções internas: quando for retornar `List<Conta>` ou `List<Cliente>`, retornar cópia defensiva ou `Collections.unmodifiableList(...)`.
- Implementar `equals()`/`hashCode()` em `Cliente` se for necessário deduplicar por identidade lógica (ex.: CPF). Atualmente `Cliente` só tem `nome`.

Como compilar e executar
------------------------
Compilar:
```bash
javac -d bin src/*.java
```

Executar:
```bash
java -cp bin App
```

Exemplo de saída esperada (resumo):

=== Extrato Conta Corrente ===
Agencia: 1
Número: 1
Titular: Pedro
Saldo: 25.00
=== Extrato Conta Poupança ===
Agencia: 1
Número: 2
Titular: Pedro
Saldo: 75.00
=== Contas do banco: Banco do Brasil ===
Pedro - 1
Pedro - 2

Conclusão
---------
O projeto implementa os conceitos centrais de POO de forma educativa, com classes pequenas e responsabilidades claras. Use as sugestões de melhorias acima para evoluir o sistema (tratamento de erros, histórico de transações, DTOs, testes unitários).

Se quiser, eu posso:
- aplicar um método `listarTodosClientes()` em `Banco` (retornando lista deduplicada),
- adicionar validações em `Conta` (não permitir valores negativos) e uma exceção de `SaldoInsuficienteException`, ou
- criar exemplos de testes JUnit.
Diga qual opção prefere que eu implemente a seguir.
