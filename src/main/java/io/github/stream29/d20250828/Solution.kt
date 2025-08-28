package io.github.stream29.d20250828

/*
70. 爬楼梯
已解答
简单
相关标签
premium lock icon
相关企业
提示
假设你正在爬楼梯。需要 n 阶你才能到达楼顶。

每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？



示例 1：

输入：n = 2
输出：2
解释：有两种方法可以爬到楼顶。
1. 1 阶 + 1 阶
2. 2 阶
示例 2：

输入：n = 3
输出：3
解释：有三种方法可以爬到楼顶。
1. 1 阶 + 1 阶 + 1 阶
2. 1 阶 + 2 阶
3. 2 阶 + 1 阶


提示：

1 <= n <= 45
 */
fun climbStairs(n: Int): Int {
    val dp = IntArray(n + 1)
    dp[0] = 1
    dp[1] = 1
    for (i in 2..n) {
        dp[i] = dp[i - 1] + dp[i - 2]
    }
    return dp[n]
}

/*
198. 打家劫舍
已解答
中等
相关标签
premium lock icon
相关企业
你是一个专业的小偷，计划偷窃沿街的房屋。每间房内都藏有一定的现金，影响你偷窃的唯一制约因素就是相邻的房屋装有相互连通的防盗系统，如果两间相邻的房屋在同一晚上被小偷闯入，系统会自动报警。

给定一个代表每个房屋存放金额的非负整数数组，计算你 不触动警报装置的情况下 ，一夜之内能够偷窃到的最高金额。



示例 1：

输入：[1,2,3,1]
输出：4
解释：偷窃 1 号房屋 (金额 = 1) ，然后偷窃 3 号房屋 (金额 = 3)。
     偷窃到的最高金额 = 1 + 3 = 4 。
示例 2：

输入：[2,7,9,3,1]
输出：12
解释：偷窃 1 号房屋 (金额 = 2), 偷窃 3 号房屋 (金额 = 9)，接着偷窃 5 号房屋 (金额 = 1)。
     偷窃到的最高金额 = 2 + 9 + 1 = 12 。


提示：

1 <= nums.length <= 100
0 <= nums[i] <= 400
 */
fun rob(nums: IntArray): Int {
    if (nums.size <= 1) return nums.getOrNull(0) ?: 0
    if (nums.size >= 3) nums[2] += nums[0]
    for (i in 3..nums.lastIndex) {
        nums[i] += maxOf(nums[i - 2], nums[i - 3])
    }
    return maxOf(nums[nums.lastIndex], nums[nums.lastIndex - 1])
}

/*
139. 单词拆分
已解答
中等
相关标签
premium lock icon
相关企业
给你一个字符串 s 和一个字符串列表 wordDict 作为字典。如果可以利用字典中出现的一个或多个单词拼接出 s 则返回 true。

注意：不要求字典中出现的单词全部都使用，并且字典中的单词可以重复使用。



示例 1：

输入: s = "leetcode", wordDict = ["leet", "code"]
输出: true
解释: 返回 true 因为 "leetcode" 可以由 "leet" 和 "code" 拼接成。
示例 2：

输入: s = "applepenapple", wordDict = ["apple", "pen"]
输出: true
解释: 返回 true 因为 "applepenapple" 可以由 "apple" "pen" "apple" 拼接成。
     注意，你可以重复使用字典中的单词。
示例 3：

输入: s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
输出: false


提示：

1 <= s.length <= 300
1 <= wordDict.length <= 1000
1 <= wordDict[i].length <= 20
s 和 wordDict[i] 仅由小写英文字母组成
wordDict 中的所有字符串 互不相同
 */
fun wordBreak(s: String, wordDict: List<String>): Boolean {
    val dp = BooleanArray(s.length + 1)
    dp[0] = true
    for (i in 1..s.length) {
        for (j in 0 until i) {
            if (dp[j] && wordDict.contains(s.substring(j, i))) {
                dp[i] = true
                break
            }
        }
    }
    return dp[s.length]
}

/*
322. 零钱兑换
已解答
中等
相关标签
premium lock icon
相关企业
给你一个整数数组 coins ，表示不同面额的硬币；以及一个整数 amount ，表示总金额。

计算并返回可以凑成总金额所需的 最少的硬币个数 。如果没有任何一种硬币组合能组成总金额，返回 -1 。

你可以认为每种硬币的数量是无限的。



示例 1：

输入：coins = [1, 2, 5], amount = 11
输出：3
解释：11 = 5 + 5 + 1
示例 2：

输入：coins = [2], amount = 3
输出：-1
示例 3：

输入：coins = [1], amount = 0
输出：0


提示：

1 <= coins.length <= 12
1 <= coins[i] <= 231 - 1
0 <= amount <= 104
 */
fun coinChange(coins: IntArray, amount: Int): Int {
    coins.sortDescending()
    val dp = IntArray(amount + 1) { Int.MAX_VALUE }
    dp[0] = 0
    for (i in 1..amount) {
        for (coin in coins) {
            if (coin <= i && dp[i - coin] != Int.MAX_VALUE) {
                dp[i] = minOf(dp[i], dp[i - coin] + 1)
            }
        }
    }
    if (dp[amount] == Int.MAX_VALUE) return -1
    return dp[amount]
}

/*
120. 三角形最小路径和
已解答
中等
相关标签
premium lock icon
相关企业
给定一个三角形 triangle ，找出自顶向下的最小路径和。

每一步只能移动到下一行中相邻的结点上。相邻的结点 在这里指的是 下标 与 上一层结点下标 相同或者等于 上一层结点下标 + 1 的两个结点。也就是说，如果正位于当前行的下标 i ，那么下一步可以移动到下一行的下标 i 或 i + 1 。



示例 1：

输入：triangle = [[2],[3,4],[6,5,7],[4,1,8,3]]
输出：11
解释：如下面简图所示：
   2
  3 4
 6 5 7
4 1 8 3
自顶向下的最小路径和为 11（即，2 + 3 + 5 + 1 = 11）。
示例 2：

输入：triangle = [[-10]]
输出：-10


提示：

1 <= triangle.length <= 200
triangle[0].length == 1
triangle[i].length == triangle[i - 1].length + 1
-104 <= triangle[i][j] <= 104


进阶：

你可以只使用 O(n) 的额外空间（n 为三角形的总行数）来解决这个问题吗？
 */
fun minimumTotal(triangle: List<List<Int>>): Int {
    if (triangle.isEmpty()) TODO("UNREACHABLE")
    if (triangle.size == 1) return triangle[0][0]
    var current = triangle.last()
    for (level in triangle.lastIndex - 1 downTo 0) {
        val next = triangle[level].toMutableList()
        for (i in 0 until next.size) {
            next[i] = next[i] + minOf(current[i], current[i + 1])
        }
        current = next
    }
    return current[0]
}

/*
64. 最小路径和
已解答
中等
相关标签
premium lock icon
相关企业
给定一个包含非负整数的 m x n 网格 grid ，请找出一条从左上角到右下角的路径，使得路径上的数字总和为最小。

说明：每次只能向下或者向右移动一步。



示例 1：


输入：grid = [[1,3,1],[1,5,1],[4,2,1]]
输出：7
解释：因为路径 1→3→1→1→1 的总和最小。
示例 2：

输入：grid = [[1,2,3],[4,5,6]]
输出：12


提示：

m == grid.length
n == grid[i].length
1 <= m, n <= 200
0 <= grid[i][j] <= 200
 */
fun minPathSum(grid: Array<IntArray>): Int {
    val grid = grid.clone()
    for (i in 0 until grid.size) {
        for (j in 0 until grid[i].size) {
            var cost = Int.MAX_VALUE
            if (i > 0) cost = minOf(cost, grid[i - 1][j])
            if (j > 0) cost = minOf(cost, grid[i][j - 1])
            grid[i][j] += if (i == 0 && j == 0) 0 else cost
        }
    }
    return grid.last().last()
}

/*
63. 不同路径 II
已解答
中等
相关标签
premium lock icon
相关企业
提示
给定一个 m x n 的整数数组 grid。一个机器人初始位于 左上角（即 grid[0][0]）。机器人尝试移动到 右下角（即 grid[m - 1][n - 1]）。机器人每次只能向下或者向右移动一步。

网格中的障碍物和空位置分别用 1 和 0 来表示。机器人的移动路径中不能包含 任何 有障碍物的方格。

返回机器人能够到达右下角的不同路径数量。

测试用例保证答案小于等于 2 * 109。



示例 1：


输入：obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
输出：2
解释：3x3 网格的正中间有一个障碍物。
从左上角到右下角一共有 2 条不同的路径：
1. 向右 -> 向右 -> 向下 -> 向下
2. 向下 -> 向下 -> 向右 -> 向右
示例 2：


输入：obstacleGrid = [[0,1],[0,0]]
输出：1


提示：

m == obstacleGrid.length
n == obstacleGrid[i].length
1 <= m, n <= 100
obstacleGrid[i][j] 为 0 或 1
 */
fun uniquePathsWithObstacles(obstacleGrid: Array<IntArray>): Int {
    val result = obstacleGrid.clone()
    for (i in 0 until result.size) {
        for (j in 0 until result[i].size) {
            if (obstacleGrid[i][j] == 1) {
                result[i][j] = 0
                continue
            }
            if (i == 0 && j == 0) {
                result[i][j] = 1
                continue
            }
            if (i == 0) {
                result[i][j] = result[i][j - 1]
                continue
            }
            if (j == 0) {
                result[i][j] = result[i - 1][j]
                continue
            }
            result[i][j] = result[i - 1][j] + result[i][j - 1]
        }
    }
    return result.last().last()
}

/*
5. 最长回文子串
已解答
中等
相关标签
premium lock icon
相关企业
提示
给你一个字符串 s，找到 s 中最长的 回文 子串。



示例 1：

输入：s = "babad"
输出："bab"
解释："aba" 同样是符合题意的答案。
示例 2：

输入：s = "cbbd"
输出："bb"


提示：

1 <= s.length <= 1000
s 仅由数字和英文字母组成
 */
fun longestPalindrome(s: String): String {
    if (s.length <= 1) return s
    val processed = s.asSequence().joinToString(separator = "#", prefix = "#", postfix = "#")
    val lengthByCenter = IntArray(processed.length) { 0 }
    var pivot = 0
    for (center in processed.indices) {
        val mirror = pivot * 2 - center
        val maxLength = minOf(center, processed.length - center - 1)
        var currentLength =
            if (mirror > 0) minOf(
                lengthByCenter[mirror],
                maxLength,
                mirror - (pivot - lengthByCenter[pivot])
            ).coerceAtLeast(0)
            else 0
        while (true) {
            val nextLength = currentLength + 1
            val left = center - nextLength
            val right = center + nextLength
            if (left >= 0 && right < processed.length && processed[left] == processed[right]) {
                currentLength = nextLength
            } else {
                break
            }
        }
        lengthByCenter[center] = currentLength
        if (pivot * lengthByCenter[pivot] < currentLength + center)
            pivot = center
    }
    val (maxCenter, maxLength) = lengthByCenter.withIndex().maxBy { it.value }
    return processed.asSequence()
        .drop(maxCenter - maxLength)
        .take(maxLength * 2 + 1)
        .filter { it != '#' }
        .joinToString(separator = "")
}

/*
97. 交错字符串
已解答
中等
相关标签
premium lock icon
相关企业
给定三个字符串 s1、s2、s3，请你帮忙验证 s3 是否是由 s1 和 s2 交错 组成的。

两个字符串 s 和 t 交错 的定义与过程如下，其中每个字符串都会被分割成若干 非空 子字符串：

s = s1 + s2 + ... + sn
t = t1 + t2 + ... + tm
|n - m| <= 1
交错 是 s1 + t1 + s2 + t2 + s3 + t3 + ... 或者 t1 + s1 + t2 + s2 + t3 + s3 + ...
注意：a + b 意味着字符串 a 和 b 连接。



示例 1：


输入：s1 = "aabcc", s2 = "dbbca", s3 = "aadbbcbcac"
输出：true
示例 2：

输入：s1 = "aabcc", s2 = "dbbca", s3 = "aadbbbaccc"
输出：false
示例 3：

输入：s1 = "", s2 = "", s3 = ""
输出：true


提示：

0 <= s1.length, s2.length <= 100
0 <= s3.length <= 200
s1、s2、和 s3 都由小写英文字母组成


进阶：您能否仅使用 O(s2.length) 额外的内存空间来解决它?
 */
fun isInterleave(s1: String, s2: String, s3: String): Boolean {
    if (s1.length + s2.length != s3.length) return false
    if (s1.isEmpty()) return s2 == s3
    if (s2.isEmpty()) return s1 == s3
    val dp = Array(s1.length + 1) { BooleanArray(s2.length + 1) { false } }
    dp[0][0] = true
    for (i in 1..s1.length) {
        dp[i][0] = dp[i - 1][0] && s1[i - 1] == s3[i - 1]
    }
    for (i in 1..s2.length) {
        dp[0][i] = dp[0][i - 1] && s2[i - 1] == s3[i - 1]
    }
    for (i in 1..s1.length) {
        for (j in 1..s2.length) {
            dp[i][j] = (dp[i - 1][j] && s1[i - 1] == s3[i + j - 1]) || (dp[i][j - 1] && s2[j - 1] == s3[i + j - 1])
        }
    }
    return dp[s1.length][s2.length]
}

/*
72. 编辑距离
已解答
中等
相关标签
premium lock icon
相关企业
给你两个单词 word1 和 word2， 请返回将 word1 转换成 word2 所使用的最少操作数  。

你可以对一个单词进行如下三种操作：

插入一个字符
删除一个字符
替换一个字符


示例 1：

输入：word1 = "horse", word2 = "ros"
输出：3
解释：
horse -> rorse (将 'h' 替换为 'r')
rorse -> rose (删除 'r')
rose -> ros (删除 'e')
示例 2：

输入：word1 = "intention", word2 = "execution"
输出：5
解释：
intention -> inention (删除 't')
inention -> enention (将 'i' 替换为 'e')
enention -> exention (将 'n' 替换为 'x')
exention -> exection (将 'n' 替换为 'c')
exection -> execution (插入 'u')


提示：

0 <= word1.length, word2.length <= 500
word1 和 word2 由小写英文字母组成
 */
fun minDistance(word1: String, word2: String): Int {
    val resultMap = mutableMapOf<Pair<Int, Int>, Int>()
    fun impl(length1: Int, length2: Int): Int = resultMap.getOrPut(length1 to length2) {
        if (length1 == 0) return@getOrPut length2
        if (length2 == 0) return@getOrPut length1
        var result = Int.MAX_VALUE
        if (length2 > 0)
            result = minOf(result, impl(length1, length2 - 1) + 1)
        if (length1 > 0)
            result = minOf(result, impl(length1 - 1, length2) + 1)
        if (length1 > 0 && length2 > 0)
            result = minOf(result, impl(length1 - 1, length2 - 1) + 1)
        if (length1 <= word1.length && length2 <= word2.length && word1[length1 - 1] == word2[length2 - 1])
            result = minOf(result, impl(length1 - 1, length2 - 1))
        check(result != Int.MAX_VALUE)
        result
    }
    return impl(word1.length, word2.length)
}

/*
123. 买卖股票的最佳时机 III
已解答
困难
相关标签
premium lock icon
相关企业
给定一个数组，它的第 i 个元素是一支给定的股票在第 i 天的价格。

设计一个算法来计算你所能获取的最大利润。你最多可以完成 两笔 交易。

注意：你不能同时参与多笔交易（你必须在再次购买前出售掉之前的股票）。



示例 1:

输入：prices = [3,3,5,0,0,3,1,4]
输出：6
解释：在第 4 天（股票价格 = 0）的时候买入，在第 6 天（股票价格 = 3）的时候卖出，这笔交易所能获得利润 = 3-0 = 3 。
     随后，在第 7 天（股票价格 = 1）的时候买入，在第 8 天 （股票价格 = 4）的时候卖出，这笔交易所能获得利润 = 4-1 = 3 。
示例 2：

输入：prices = [1,2,3,4,5]
输出：4
解释：在第 1 天（股票价格 = 1）的时候买入，在第 5 天 （股票价格 = 5）的时候卖出, 这笔交易所能获得利润 = 5-1 = 4 。
     注意你不能在第 1 天和第 2 天接连购买股票，之后再将它们卖出。
     因为这样属于同时参与了多笔交易，你必须在再次购买前出售掉之前的股票。
示例 3：

输入：prices = [7,6,4,3,1]
输出：0
解释：在这个情况下, 没有交易完成, 所以最大利润为 0。
示例 4：

输入：prices = [1]
输出：0


提示：

1 <= prices.length <= 105
0 <= prices[i] <= 105
 */
fun maxProfit(prices: IntArray): Int {
    val resultMap = mutableMapOf<Pair<Int, Int>, Int>()
    fun impl(status: Int, day: Int): Int = resultMap.getOrPut(status to day) {
        if (status == 0) return@getOrPut 0
        if (day == 0) return@getOrPut -prices[0]
        when (status) {
            1 -> maxOf(impl(0, day - 1) - prices[day], impl(1, day - 1))
            2 -> maxOf(prices[day] + impl(1, day - 1), impl(2, day - 1))
            3 -> maxOf(impl(2, day - 1) - prices[day], impl(3, day - 1))
            4 -> maxOf(prices[day] + impl(3, day - 1), impl(4, day - 1))
            else -> TODO("UNREACHABLE")
        }
    }
    return maxOf(
        impl(0, prices.lastIndex),
        impl(2, prices.lastIndex),
        impl(4, prices.lastIndex)
    )
}

/*
188. 买卖股票的最佳时机 IV
已解答
困难
相关标签
premium lock icon
相关企业
给你一个整数数组 prices 和一个整数 k ，其中 prices[i] 是某支给定的股票在第 i 天的价格。

设计一个算法来计算你所能获取的最大利润。你最多可以完成 k 笔交易。也就是说，你最多可以买 k 次，卖 k 次。

注意：你不能同时参与多笔交易（你必须在再次购买前出售掉之前的股票）。



示例 1：

输入：k = 2, prices = [2,4,1]
输出：2
解释：在第 1 天 (股票价格 = 2) 的时候买入，在第 2 天 (股票价格 = 4) 的时候卖出，这笔交易所能获得利润 = 4-2 = 2 。
示例 2：

输入：k = 2, prices = [3,2,6,5,0,3]
输出：7
解释：在第 2 天 (股票价格 = 2) 的时候买入，在第 3 天 (股票价格 = 6) 的时候卖出, 这笔交易所能获得利润 = 6-2 = 4 。
     随后，在第 5 天 (股票价格 = 0) 的时候买入，在第 6 天 (股票价格 = 3) 的时候卖出, 这笔交易所能获得利润 = 3-0 = 3 。


提示：

1 <= k <= 100
1 <= prices.length <= 1000
0 <= prices[i] <= 1000
 */
fun maxProfit(k: Int, prices: IntArray): Int {
    val resultMap = mutableMapOf<Pair<Int, Int>, Int>()
    fun impl(status: Int, day: Int): Int = resultMap.getOrPut(status to day) {
        if (status == 0) return@getOrPut 0
        if (day == 0) return@getOrPut -prices[0]
        if (status % 2 == 0)
            maxOf(prices[day] + impl(status - 1, day - 1), impl(status, day - 1))
        else
            maxOf(impl(status - 1, day - 1) - prices[day], impl(status, day - 1))
    }
    return (0..k * 2 step 2).maxOf { impl(it, prices.lastIndex) }
}

/*
221. 最大正方形
已解答
中等
相关标签
premium lock icon
相关企业
在一个由 '0' 和 '1' 组成的二维矩阵内，找到只包含 '1' 的最大正方形，并返回其面积。



示例 1：


输入：matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
输出：4
示例 2：


输入：matrix = [["0","1"],["1","0"]]
输出：1
示例 3：

输入：matrix = [["0"]]
输出：0


提示：

m == matrix.length
n == matrix[i].length
1 <= m, n <= 300
matrix[i][j] 为 '0' 或 '1'
 */
fun maximalSquare(matrix: Array<CharArray>): Int {
    val resultMap = mutableMapOf<Pair<Int, Int>, Int>()
    fun impl(row: Int, col: Int): Int = resultMap.getOrPut(row to col) {
        val value = matrix[row][col] - '0'
        if (value == 0) return@getOrPut 0
        if (row == 0 || col == 0 || matrix[row - 1][col - 1] == '0') return@getOrPut value

        minOf(
            impl(row - 1, col),
            impl(row, col - 1),
            impl(row - 1, col - 1)
        ) + 1

    }
    return matrix.indices.maxOf { row -> matrix[0].indices.maxOf { col -> impl(row, col) } }.let { it * it }
}