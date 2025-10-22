import kotlin.math.max


fun main() {

val triangle = Triangle(
    Point(1.0,1.0),
    Point(2.0,3.0),
    Point(3.0,1.0))

    val point1 = Point(1.0,1.0)
    val point2 = Point(1.0,2.0)

    println("Точка и треугольник")
    print("точка (попадает - true, не попадает - false): ")
    println(triangle.isInTriangle(point1))

    println()
    print("расстояние между точками - ")
    println(point1.getDistance(point2))

    val setOfNumber = setOf(Point(1.0, 1.0),
                            Point(2.0,2.0),
                            Point(3.0,3.0))

    println()
    println("Выбор наибольшего и наименьшего расстояний")
    getDistanceMinMax(setOfNumber)

    println()
    println("Треугольник в окружности")
    val center = triangle.centerOfTheCircle()
    val r = triangle.findTheRadis(center)
    print("точка х - ")
    println(center.x)
    print("точка у - ")
    println(center.y)
    print("радиус - ")
    println(r)

    println()
    println("Окружность в треугольнике")
    val centerCircle = triangle.centerCircle()
    val radius = triangle.findTheRadisInner()
    print("точка х - ")
    println(centerCircle.x)
    print("точка у - ")
    println(centerCircle.y)
    print("радиус - ")
    println(radius)

}

fun getDistanceMinMax(number : Set<Point>)
{
    val pointsList = number.toList()
    var minDistance = Double.MAX_VALUE
    var maxDistance = Double.MIN_VALUE

    for (i in pointsList.indices)
    {
        for(j in i+1 until pointsList.size)
        {
            val distance = pointsList[i].getDistance(pointsList[j])
            if (distance < minDistance)
            {
                minDistance = distance
            }
            if (distance> maxDistance)
            {
                maxDistance = distance
            }
        }
    }
    println("Минимальное расстояние: $minDistance")
    println("Максимальное расстояние: $maxDistance")
}