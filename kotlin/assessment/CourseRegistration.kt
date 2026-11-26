data class Student(
    val id: Int,
    val name: String,
    val email: String?
)

data class Course(
    val code: String,
    val title: String,
    val capacity: Int
)

data class Registration(
    val student: Student,
    val course: Course,
    val grade: Double?
)

fun Student.contactInfo(): String =
    email?.takeIf { it.isNotBlank() } ?: "No email on file"

fun Registration.hasPassed(): Boolean =
    grade?.let { it >= 50.0 } ?: false

fun Course.isFull(registrations: Collection<Registration>): Boolean =
    registrations.count { it.course == this } >= capacity

class CourseCatalogBuilder {
    private val courses = mutableListOf<Course>()

    fun course(code: String, title: String, capacity: Int) {
        require(capacity > 0) { "Course capacity must be greater than zero." }
        courses += Course(code, title, capacity)
    }

    fun build(): List<Course> = courses.toList()
}

fun courseCatalog(block: CourseCatalogBuilder.() -> Unit): List<Course> =
    CourseCatalogBuilder().apply(block).build()

class RegistrationReportBuilder {
    private val lines = mutableListOf<String>()

    fun heading(text: String) {
        lines += text
        lines += "=".repeat(text.length)
    }

    fun line(text: String) {
        lines += text
    }

    fun section(title: String, entries: Iterable<String>) {
        line("")
        line("$title:")
        entries.forEach { line(it) }
    }

    fun build(): String = lines.joinToString("\n")
}

fun registrationReport(block: RegistrationReportBuilder.() -> Unit): String =
    RegistrationReportBuilder().apply(block).build()

fun main() {
    val courses = courseCatalog {
        course("KOT101", "Kotlin Fundamentals", 3)
        course("KOT201", "Kotlin Collections", 2)
    }
    val fundamentals = courses[0]
    val collections = courses[1]

    val students = listOf(
        Student(1, "Asha", "asha@example.com"),
        Student(2, "Ravi", null),
        Student(3, "Mina", "mina@example.com"),
        Student(4, "Dev", "dev@example.com")
    )

    val registrations = listOf(
        Registration(students[0], fundamentals, 92.0),
        Registration(students[1], fundamentals, 46.0),
        Registration(students[2], collections, 84.0),
        Registration(students[3], fundamentals, null)
    )

    val studentNames = registrations.map { it.student.name }
    val passedRegistrations = registrations.filter { it.hasPassed() }
    val grades = registrations.mapNotNull { it.grade }
    val totalGrade = grades.reduceOrNull { total, grade -> total + grade } ?: 0.0
    val averageGrade = if (grades.isEmpty()) 0.0 else totalGrade / grades.size
    val registrationsByCourse = registrations.groupBy { it.course.title }

    val report = registrationReport {
        heading("Course Registration Report")
        line("Registered students: ${studentNames.joinToString()}")
        line("Passing registrations: ${passedRegistrations.size}")
        line("Average graded score: ${"%.1f".format(averageGrade)}%")
        line("Kotlin Fundamentals is full: ${fundamentals.isFull(registrations)}")
        section(
            "Student contacts",
            registrations.map { "${it.student.name}: ${it.student.contactInfo()}" }
        )
        section(
            "Registrations by course",
            registrationsByCourse.map { (courseTitle, courseRegistrations) ->
                "$courseTitle: ${courseRegistrations.size}"
            }
        )
    }

    println(report)
}
