package FichaFuncional1

import java.util.*

class main {
    fun getLambda(name : String) : (Int) -> Boolean {
        return when(name) {
            "ePar" -> { x -> x % 2 == 0 }
            "entre10e20" -> { it -> it in 10..20 }
            "menor5Maior25" -> { it -> it !in 5..25 }
            else -> { _ -> false}
        }
    }
    fun transformaArray(numeros :Array<Int>, f: (Int) -> Boolean) : Array<Boolean>{
        val array = Array(numeros.size){ false }
        var position = 0
        for ( numero in numeros) {
            array[position] = f(numero)
        }
        return array
    }
    fun main() {
        val resultado = transformaArray(arrayOf(5,15,25), getLambda("entre10e20"))
        println(Arrays.toString(resultado))
    }
}