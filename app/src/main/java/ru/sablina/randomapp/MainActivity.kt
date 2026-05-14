package ru.sablina.randomapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ru.sablina.randomapp.R

class MainActivity : AppCompatActivity() {

    private lateinit var computerGuess: TextView
    private lateinit var rangeText: TextView
    private lateinit var lessButton: Button
    private lateinit var equalButton: Button
    private lateinit var greaterButton: Button
    private lateinit var resetButton: Button
    private lateinit var nextButton: Button

    private var min = 0
    private var max = 100
    private var currentGuess = 50
    private var gameActive = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        computerGuess = findViewById(R.id.computerGuess)
        rangeText = findViewById(R.id.rangeText)
        lessButton = findViewById(R.id.lessButton)
        equalButton = findViewById(R.id.equalButton)
        greaterButton = findViewById(R.id.greaterButton)
        resetButton = findViewById(R.id.resetButton)
        nextButton = findViewById(R.id.nextButton)

        newGame()

        lessButton.setOnClickListener {
            if (gameActive) {
                max = currentGuess - 1
                makeGuess()
            }
        }

        greaterButton.setOnClickListener {
            if (gameActive) {
                min = currentGuess + 1
                makeGuess()
            }
        }

        equalButton.setOnClickListener {
            if (gameActive) {
                computerGuess.text = "Ура! Я угадал!"
                gameActive = false
            }
        }

        resetButton.setOnClickListener {
            newGame()
        }

        nextButton.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }
    }

    private fun newGame() {
        min = 0
        max = 100
        gameActive = true
        makeGuess()
    }

    private fun makeGuess() {
        if (min > max) {
            computerGuess.text = "Не жульничайте!"
            gameActive = false
            return
        }

        currentGuess = (min + max) / 2
        computerGuess.text = currentGuess.toString()
        rangeText.text = "Диапазон: $min - $max"
    }
}