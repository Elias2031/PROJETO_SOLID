package models;

public class MeioDePagamento {
    private String tipo; // DINHEIRO, CARTAO, PIX

    public MeioDePagamento(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }
}
