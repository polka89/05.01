
import kotlin.math.sqrt
import kotlin.math.pow
fun main() {
    println("Введите координату x первой точки:")
    val x1 = readLine()?.toDoubleOrNull()?: 0.0
    println("Введите координату у первой точки:")
    val y1 = readLine()?.toDoubleOrNull()?: 0.0
    println("Введите координату х второй точки:")
    val x2 = readLine()?.toDoubleOrNull()?: 0.0
    println("Введите координату y второй точки:")
    val  y2 = readLine()?.toDoubleOrNull()?: 0.0
    val  point1 = Point(x1, y1)
    val point2 = Point(x2, y2)
    val distance = sqrt((point1.x - point2.x).pow(2) + (point1.y - point2.y).pow(2))
    println("Расстояние между точками: $distance")
}