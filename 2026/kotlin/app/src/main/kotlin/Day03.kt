import kotlin.math.min

class Day03 : Day {
    val grid = Grid.fromFile("input/day03.txt") { it }

    override fun part1(): Int {
        var squares = 0

        for (y in 0 until grid.height) for (x in 0 until grid.width) {
            if (grid[x, y] != '#') continue

            for (size in 1..min(grid.width - x, grid.height - y)) {
                if (grid[x + size, y] == '#' && 
                    grid[x, y + size] == '#' && 
                    grid[x + size, y + size] == '#') {
                    squares++
                }
            }
        }

        return squares
    }

    override fun part2(): Int {
        return 0
    }
}
