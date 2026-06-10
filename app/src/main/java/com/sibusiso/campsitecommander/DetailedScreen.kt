package com.sibusiso.campsitecommander
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class DetailedScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)              // always first
        setContentView(R.layout.detailed)

        val itemName = intent.getStringExtra("itemName")
        val quantity = intent.getStringExtra("quantity")
        val category = intent.getStringExtra("category")

        val tvDisplay = findViewById<TextView>(R.id.tvDisplay)
        val btnBack = findViewById<Button>(R.id.btnBack)


        //Display full list of gear

        var display = "Item Name: $itemName\n"
        display += "Quantity: $quantity\n"
        display += "Category: $category"

        tvDisplay.text = display

        btnBack.setOnClickListener {
            finish()
        }
    }
}




