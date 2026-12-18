import java.io.File

class Day01 : Day {
    override fun part1(): Int {
        var map: MutableMap<Int, Int> = mutableMapOf()

        val nums = File("input/day01.txt")
            .readLines()
            .map { it.trim().toInt() }
            .forEach { map[it] = (map[it] ?: 0) + 1 }

        val result = map.entries.sortedBy { it.value }
            .take(3)
            .map { it.key }
            .reduce { acc, x -> acc * x }

        return result
    }

    override fun part2(): Int {
        var map: MutableMap<Int, Int> = mutableMapOf()

        val nums = File("input/day01.txt")
            .readLines()
            .map { it.trim().toInt() }
            .forEach { map[it] = (map[it] ?: 0) + 1 }

        val result = map.entries.sortedBy { it.value }
            .take(3)
            .map { it.key }
            .reduce { acc, x -> acc * x }

        return result
    }
}
