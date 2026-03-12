package example

fun main(){
    val age: Int = 19
    val name: String = "Steven"
    val salary: Double = 1250.0
    val isSingle: Boolean = true


    println("Nombre $name tiene $age.")
    println("Posee un salario de $salary semanal")
    if(isSingle){
        println("Feliz")
    }
    else{
        println("Feliz, pero solo con una")
    }
    println("$name ha tenido estas novias: ")
    for (i in 1..10){
        println("Novia # $i")
    }
    println("Esperando a la indicada")
    for(i in 10 downTo 1 step 2){
        println("La indicada $i: ")
    }



}