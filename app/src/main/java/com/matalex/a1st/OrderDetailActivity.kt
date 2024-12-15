package com.matalex.a1st

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

private const val USER_NAME = "userName"

private const val DRINK = "drink"

private const val DRINK_TYPE = "drinkType"

private const val ADDITIVES = "additives"

class OrderDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_detail)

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