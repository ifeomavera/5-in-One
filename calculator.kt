const val MAX_HISTORY = 1000
val history = mutableListOf<String>()

fun addToHistory(entry: String) {
    history.add(entry)
    if (history.size > MAX_HISTORY) history.removeAt(0)
}

fun calculate(a: Double, op: String, b: Double): Double? =
    when (op) {
        "+" -> a + b
        "-" -> a - b
        "*", "x", "X" -> a * b
        "/" -> if (b != 0.0) a / b else null
        else -> null
    }

data class Expr(val a: Double, val op: String, val b: Double)

fun parse(line: String): Expr? {
    val parts = line.trim().split(Regex("\\s+"))
    if (parts.size != 3) return null
    val a = parts[0].toDoubleOrNull() ?: return null
    val op = parts[1]
    val b = parts[2].toDoubleOrNull() ?: return null
    return Expr(a, op, b)
}

fun formatResult(a: Double, op: String, b: Double, result: Double): String {
    return "${trim(a)} $op ${trim(b)} = ${trim(result)}"
}

fun trim(n: Double): String {
    val s = n.toString()
    return if (s.endsWith(".0")) s.dropLast(2) else s
}

fun main() {
    println("Calculator ready. Type: <number> <op> <number>  e.g.  12.5 * 3")
    println("Commands: history | clear | exit")

    while (true) {
        print("> ")
        val line = readLine()?.trim() ?: continue
        if (line.isEmpty()) continue

        when (line.lowercase()) {
            "exit" -> {
                println("Bye!")
                return
            }
            "history" -> {
                if (history.isEmpty()) println("(no history)")
                else history.forEach { println(it) }
                continue
            }
            "clear" -> {
                history.clear()
                println("History cleared.")
                continue
            }
        }

        val expr = parse(line)
        if (expr == null) {
            println("Invalid input. Use: <number> <op> <number>")
            continue
        }

        val res = calculate(expr.a, expr.op, expr.b)
        if (res == null) {
            println("Invalid operation (maybe divide by zero or bad operator).")
            continue
        }

        val entry = formatResult(expr.a, expr.op, expr.b, res)
        println(entry)
        addToHistory(entry)
    }
}
