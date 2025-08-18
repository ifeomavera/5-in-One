// A tic tac toe game
fun main() {
    //creation of the list to hold the content of the grid
    val board = MutableList(3) { MutableList(3) { " " } }

    fun printBoard() {
        for (row in board) {
            println(row.joinToString(" | "))
            println("---------")
        }
    }

    fun makeMove(row: Int, col: Int, player: String): Boolean {
        if (row !in 0..2 || col !in 0..2) return false
        if (board[row][col] != " ") return false
        board[row][col] = player
        return true
    }
// Function to check for the winner based on rows, columns and diagonals.
    fun checkWinner(): String? {
        // Rows
        for (r in 0..2) {
            if (board[r][0] != " " && board[r][0] == board[r][1] && board[r][1] == board[r][2]) {
                return board[r][0]
            }
        }
        // Columns
        for (c in 0..2) {
            if (board[0][c] != " " && board[0][c] == board[1][c] && board[1][c] == board[2][c]) {
                return board[0][c]
            }
        }
        // Diagonals
        if (board[0][0] != " " && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0]
        }
        if (board[0][2] != " " && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2]
        }
        return null
    }

    // Make a winning line for X on the top row
    makeMove(0, 0, "O")
    makeMove(0, 1, "X")
    makeMove(0, 2, "X")
    makeMove(1, 1, "O")
    makeMove(2, 2, "O")

    printBoard()
    println("Winner: " + (checkWinner() ?: "none"))
}
