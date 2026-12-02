import java.util.Scanner;

public class Main {
    public static int validarIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa (" + idade + ").");
        }
        return idade;
    }

    public static int lerIdadeComScanner(Scanner scanner) {
        System.out.print("Digite a idade: ");
        String entrada = scanner.nextLine().trim();
        int idade = Integer.parseInt(entrada);
        return validarIdade(idade);
    }

    private static void executarTestes() {
        System.out.println("=== Testes Exercício 13 (Tratamento de Exceções - Java) ===");

        try {
            System.out.println("[Válida] Idade 27 -> " + validarIdade(27));
            System.out.println("[Fronteira] Idade 0 -> " + validarIdade(0));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }

        try {
            validarIdade(-3);
            System.out.println("[Inválida idade negativa] Falhou.");
        } catch (IllegalArgumentException e) {
            System.out.println("[Inválida idade negativa] Capturado no catch -> " + e.getMessage());
        }

        try {
            Integer.parseInt("abc");
            System.out.println("[Inválida não numérica] Falhou.");
        } catch (NumberFormatException e) {
            System.out.println("[Inválida não numérica] Capturado no catch -> entrada não é um número inteiro.");
        }
    }

    private static void executarInterativo() {
        Scanner scanner = new Scanner(System.in);
        try {
            int idadeValida = lerIdadeComScanner(scanner);
            System.out.println("Idade cadastrada com sucesso: " + idadeValida);
        } catch (NumberFormatException e) {
            System.out.println("Erro: digite apenas números inteiros (ex.: 20).");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    public static void main(String[] args) {
        if (args.length > 0 && "--test".equals(args[0])) {
            executarTestes();
        } else {
            executarInterativo();
        }
    }
}