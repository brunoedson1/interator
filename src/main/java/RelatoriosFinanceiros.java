import java.util.ArrayList;
import java.util.List;

public class RelatoriosFinanceiros {

    private List<RelatorioFinanceiro> relatorios;

    public RelatoriosFinanceiros() {
        this.relatorios = new ArrayList<>();
    }

    public void adicionarRelatorio(RelatorioFinanceiro relatorio) {
        relatorios.add(relatorio);
    }

    public IIteratorRelatorio criarIterator() {
        return new IteratorRelatoriosLista(relatorios);
    }

    public int getQuantidadeRelatorios() {
        return relatorios.size();
    }
}