/**
 * Practicing higher-order functions: filter, map, and reduce in Kotlin.
 */
fun main() {
    // 1. Create a list of integers from 1 to 30.
    val numbers = (1..30).toList()

    println("Original List (1 to 30): $numbers")
    println("------------------------------------")

    // 2. Use filter to get only the even numbers
    val evens = numbers.filter { it % 2 == 0 }

    // 3. Use map to get the square of each even number
    val squaresOfEvens = evens.map { it * it }

    // 4. Use reduce to find the sum of all the squared even numbers
    // 'acc' is the accumulator (running total) and 'n' is the current element.
    val sumOfSquares = squaresOfEvens.reduce { acc, n -> acc + n }

    // 5. Print results with clear labels

    println("Evens:")
    // FIX: Removed .take(10) to print all even numbers
    println(evens.joinToString(prefix = "[", postfix = "]")) 
    println("Total even numbers found: ${evens.size}")

    println("\nSquares:")
    // FIX: Removed .take(5) to print all squares
    println(squaresOfEvens.joinToString(prefix = "[", postfix = "]"))
    
    println("\nSum:")
    println(sumOfSquares) 
}
