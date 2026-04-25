import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Aplicacao {
    public static void main(String[] args) {
        // Tarefa 1: testes preliminares da pilha
        Pilha<Integer> pilha = new Pilha<>();
        String matricula = "848469";

        for (char c : matricula.toCharArray()) {
            int digito = c - '0';
            if (!jaExisteNaPilha(pilha, digito)) {
                pilha.empilhar(digito);
            }
        }

        System.out.println("Pilha após empilhar dígitos únicos:");
        pilha.mostrar();

        int removido1 = pilha.desempilhar();
        System.out.println("Desempilhado: " + removido1);

        int removido2 = pilha.desempilhar();
        System.out.println("Desempilhado: " + removido2);

        System.out.println("Pilha após desempilhar:");
        pilha.mostrar();

        // Tarefa 2: fila flexível de pedidos + pilha de produtos recentes
        Queue<Pedido> filaPedidos = new LinkedList<>();
        Pilha<String> pilhaProdutosRecentes = new Pilha<>();

        Pedido p1 = new Pedido(LocalDate.now(), 1);
        p1.incluirProduto(new ProdutoNaoPerecivel("Mouse", 50.00, 0.30));
        p1.incluirProduto(new ProdutoNaoPerecivel("Teclado", 120.00, 0.25));
        finalizarPedido(filaPedidos, pilhaProdutosRecentes, p1);

        Pedido p2 = new Pedido(LocalDate.now(), 2);
        p2.incluirProduto(new ProdutoNaoPerecivel("Monitor", 900.00, 0.20));
        p2.incluirProduto(new ProdutoNaoPerecivel("Cabo HDMI", 30.00, 0.40));
        finalizarPedido(filaPedidos, pilhaProdutosRecentes, p2);

        System.out.println("\nFila de pedidos:");
        for (Pedido p : filaPedidos) {
            System.out.println(p);
        }

        System.out.println("\nPilha de produtos mais recentemente pedidos:");
        pilhaProdutosRecentes.mostrar();

        salvarPedidosEmArquivo(filaPedidos, "pedidos.txt");
        System.out.println("\nPedidos salvos em arquivo com sucesso.");

    }

    private static boolean jaExisteNaPilha(Pilha<Integer> pilha, int valor) {
        Pilha<Integer> aux = new Pilha<>();
        boolean existe = false;

        while (!pilha.vazia()) {
            int atual = pilha.desempilhar();
            if (atual == valor) {
                existe = true;
            }
            aux.empilhar(atual);
        }

        while (!aux.vazia()) {
            pilha.empilhar(aux.desempilhar());
        }

        return existe;
    }

    private static void finalizarPedido(Queue<Pedido> filaPedidos, Pilha<String> pilhaProdutosRecentes, Pedido pedido) {
        filaPedidos.offer(pedido);
        for (Produto produto : pedido.getProdutos()) {
            if (produto != null) {
                pilhaProdutosRecentes.empilhar(produto.getNome());
            }
        }
    }

    private static void salvarPedidosEmArquivo(Queue<Pedido> filaPedidos, String caminhoArquivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (Pedido pedido : filaPedidos) {
                writer.write(pedido.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar pedidos: " + e.getMessage());
        }
    }
}