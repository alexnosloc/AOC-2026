package aoc2026

import aoc2026.Day01.part1

class Day03Suite extends munit.FunSuite:
    val exampleInput = Utils.readInput(3, true)

    test("part 1 ex1"):
        assertEquals(Day03.part1Better(exampleInput), 30)

    test("part 2 ex1"):
        assertEquals(Day03.part2Better(exampleInput), 196)