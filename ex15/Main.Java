import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

abstract class Funcionario {
    private final String nome;

    protected Funcionario(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do funcionário é obrigatório.");
        }
        this.nome = nome.trim();
    }

    public String getNome() {
        return nome;
    }

    public abstract double calcularRemuneracao();
}

class Horista extends Funcionario {
    private final double horasTrabalhadas;
    private final double valorHora;

    public Horista(String nome, double horasTrabalhadas, double valorHora) {
        super(nome);
        if (horasTrabalhadas < 0.0 || valorHora < 0.0) {
            throw new IllegalArgumentException("Horas e valor/hora não podem ser negativos.");
        }
        this.horasTrabalhadas = horasTrabalhadas;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularRemuneracao() {
        return horasTrabalhadas * valorHora;
    }
}

class Mensalista extends Funcionario {
    private final double salarioMensal;

    public Mensalista(String nome, double salarioMensal) {
        super(nome);
        if (salarioMensal < 0.0) {
            throw new IllegalArgumentException("Salário mensal não pode ser negativo.");
        }
        this.salarioMensal = salarioMensal;
    }

    @Override
    public double calcularRemuneracao() {
        return salarioMensal;
    }
}

public class Main {
    private static void executarTestes() {
        System.out.println("=== Testes Exercício 15 (Herança e Polimorfismo - Java) ===");

        List<Funcionario> equipe = new ArrayList<>();
        equipe.add(new Horista("Carlos", 160, 35.0));
        equipe.add(new Mensalista("Fernanda", 4200.0));
        equipe.add(new Horista("Estagiário (fronteira 0h)", 0, 25.0));

        System.out.println("[Válida + Fronteira polimorfismo]");
        for (Funcionario f : equipe) {
            System.out.printf(Locale.US, "  - %s (%s): R$ %.2f%n",
                    f.getNome(), f.getClass().getSimpleName(), f.calcularRemuneracao());
        }

        try {
            new Horista("Erro", -10, 30.0);
            System.out.println("[Inválida horas negativas] Falhou.");
        } catch (IllegalArgumentException e) {
            System.out.println("[Inválida horas negativas] Erro tratado -> " + e.getMessage());
        }

        try {
            new Mensalista("Erro", -1500.0);
            System.out.println("[Inválida salário negativo] Falhou.");
        } catch (IllegalArgumentException e) {
            System.out.println("[Inválida salário negativo] Erro tratado -> " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        executarTestes();
    }
}