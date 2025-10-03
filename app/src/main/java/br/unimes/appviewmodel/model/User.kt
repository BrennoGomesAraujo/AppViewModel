package br.unimes.appviewmodel.model

import android.provider.ContactsContract

data class User(
    val email: String,
    val senha: String,
    var tentativas: Int = 0,
    var bloqueado: Boolean = false
)
