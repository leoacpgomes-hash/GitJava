import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static String executarOpcao(int opcao, String nomeCadastro, List<String> atendimentos) {
        switch (opcao) {
            case 1:
                if (atendimentos.isEmpty()) {
                    return "Nenhum atendimento registrado no momento.";
                }
                return "Atendimentos cadastrados: " + String.join(", ", atendimentos);
            case 2:
                if (nomeCadastro == null || nomeCadastro.trim().isEmpty()) {
                    throw new IllegalArgumentException("Nome do cliente para cadastro não pode ser vazio.");
                }
                String limpo = nomeCadastro.trim();
                atendimentos.add(limpo);
                return "Cadastro simulado realizado para: " + limpo;
            case 0:
                return "Encerrando atendimento...";
            default:
                throw new IllegalArgumentException("Opção inválida (" + opcao + "). Escolha 1, 2 ou 0.");
        }
    }

    private static void executarTestes() {
        System.out.println("=== Testes Exercício 14 (Menu de Atendimento - Java) ===");
        List<String> simulacao = new ArrayList<>();

        System.out.println("[Fronteira consulta vazia] " + executarOpcao(1, null, simulacao));
        System.out.println("[Válida cadastro] " + executarOpcao(2, "Maria Souza", simulacao));
        System.out.println("[Válida consulta] " + executarOpcao(1, null, simulacao));
        System.out.println("[Fronteira sair] " + executarOpcao(0, null, simulacao));

        try {
            executarOpcao(9, null, simulacao);
            System.out.println("[Inválida opção 9] Falhou.");
        } catch (IllegalArgumentException e) {
            System.out.println("[Inválida opção 9] Tratado -> " + e.getMessage());
        }

        try {
            executarOpcao(2, "   ", simulacao);
            System.out.println("[Inválida nome vazio] Falhou.");
        } catch (IllegalArgumentException e) {
            System.out.println("[Inválida nome vazio] Tratado -> " + e.getMessage());
        }
    }

    private static void executarInterativo() {
        Scanner scanner = new Scanner(System.in);
        List<String> atendimentos = new ArrayList<>();
        int opcao = -1;

        do {
            System.out.println("\n=== MENU DE ATENDIMENTO ===");
            System.out.println("1 - Consultar atendimentos");
            System.out.println("2 - Cadastrar atendimento (simulado)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            String entrada = scanner.nextLine().trim();
            try {
                opcao = Integer.parseInt(entrada);
                String resposta = executarOpcao(opcao,
                        opcao == 2 ? solicitarNome(scanner) : null,
                        atendimentos);
                System.out.println(resposta);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida: digite um número (1, 2 ou 0).");
            } catch (IllegalArgumentException e) {
                System.out.println("Aviso: " + e.getMessage());
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static String solicitarNome(Scanner scanner) {
        System.out.print("Nome do cliente: ");
        return scanner.nextLine();
    }

    public static void main(String[] args) {
        if (args.length > 0 && "--test".equals(args[0])) {
            executarTestes();
        } else {
            executarInterativo();
        }
    }
}