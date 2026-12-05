package aoc2026


object Day04:
    def part1(input: List[String]): Int = 
        input.map(b => minBarInstructionNum(b)).sum

    def minBarInstructionNum(barcode: String): Int = 
        val length = barcode.length
        // val nonTrivialChars = barcode.filter(c => c != '?')
        val distinctChars = barcode.filter(c => c != '?').toSet
        val nonTrivIndices = (for { i <- (0 to length - 1) if (barcode(i) != '?') } yield (barcode(i), i)).toList
        if distinctChars.isEmpty then 
            1 
        else if distinctChars.size == barcode.length then 
            distinctChars.size
        else 
            getFristCompatibleLength(distinctChars, nonTrivIndices, Map.empty, distinctChars.size) 

 
    def isLengthCompatible(distinctChars: Set[Char], nonTrivIndices: List[(Char, Int)], takenIndices: Map[Int, Char], length: Int): Boolean = 
        nonTrivIndices match
            case head :: next => 
                isNonTrivCharCompatible(head, takenIndices, length) 
                    && isLengthCompatible(distinctChars, next, takenIndices + (head._2 % length -> head._1), length)

            case scala.collection.immutable.Nil => true 
        

    def isNonTrivCharCompatible(c: (Char, Int), takenIndices: Map[Int, Char], lengthMin: Int): Boolean = 
        val index = c._2
        val posInSol = index % lengthMin
        if (takenIndices.keys.toList.contains(posInSol)) then 
            (takenIndices(posInSol) == c._1)  
        else 
            true 
    
    def part2(input: List[String]): Int = 
        val barcode = input.mkString
        minBarInstructionNum(barcode)
 
    def main(args: Array[String]): Unit =
        val input = Utils.readInput(4, false)

        println(part1(input))
        println(part2(input))

    def getFristCompatibleLength(distinctChars: Set[Char], nonTrivIndices: List[(Char, Int)], takenIndices: Map[Int, Char], startingLength: Int): Int = 
        if isLengthCompatible(distinctChars, nonTrivIndices, Map.empty, startingLength) then 
            startingLength
        else
            getFristCompatibleLength(distinctChars, nonTrivIndices, Map.empty, startingLength + 1)
            
