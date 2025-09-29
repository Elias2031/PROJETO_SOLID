package services;

import models.Usuario;

public class AuthService {
    public boolean autenticar(Usuario u, String senhaDigitada) {
        return u != null && u.getSenha().equals(senhaDigitada);
    }
}
