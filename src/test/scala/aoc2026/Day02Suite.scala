package aoc2026

class Day02Suite extends munit.FunSuite:

    val exampleInput = Utils.readInput(2, true);

    test("part 1 example 1"):
        assertEquals(Day02.part1(exampleInput(0)), 11)
    
    test("part 1 example 2"):
        assertEquals(Day02.part1(exampleInput(1)), 30)

    test("part 1 example 3"): 
        assertEquals(Day02.part1(exampleInput(2)), 35)
    
    test("part 2 ex 1"): 
        assertEquals(Day02.part2(exampleInput(3), "r"), 33)
    
    test("part 2 ex 2"):
        assertEquals(Day02.part2(exampleInput(4), "r"), 55)
    
    test("part 2 ex 3"):
        assertEquals(Day02.part2(exampleInput(5), "r"), 103)