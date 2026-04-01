package com.example.prodgekt1

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class MainFragment : Fragment(R.layout.fragment_main) {

    // Создаем переменную для хранения числа (счетчик)
    private var count1 = 0
    private var count2 = 0
    private var count3 = 0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Находим элементы по ID
        val textView1: TextView = view.findViewById(R.id.textView2)
        val button1: Button = view.findViewById(R.id.button3)
        val textView2: TextView = view.findViewById(R.id.textView3)
        val button2: Button = view.findViewById(R.id.button2)
        val textView3: TextView = view.findViewById(R.id.textView4)
        val button3: Button = view.findViewById(R.id.buttonprobna)

        // 2. Устанавливаем начальное значение в текстовое поле
        textView1.text = count1.toString()
        textView2.text = count2.toString()
        textView3.text = count3.toString()

        // 3. Вешаем обработчик нажатия на кнопку
        button1.setOnClickListener {
            count1++
            textView1.text = count1.toString()
        }
        button2.setOnClickListener{
            count2+=10
            textView2.text = count2.toString()
        }
        button3.setOnClickListener{
            count3+=20
            textView3.text = count3.toString()
        }
    }
}