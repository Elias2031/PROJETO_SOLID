package models;

public class Estoque {
    private String descricaoItem;
    private int quantidade;

    public Estoque(String descricaoItem, int quantidade) {
        this.descricaoItem = descricaoItem;
        this.quantidade = quantidade;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void baixar(int qtd) {
        this.quantidade -= qtd;
    }
}
