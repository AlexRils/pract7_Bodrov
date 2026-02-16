
fun main() {

    try {
        println("введите а сторонутреугольника")
        var a: Double = readLine()!!.toDouble()

        println("введите b сторонутреугольника")
        var b: Double = readLine()!!.toDouble()

        println("введите c сторонутреугольника")
        var c: Double = readLine()!!.toDouble()
        if (a>0 && b>0 && c>0) {
            var p: Double = (a+b+c)/2

            var s:Double = Math.sqrt(p*(p-a)*(p-b)*(p-c))

            println("площадь треугольника %.2f".format(s))
        }
        else {
            println("неверно заданы значения данных")
        }
    }
    catch (e:NumberFormatException) {
        println("неверно задан формат данных")
    }


}