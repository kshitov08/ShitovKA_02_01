package com.bignerdranch.android.shitovka_02_01

import androidx.fragment.app.Fragment
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText

class FierdFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_fierd, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editTextName = view.findViewById<EditText>(R.id.editTextName)
        val editTextResult = view.findViewById<EditText>(R.id.editTextResult)
        val buttonRegister = view.findViewById<Button>(R.id.buttonRegister)

        val shapeName = arguments?.getString("SHAPE_NAME") ?: "Фигура"
        val result = arguments?.getString("RESULT") ?: "0.0"

        editTextName.setText(shapeName)
        editTextResult.setText(result)

        editTextName.isEnabled = false
        editTextResult.isEnabled = false

        buttonRegister.setOnClickListener {
            activity?.supportFragmentManager?.popBackStack()
        }
    }
}