package aoc2026

class Day01Suite extends munit.FunSuite:

    val exampleInput = Utils.readInput(1, true)

    test("part 1 example"):
        assertEquals(Day01.part1(exampleInput), 186276)
    
    test("part 2 example"):
        assertEquals(Day01.part2(exampleInput), 193050)