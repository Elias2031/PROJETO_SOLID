package models;

import java.math.BigDecimal;

public class Pagamento {
    private BigDecimal valor;
    private MeioDePagamento meio;

    public Pagamento(BigDecimal valor, MeioDePagamento meio) {
        this.valor = valor;
        this.meio = meio;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public MeioDePagamento getMeio() {
        return meio;
    }
}
