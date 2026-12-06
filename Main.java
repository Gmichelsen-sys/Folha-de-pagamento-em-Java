import java.util.Locale;

public class Main {
    private static String moeda(double valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "R$ %,.2f", valor);
    }

    private static void exibir(Funcionario f) {
        System.out.println("-----------------------------------------------");
        System.out.println("Nome: " + f.getNome());
        System.out.println("Regime: " + (f.isPJ() ? "PJ/MEI" : "CLT"));
        System.out.println("Bruto: " + moeda(f.calcularBruto()));
        System.out.println("INSS: " + moeda(f.calcularINSS()));
        System.out.println("IRRF: " + moeda(f.calcularIRRF()));
        System.out.println("FGTS: " + moeda(f.calcularFGTS()));
        System.out.println("DAS: " + moeda(f.calcularMEI()));
        System.out.println("Líquido: " + moeda(f.calcularLiquido()));
    }

    private static void testarEntradaInvalida(String descricao, Runnable acao) {
        try {
            acao.run();
            System.out.println("[FALHOU] " + descricao + " — deveria rejeitar a entrada.");
        } catch (IllegalArgumentException e) {
            System.out.println("[OK] " + descricao + " — " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.forLanguageTag("pt-BR"));

        Funcionario ana = new Funcionario("Ana", 3000.00);
        Funcionario bruno = new Funcionario("Bruno", 6000.00);
        FuncionarioPJ carla = new FuncionarioPJ("Carla", 50.00, 120.00);
        Professor daniel = new Professor("Daniel", 50.00, 20.00);
        Professor elisa = new Professor("Elisa", 100.00, 20.00);

        System.out.println("DEMONSTRATIVO DOS CINCO OBJETOS");
        exibir(ana);
        exibir(bruno);
        exibir(carla);
        exibir(daniel);
        exibir(elisa);

        System.out.println("\nTESTES COMPLEMENTARES");
        testarEntradaInvalida("Salário negativo",
            () -> new Funcionario("Teste", -1.0));
        testarEntradaInvalida("Valor da hora negativo",
            () -> new FuncionarioPJ("Teste", -1.0, 10.0));
        testarEntradaInvalida("Horas negativas",
            () -> new FuncionarioPJ("Teste", 50.0, -1.0));
        testarEntradaInvalida("Nome vazio",
            () -> new Funcionario(" ", 1000.0));

        Funcionario cltZero = new Funcionario("CLT Zero", 0.0);
        exibir(cltZero);

        FuncionarioPJ pjZeroHoras = new FuncionarioPJ("PJ Zero Horas", 50.0, 0.0);
        exibir(pjZeroHoras);

        Funcionario clt8000 = new Funcionario("CLT 8000", 8000.0);
        Funcionario clt10500 = new Funcionario("CLT 10500", 10500.0);
        Funcionario clt12000 = new Funcionario("CLT 12000", 12000.0);
        System.out.println("INSS 8.000: " + moeda(clt8000.calcularINSS()));
        System.out.println("INSS 10.500: " + moeda(clt10500.calcularINSS()));
        System.out.println("INSS 12.000: " + moeda(clt12000.calcularINSS()));

        Funcionario clt5000 = new Funcionario("CLT 5000", 5000.0);
        Funcionario clt6000 = new Funcionario("CLT 6000 teste", 6000.0);
        System.out.println("IRRF 5.000: " + moeda(clt5000.calcularIRRF()));
        System.out.println("IRRF 6.000: " + moeda(clt6000.calcularIRRF()));

        double liquidoPrimeiraChamada = ana.calcularLiquido();
        double liquidoSegundaChamada = ana.calcularLiquido();
        System.out.println("Ana — líquido em duas chamadas: "
            + moeda(liquidoPrimeiraChamada) + " / " + moeda(liquidoSegundaChamada));
        System.out.println("Ana após criar Bruno: bruto=" + moeda(ana.calcularBruto())
            + ", líquido=" + moeda(ana.calcularLiquido()));
    }
}
