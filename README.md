# Kotlin Higher-Order Functions Practice

This project is a simple Kotlin program designed to demonstrate the practical use of common higher-order functions: `filter`, `map`, and `reduce`. It processes a list of numbers to find the sum of the squares of all even numbers.

## Concepts Demonstrated

This program is a great introduction to functional programming concepts in Kotlin:

- **`filter`**: Iterates through a collection and returns a new list containing only the elements that match a given predicate (a condition that returns `true` or `false`).
- **`map`**: Transforms each element in a collection by applying a given function, and returns a new list with the results.
- **`reduce`**: Accumulates a value by applying a function that takes an accumulator and the current element. It's used to "reduce" a collection to a single value (e.g., sum, product, or finding the maximum).
- **Chaining**: Shows how these functions can be chained together to create a powerful and readable data processing pipeline.

## What the Code Does

The program performs the following steps:

1.  **Create a List**: Generates a list of integers from 1 to 30.
2.  **Filter Evens**: Uses `filter` to create a new list containing only the even numbers from the original list.
3.  **Map to Squares**: Uses `map` to transform the list of even numbers into a new list containing their squares.
4.  **Reduce to Sum**: Uses `reduce` to calculate the sum of all the squared even numbers.
5.  **Print Results**: Prints the original list, the filtered evens, the resulting squares, and the final sum.

## How to Run

You can run this code in any environment that supports Kotlin.

### Option 1: Using IntelliJ IDEA or Android Studio
1.  Create a new Kotlin project.
2.  Copy and paste the code from `main.kt` into the `main.kt` file.
3.  Click the green "Play" button next to the `main` function.

### Option 2: Using the Command Line with Kotlin Compiler
1.  Save the code in a file named `main.kt`.
2.  Make sure you have the Kotlin compiler installed.
3.  Compile the code:
    ```sh
    kotlinc main.kt -include-runtime -d main.jar
    ```
4.  Run the compiled JAR file:
    ```sh
    java -jar main.jar
    ```

### Option 3: Using an Online Kotlin Playground
1.  Go to an online IDE like [Kotlin Playground](https://play.kotlinlang.org/).
2.  Paste the code into the editor.
3.  Click the "Run" button.

## Expected Output

When you run the program, you will see the following output in the console:

```
Original List (1 to 30): [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30]
------------------------------------
Evens:
[2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30]
Total even numbers found: 15

Squares:
[4, 16, 36, 64, 100, 144, 196, 256, 324, 400, 484, 576, 676, 784, 900]

Sum:
4960
```

## File Structure

```
.
└── main.kt
```

- `main.kt`: The main source file containing the Kotlin code.

## Learning Resources

To learn more about higher-order functions and collections in Kotlin, check out the official documentation:

- [Kotlin Collections Overview](https://kotlinlang.org/docs/collections-overview.html)
- [Higher-Order Functions and Lambdas](https://kotlinlang.org/docs/lambdas.html)
