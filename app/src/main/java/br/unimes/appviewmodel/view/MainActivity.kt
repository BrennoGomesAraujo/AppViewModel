package br.unimes.appviewmodel.view

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel
import br.unimes.appviewmodel.R
import br.unimes.appviewmodel.databinding.ActivityMainBinding
import br.unimes.appviewmodel.viewmodel.UserViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val userViewModel: UserViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
            binding.btnLogar.setOnClickListener {
                val email = binding.edtEmail.text.toString()
                val senha = binding.edtSenha.text.toString()
                val retorno = userViewModel.logar(email,senha)
                val builder = AlertDialog.Builder(this)
                builder.setMessage(retorno).create().show()
            }

            binding.btnCadastrar.setOnClickListener {
                val email = binding.edtEmail.text.toString()
                val senha = binding.edtSenha.text.toString()
                val retorno = userViewModel.cadastrar(email,senha)
                val builder = AlertDialog.Builder(this)
                builder.setMessage(retorno).create().show()
            }


    }
}