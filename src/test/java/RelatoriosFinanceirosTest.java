import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RelatoriosFinanceirosTest {

    @Test
    void devePercorrerTodosRelatorios() {
        RelatoriosFinanceiros censos = new RelatoriosFinanceiros();
        censos.adicionarRelatorio(new RelatorioFinanceiro("01/2025", 10000.0));
        censos.adicionarRelatorio(new RelatorioFinanceiro("02/2025", 12000.0));
        censos.adicionarRelatorio(new RelatorioFinanceiro("03/2025", 11000.0));

        IIteratorRelatorio iterator = censos.criarIterator();
        int contador = 0;

        while (iterator.hasNext()) {
            RelatorioFinanceiro relatorio = iterator.getNext();
            contador++;
        }

        assertEquals(3, contador);
        assertEquals(3, censos.getQuantidadeRelatorios());
    }
}