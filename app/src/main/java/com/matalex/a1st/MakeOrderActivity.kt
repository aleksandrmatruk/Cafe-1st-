package com.matalex.a1st

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

private const val USER_NAME = "userName"

class MakeOrderActivity : AppCompatActivity() {

    private lateinit var textViewGreetings: TextView
    private lateinit var textViewAdditives: TextView

    private lateinit var radioGroupDrinks: RadioGroup
    private lateinit var radioButtonTea: RadioButton
    private lateinit var radioButtonCoffee: RadioButton

    private lateinit var checkboxSugar: CheckBox
    private lateinit var checkboxMilk: CheckBox
    private lateinit var checkboxLemon: CheckBox

    private lateinit var spinnerTea: Spinner
    private lateinit var spinnerCoffee: Spinner

    private lateinit var buttonMakeOrder: Button

    private lateinit var drink: String
    private lateinit var userName: String


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_make_order)

        initViews()
        setupUserName()
        radioGroupDrinks.setOnCheckedChangeListener { group, checkedId ->
            if (checkedId == radioButtonTea.id) {
                onUserChoseTea()

            } else if (checkedId == radioButtonCoffee.id) {
                onUserChoseCoffee()

            }
        }
        radioButtonTea.isChecked = true

        buttonMakeOrder.setOnClickListener {
            onUserMadeOrder()
        }

    }

    private fun onUserMadeOrder() {
        val additives = ArrayList<String>()
        if (checkboxSugar.isChecked) {
            additives.add(checkboxSugar.text.toString())
        }
        if (checkboxMilk.isChecked) {
            additives.add(checkboxMilk.text.toString())
        }
        if (radioButtonTea.isChecked && checkboxLemon.isChecked) {
            additives.add(checkboxLemon.text.toString())
        }

        var drinkType = ""
        if (radioButtonTea.isChecked) {
            drinkType = spinnerTea.selectedItem.toString()
        } else if (radioButtonCoffee.isChecked) {
            drinkType = spinnerCoffee.selectedItem.toString()
        }
        val intent =
            OrderDetailActivity.newIntent(
                this,
                userName,
                drink,
                drinkType,
                additives.toString()
            )
        startActivity(intent)
    }

    private fun onUserChoseTea() {
        drink = getString(R.string.tea)
        textViewAdditives.text = getString(R.string.additives_hint, drink)
        checkboxLemon.visibility = View.VISIBLE
        spinnerTea.visibility = View.VISIBLE
        spinnerCoffee.visibility = View.INVISIBLE
    }

    private fun onUserChoseCoffee() {
        drink = getString(R.string.coffee)
        textViewAdditives.text = getString(R.string.additives_hint, drink)
        checkboxLemon.visibility = View.INVISIBLE
        spinnerTea.visibility = View.INVISIBLE
        spinnerCoffee.visibility = View.VISIBLE
    }

    private fun setupUserName() {
        userName = intent.getStringExtra(USER_NAME).toString()
        val greetings = getString(R.string.greetings, userName)
        textViewGreetings.text = greetings
    }

    private fun initViews() {
        textViewGreetings = findViewById(R.id.textViewGreetings)
        textViewAdditives = findViewById(R.id.textViewAdditives)
        radioGroupDrinks = findViewById(R.id.radioGroupDrinks)
        radioButtonTea = findViewById(R.id.radioButtonTea)
        radioButtonCoffee = findViewById(R.id.radioButtonCoffee)
        checkboxSugar = findViewById(R.id.checkboxSugar)
        checkboxMilk = findViewById(R.id.checkboxMilk)
        checkboxLemon = findViewById(R.id.checkboxLemon)
        spinnerTea = findViewById(R.id.spinnerTea)
        spinnerCoffee = findViewById(R.id.spinnerCoffee)
        buttonMakeOrder = findViewById(R.id.buttonMakeOrder)
    }

    companion object {
        fun newIntent(context: Context, userName: String): Intent {
            val intent = Intent(context, MakeOrderActivity::class.java)
            intent.putExtra(USER_NAME, userName)
            return intent
        }
    }
}