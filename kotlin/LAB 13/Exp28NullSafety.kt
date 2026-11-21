fun main() {
    println("Nullable and non-nullable variables:")
    val nullableText: String? = "Kotlin"
    val nonNullableText: String = "Kotlin"
    println("Non-nullable length: ${nonNullableText.length}")
    println("Nullable length requires a safe call: ${nullableText?.length}")
    // println(nullableText.length) // Compile-time error: nullable receiver requires a safe call.

    println("\nSafe call operator:")
    val absentText: String? = null
    println("Length of absent text: ${absentText?.length}")

    println("\nElvis operator:")
    val message = absentText ?: "Default message"
    println(message)

    println("\nForce unwrap with exception handling:")
    try {
        println(absentText!!.length)
    } catch (exception: NullPointerException) {
        println("Caught NullPointerException from force-unwrapping null.")
    }
}
