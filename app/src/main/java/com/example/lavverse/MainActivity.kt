package com.example.lavverse

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.WebView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetJavaScriptEnabled") // JavaScript is needed to run Figma prototypes
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- This is the code that runs your simulation ---

        // 1. Find the WebView from your activity_main.xml layout
        val myWebView: WebView = findViewById(R.id.webView)

        // 2. Enable JavaScript, which is essential for the prototype to be interactive
        myWebView.settings.javaScriptEnabled = true

        // 3. Load your NEW published Figma URL
        myWebView.loadUrl("https://wink-walk-23606820.figma.site/")
    }
}
