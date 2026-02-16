fun main() {


try {

   println("введите x1")
    var x1:Double = readLine()!!.toDouble()

    println("введите y1")
    var y1:Double = readLine()!!.toDouble()

    println("введите x2")
    var x2:Double = readLine()!!.toDouble()

    println("введите y2")
    var y2:Double = readLine()!!.toDouble()

    println("введите x3")
    var x3:Double = readLine()!!.toDouble()

    println("введите y3")
    var y3:Double = readLine()!!.toDouble()

    println("введите x4")
    var x4:Double = readLine()!!.toDouble()

    println("введите y4")
    var y4:Double = readLine()!!.toDouble()


    var dmx1: Double = x2-x1
    var dmy1: Double = y2-y1

   var dnx: Double = x4-x3
   var dny: Double = y4-y3

  var chek: Double = dmx1*dny-dmy1*dnx

 when (chek) {
  0.0 -> println("они параллельные")
  else -> {
   println("они не параллельные")

   var toch: Double=(x3-x1)*dny-(y3-y1)*dnx/chek

   var x: Double = x1+toch *dmx1
   var y:Double = y1+toch*dmy1

   println("координаты пересечения x %.2f".format(x))
   println("координаты пересечения y %.2f".format(y))

  }
 }

}
catch (e:NumberFormatException) {

    println("неверный ввод данных")

}

}