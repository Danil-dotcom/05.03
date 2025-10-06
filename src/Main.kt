import kotlin.math.sqrt
import kotlin.math.pow

class Point(val x: Double, val y: Double) {
    fun distanceTo(other: Point): Double {
        return sqrt((x - other.x).pow(2) + (y - other.y).pow(2))
    }

    override fun toString(): String {
        return "($x, $y)"
    }
}

fun main() {
    val points = mutableListOf<Point>()

    // колличество точек
    var count: Int
    do {
        print("Введите количество точек (больше 2): ")
        count = readLine()!!.toIntOrNull() ?: 0
        if (count <= 2) {
            println("Ошибка: количество точек должно быть больше 2!")
        }
    } while (count <= 2)

    // Ввод точек
    println("\nВведите координаты точек:")
    for (i in 1..count) {
        println("Точка $i:")
        print("x$i: ")
        val x = readLine()!!.toDouble()
        print("y$i: ")
        val y = readLine()!!.toDouble()
        points.add(Point(x, y))
    }

    // Поиск мин макс
    var minDistance = Double.MAX_VALUE
    var maxDistance = 0.0
    var minPoint1 = points[0]
    var minPoint2 = points[1]
    var maxPoint1 = points[0]
    var maxPoint2 = points[1]

    // Перебор
    for (i in 0 until points.size - 1) {
        for (j in i + 1 until points.size) {
            val distance = points[i].distanceTo(points[j])

            if (distance < minDistance) {
                minDistance = distance
                minPoint1 = points[i]
                minPoint2 = points[j]
            }

            if (distance > maxDistance) {
                maxDistance = distance
                maxPoint1 = points[i]
                maxPoint2 = points[j]
            }
        }
    }

    // Вывод результатов
    println("\nРезультаты:")
    println("Минимальное расстояние: ${"%.2f".format(minDistance)}")
    println("Между точками: $minPoint1 и $minPoint2")
    println("Максимальное расстояние: ${"%.2f".format(maxDistance)}")
    println("Между точками: $maxPoint1 и $maxPoint2")
}