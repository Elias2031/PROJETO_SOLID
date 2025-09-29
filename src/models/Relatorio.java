package models;

public class Relatorio {
    private String tipo;
    private String conteudo;

    public Relatorio(String tipo, String conteudo) {
        this.tipo = tipo;
        this.conteudo = conteudo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getConteudo() {
        return conteudo;
    }
}
