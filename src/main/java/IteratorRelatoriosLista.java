import java.util.List;

public class IteratorRelatoriosLista implements IIteratorRelatorio {

    private List<RelatorioFinanceiro> relatorios;
    private int posicao = 0;

    public IteratorRelatoriosLista(List<RelatorioFinanceiro> relatorios) {
        this.relatorios = relatorios;
    }

    @Override
    public boolean hasNext() {
        return posicao < relatorios.size();
    }

    @Override
    public RelatorioFinanceiro getNext() {
        RelatorioFinanceiro relatorio = relatorios.get(posicao);
        posicao++;
        return relatorio;
    }
}