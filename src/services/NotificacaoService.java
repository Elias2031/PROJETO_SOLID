package services;

import models.Notificacao;

public class NotificacaoService {
    public void enviar(Notificacao n) {
        System.out.println("Notificação enviada via " + n.getCanal() + ": " + n.getConteudo());
    }
}
