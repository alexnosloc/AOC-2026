package aoc2026

import scala.io.Source

object Utils:

  def readInput(day: Int): List[String] =
    val path = f"inputs/day$day%02d.txt"

    val source = Source.fromFile(path)

    try
      source.getLines().toList
    finally
      source.close()
