package com.exemplo.cheffacil // Ajuste para o nome do seu pacote real

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Vinculando os componentes do XML através dos IDs
        val imgLogo = findViewById<ImageView>(R.id/imgLogoCulinaria)
        val txtResultado = findViewById<TextView>(R.id/txtResultado)
        val editEntrada = findViewById<EditText>(R.id/editEntrada)
        val btnDisparar = findViewById<Button>(R.id/btnDisparar)

        // Definindo uma imagem padrão bonita do Android para o ícone
        imgLogo.setImageResource(android.R.drawable.ic_menu_compass)

        // Ouvinte de clique do Botão Obrigatório
        btnDisparar.setOnClickListener {
            val ingrediente = editEntrada.text.toString().trim()

            // Validação de Campo Vazio
            if (ingrediente.isEmpty()) {
                Toast.makeText(
                    this,
                    "⚠️ Ei Chef! Digite um ingrediente primeiro!",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                // Processamento de dados dinâmico simples
                val sugestaoReceita = when (ingrediente.lowercase()) {
                    "ovo", "ovos" -> "🍳 Que tal uma Omelete Cremosa?"
                    "pao", "pão" -> "🥪 Hora de fazer um Misto Quente perfeito!"
                    "macarrao", "macarrão" -> "🍝 Uma bela Pasta ao Alho e Óleo!"
                    "chocolate" -> "🍫 Um Brigadeiro de colher cai super bem!"
                    else -> "👩‍🍳 Uma receita secreta com $ingrediente!"
                }

                // Feedback de Sucesso: Altera o texto dinamicamente
                txtResultado.text = "$sugestaoReceita"

                // Exibe Toast de Sucesso comemorativo
                Toast.makeText(
                    this,
                    "🎉 Receita gerada com sucesso!",
                    Toast.LENGTH_LONG
                ).show()

                // Limpa o campo de texto automaticamente
                editEntrada.setText("")
            }
        }
    }
}
