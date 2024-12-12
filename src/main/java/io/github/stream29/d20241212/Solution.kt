package io.github.stream29.d20241212

/*
48. 旋转图像
中等
给定一个 n × n 的二维矩阵 matrix 表示一个图像。请你将图像顺时针旋转 90 度。

//0,0->n-1,0
//关于*中心*旋转
//1,0->n-1,1
//n-1,0->n-1,n-1
//0,n-1->0,0
//
//看作向量乘法，乘以一个线性变换的矩阵（旋转90度）外加一个平移的效果
//
//我们尝试使用线性方程解出这个矩阵。
//
//使用*瞪眼法*，我们可以得到，旋转后的坐标为：(n-1-y),x

你必须在 原地 旋转图像，这意味着你需要直接修改输入的二维矩阵。请不要 使用另一个矩阵来旋转图像。



示例 1：


输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
输出：[[7,4,1],[8,5,2],[9,6,3]]
示例 2：


输入：matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
输出：[[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]


提示：

n == matrix.length == matrix[i].length
1 <= n <= 20
-1000 <= matrix[i][j] <= 1000
 */
fun rotate(matrix: Array<IntArray>): Unit {
    val n = matrix.size
    fun rotateRound(x: Int, y: Int) {
        var x = x
        var y = y
        var temp = 0
        repeat(5) {
            println("x=$x, y=$y")
            println(matrix.joinToString("\n") { it.joinToString() })
            val newX = n - 1 - y
            val newY = x

            val t = matrix[y][x]
            matrix[y][x] = temp
            temp = t

            x = newX
            y = newY
        }
    }
    for (y in 0..<n / 2)
        for (x in y..<n - y - 1)
            rotateRound(x, y)
}

/*

中等
给定一个 m x n 的矩阵，如果一个元素为 0 ，则将其所在行和列的所有元素都设为 0 。请使用 原地 算法。

//记录下所有为0的行和列

示例 1：


输入：matrix = [[1,1,1],[1,0,1],[1,1,1]]
输出：[[1,0,1],[0,0,0],[1,0,1]]
示例 2：


输入：matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
输出：[[0,0,0,0],[0,4,5,0],[0,3,1,0]]
 */
fun setZeroes(matrix: Array<IntArray>): Unit {
    val zeroX = mutableSetOf<Int>()
    val zeroY = mutableSetOf<Int>()
    for (y in matrix.indices)
        for (x in matrix[y].indices)
            if (matrix[y][x] == 0) {
                zeroX.add(x)
                zeroY.add(y)
            }
    zeroX.forEach { x -> matrix.forEach { it[x] = 0 } }
    zeroY.forEach { y -> matrix[y].fill(0) }
}
