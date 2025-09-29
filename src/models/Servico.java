package models;

import java.math.BigDecimal;

public class Servico {
    private String descricao;
    private BigDecimal preco;

    public Servico(String descricao, BigDecimal preco) {
        this.descricao = descricao;
        this.preco = preco;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }
}
