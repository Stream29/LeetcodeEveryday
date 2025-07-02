package io.github.stream29.d20250702

/*
200. 岛屿数量
已解答
中等
相关标签
premium lock icon
相关企业
给你一个由 '1'（陆地）和 '0'（水）组成的的二维网格，请你计算网格中岛屿的数量。

岛屿总是被水包围，并且每座岛屿只能由水平方向和/或竖直方向上相邻的陆地连接形成。

此外，你可以假设该网格的四条边均被水包围。



示例 1：

输入：grid = [
  ["1","1","1","1","0"],
  ["1","1","0","1","0"],
  ["1","1","0","0","0"],
  ["0","0","0","0","0"]
]
输出：1
示例 2：

输入：grid = [
  ["1","1","0","0","0"],
  ["1","1","0","0","0"],
  ["0","0","1","0","0"],
  ["0","0","0","1","1"]
]
输出：3


提示：

m == grid.length
n == grid[i].length
1 <= m, n <= 300
grid[i][j] 的值为 '0' 或 '1'
 */
object Grid

fun numIslands(grid: Array<CharArray>): Int {
    operator fun Grid.get(x: Int, y: Int) = grid[y][x]
    operator fun Grid.set(x: Int, y: Int, value: Char) {
        grid[y][x] = value
    }

    val xEnd = grid[0].size
    val yEnd = grid.size
    var islandCount = 0
    fun deleteIsland(x: Int, y: Int) {
        Grid[x, y] = '0'
        if (x > 0 && Grid[x - 1, y] == '1') deleteIsland(x - 1, y)
        if (x < xEnd - 1 && Grid[x + 1, y] == '1') deleteIsland(x + 1, y)
        if (y > 0 && Grid[x, y - 1] == '1') deleteIsland(x, y - 1)
        if (y < yEnd - 1 && Grid[x, y + 1] == '1') deleteIsland(x, y + 1)
    }
    for (x in 0..<xEnd) {
        for (y in 0..<yEnd) {
            if (Grid[x, y] == '1') {
                islandCount++
                deleteIsland(x, y)
            }
        }
    }
    return islandCount
}

/*
130. 被围绕的区域
已解答
中等
相关标签
premium lock icon
相关企业
给你一个 m x n 的矩阵 board ，由若干字符 'X' 和 'O' 组成，捕获 所有 被围绕的区域：

连接：一个单元格与水平或垂直方向上相邻的单元格连接。
区域：连接所有 'O' 的单元格来形成一个区域。
围绕：如果您可以用 'X' 单元格 连接这个区域，并且区域中没有任何单元格位于 board 边缘，则该区域被 'X' 单元格围绕。
通过 原地 将输入矩阵中的所有 'O' 替换为 'X' 来 捕获被围绕的区域。你不需要返回任何值。



示例 1：

输入：board = [["X","X","X","X"],["X","O","O","X"],["X","X","O","X"],["X","O","X","X"]]

输出：[["X","X","X","X"],["X","X","X","X"],["X","X","X","X"],["X","O","X","X"]]

解释：


在上图中，底部的区域没有被捕获，因为它在 board 的边缘并且不能被围绕。

示例 2：

输入：board = [["X"]]

输出：[["X"]]



提示：

m == board.length
n == board[i].length
1 <= m, n <= 200
board[i][j] 为 'X' 或 'O'
 */
fun solve(board: Array<CharArray>): Unit {
    val xEnd = board[0].size
    val yEnd = board.size
    fun processAll(action: (Char) -> Char) {
        board.forEach { line ->
            for (i in line.indices) {
                line[i] = action(line[i])
            }
        }
    }
    processAll { if (it == 'O') '!' else it }
    fun uncolor(x: Int, y: Int) {
        if (x < 0 || x >= xEnd || y < 0 || y >= yEnd || board[y][x] != '!') return
        board[y][x] = 'O'
        uncolor(x - 1, y)
        uncolor(x + 1, y)
        uncolor(x, y - 1)
        uncolor(x, y + 1)
    }
    for (x in 0..<xEnd) {
        uncolor(x, 0)
        uncolor(x, yEnd - 1)
    }
    for (y in 0..<yEnd) {
        uncolor(0, y)
        uncolor(xEnd - 1, y)
    }
    processAll { if (it == '!') 'X' else it }
}