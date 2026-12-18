import java.io.File

class Day04 : Day {
    val input = File("input/day04.txt").readLines()

    override fun part1(): Int {
        var total = 0
        for (line in input) {
            var k = 1

            while (k < line.length) {
                val r = charArrayOf()

                for (i in line.indices) {
                    var expected = line[i % k]
                    if (expected == '?') {
                        expected = r[i % k]
                    }

                    val actual = line[i]

                    if (line[i] != line[i % k]) {
                        if (actual == '?') {
                            r[i] = expected
                        }
                        k++
                        break
                    }
                }

            }
            total += k
        }

        return total
    }

    override fun part2(): Int {
        return 0
    }
}

//
// rgbrgbrgbr
// 0123456789
// 
// k=1
// 
// loop over chars
// each char i should match char i mod k
// 
// i=0 meets 0%1, bc r == r
// i=1 doesnt meet 1%1, bc g != r
// k=2
// i=1 meets 1%2, bc g == g
// i=2 doesnt meet 2%2, bc b != r
// k=3
// i=2 meets 2%3, bc b == b
// i=3 meets 3%3, bc r == r
// i=4 meets 4%3, bc g == g
// i=5 meets 5%3, bc b == c
// 678...
// i=9 meets 9%3, bc r == r
// end of string, success
// 
// ---
// 
// ?rv
// 012
// 
// r=[]
// i=1
// k=1
// v=1
// i=1 meets 1%1, bc '?'
// r[0] = 'r' // [r]
// i=2 doesnt meet 2%1, bc 'v' != 'r'
// k=2
// i=2 doesnt meet 2%2, bc 'v' != 'r'
// k=3
// end of string, success
// 
// ---
// 
// o??v???y
// 01234567
// 
// r=[]
// i=1
// k=1
// i=1 meets 1%1, bc i == '?'
// r[1%1] = 'o' // [o]
// i=2 meets 2%1, bc 1 == '?'
// r[2%1] = 'o' // [o,o]
// i=3 doesnt meet 3%1, bc v != o
// k=2
// i=3 doesnt meet 3%2, bc v != r[(3%2)%len(r)]
// k=3
// i=3 
