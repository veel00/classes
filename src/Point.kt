import kotlin.math.pow
import kotlin.math.sqrt


data class Point(val x: Double, val y: Double) {
    fun getDistance(other: Point): Double {
        return sqrt((other.x - x).pow(2) + (other.y - y).pow(2))
    }
}