package com.example.calculadoras

import android.os.Bundle
import android.webkit.WebSettings
import android.webkit.WebView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Criação de um WebView dinâmico para carregar as calculadoras
        val webView = WebView(this)
        setContentView(webView)

        val webSettings: WebSettings = webView.settings
        webSettings.javaScriptEnabled = true
        webSettings.domStorageEnabled = true

        // Aqui o app carrega a interface construída. 
        // Para testar a outra calculadora, basta alterar o nome do arquivo abaixo para "lei_de_ohm.html"
        webView.loadUrl("file:///android_asset/calculadora_basica.html")
    }
}
