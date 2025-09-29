package services;

import models.Estoque;

public class EstoqueService {
    public void baixarItem(Estoque item, int qtd) {
        item.baixar(qtd);
    }
}
