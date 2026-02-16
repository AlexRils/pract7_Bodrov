fun main() {

    try {

        println("введите K")
        var k: Int = readLine()!!.toInt()

        var one = k/100
        var two = k/10%10
        var three = k%10

        println(one)
        println(two)
        println(three)

        var chek: Int=two-one

        when (two+chek) {
           three -> println("арифметическая прогрессия есть")
            else -> {
                println("арифметической прогрессии нет")
            }

        }

    }
    catch (e:NumberFormatException) {
        println("Неверный ввод данных")
    }

}