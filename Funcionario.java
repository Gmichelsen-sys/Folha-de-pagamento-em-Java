//Atividade aula 06 - Estudo guiado avaliativo — Folha de pagamento em java
    // Turma: ADS1AN-ESA1-90834648
    // Curso: Análise e desenvolvimento de sistemas
    // Professor: Alexandre de Oliveira 
    // Aluno: Guilherme Michelsen Silva de Oliveira 
    // Data: 10/11/2026



public class Funcionario {
    private String nome;
    private double salarioMensal;
    private final boolean pj;

    public Funcionario(String nome, double salarioMensal) {
        this(nome, salarioMensal, false);
    }

    protected Funcionario(String nome, double salarioMensal, boolean pj) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome deve ser preenchido.");
        }
        validarNaoNegativo(salarioMensal, "O salário mensal não pode ser negativo.");
        this.nome = nome.trim();
        this.salarioMensal = salarioMensal;
        this.pj = pj;
    }

    private static void validarNaoNegativo(double valor, String mensagem) {
        if (!Double.isFinite(valor) || valor < 0) {
            throw new IllegalArgumentException(mensagem);
        }
    }

    protected static double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioMensal() {
        return salarioMensal;
    }

    public boolean isPJ() {
        return pj;
    }

    public double calcularBruto() {
        return salarioMensal;
    }

    public double calcularINSS() {
        if (isPJ()) return 0.0;

        double bruto = calcularBruto();
        double inss = 0.0;
        inss += Math.min(bruto, 1621.00) * 0.075;
        inss += Math.max(0.0, Math.min(bruto, 2902.84) - 1621.00) * 0.09;
        inss += Math.max(0.0, Math.min(bruto, 4354.27) - 2902.84) * 0.12;
        inss += Math.max(0.0, Math.min(bruto, 8475.55) - 4354.27) * 0.14;
        return arredondar(inss);
    }

    public double calcularIRRF() {
        if (isPJ()) return 0.0;

        double bruto = calcularBruto();
        double deducao = Math.max(calcularINSS(), 607.20);
        double baseIR = Math.max(0.0, bruto - deducao);

        double aliquota;
        double parcelaDeduzir;
        if (baseIR <= 2428.80) {
            aliquota = 0.0;
            parcelaDeduzir = 0.0;
        } else if (baseIR <= 2826.65) {
            aliquota = 0.075;
            parcelaDeduzir = 182.16;
        } else if (baseIR <= 3751.05) {
            aliquota = 0.15;
            parcelaDeduzir = 394.16;
        } else if (baseIR <= 4664.68) {
            aliquota = 0.225;
            parcelaDeduzir = 675.49;
        } else {
            aliquota = 0.275;
            parcelaDeduzir = 908.73;
        }

        double impostoInicial = arredondar(Math.max(0.0, baseIR * aliquota - parcelaDeduzir));
        double reducao = 0.0;
        if (bruto <= 5000.00) {
            reducao = impostoInicial;
        } else if (bruto <= 7350.00) {
            reducao = arredondar(Math.max(0.0, 978.62 - 0.133145 * bruto));
        }
        return arredondar(Math.max(0.0, impostoInicial - reducao));
    }

    public double calcularFGTS() {
        return isPJ() ? 0.0 : arredondar(calcularBruto() * 0.08);
    }

    public double calcularMEI() {
        return isPJ() ? 86.05 : 0.0;
    }

    public double calcularLiquido() {
        return arredondar(calcularBruto() - calcularINSS() - calcularIRRF() - calcularMEI());
    }
}
