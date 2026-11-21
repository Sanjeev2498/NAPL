data class StudentRecord(
    val name: String,
    val course: String,
    val percentage: Double
)

fun main() {
    println("Read-only List:")
    val numbers: List<Int> = listOf(10, 20, 30)
    println("Contains 20: ${numbers.contains(20)}")
    println("Item at index 1: ${numbers[1]}")

    println("\nMutable List:")
    val mutableNumbers = mutableListOf(10, 20, 30)
    mutableNumbers.add(40)
    mutableNumbers.remove(20)
    println("Contains 30: ${mutableNumbers.contains(30)}")
    println("Item at index 1: ${mutableNumbers[1]}")
    println("List: $mutableNumbers")

    println("\nRead-only Set:")
    val colors: Set<String> = setOf("red", "green", "blue")
    println("Contains green: ${colors.contains("green")}")
    println("A Set has no indexed get operation: $colors")

    println("\nMutable Set:")
    val mutableColors = mutableSetOf("red", "green", "blue")
    mutableColors.add("yellow")
    mutableColors.remove("green")
    println("Contains blue: ${mutableColors.contains("blue")}")
    println("Set: $mutableColors")

    println("\nRead-only Map:")
    val scores: Map<String, Int> = mapOf("Amy" to 85, "Ben" to 92)
    println("Contains Amy: ${scores.containsKey("Amy")}")
    println("Amy's score: ${scores["Amy"]}")

    println("\nMutable Map:")
    val mutableScores = mutableMapOf("Amy" to 85, "Ben" to 92)
    mutableScores["Cara"] = 88
    mutableScores.remove("Ben")
    println("Contains Cara: ${mutableScores.containsKey("Cara")}")
    println("Cara's score: ${mutableScores["Cara"]}")
    println("Map: $mutableScores")

    println("\nFunctional transformations:")
    val values = listOf(1, 2, 3, 4, 5, 6)
    val doubled = values.map { it * 2 }
    val greaterThanFive = doubled.filter { it > 5 }
    val total = greaterThanFive.reduce { sum, value -> sum + value }
    println("Original: $values")
    println("Mapped (doubled): $doubled")
    println("Filtered (> 5): $greaterThanFive")
    println("Reduced (sum): $total")

    println("\nStudents sorted by percentage:")
    val students = listOf(
        StudentRecord("Asha", "Kotlin", 91.5),
        StudentRecord("Ravi", "Java", 84.0),
        StudentRecord("Mina", "Kotlin", 88.5),
        StudentRecord("Dev", "Java", 95.0)
    )
    val sortedStudents = students.sortedByDescending { it.percentage }
    sortedStudents.forEach { student ->
        println("${student.name} - ${student.course} - ${student.percentage}%")
    }

    println("\nStudents grouped by course:")
    val studentsByCourse = students.groupBy { it.course }
    studentsByCourse.forEach { (course, courseStudents) ->
        println("$course: ${courseStudents.joinToString { it.name }}")
    }
}
