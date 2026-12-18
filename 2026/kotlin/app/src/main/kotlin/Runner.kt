fun main(args: Array<String>) {
    val day = args.firstOrNull()?.toInt()
    if (day == null) {
        println("Invalid day")
        return
    }

    val instance = try {
        Class.forName("Day%02d".format(day))
            .getDeclaredConstructor()
            .newInstance() as Day
    } catch (e: ClassNotFoundException) {
        println("Day $day not found")
        return
    }

    println(instance.part1())
    println(instance.part2())
}
