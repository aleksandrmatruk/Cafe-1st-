package com.matalex.a1st

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

private const val USER_NAME = "userName"

private const val DRINK = "drink"

private const val DRINK_TYPE = "drinkType"

private const val ADDITIVES = "additives"

class OrderDetailActivity : AppCompatActivity() {

    private lateinit var textViewName: TextView
    private lateinit var textViewDrink: TextView
    private lateinit var textViewDrinkType: TextView
    private lateinit var textViewAdditives: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_detail)
        initViews()

        textViewName.text = intent.getStringExtra(USER_NAME)
        textViewDrink.text = intent.getStringExtra(DRINK)
        textViewDrinkType.text = intent.getStringExtra(DRINK_TYPE)
        textViewAdditives.text = intent.getStringExtra(ADDITIVES)

    }

    private fun initViews() {
        textViewName = findViewById(R.id.textViewName)
        textViewDrink = findViewById(R.id.textViewDrink)
        textViewDrinkType = findViewById(R.id.textViewDrinkType)
        textViewAdditives = findViewById(R.id.textViewAdditives)
    }

    companion object {

        fun newIntent(
            context: Context,
            userName: String,
            drink: String,
            drinkType: String,
            additives: String
        ): Intent {
            val intent = Intent(context, OrderDetailActivity::class.java)
            intent.putExtra(USER_NAME, userName)
            intent.putExtra(DRINK, drink)
            intent.putExtra(DRINK_TYPE, drinkType)
            intent.putExtra(ADDITIVES, additives)
            return intent

        }
    }
}