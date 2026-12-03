package aoc2026

object Day02:

    val wayPoints = Array("r", "o", "y", "g", "b", "v")

    def part1(input: String): Int = 
        (for i <- (0 to input.length - 2) yield {
            val difference = wayPoints.indexOf(input(i + 1).toString) - wayPoints.indexOf(input(i).toString)
                if (difference > 0) then difference
                else wayPoints.length + difference
            }).sum + (if wayPoints.indexOf(input(0).toString) == 0 then 6 
                        else wayPoints.indexOf(input(0).toString))
    
    def part2(input: String, startingPoint: String): Int = 
        input match
            case "" => 0
            case _  => {
                val groupedInput = input.groupBy((identity))
                val keyWithLongestPath = findKeyWithLongestPath(startingPoint, groupedInput.keys.map(_.toString()).toList)
                val dx = wayPoints.indexOf(keyWithLongestPath) - wayPoints.indexOf(startingPoint)
                val distanceToNextSpot = if dx > 0 then dx else wayPoints.length + dx
                (groupedInput(keyWithLongestPath(0)).length - 1) * wayPoints.length + distanceToNextSpot
                    + part2(groupedInput.removed(keyWithLongestPath(0)).values.mkString, keyWithLongestPath)
            }
            

    def findKeyWithLongestPath(key: String, keys: List[String]): String = 
        keys.maxBy(k => {val difference = wayPoints.indexOf(k) - wayPoints.indexOf(key)
            if (difference > 0) then difference
                else wayPoints.length + difference })


    def main(args: Array[String]): Unit = 
        //println(part1(Utils.readInput(2, false)(0)))
        println(part2(Utils.readInput(2, false)(0), "r"))