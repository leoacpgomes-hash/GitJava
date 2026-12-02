import java.util.Locale;
import java.util.Scanner;

class Aluno {
    private final String nome;
    private final double nota1;
    private final double nota2;
    private final double nota3;

    public Aluno(String nome, double nota1, double nota2, double nota3) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do aluno é obrigatório.");
        }
        validarNota(nota1, "1ª nota");
        validarNota(nota2, "2ª nota");
        validarNota(nota3, "3ª nota");

        this.nome = nome.trim();
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    private void validarNota(double nota, String rotulo) {
        if (Double.isNaN(nota) || Double.isInfinite(nota) || nota < 0.0 || nota > 10.0) {
            throw new IllegalArgumentException(rotulo + " inválida (deve estar entre 0 e 10): " + nota);
        }
    }

    public double calcularMedia() {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    public String obterSituacao() {
        double media = calcularMedia();
        if (media >= 6.0) {
            return "Aprovado";
        }
        if (media >= 4.0) {
            return "Recuperação";
        }
        return "Reprovado";
    }

    public String getNome() {
        return nome;
    }
}

public class Main {
    private static void executarTestes() {
        System.out.println("=== Testes Exercício 11 (Classe Aluno - Java) ===");

        try {
            Aluno a1 = new Aluno("  Leonardo  ", 7.0, 8.0, 6.0);
            System.out.printf(Locale.US, "[Válida] %s -> média=%.2f, situação=%s%n",
                    a1.getNome(), a1.calcularMedia(), a1.obterSituacao());
        } catch (IllegalArgumentException e) {
            System.out.println("[Válida] Falhou: " + e.getMessage());
        }

        try {
            Aluno aFronteira = new Aluno("Ana", 0.0, 10.0, 8.0);
            System.out.printf(Locale.US, "[Fronteira notas 0 e 10] %s -> média=%.2f, situação=%s%n",
                    aFronteira.getNome(), aFronteira.calcularMedia(), aFronteira.obterSituacao());
        } catch (IllegalArgumentException e) {
            System.out.println("[Fronteira] Falhou: " + e.getMessage());
        }

        try {
            new Aluno("Bruno", 10.5, 7.0, 8.0);
            System.out.println("[Inválida nota > 10] Falhou: deveria lançar exceção.");
        } catch (IllegalArgumentException e) {
            System.out.println("[Inválida nota > 10] Erro tratado -> " + e.getMessage());
        }

        try {
            new Aluno("   ", 5.0, 5.0, 5.0);
            System.out.println("[Inválida nome vazio] Falhou: deveria lançar exceção.");
        } catch (IllegalArgumentException e) {
            System.out.println("[Inválida nome vazio] Erro tratado -> " + e.getMessage());
        }
    }

    private static void executarInterativo() {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Nome do aluno: ");
            String nome = scanner.nextLine();

            System.out.print("Nota 1 (0 a 10): ");
            double n1 = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));

            System.out.print("Nota 2 (0 a 10): ");
            double n2 = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));

            System.out.print("Nota 3 (0 a 10): ");
            double n3 = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));

            Aluno aluno = new Aluno(nome, n1, n2, n3);
            System.out.printf(Locale.US, "Aluno: %s | Média: %.2f | Situação: %s%n",
                    aluno.getNome(), aluno.calcularMedia(), aluno.obterSituacao());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida: digite números válidos para as notas.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro de validação: " + e.getMessage());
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