class Evaluador{
    var calificacion : Int = 0
    fun resultado(): String{
        return when{
            calificacion < 6 -> "Reprobado"
            calificacion in 6..7 -> "Suficiente"
            calificacion in 8..9 -> "Bueno"
            calificacion == 10  -> "Excelente"
            else -> "Calificacion no encontrada"
        }
    }
}
fun main(){
    val eval = Evaluador()
    eval.calificacion=8
    println(eval.resultado())
}