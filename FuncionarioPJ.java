public class FuncionarioPJ extends Funcionario {
    private double valorHora;
    private double horasTrabalhadas;

    public FuncionarioPJ(String nome, double valorHora, double horasTrabalhadas) {
        this(nome, valorHora, horasTrabalhadas, true);
    }

    protected FuncionarioPJ(String nome, double valorHora,
                            double horasTrabalhadas, boolean pj) {
        super(nome, 0.0, pj);
        if (!Double.isFinite(valorHora) || valorHora < 0) {
            throw new IllegalArgumentException("O valor da hora não pode ser negativo.");
        }
        if (!Double.isFinite(horasTrabalhadas) || horasTrabalhadas < 0) {
            throw new IllegalArgumentException("A quantidade de horas não pode ser negativa.");
        }
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    public double getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    @Override
    public double calcularBruto() {
        return arredondar(valorHora * horasTrabalhadas);
    }
}
