package aoc2026

object Day03:
    def part1(inputList: List[String]): Int = 
        val input = inputList.toArray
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
    
    def part1Better(inputList: List[String]): Int = 
        val input = inputList.toArray
        val numCols = input(0).length
        val numRows = input.length
        val treeIndeces = 
            for {
                row <- (0 to numRows - 1)
                col <- (0 to numCols - 1)
                if input(row)(col) == '#'
            } yield (row, col)
        (for {
            i <- (0 to treeIndeces.length - 2)
            j <- (i + 1 to treeIndeces.length - 1).takeWhile(treeIndeces(_)._1 == treeIndeces(i)._1)
            dx = treeIndeces(j)._2 - treeIndeces(i)._2
            if ((treeIndeces(i)._1 + dx < numRows) 
                && (treeIndeces(i)._2 + dx < numCols) 
                && (input(treeIndeces(i)._1 + dx)(treeIndeces(i)._2) == '#') 
                && (input(treeIndeces(i)._1 + dx)(treeIndeces(i)._2 + dx) == '#'))
        } yield 1).sum 

    
    
    def part2Better(inputList: List[String]): Int = 
        val input = inputList.toArray
        val numRows = input.length
        val numCols = input(0).length
        val treeIndices = 
            for {
                row <- (0 to numRows - 1)
                col <- (0 to numCols - 1)
                if input(row)(col) == '#'
            } yield (row, col)
        (for{
            i <- (0 to treeIndices.length - 2)
            j <- (i + 1 to treeIndices.length - 1) 
            dy = treeIndices(j)._1 - treeIndices(i)._1
            dx = treeIndices(j)._2 - treeIndices(i)._2
            if ((treeIndices(j)._1 + dx < numRows) 
                && (treeIndices(j)._2 - dy >= 0) 
                && (treeIndices(i)._1 + dx >= 0)
                && (treeIndices(i)._2 - dy >= 0) 

                && (input(treeIndices(j)._1 + dx)(treeIndices(j)._2 - dy) == '#') 
                && (input(treeIndices(i)._1 + dx)(treeIndices(i)._2 - dy) == '#'))
        } yield 1).sum / 2
    
    def main(args: Array[String]): Unit = 
        println(part1Better(Utils.readInput(3, false)))
        println(part2Better(Utils.readInput(3, false)))
