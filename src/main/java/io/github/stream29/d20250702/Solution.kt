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