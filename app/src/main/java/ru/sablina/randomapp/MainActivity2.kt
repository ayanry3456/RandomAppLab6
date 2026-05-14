package ru.sablina.randomapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ru.sablina.randomapp.R
import kotlin.random.Random

class MainActivity2 : AppCompatActivity() {

    private lateinit var hintText: TextView
    private lateinit var rangeInfoText: TextView
    private lateinit var guessInput: EditText
    private lateinit var submitButton: Button
    private lateinit var messageText: TextView
    private lateinit var attemptsText: TextView
    private lateinit var newGameButton: Button
    private lateinit var backButton: Button

    private var secretNumber = 0
    private var maxRange = 0
    private var attempts = 0
    private var gameActive = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        // Находим все элементы
        hintText = findViewById(R.id.hintText)
        rangeInfoText = findViewById(R.id.rangeInfoText)
        guessInput = findViewById(R.id.guessInput)
        submitButton = findViewById(R.id.submitButton)
        messageText = findViewById(R.id.messageText)
        attemptsText = findViewById(R.id.attemptsText)
        newGameButton = findViewById(R.id.newGameButton)
        backButton = findViewById(R.id.backButton)

        newGame()

        submitButton.setOnClickListener {
            checkGuess()
        }

        newGameButton.setOnClickListener {
            newGame()
        }

        backButton.setOnClickListener {
            finish()
        }
    }

    private fun newGame() {
        maxRange = Random.nextInt(10, 501)

        secretNumber = Random.nextInt(0, maxRange + 1)

        attempts = 0
        gameActive = true

        hintText.text = "Угадайте число от 0 до $maxRange"
        rangeInfoText.text = "Конец диапазона: $maxRange"
        messageText.text = ""
        attemptsText.text = "Попыток: 0"
        guessInput.text.clear()
        guessInput.isEnabled = true
        submitButton.isEnabled = true
    }

    private fun checkGuess() {
        if (!gameActive) {
            messageText.text = "Игра окончена! Нажмите 'Новая игра'"
            return
        }

        val input = guessInput.text.toString()
        if (input.isEmpty()) {
            messageText.text = "Введите число!"
            return
        }

        val userGuess = input.toInt()
        if (userGuess < 0 || userGuess > maxRange) {
            messageText.text = "Число должно быть от 0 до $maxRange!"
            return
        }

        attempts++
        attemptsText.text = "Попыток: $attempts"

        when {
            userGuess < secretNumber -> {
                messageText.text = "Больше! Число $userGuess слишком маленькое"
                guessInput.text.clear()
            }
            userGuess > secretNumber -> {
                messageText.text = "Меньше! Число $userGuess слишком большое"
                guessInput.text.clear()
            }
            else -> {
                messageText.text = "Поздравляю! Вы угадали число $secretNumber за $attempts попыток! 🎉"
                gameActive = false
                guessInput.isEnabled = false
                submitButton.isEnabled = false
            }
        }
    }
}