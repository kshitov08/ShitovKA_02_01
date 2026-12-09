package com.bignerdranch.android.shitovka_02_01

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            goToFierst()
        }
    }

    fun goToFierst() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, FierstFragment())
            .commit()
    }

    fun goToSecond() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, SecondFragment())
            .addToBackStack(null)
            .commit()
    }
    fun goToFierd(data: Bundle) {
        val fierdFragment = FierdFragment()
        fierdFragment.arguments = data
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fierdFragment)
            .addToBackStack(null)
            .commit()
    }
}