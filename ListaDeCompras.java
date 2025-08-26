import java.util.ArrayList;
import java.util.List;

public class ListaDeCompras {
    Double valorTotal;
    List<String> itens = new ArrayList<>();

    Double getValorTotal() {
        return this.valorTotal;
    }

    void adicionarItem(String nomeItem) {
        this.itens.add(nomeItem);
    }

    void adicionarValor(Double valor) {
        this.valorTotal += valorTotal;
    }
}
