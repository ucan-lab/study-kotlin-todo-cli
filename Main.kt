enum class Status {
    TODO,
    IN_PROGRESS,
    DONE,
}

class Todo(val title: String) {
    var status: Status = Status.TODO
        private set

    fun done() {
        status = Status.DONE
    }
}

class TodoList {
    private val todos: MutableList<Todo> = mutableListOf()

    fun add(todo: Todo) {
        todos.add(todo)
    }

    fun show() {
        todos.forEachIndexed { index, todo ->
            println("${index}: ${todo.title} - ${todo.status}")
        }
        println()
    }

    fun remove(id: Int) {
        todos.removeAt(id)
    }

    fun done(id: Int) {
        todos[id].done()
    }
}

fun main() {
    val todoList = TodoList()
    todoList.add(Todo("test1"))
    todoList.add(Todo("test2"))
    todoList.add(Todo("test3"))
    todoList.add(Todo("test4"))

    while (true) {
        println("==== TODOアプリ ====")
        println("1: 追加")
        println("2: 一覧表示")
        println("3: 完了")
        println("4: 削除")
        println("0: 終了")
        print("選択してください: ")

        when (readLine()) {
            "0" -> break
            "1" -> {
                print("Todoを入力してください: ")
                val title = readLine() ?: "no-title"
                val todo = Todo(title)
                todoList.add(todo)
                print("Todoに追加しました")
            }
            "2" -> {
                todoList.show()
            }
            "3" -> {
                todoList.show()

                println("完了するidを入力してください: ")
                val id = readLine()?.toInt() ?: -1
                if (id >= 0) {
                    todoList.done(id)
                    print("完了しました")
                }
            }
            "4" -> {
                todoList.show()
                print("削除するidを入力してください: ")
                val id = readLine()?.toInt() ?: -1
                if (id >= 0) {
                    todoList.remove(id)
                    print("削除しました")
                }
            }
            else -> {}
        }
    }
}
