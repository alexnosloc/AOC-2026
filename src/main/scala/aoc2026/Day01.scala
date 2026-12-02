package aoc2026

object Day01:
    
    def part1(input: List[String]): Int = 
        input.groupBy(identity).toSeq.sortWith(_._2.length > _._2.length).take(3).foldLeft(1)((acc, t) => acc * t._1.toInt)
    
    def part2(input: List[String]): Int = 
        input.groupBy(identity).toSeq.map((k, v) => (v.length, k)).sorted.take(3).foldLeft(1)((acc, t) => acc * t._2.toInt)
        

    def main(args: Array[String]): Unit = 
        val input = Utils.readInput(1, false)

        println(s"Part 1: ${part1(input)}")
        println(s"Part 2: ${{part2(input)}}")