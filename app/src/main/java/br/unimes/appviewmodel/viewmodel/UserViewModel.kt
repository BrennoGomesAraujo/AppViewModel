package br.unimes.appviewmodel.viewmodel

import androidx.lifecycle.ViewModel
import br.unimes.appviewmodel.model.User

class UserViewModel : ViewModel() {

    private val usuarios = mutableListOf<User>()

    fun cadastrar(email: String, senha: String): String {
        if (usuarios.any { it.email == email }) {
            return "Erro: Este e-mail já está cadastrado."
        }

        usuarios.add(User(email, senha))
        return "Usuário cadastrado com sucesso!"
    }

    fun logar(email: String, senha: String): String {
        val usuario = usuarios.find { it.email == email }

        return when {
            usuario == null -> "Erro: Usuário não encontrado."

            usuario.bloqueado -> "Erro: Usuário bloqueado após múltiplas tentativas de login."

            usuario.senha == senha -> {
                usuario.tentativas = 0
                "Login realizado com sucesso!"
            }

            else -> {
                usuario.tentativas++

                if (usuario.tentativas >= 3) {
                    usuario.bloqueado = true
                    "Erro: Usuário bloqueado após 3 tentativas."
                } else {
                    "Senha incorreta! Tentativas restantes: ${3 - usuario.tentativas}"
                }
            }
        }
    }
}






