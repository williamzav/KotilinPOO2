class ValidadorEdad{
    var edad: Int = 0

    fun categoria(): String{
        return when{
            edad < 18 -> "Menor de edad"
            edad in 18..64 -> "Adulto"
            edad > 64 -> "Adulto mayor"
            else -> "Edad no encontrada"
        }
    }
}
fun main(){
    val persona = ValidadorEdad()
    persona.edad = 70
    println(persona.categoria())
}

