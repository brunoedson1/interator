public class RelatorioFinanceiro {

    private String periodo;
    private double valorTotal;

    public RelatorioFinanceiro(String periodo, double valorTotal) {
        this.periodo = periodo;
        this.valorTotal = valorTotal;
    }

    public String getPeriodo() {
        return periodo;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    @Override
    public String toString() {
        return "Relatório " + periodo + " (R$ " + valorTotal + ")";
    }
}