public class ControleFinanceiro {
    Double saldoEmConta;
    Double gastosFixos;    // Gastos mensais: aluguel, internet, etc.
    Double entradasFixas;  // Salário, etc.

    Double getSaldo() {
        return this.saldoEmConta;
    }

    Double getGastosFixos() {
        return this.gastosFixos;
    }

    Double getEntradasFixas() {
        return this.entradasFixas;
    }

    void recebe(Double valor) {
        this.saldoEmConta += valor;
    }

    void gasta(Double valor) {
        this.saldoEmConta -= valor;
    }

    void adicionarGastoFixo(Double gasto) {
        this.gastosFixos += gasto;
    }

    void retirarGastoFixo(Double gasto) {
        this.gastosFixos -= gasto;
    }

    void adicionarEntradaFixa (Double gasto) {
        this.entradasFixas += gasto;
    }

    void retirarEntradaFixa(Double gasto) {
        this.entradasFixas -= gasto;
    }
}

/*
 * Ambas as classes ListaDeCompras e Geladeira se relacionam com a classe ControleFinanceiro.
 * O valor total dos itens da lista de compras deverá ser reduzido do saldo em conta da classe ControleFinanceiro.
 * O gasto energético da geladeira juntamente com uma dada tarifa de energia resultará também em débito no saldo em conta.
 */