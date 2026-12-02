import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

class Produto {
    private final String nome;
    private final double preco;
    private final int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do produto não pode ser vazio.");
        }
        if (Double.isNaN(preco) || Double.isInfinite(preco) || preco < 0.0) {
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        }
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa.");
        }

        this.nome = nome.trim();
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double subtotal() {
        return preco * quantidade;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s | Preço: R$ %.2f | Qtd: %d | Subtotal: R$ %.2f",
                nome, preco, quantidade, subtotal());
    }
}

public class Main {
    public static double calcularTotalEstoque(List<Produto> produtos) {
        if (produtos == null) {
            throw new IllegalArgumentException("A lista de produtos não pode ser nula.");
        }
        double total = 0.0;
        for (Produto p : produtos) {
            total += p.subtotal();
        }
        return total;
    }

    private static void executarTestes() {
        System.out.println("=== Testes Exercício 12 (Cadastro de Produtos - Java) ===");

        List<Produto> estoque = new ArrayList<>();
        estoque.add(new Produto("Teclado Mecânico", 250.00, 3));
        estoque.add(new Produto("Mouse Sem Fio", 80.50, 5));
        estoque.add(new Produto("Cabo USB (fronteira qtd=0)", 15.00, 0));

        System.out.println("[Válida + Fronteira qtd=0] Lista de produtos:");
        for (Produto p : estoque) {
            System.out.println("  - " + p);
        }
        System.out.printf(Locale.US, "Valor total do estoque: R$ %.2f%n", calcularTotalEstoque(estoque));

        System.out.println("[Fronteira lista vazia] Total: R$ " + calcularTotalEstoque(new ArrayList<>()));

        try {
            new Produto("Item Inválido", -10.0, 2);
            System.out.println("[Inválida preço negativo] Falhou.");
        } catch (IllegalArgumentException e) {
            System.out.println("[Inválida preço negativo] Erro tratado -> " + e.getMessage());
        }

        try {
            new Produto("Item Inválido", 20.0, -1);
            System.out.println("[Inválida qtd negativa] Falhou.");
        } catch (IllegalArgumentException e) {
            System.out.println("[Inválida qtd negativa] Erro tratado -> " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        executarTestes();
    }
}