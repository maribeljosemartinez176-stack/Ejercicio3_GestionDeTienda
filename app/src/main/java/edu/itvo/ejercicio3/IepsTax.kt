package edu.itvo.ejercicio3

class IepsTax : Tax {
    override fun calculate(amount: Double): Double {
        return amount * 0.08
    }
}
