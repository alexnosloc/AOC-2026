package aoc2026

class Day04Suite extends munit.FunSuite:
    val input = Utils.readInput(4, true)

    //test("part 1 ex 1"):
        //assertEquals(Day04.minBarInstructionNum(input), 1)

    test("part 2 ex 1"): 
        assertEquals(Day04.part2(input), 16)