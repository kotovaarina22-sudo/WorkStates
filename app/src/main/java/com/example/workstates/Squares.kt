package com.example.workstates

class Squares private constructor(
    val size: Int,
    val colors: List<Int>
) {
    constructor(
        size: Int,
        colorProducer: () -> Int
    ) : this(
        size = size,
        colors = List(size * size) { colorProducer() }
    )
}