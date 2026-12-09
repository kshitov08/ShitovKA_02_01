package com.bignerdranch.android.shitovka_02_01

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class FierstFragment : Fragment(R.layout.fragment_fierst) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editLogin = view.findViewById<EditText>(R.id.editTextLogin)
        val editPassword = view.findViewById<EditText>(R.id.editTextPassword)
        val btnRegister = view.findViewById<Button>(R.id.button_sign)

        btnRegister.setOnClickListener {
            val login = editLogin.text.toString()
            val password = editPassword.text.toString()

            if (login == "" || password == "") {
                Toast.makeText(requireContext(), "Введите логин и пароль", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
                (activity as? MainActivity)?.goToSecond()
        }
    }
}