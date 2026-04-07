package com.example.rabota8

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.rabota8.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Кнопка сложения
        binding.btnSum.setOnClickListener {
            performOperation(Operation.ADD)
        }

        // Кнопка вычитания
        binding.btnSubtract.setOnClickListener {
            performOperation(Operation.SUBTRACT)
        }

        // Кнопка очистки (обычный клик)
        binding.btnClear.setOnClickListener {
            clearFields()
        }

        // Кнопка очистки (долгое нажатие)
        binding.btnClear.setOnLongClickListener {
            clearFields()
            Toast.makeText(this, "Поля очищены долгим нажатием", Toast.LENGTH_SHORT).show()
            true
        }
    }

    private fun performOperation(operation: Operation) {
        val numbers = getValidatedNumbers()

        if (numbers == null) {
            binding.tvResult.text = "Результат: —"
            return
        }

        val (num1, num2) = numbers

        val result = when (operation) {
            Operation.ADD -> {
                binding.tvOperation.text = "Операция: сложение"
                num1 + num2
            }
            Operation.SUBTRACT -> {
                binding.tvOperation.text = "Операция: вычитание"
                num1 - num2
            }
        }

        displayResult(result)
    }

    private fun getValidatedNumbers(): Pair<Double, Double>? {
        val firstNumberStr = binding.editNumberOne.text.toString()
        val secondNumberStr = binding.editNumberTwo.text.toString()

        if (firstNumberStr.isEmpty() || secondNumberStr.isEmpty()) {
            Toast.makeText(this, "Заполните оба поля", Toast.LENGTH_SHORT).show()
            binding.tvResult.text = "Ошибка ввода"
            return null
        }

        val num1 = firstNumberStr.toDoubleOrNull()
        val num2 = secondNumberStr.toDoubleOrNull()

        if (num1 == null || num2 == null) {
            Toast.makeText(this, "Неверное число", Toast.LENGTH_SHORT).show()
            binding.tvResult.text = "Ошибка формата"
            return null
        }

        return Pair(num1, num2)
    }

    private fun displayResult(result: Double) {
        val resultText = if (result == result.toInt().toDouble()) {
            "Результат: ${result.toInt()}"
        } else {
            "Результат: $result"
        }
        binding.tvResult.text = resultText
    }

    private fun clearFields() {
        binding.editNumberOne.text.clear()
        binding.editNumberTwo.text.clear()
        binding.tvResult.text = "Результат: —"
        binding.tvOperation.text = "Операция: —"
    }

    private enum class Operation {
        ADD, SUBTRACT
    }
}