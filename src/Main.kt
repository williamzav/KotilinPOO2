class Descuento{
    var monto : Double = 0.0


    fun calcularDescuento(): Double{
        if(monto<1000.0){
            return 0.0
        }else if(monto >= 1000.0 && monto < 2999.0){
            return monto*.10

        }else if(monto>=3000){
            return monto*.20
        }
        return 0.0
    }
    fun totalPagar():Double{
        return monto-calcularDescuento()
    }
}
fun main(){
    val compra = Descuento()
    compra.monto=3200.0
    println(compra.calcularDescuento())
    println(compra.totalPagar())
}