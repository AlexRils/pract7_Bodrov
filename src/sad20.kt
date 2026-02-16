fun main() {

try {

    println("введите x графика")
    var x:Double = readLine()!!.toDouble()

    println("введите y графика")
    var y:Double = readLine()!!.toDouble()

    

}
catch (e:NumberFormatException) {
    println("неверный ввод данных")
}

}