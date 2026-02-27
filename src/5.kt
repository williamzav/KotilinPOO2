class Comparador{
    var numero1: Int = 0
    var numero2: Int = 0
    fun comparar():String{
        if (numero1 == numero2){
            return "Son iguales"
        }else if (numero1 > numero2){
            return "numero 1 es mayor"
        }else if (numero1 < numero2){
            return "numero 2 es mayor"
        }
        return "error"
    }
}
fun main(){
    val comp = Comparador()
    comp.numero1 = 10
    comp.numero2 = 10
    println(comp.comparar())
}