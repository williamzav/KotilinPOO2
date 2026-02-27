class Propina{
    var consumo : Double = 0.0
    fun calcularPropina(): Double {
        if (consumo < 500.0) {
            return consumo*.05
        }else if(consumo in 500.0..999.0){
            return consumo*.10
        }else if (consumo>1000){
            return consumo*.15
        }
        return 0.0
    }
    fun totalconPropina(): Double {
        return consumo+calcularPropina()
    }
}
fun main(){
    val cuenta = Propina()
    cuenta.consumo=800.0
    println(cuenta.calcularPropina())
    println(cuenta.totalconPropina())
}