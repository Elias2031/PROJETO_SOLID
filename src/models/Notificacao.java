package models;

import java.time.LocalDateTime;

public class Notificacao {
    private String canal;
    private String conteudo;
    private LocalDateTime envioEm;

    public Notificacao(String canal, String conteudo) {
        this.canal = canal;
        this.conteudo = conteudo;
        this.envioEm = LocalDateTime.now();
    }

    public String getCanal() {
        return canal;
    }

    public String getConteudo() {
        return conteudo;
    }
}
