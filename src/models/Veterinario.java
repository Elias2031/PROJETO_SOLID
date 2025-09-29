package models;

public class Veterinario {
    private String nome;
    private String crm;

    public Veterinario(String nome, String crm) {
        this.nome = nome;
        this.crm = crm;
    }

    public String getNome() {
        return nome;
    }

    public String getCrm() {
        return crm;
    }
}
