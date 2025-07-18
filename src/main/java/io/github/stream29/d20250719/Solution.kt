package io.github.stream29.d20250719

/*
17. 电话号码的字母组合
已解答
中等
相关标签
premium lock icon
相关企业
给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。

给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。





示例 1：

输入：digits = "23"
输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]
示例 2：

输入：digits = ""
输出：[]
示例 3：

输入：digits = "2"
输出：["a","b","c"]


提示：

0 <= digits.length <= 4
digits[i] 是范围 ['2', '9'] 的一个数字。
已解答
中等
相关标签
premium lock icon
相关企业
给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。

给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。





示例 1：

输入：digits = "23"
输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]
示例 2：

输入：digits = ""
输出：[]
示例 3：

输入：digits = "2"
输出：["a","b","c"]


提示：

0 <= digits.length <= 4
digits[i] 是范围 ['2', '9'] 的一个数字。
 */
fun letterCombinations(digits: String): List<String> {
    val mapping = mapOf(
        '2' to listOf('a', 'b', 'c'),
        '3' to listOf('d', 'e', 'f'),
        '4' to listOf('g', 'h', 'i'),
        '5' to listOf('j', 'k', 'l'),
        '6' to listOf('m', 'n', 'o'),
        '7' to listOf('p', 'q', 'r', 's'),
        '8' to listOf('t', 'u', 'v'),
        '9' to listOf('w', 'x', 'y', 'z')
    )
    if (digits.isEmpty()) return emptyList()
    return sequence {
        suspend fun SequenceScope<String>.yieldRemaining(digits: Iterable<Char>) {
            if (digits.count() < 1) {
                yield("")
                return
            }
            val chars = mapping[digits.first()]!!
            val remainingDigits = digits.drop(1)
            chars.asSequence().map { first ->
                sequence { yieldRemaining(remainingDigits) }.map { second -> first + second }
            }.flatten().forEach { yield(it) }
        }
        yieldRemaining(digits.toList())
    }.toList()
}

/*
77. 组合
已解答
中等
相关标签
premium lock icon
相关企业
给定两个整数 n 和 k，返回范围 [1, n] 中所有可能的 k 个数的组合。

你可以按 任何顺序 返回答案。



示例 1：

输入：n = 4, k = 2
输出：
[
  [2,4],
  [3,4],
  [2,3],
  [1,2],
  [1,3],
  [1,4],
]
示例 2：

输入：n = 1, k = 1
输出：[[1]]


提示：

1 <= n <= 20
1 <= k <= n
 */
fun combine(n: Int, k: Int): List<List<Int>> {
    return when {
        n < k || k == 0 -> emptyList()
        n == k -> listOf((1..n).toList())
        k == 1 -> (1..n).map { listOf(it) }
        else -> combine(n - 1, k - 1).map { it + n } + combine(n - 1, k)
    }
}

/*
46. 全排列
已解答
中等
相关标签
premium lock icon
相关企业
给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。



示例 1：

输入：nums = [1,2,3]
输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
示例 2：

输入：nums = [0,1]
输出：[[0,1],[1,0]]
示例 3：

输入：nums = [1]
输出：[[1]]


提示：

1 <= nums.length <= 6
-10 <= nums[i] <= 10
nums 中的所有整数 互不相同
 */
fun permute(nums: IntArray): List<List<Int>> {
    if (nums.isEmpty()) return emptyList()
    if (nums.size == 1) return listOf(nums.toList())
    val pivot = nums[0]
    val remaining = permute(IntArray(nums.size - 1) { nums[it + 1] })
    return remaining.flatMap { part ->
        Array(part.size + 1) { part.toMutableList().apply { add(it, pivot) } }.toList()
    }
}

/*
39. 组合总和
已解答
中等
相关标签
premium lock icon
相关企业
给你一个 无重复元素 的整数数组 candidates 和一个目标整数 target ，找出 candidates 中可以使数字和为目标数 target 的 所有 不同组合 ，并以列表形式返回。你可以按 任意顺序 返回这些组合。

candidates 中的 同一个 数字可以 无限制重复被选取 。如果至少一个数字的被选数量不同，则两种组合是不同的。

对于给定的输入，保证和为 target 的不同组合数少于 150 个。



示例 1：

输入：candidates = [2,3,6,7], target = 7
输出：[[2,2,3],[7]]
解释：
2 和 3 可以形成一组候选，2 + 2 + 3 = 7 。注意 2 可以使用多次。
7 也是一个候选， 7 = 7 。
仅有这两种组合。
示例 2：

输入: candidates = [2,3,5], target = 8
输出: [[2,2,2,2],[2,3,3],[3,5]]
示例 3：

输入: candidates = [2], target = 1
输出: []


提示：

1 <= candidates.length <= 30
2 <= candidates[i] <= 40
candidates 的所有元素 互不相同
1 <= target <= 40
 */
fun combinationSum(candidates: IntArray, target: Int): List<List<Int>> {
    data class Node<T>(val value: T, val prev: Node<T>?)

    fun <T> Node<T>.toList(): List<T> {
        val result = mutableListOf<T>()
        var node: Node<T> = this
        while (node.prev != null) {
            result.add(node.value)
            node = node.prev
        }
        return result
    }

    val state = Array<MutableList<Node<Int>>>(target + 1) { ArrayList() }
    state[0].add(Node(0, null))
    for (candidate in candidates) {
        for (i in candidate..target) {
            state[i].addAll(state[i - candidate].map { Node(candidate, it) })
        }
    }
    return state[target].map { it.toList() }
}

/*
52. N 皇后 II
已解答
困难
相关标签
premium lock icon
相关企业
n 皇后问题 研究的是如何将 n 个皇后放置在 n × n 的棋盘上，并且使皇后彼此之间不能相互攻击。

给你一个整数 n ，返回 n 皇后问题 不同的解决方案的数量。



示例 1：


输入：n = 4
输出：2
解释：如上图所示，4 皇后问题存在两个不同的解法。
示例 2：

输入：n = 1
输出：1


提示：

1 <= n <= 9
 */
/**
 * for a 32-bit int, we use {9-left}{9-middle}{9-right}{1-padding}{4-n} to record its state
 */
@JvmInline
value class State(val value: Int) {
    companion object {
        const val STEP_MASK = 0x0000000F
        const val LEFT_MASK = 0xFF800000.toInt()
        const val RIGHT_MASK = 0x00003FE0
    }

    val step: Int get() = value and STEP_MASK
    val next: State
        get() {
            var result = value
            result = result and LEFT_MASK.inv() or ((result and LEFT_MASK) shl 1)
            result = result and RIGHT_MASK.inv() or ((result and RIGHT_MASK) ushr 1)
            return State(result + 1)
        }

    operator fun get(i: Int) = (value ushr (13 - i)) or (value ushr (22 - i)) or (value ushr (31 - i)) and 0x00000001
    fun set(i: Int): State = State(value or (0x80402000.toInt() ushr i))
}

fun totalNQueens(n: Int): Int {
    fun totalQueensImpl(state: State, n: Int): Int {
        if (state.step + 1 >= n)
            return (0..<n).count { state[it] == 0 }
        return (0..<n).sumOf { i ->
            if (state[i] == 0) totalQueensImpl(state.set(i).next, n)
            else 0
        }
    }
    return totalQueensImpl(State(0), n)
}

/*
22. 括号生成
已解答
中等
相关标签
premium lock icon
相关企业
数字 n 代表生成括号的对数，请你设计一个函数，用于能够生成所有可能的并且 有效的 括号组合。



示例 1：

输入：n = 3
输出：["((()))","(()())","(())()","()(())","()()()"]
示例 2：

输入：n = 1
输出：["()"]


提示：

1 <= n <= 8
 */
fun generateParenthesis(n: Int): List<String> {
    var count = 0
    val results = mutableListOf<String>()
    val current = CharArray(n * 2)
    fun impl(index: Int) {
        if (index == current.size) {
            if (count == 0)
                results += String(current)
            return
        }
        current[index] = '('
        count++
        impl(index + 1)
        count--
        if (count > 0) {
            current[index] = ')'
            count--
            impl(index + 1)
            count++
        }
    }
    impl(0)
    return results
}

/*
79. 单词搜索
已解答
中等
相关标签
premium lock icon
相关企业
给定一个 m x n 二维字符网格 board 和一个字符串单词 word 。如果 word 存在于网格中，返回 true ；否则，返回 false 。

单词必须按照字母顺序，通过相邻的单元格内的字母构成，其中“相邻”单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母不允许被重复使用。



示例 1：


输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
输出：true
示例 2：


输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "SEE"
输出：true
示例 3：


输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCB"
输出：false


提示：

m == board.length
n = board[i].length
1 <= m, n <= 6
1 <= word.length <= 15
board 和 word 仅由大小写英文字母组成


进阶：你可以使用搜索剪枝的技术来优化解决方案，使其在 board 更大的情况下可以更快解决问题？
 */
fun exist(board: Array<CharArray>, word: String): Boolean {
    val used = Array(board.size) { BooleanArray(board[0].size) { false } }
    fun dfs(x: Int, y: Int, index: Int) {
        if (x < 0 || x >= board.size || y < 0 || y >= board[0].size)
            return
        if (used[x][y])
            return
        if (board[x][y] != word[index])
            return
        if (index == word.length - 1)
            throw Exception("Found")
        used[x][y] = true
        dfs(x + 1, y, index + 1)
        dfs(x - 1, y, index + 1)
        dfs(x, y + 1, index + 1)
        dfs(x, y - 1, index + 1)
        used[x][y] = false
    }
    try {
        for (x in board.indices) {
            for (y in board[x].indices) {
                dfs(x, y, 0)
            }
        }
    } catch (e: Exception) {
        return true
    }
    return false
}