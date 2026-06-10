package com.sibusiso.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SplashScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)              // always first
        setContentView(R.layout.splash)        // load the splash layout

        // Connect Kotlin to the XML buttons using their IDs
        val btnEnter = findViewById<Button>(R.id.btnEnter)
        val btnExit = findViewById<Button>(R.id.btnExit)

        // When the Enter button is clicked — navigate to MainActivity
        btnEnter.setOnClickListener {
            // Create an Intent — like a taxi from SplashActivity to MainActivity
            val intent = Intent(this, MainScreen::class.java)
            startActivity(intent)   // launch MainActivity
        }

        // When the Exit button is clicked — close the app
        btnExit.setOnClickListener {
            finish()    // closes SplashActivity = exits the app
        }
    }

}