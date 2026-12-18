import java.io.File

class Grid<T>(private val cells: MutableList<MutableList<T>>) {
    val height = cells.size
    val width = cells.firstOrNull()?.size ?: 0

    companion object {
        fun <T> fromFile(path: String, transform: (Char) -> T): Grid<T> =
            Grid(File(path)
                .readLines()
                .map { line -> line.map(transform).toMutableList() }
                .toMutableList())
    }

    operator fun get(x: Int, y: Int): T? = cells.getOrNull(y)?.getOrNull(x)
    operator fun set(x: Int, y: Int, value: T) { cells[x][y] = value }

    fun inBounds(x: Int, y: Int): Boolean =
        x in 0 until this.width && y in 0 until this.height
}
