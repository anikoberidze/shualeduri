package com.example.shualeduri


import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView


class ProductActivity : AppCompatActivity() {



    private val productPriceCents = 12000


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_details)


        val tvPrice = findViewById<TextView>(R.id.tvProductPrice)
        val btnAddToCart = findViewById<Button>(R.id.btnAddToCart)



        tvPrice.text = "$${productPriceCents/100}"


        btnAddToCart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)

            intent.putExtra("EXTRA_PRICE_DOLLARS", productPriceCents/100)
            startActivity(intent)
        }
    }
}