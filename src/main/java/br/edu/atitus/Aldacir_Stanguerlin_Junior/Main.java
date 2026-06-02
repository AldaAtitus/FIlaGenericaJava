package br.edu.atitus.Aldacir_Stanguerlin_Junior;

public class Main {
    static void main(String[] args) {

        System.out.println("=".repeat(60));
        System.out.println("TESTE 1: FILA DE CLIENTES");
        System.out.println("=".repeat(60));

        // Criando fila de Clientes
        Fila<Cliente> filaClientes = new Fila<>();

        // Adicionando 2 clientes
        filaClientes.adicionar(new Cliente("João Silva", "111.111.111-11"));
        filaClientes.adicionar(new Cliente("Maria Oliveira", "222.222.222-22"));

        // Listando todos
        System.out.println("\n--- Listando clientes ---");
        filaClientes.listar();

        // Exibindo o primeiro elemento
        System.out.println("\n--- Primeiro cliente ---");
        Cliente primeiroCliente = filaClientes.primeiro();
        System.out.println("Primeiro cliente: " + primeiroCliente);

        // Removendo o próximo elemento
        System.out.println("\n--- Removendo cliente ---");
        Cliente clienteRemovido = filaClientes.proximo();
        System.out.println("Cliente removido: " + clienteRemovido);

        // Listando novamente
        System.out.println("\n--- Listando após remoção ---");
        filaClientes.listar();

        // Exibindo quantidade
        System.out.println("\n--- Quantidade ---");
        System.out.println("Clientes restantes na fila: " + filaClientes.quantidade());

        // ===================================================

        System.out.println("\n" + "=".repeat(60));
        System.out.println("TESTE 2: FILA DE CHAMADAS");
        System.out.println("=".repeat(60));

        // Criando fila de Chamadas
        Fila<Chamada> filaChamadas = new Fila<>();

        // Adicionando 2 chamados
        filaChamadas.adicionar(new Chamada(101, "Problema com impressora"));
        filaChamadas.adicionar(new Chamada(102, "Falha na rede wi-fi"));

        // Listando todos
        System.out.println("\n--- Listando chamados ---");
        filaChamadas.listar();

        // Exibindo o primeiro elemento
        System.out.println("\n--- Primeiro chamado ---");
        Chamada primeiroChamada = filaChamadas.primeiro();
        System.out.println("Primeiro chamado: " + primeiroChamada);

        // Removendo o próximo elemento
        System.out.println("\n--- Removendo chamado ---");
        Chamada chamadoRemovido = filaChamadas.proximo();
        System.out.println("Chamada removido: " + chamadoRemovido);

        // Listando novamente
        System.out.println("\n--- Listando após remoção ---");
        filaChamadas.listar();

        // Exibindo quantidade
        System.out.println("\n--- Quantidade ---");
        System.out.println("Chamadas restantes na fila: " + filaChamadas.quantidade());

        // ===================================================

        System.out.println("\n" + "=".repeat(60));
        System.out.println("TESTE 3: FILA DE PEDIDOS");
        System.out.println("=".repeat(60));

        // Criando fila de Pedidos
        Fila<Pedido> filaPedidos = new Fila<>();

        // Adicionando 2 pedidos
        filaPedidos.adicionar(new Pedido(1001, 299.90));
        filaPedidos.adicionar(new Pedido(1002, 549.50));

        // Listando todos
        System.out.println("\n--- Listando pedidos ---");
        filaPedidos.listar();

        // Exibindo o primeiro elemento
        System.out.println("\n--- Primeiro pedido ---");
        Pedido primeiroPedido = filaPedidos.primeiro();
        System.out.println("Primeiro pedido: " + primeiroPedido);

        // Removendo o próximo elemento
        System.out.println("\n--- Removendo pedido ---");
        Pedido pedidoRemovido = filaPedidos.proximo();
        System.out.println("Pedido removido: " + pedidoRemovido);

        // Listando novamente
        System.out.println("\n--- Listando após remoção ---");
        filaPedidos.listar();

        // Exibindo quantidade
        System.out.println("\n--- Quantidade ---");
        System.out.println("Pedidos restantes na fila: " + filaPedidos.quantidade());

        // ===================================================

        System.out.println("\n" + "=".repeat(60));
        System.out.println("TESTE ADICIONAL: COMPORTAMENTO DE FILA VAZIA");
        System.out.println("=".repeat(60));

        Fila<String> filaVazia = new Fila<>();
        System.out.println("Fila vazia? " + filaVazia.vazia());
        System.out.println("Primeiro elemento: " + filaVazia.primeiro());
        System.out.println("Removendo elemento: " + filaVazia.proximo());
        System.out.println("Listando:");
        filaVazia.listar();

    }
}
