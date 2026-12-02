package aoc2026

import scala.io.Source

object Utils:

  def readInput(day: Int, test: Boolean): List[String] =
    
    val path = 
        if test then 
            f"inputs/testDay$day%02d.txt" 
        else 
            f"inputs/day$day%02d.txt"
     
    val source = Source.fromFile(path)

    try
      source.getLines().toList
    finally
      source.close()
