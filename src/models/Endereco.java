package models;

public class Endereco {
    private String logradouro, cidade, uf, cep;

    public Endereco(String logradouro, String cidade, String uf, String cep) {
        this.logradouro = logradouro;
        this.cidade = cidade;
        this.uf = uf;
        this.cep = cep;
    }

    public String getCidade() {
        return cidade;
    }

    public String getUf() {
        return uf;
    }
}
