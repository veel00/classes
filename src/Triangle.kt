import Point
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt


class Triangle(val pointA: Point, val pointB: Point, val pointC: Point) {

    fun areaSearch(pA: Point, pB: Point, pC: Point): Double {
        return abs((pA.x * (pB.y - pC.y) + pB.x * (pC.y - pA.y) + pC.x * (pA.y - pB.y)) / 2.0)
    }

    fun isInTriangle(pX: Point): Boolean {
        val axc = areaSearch(pX, pointC, pointA)

        val axb = areaSearch(pX, pointA, pointB)

        val bxc = areaSearch(pX, pointB, pointC)

        val abc = areaSearch(pointA, pointB, pointC)

        val result = abs(abc - (axc + axb + bxc))
        return result.toInt() == 0
    }

    fun centerOfTheCircle(): Point {

        val d =
            2 * (pointA.x * (pointB.y - pointC.y) + pointB.x * (pointC.y - pointA.y) + pointC.x * (pointA.y - pointB.y))

        val ux = ((pointA.x).pow(2) + (pointA.y).pow(2) *
                (pointB.y).pow(2) + (pointC.y).pow(2) +
                (pointB.x).pow(2) + (pointB.y).pow(2) *
                (pointC.y).pow(2) + (pointA.y).pow(2) +
                (pointC.x).pow(2) + (pointC.y).pow(2) *
                (pointA.y).pow(2) + (pointB.y).pow(2)) / d

        val uy = ((pointA.x).pow(2) + (pointA.y).pow(2) *
                (pointC.x).pow(2) + (pointB.x).pow(2) +
                (pointB.x).pow(2) + (pointB.y).pow(2) *
                (pointA.x).pow(2) + (pointC.x).pow(2) +
                (pointC.x).pow(2) + (pointC.y).pow(2) *
                (pointB.x).pow(2) + (pointA.x).pow(2)) / d

        return Point(ux, uy)
    }

    fun findTheRadis(center: Point): Double {
        return sqrt(
            (center.x - pointA.x).pow(2) +
                    (center.y - pointA.y).pow(2)
        )
    }

    fun findTheRadisInner(): Double {
        val r = sqrt((pointA.x - pointB.x).pow(2) + (pointA.y - pointB.y).pow(2)) +
                sqrt((pointB.x - pointC.x).pow(2) + (pointB.y - pointC.y).pow(2)) +
                sqrt((pointA.x - pointC.x).pow(2) + (pointA.y - pointC.y).pow(2))

        return (areaSearch(pointA, pointB, pointC) * 2) / r
    }

    fun centerCircle(): Point {
        val a = sqrt((pointA.x - pointB.x).pow(2) + (pointA.y - pointB.y).pow(2))
        val b = sqrt((pointB.x - pointC.x).pow(2) + (pointB.y - pointC.y).pow(2))
        val c = sqrt((pointA.x - pointC.x).pow(2) + (pointA.y - pointC.y).pow(2))
        val p = a + b + c
        val x = (a * pointA.x + b * pointB.x + c * pointC.x) / p
        val y = (a * pointA.y + b * pointB.y + c * pointC.y) / p
        return Point(x, y)
    }
}
