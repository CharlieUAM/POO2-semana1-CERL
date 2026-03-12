package example

fun evaluarNota(nota: Int){
    when(nota){
        in 0..69 -> println("Aprendizaje Inicial")
        in 70..79 -> println("Aprendizaje Fundamental")
        in 80..89 -> println("Aprendizaje Satisfactorio")
        in 90..100 -> println("Aprendizaje Avanzado")
        else -> println("Nota invalida")

    }
}

fun main() {
    println("Dani posee una nota de: ${evaluarNota(70)}")

}