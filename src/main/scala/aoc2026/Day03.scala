package aoc2026

object Day03:
    def part1(input: List[String]): Int = 
        (for {
            row <- (0 to input.length - 1)
            firstTreeIndexFinder <- (0 to input(0).length - 2)
            secondTreeIndexFinder <- (firstTreeIndexFinder + 1 to input(0).length - 1)
            dx = secondTreeIndexFinder - firstTreeIndexFinder
            if ((row + dx < input.length) && input(row)(firstTreeIndexFinder).toString == "#" 
                && input(row)(secondTreeIndexFinder).toString == "#"
                && input(row + dx)(firstTreeIndexFinder).toString == "#"
                && input(row + dx)(secondTreeIndexFinder).toString == "#")
        } yield 1).sum

    def part2(input: List[String]): Int = 
        val numRows = input.length
        val numCols = input(0).length
        (for {
            firstTreeRow <- (0 to numRows - 2)
            firstTreeCol <- (0 to numCols - 2)
            if (input(firstTreeRow)(firstTreeCol) == '#')
            
            secondTreeRow <- (firstTreeRow to numRows - 1)
            secondTreeCol <- (firstTreeCol + 1 to numCols - 1)
            if (input(secondTreeRow)(secondTreeCol) == '#')
            
            dx = secondTreeCol - firstTreeCol
            dy = secondTreeRow - firstTreeRow
            if ((secondTreeRow + dx < input.length) && (secondTreeCol - dy >= 0) && (firstTreeCol - dy >= 0) && (firstTreeRow + dx < input.length)
                && input(secondTreeRow + dx)(secondTreeCol - dy) == '#'
                && input(firstTreeRow + dx)(firstTreeCol - dy) == '#')
        } yield 1).sum 
    
    
    def main(args: Array[String]): Unit = 
        println(part1(Utils.readInput(3, false)))
        println(part2(Utils.readInput(3, false)))
