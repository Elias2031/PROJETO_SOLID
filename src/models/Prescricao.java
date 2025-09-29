package models;

public class Prescricao {
    private Atendimento atendimento;
    private String descricao;

    public Prescricao(Atendimento atendimento, String descricao) {
        this.atendimento = atendimento;
        this.descricao = descricao;
    }

    public Atendimento getAtendimento() {
        return atendimento;
    }

    public String getDescricao() {
        return descricao;
    }
}
