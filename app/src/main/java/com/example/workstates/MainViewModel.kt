package com.example.workstates

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class MainViewModel : ViewModel() {

    private val _squares = MutableLiveData<Squares>()
    val squares: LiveData<Squares> = _squares

    init {
        generateSquares()
    }

    fun generateSquares() {
        _squares.value = createSquares()
    }

    private fun createSquares(): Squares {
        return Squares(
            size = Random.nextInt(from = 5, until = 11),
            colorProducer = { Random.nextInt(until = 0xFFFFFF) or 0xFF000000.toInt() }
        )
    }
}
