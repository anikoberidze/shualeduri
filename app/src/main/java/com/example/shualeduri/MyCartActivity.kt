package com.example.shualeduri


import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast

class MyCartActivity : AppCompatActivity() {


    private val viewModel: CartViewModel by viewModels()

    private lateinit var tvUnitPrice: TextView
    private lateinit var tvQuantity: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnPlus: ImageButton
    private lateinit var btnMinus: ImageButton
    private lateinit var btnPlaceOrder: Button
    private lateinit var btnBack: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)

        tvUnitPrice = findViewById(R.id.tvUnitPrice)
        tvQuantity = findViewById(R.id.tvQuantity)
        tvTotal = findViewById(R.id.tvTotal)
        btnPlus = findViewById(R.id.btnPlus)
        btnMinus = findViewById(R.id.btnMinus)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)
        btnBack = findViewById(R.id.btnBack)

        val incomingPrice = intent.getIntExtra(Constants.EXTRA_PRICE_DOLLARS, -1)
        if (incomingPrice > 0 && viewModel.getUnitPrice() != incomingPrice) {
            viewModel.setUnitPrice(incomingPrice)
        }


        render()

        btnPlus.setOnClickListener {
            viewModel.increaseQuantity()
            render()
        }

        btnMinus.setOnClickListener {
            val current = viewModel.getQuantity()
            if (current > 1) {
                viewModel.decreaseQuantity()
                render()
            } else {
                Toast.makeText(this, "Quantity cannot be less than 1", Toast.LENGTH_SHORT).show()
            }
        }

        btnPlaceOrder.setOnClickListener {
            val total = viewModel.getTotal()
            val intent = Intent(this, SuccessActivity::class.java)
            intent.putExtra(Constants.EXTRA_TOTAL, total)
            startActivity(intent)
            finish()
        }

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun render() {
        val unitPrice = viewModel.getUnitPrice()
        val quantity = viewModel.getQuantity()
        tvUnitPrice.text = "$$unitPrice"
        tvQuantity.text = quantity.toString()
        tvTotal.text = "Total: $${unitPrice * quantity}"
    }
}
