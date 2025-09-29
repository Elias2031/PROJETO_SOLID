package models;

public class Venda {
    private Servico servico;
    private Cliente cliente;

    public Venda(Servico servico, Cliente cliente) {
        this.servico = servico;
        this.cliente = cliente;
    }

    public Servico getServico() {
        return servico;
    }

    public Cliente getCliente() {
        return cliente;
    }
}
