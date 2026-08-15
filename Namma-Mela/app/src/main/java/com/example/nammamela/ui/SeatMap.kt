package com.example.nammamela.ui

data class Seat(
    val id: String,
    var selected: Boolean = false,
    var booked: Boolean = false
)

object SeatMap {
    fun create64Seats(): List<Seat> =
        ('A'..'H').flatMap { row ->
            (1..8).map { number -> Seat("$row$number") }
        }
}
