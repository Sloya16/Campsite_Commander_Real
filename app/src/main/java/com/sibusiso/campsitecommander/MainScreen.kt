//Sibusiso Kingsley Khoza
//ST10532951

package com.sibusiso.campsitecommander

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainScreen : AppCompatActivity() {
    val itemName = Array(5){""}
    val quantity = intArrayOf(5)
    val category = arrayOf("Shelter","Cooking","Equipment")

    var mainCategory = 0





    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //connect kotlin to all XML using id's
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tv1stCategory = findViewById<TextView>(R.id.tv1stCategory)
        val etItemName = findViewById<EditText>(R.id.etItemName)
        val etCategory = findViewById<EditText>(R.id.etCategory)
        val etQuantity = findViewById<EditText>(R.id.etQuantity)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnExit = findViewById<Button>(R.id.btnExit)

        //shows the first category item
        tv1stCategory.text = "Enter data for: ${category[mainCategory]}"

        btnAdd.setOnClickListener {
            itemName[mainCategory] = etItemName.text.toString()
            quantity[mainCategory] = etQuantity.text.toString().toInt()
            category[mainCategory] = etCategory.text.toString()



                var totalItems = 0

                // Loops through numbers from 0 to 9 inclusive
                for (i in 0..9) {
                    totalItems += i
                }

                println("Total Sum: $totalItems")

            btnAdd.setOnClickListener {
                intent.putExtra("itemName", itemName)
                intent.putExtra("quantity", quantity)
                intent.putExtra("category", category)
                startActivity(intent)
            }

        }

        btnExit.setOnClickListener {
            finish()
        }
    }
}