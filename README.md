# To-Do-List-App
data class Task(val name: String)

fun main() {
    val tasks = mutableListOf<Task>()

    while (true) {
        println("1. Add Task")
        println("2. Show Tasks")
        println("3. Exit")

        when (readLine()?.toInt()) {
            1 -> {
                print("Enter task: ")
                val name = readLine()!!
                tasks.add(Task(name))
            }
            2 -> tasks.forEachIndexed { i, task ->
                println("${i + 1}. ${task.name}")
            }
            3 -> break
        }
    }
}

