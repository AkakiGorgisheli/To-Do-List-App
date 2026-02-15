fun main() {
    val tasks = mutableListOf<String>()

    while (true) {
        println("\n--- To-Do List ---")
        if (tasks.isEmpty()) {
            println("სია ცარიელია")
        } else {
            tasks.forEachIndexed { index, task ->
                println("${index + 1}. $task")
            }
        }

        println("\nაირჩიე ოპცია:")
        println("1. დამატება")
        println("2. წაშლა")
        println("3. გასვლა")
        print("შეიყვანე ნომერი: ")

        val input = readLine()?.trim()
        when (input) {
            "1" -> {
                print("შეიყვანე საქმე: ")
                val task = readLine()?.trim()
                if (!task.isNullOrEmpty()) {
                    tasks.add(task)
                    println("დამატებულია: $task")
                } else {
                    println("ცარიელი საქმე არ შეიძლება")
                }
            }
            "2" -> {
                print("შეიყვანე წასაშლელი ნომერი: ")
                val num = readLine()?.toIntOrNull()
                if (num != null && num in 1..tasks.size) {
                    val removed = tasks.removeAt(num - 1)
                    println("წაიშალა: $removed")
                } else {
                    println("შეყვანილი ნომერი არასწორია")
                }
            }
            "3" -> {
                println("აპლიკაციიდან გამოსვლა...")
                break
            }
            else -> println("არასწორი არჩევანი")
        }
    }
}

