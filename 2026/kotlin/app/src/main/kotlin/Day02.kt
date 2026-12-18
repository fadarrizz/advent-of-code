import java.io.File

private const val WAYPOINTS = "roygbv"

class Day02 : Day {
    val input = File("input/day02.txt").readText()

    fun distance(from: Char, to: Char): Int =
        Math.floorMod(WAYPOINTS.indexOf(to) - WAYPOINTS.indexOf(from) - 1, WAYPOINTS.length) + 1

    fun totalDistance(path: String): Int = (WAYPOINTS.first() + path).zipWithNext(::distance).sum()

    override fun part1(): Int {
        return totalDistance(this.input)
    }

    override fun part2(): Int {
        var remaining = input.groupingBy { it }.eachCount().toMutableMap()
        var current = WAYPOINTS.first()
        var total = 0

        repeat(input.length) {
            val next = remaining.keys.maxBy { distance(current, it) }
            total += distance(current, next)

            val left = remaining.getValue(next) - 1
            if (left == 0) remaining.remove(next) else remaining[next] = left
            current = next
        }
        
        return total
    }
}
