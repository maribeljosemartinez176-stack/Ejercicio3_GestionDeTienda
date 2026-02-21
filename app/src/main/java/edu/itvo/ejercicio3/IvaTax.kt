package edu.itvo.ejercicio3

class IvaTax : Tax {
    override fun calculate(amount: Double): Double {
        return amount * 0.16
    }
}
