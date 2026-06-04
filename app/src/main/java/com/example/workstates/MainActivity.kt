package com.example.workstates

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import com.example.workstates.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel by viewModels<MainViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.squares.observe(this) {
            renderSquares(it)
        }

        binding.generateColorsButton.setOnClickListener { viewModel.generateSquares() }
    }

    private fun renderSquares(squares: Squares) = with(binding) {
        colorContainer.removeAllViews()

        val identifiers = squares.colors.indices.map { View.generateViewId() }

        for (i in squares.colors.indices) {

            val row = i / squares.size
            val column = i % squares.size

            val view = View(this@MainActivity)
            view.setBackgroundColor(squares.colors[i])
            view.id = identifiers[i]

            val params = ConstraintLayout.LayoutParams(0, 0)
            val margin = resources.getDimensionPixelSize(R.dimen.space)
            params.setMargins(margin, margin, margin, margin)
            view.layoutParams = params

            // startToX constraint
            if (column == 0)
                params.startToStart = ConstraintLayout.LayoutParams.PARENT_ID
            else
                params.startToEnd = identifiers[i - 1]

            // endToX constraint
            if (column == squares.size - 1)
                params.endToEnd = ConstraintLayout.LayoutParams.PARENT_ID
            else
                params.endToStart = identifiers[i + 1]

            // topToX constraint
            if (row == 0)
                params.topToTop = ConstraintLayout.LayoutParams.PARENT_ID
            else
                params.topToBottom = identifiers[i - squares.size]

            // bottomToX constraint
            if (row == squares.size - 1)
                params.bottomToBottom = ConstraintLayout.LayoutParams.PARENT_ID
            else
                params.bottomToTop = identifiers[i + squares.size]

            colorContainer.addView(view)
        }
    }
}
