package models;

public class Atendimento {
    private Consulta consulta;
    private String observacoes;

    public Atendimento(Consulta consulta, String observacoes) {
        this.consulta = consulta;
        this.observacoes = observacoes;
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public String getObservacoes() {
        return observacoes;
    }
}
