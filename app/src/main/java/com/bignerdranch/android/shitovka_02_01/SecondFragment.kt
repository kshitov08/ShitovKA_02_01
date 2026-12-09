package com.bignerdranch.android.shitovka_02_01

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class SecondFragment : Fragment() {

    private var selectedShape = "Круг"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val spinner = view.findViewById<Spinner>(R.id.spinnerShapes)
        val imageView = view.findViewById<ImageView>(R.id.imageViewShape)
        val editValue = view.findViewById<EditText>(R.id.editTextValue)
        val btnCalculate = view.findViewById<Button>(R.id.buttonCalculate)

        val shapes = arrayOf("Круг", "Треугольник")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, shapes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        imageView.setImageResource(R.drawable.image3)

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position == 0) {
                    imageView.setImageResource(R.drawable.image2)
                    editValue.hint = "Введите периметр P"
                    selectedShape = "Круг"
                } else {
                    imageView.setImageResource(R.drawable.image3) // Проверь, что эта картинка есть в drawable!
                    editValue.hint = "Введите сторону a"
                    selectedShape = "Треугольник"
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnCalculate.setOnClickListener {
            val valueStr = editValue.text.toString()

            if (valueStr == "") {
                Toast.makeText(requireContext(), "Введите значение!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            var value: Double = 0.0
            try {
                value = java.lang.Double.parseDouble(valueStr)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Введите корректное число!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = if (spinner.selectedItemPosition == 0) {
                value / (2 * 3.14159)
            } else {
                3 * value
            }

            val roundedResult = Math.round(result * 100.0) / 100.0

            val bundle = Bundle()
            bundle.putString("SHAPE_NAME", selectedShape)
            bundle.putString("RESULT", roundedResult.toString())

            (activity as? MainActivity)?.goToFierd(bundle)
        }
    }
}