import kotlin.math.abs
import kotlin.math.hypot

data class Point(val x: Double, val y: Double)

class Triangle(
    private val a: Point,
    private val b: Point,
    private val c: Point
) {
    private fun distance(p1: Point, p2: Point): Double =
        hypot(p1.x - p2.x, p1.y - p2.y)

    fun perimeter(): Double =
        distance(a, b) + distance(b, c) + distance(c, a)

    fun area(): Double = abs(
        (b.x - a.x) * (c.y - a.y) - (b.y - a.y) * (c.x - a.x)
    ) / 2.0

    fun print() {
        println("Triangle: A=(${a.x}, ${a.y}), B=(${b.x}, ${b.y}), C=(${c.x}, ${c.y})")
        println("Perimeter: ${perimeter()}")
        println("Area: ${area()}")
    }
}

fun main() {
    val triangle = Triangle(
        Point(0.0, 0.0),
        Point(4.0, 0.0),
        Point(0.0, 3.0)
    )
    triangle.print()
}
