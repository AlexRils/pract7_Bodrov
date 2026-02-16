fun main() {

    try {

        println("введите а треугольника")
        var a: Double = readLine()!!.toDouble()

         if (a>0) {

             var s: Double = Math.pow(a, 2.0)*Math.sqrt(3.0)/4
             var r: Double = a*Math.sqrt(3.0)/6
             var o:Double = a/Math.sqrt(3.0)

             println("площадь %.2f".format(s))
             println("радиус вписаной  %.2f".format(r))
             println("радиус описаной  %.2f".format(o))

         }
        else {
            println("ошибка")
         }

    }
    catch (e:NumberFormatException) {
        println("неверный формат данных")
    }


}