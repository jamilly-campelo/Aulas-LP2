import java.util.ArrayList;
import java.util.List;

public class Geladeira {
    String modelo;
    int litros;
    String cor;
    Double consumoEnergia;
    boolean ligada;
    boolean aberta;
    List<String> itens = new ArrayList<>();

    void ligar() {
        this.ligada = true;
    }

    void desligar() {
        this.ligada = false;
    }

    void abrir() {
        this.aberta = true;
    }

    void fechar() {
        this.aberta = false;
    }

    void adicionarItem(String item) {
        itens.add(item);
    }

    void removeItem(String item) {
        itens.remove(item);
    }
}
